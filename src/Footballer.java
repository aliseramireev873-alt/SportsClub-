public class Footballer extends Athlete {
    public Footballer(String name, int age, Sport sport, int wins) {
        super(name, age, sport, wins);
    }

    @Override
    public String getRole() { return "Footballer"; }
}