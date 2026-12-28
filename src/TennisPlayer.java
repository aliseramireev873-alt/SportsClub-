public class TennisPlayer extends Athlete {
    public TennisPlayer(String name, int age, Sport sport, int wins) {
        super(name, age, sport, wins);
    }

    @Override
    public String getRole() { return "TennisPlayer"; }
}