public class Main {
    public static void main(String[] args) {
        Sport football = new Sport("Football", 11);
        Sport tennis = new Sport("Tennis", 1);
        Athlete a1 = new Footballer("Ali", 20, football, 5);
        Athlete a2 = new TennisPlayer("Dana", 22, tennis, 9);
        Athlete a3 = new Footballer("Timur", 19, football, 3);
        a3.setName("Alisher");

        SportsClub club = new SportsClub("Astana Sports", "Astana");
        club.addAthlete(a1);
        club.addAthlete(a2);
        club.addAthlete(a3);

        System.out.println(football);
        System.out.println(tennis);
        club.printAthletes();

        System.out.println("Ali has more wins than Dana? " + a1.hasMoreWinsThan(a2));
        System.out.println("Dana has more wins than Timur? " + a2.hasMoreWinsThan(a3));
        System.out.println("Best athlete: " + club.getBestAthlete().getName());

        a1.setWins(10);
        System.out.println("After update: " + a1);
        System.out.println("Best athlete now: " + club.getBestAthlete().getName());
        System.out.println("Search: " + club.findByName("Dana"));

        System.out.println("Filter: football");
        club.printBySport(football);

        System.out.println("Sorted by wins:");
        club.sortByWins();
        club.printAthletes();
    }
}
