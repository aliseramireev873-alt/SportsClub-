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
    }
}
