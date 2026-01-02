package POP.Projekt;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.util.ArrayList;
import java.util.List;

public class Position extends JFrame {
	private JPanel contentPane;
	private JTextField runde_tf, position_tf, fahrzeug_tf, fahrer_tf;
	private JButton speichern_bt, loeschen_bt, differenz_bt;
	private JTable table1;
	private JComboBox<String> filter_combo;
	private JLabel fahrer_lb, fahrzeug_lb, runde_lb, position_lb, filter_lb;
	private JScrollPane scroll1;
	private DefaultTableModel model;
	private TableRowSorter<DefaultTableModel> sorter;

	private List<Rennposition> rennpositionen = new ArrayList<>();

	// Konstruktor
	public Position() {
		setContentPane(contentPane);
		setTitle("Position");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setSize(600, 700);
		setResizable(false);
		//Table
		String[] spalten = {"Position", "Fahrer", "Fahrzeug", "Schnellste Runde"};
		model = new DefaultTableModel(spalten, 0) {
			@Override
			public boolean isCellEditable(int row, int column) { return false; }
		};
		table1.setModel(model);
		sorter = new TableRowSorter<>(model);
		table1.setRowSorter(sorter);

		table1.getColumnModel().getColumn(3).setCellRenderer(new DefaultTableCellRenderer() {
			@Override
			protected void setValue(Object value) {
				if (value instanceof Long l) {
					setText(formatZeit(l));
				} else {
					super.setValue(value);
				}
			}
		});

		speichern_bt.addActionListener(e -> speichern());
		filter_combo.addActionListener(e -> filtern());
		loeschen_bt.addActionListener(e -> {rennpositionen.clear(); model.setRowCount(0); });
		differenz_bt.addActionListener(e -> differenz());

		initObjekte();
		updateTabelle();
	}
	// Erstellung der Objekte
	private void initObjekte() {
		rennpositionen.add(new Rennposition(1, "Max Verstappen", "Red Bull Racing", convertZeit("1:20.456")));
		rennpositionen.add(new Rennposition(2, "Lewis Hamilton", "Mercedes-AMG", convertZeit("1:28.347")));
		rennpositionen.add(new Rennposition(3, "Michael Schumacher", "Ferrari", convertZeit("1:34.333")));
		rennpositionen.add(new Rennposition(4, "Ayrton Senna", "McLaren", convertZeit("1:43.333")));
		rennpositionen.add(new Rennposition(5, "Sebastian Vettel", "Red Bull Racing", convertZeit("1:41.120")));
		rennpositionen.add(new Rennposition(6, "Fernando Alonso", "Aston Martin", convertZeit("1:42.890")));
		rennpositionen.add(new Rennposition(7, "Kimi Räikkönen", "Ferrari", convertZeit("1:40.900")));
		rennpositionen.add(new Rennposition(8, "Niki Lauda", "Ferrari", convertZeit("1:44.210")));
	}

	private void speichern() {
		if (fahrer_tf.getText().isEmpty() || fahrzeug_tf.getText().isEmpty() ||
				position_tf.getText().isEmpty() || runde_tf.getText().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Bitte alle Felder ausfüllen");
			return;
		}

		int pos;
		try { pos = Integer.parseInt(position_tf.getText().trim()); }
		catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Position darf nur aus Zahlen bestehen!");
			return;
		}

		if (!runde_tf.getText().matches("\\d+:\\d{2}\\.\\d{3}")) {
			JOptionPane.showMessageDialog(this, "Rundenzeit im Format m:ss.SSS angeben!");
			return;
		}

		long rundenzeitMillis = convertZeit(runde_tf.getText().trim());

		Rennposition neu = new Rennposition(pos, fahrer_tf.getText().trim(),
				fahrzeug_tf.getText().trim(), rundenzeitMillis);
		rennpositionen.add(neu);
		updateTabelle();

		position_tf.setText(""); fahrer_tf.setText(""); fahrzeug_tf.setText(""); runde_tf.setText("");
	}

	private void updateTabelle() {
		model.setRowCount(0);
		for (Rennposition r : rennpositionen) {
			model.addRow(new Object[]{r.getPosition(), r.getName(), r.getTeam(), r.getRundenzeitMillis()});
		}
	}

	private void filtern() {
		String auswahl = (String) filter_combo.getSelectedItem();
		if (auswahl == null) return;

		switch (auswahl) {
			case "Alle anzeigen" -> {
				model.setRowCount(0);
				rennpositionen.forEach(r ->
						model.addRow(new Object[]{r.getPosition(), r.getName(), r.getTeam(), r.getRundenzeitMillis()}));
			}
			case "Top 3" -> {
				model.setRowCount(0);
				rennpositionen.stream()
						.filter(r -> r.getPosition() <= 3)
						.forEach(r -> model.addRow(new Object[]{r.getPosition(), r.getName(), r.getTeam(), r.getRundenzeitMillis()}));
			}
			case "Nach ausgewählten Teams filtern" -> {
				int[] selectedRows = table1.getSelectedRows();
				if (selectedRows.length != 1) {
					JOptionPane.showMessageDialog(this, "Bitte genau eine Zeile auswählen!");
					return;
				}
				int selectedRow = selectedRows[0];
				int modelIndex = table1.convertRowIndexToModel(selectedRow);
				Rennposition selected = rennpositionen.get(modelIndex);
				String team = selected.getTeam();

				model.setRowCount(0);
				rennpositionen.stream()
						.filter(r -> r.getTeam().equalsIgnoreCase(team))
						.forEach(r -> model.addRow(new Object[]{r.getPosition(), r.getName(), r.getTeam(), r.getRundenzeitMillis()}));
			}
			case "Schneller als 1:40.000" -> {
				long limit = convertZeit("1:40.000");
				model.setRowCount(0);
				rennpositionen.stream()
						.filter(r -> r.getRundenzeitMillis() < limit)
						.forEach(r -> model.addRow(new Object[]{r.getPosition(), r.getName(), r.getTeam(), r.getRundenzeitMillis()}));
			}
		}
	}

	// Umwandlung Rundenzeit
	private long convertZeit(String time) {
		String[] parts = time.split(":");
		int minutes = Integer.parseInt(parts[0]);
		String[] secParts = parts[1].split("\\.");
		int seconds = Integer.parseInt(secParts[0]);
		int millis = Integer.parseInt(secParts[1]);
		return minutes * 60_000L + seconds * 1000L + millis;
	}

	private void differenz() {
		int[] auswahl = table1.getSelectedRows();
		if (auswahl.length != 2) {
			JOptionPane.showMessageDialog(this, "Bitte zwei Zeilen auswählen!");
			return;
		}
		Rennposition r1 = rennpositionen.get(table1.convertRowIndexToModel(auswahl[0]));
		Rennposition r2 = rennpositionen.get(table1.convertRowIndexToModel(auswahl[1]));
		long diff = Math.abs(r1.getRundenzeitMillis() - r2.getRundenzeitMillis());
		JOptionPane.showMessageDialog(this, "Differenz der Rundenzeit: " + formatZeit(diff));
	}
	// Formatierung Rundenzeit
	private String formatZeit(long ms) {
		long minutes = ms / 60_000;
		long seconds = (ms % 60_000) / 1_000;
		long millis = ms % 1_000;
		return String.format("%d:%02d.%03d", minutes, seconds, millis);
	}

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			Position p = new Position();
			p.setVisible(true);
		});
	}
}
