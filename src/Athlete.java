public class Athlete {
    private String name;
    private int age;
    private Sport sport;
    private int wins;

    public Athlete(String name, int age, Sport sport, int wins) {
        this.name = name;
        this.age = age;
        this.sport = sport;
        this.wins = wins;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Sport getSport() {
        return sport;
    }

    public void setSport(Sport sport) {
        this.sport = sport;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public void addWin() {
        wins++;
    }

    public boolean hasMoreWinsThan(Athlete other) {
        return this.wins > other.wins;
    }

    @Override
    public String toString() {
        return getRole() + "{name='" + name + "', age=" + age
                + ", sport=" + sport.getName() + ", wins=" + wins + "}";
    }

    public String getRole() {
        return "Athlete";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Athlete a = (Athlete) o;
        return age == a.age && name.equals(a.name) && sport.equals(a.sport);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, age, sport);
    }
}
