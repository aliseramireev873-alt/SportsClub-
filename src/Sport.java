public class Sport {
    private String name;
    private int maxPlayers;

    public Sport(String name, int maxPlayers) {
        this.name = name;
        this.maxPlayers = maxPlayers;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getMaxPlayers() { return maxPlayers; }
    public void setMaxPlayers(int maxPlayers) { this.maxPlayers = maxPlayers; }

    public boolean isTeamSport() {
        return maxPlayers > 1;
    }

    @Override
    public String toString() {
        return "Sport{name='" + name + "', maxPlayers=" + maxPlayers + "}";
    }
}
