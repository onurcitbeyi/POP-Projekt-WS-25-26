package POP.Projekt;

public class Rennposition {

	private String name;
	private String team;
	private int position;
	private long rundenzeitMillis;

	public Rennposition(int position, String name, String team, long rundenzeitMillis) {
		this.name = name;
		this.team = team;
		this.position = position;
		this.rundenzeitMillis = rundenzeitMillis;
	}

	public String getName() {
		return name;
	}

	public String getTeam() {
		return team;
	}

	public int getPosition() {
		return position;
	}

	public long getRundenzeitMillis() {
		return rundenzeitMillis;
	}

	public boolean istSchnellerAls(Rennposition anderer) {
		return this.rundenzeitMillis < anderer.rundenzeitMillis;
	}
}
