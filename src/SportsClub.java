import java.util.ArrayList;
import java.util.List;

public class SportsClub {
    private String name;
    private String city;
    private List<Athlete> athletes;

    public SportsClub(String name, String city) {
        this.name = name;
        this.city = city;
        this.athletes = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public List<Athlete> getAthletes() { return athletes; }

    public void addAthlete(Athlete athlete) {
        athletes.add(athlete);
    }

    public void removeAthlete(Athlete athlete) {
        athletes.remove(athlete);
    }

    public Athlete getBestAthlete() {
        Athlete best = null;
        for (Athlete a : athletes) {
            if (best == null || a.hasMoreWinsThan(best)) {
                best = a;
            }
        }
        return best;
    }

    public void printAthletes() {
        System.out.println("Club: " + name + " (" + city + ")");
        for (Athlete a : athletes) {
            System.out.println("  " + a);
        }
    }     // поиск
    public Athlete findByName(String name) {
        for (Athlete a : athletes) {
            if (a.getName().equals(name)) return a;
        }
        return null;
    }

    // фильтр
    public void printBySport(Sport sport) {
        for (Athlete a : athletes) {
            if (a.getSport().equals(sport)) System.out.println(a);
        }
    }

    // сортировка по победам
    public void sortByWins() {
        for (int i = 0; i < athletes.size() - 1; i++) {
            for (int j = 0; j < athletes.size() - 1 - i; j++) {
                if (athletes.get(j + 1).hasMoreWinsThan(athletes.get(j))) {
                    Athlete temp = athletes.get(j);
                    athletes.set(j, athletes.get(j + 1));
                    athletes.set(j + 1, temp);
                }
            }
        }
    }

    @Override
    public String toString() {
        return "SportsClub{name='" + name + "', city='" + city + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SportsClub c = (SportsClub) o;
        return name.equals(c.name) && city.equals(c.city);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, city);
    }
}
