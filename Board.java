public class Board {
    private DiceRoll d = new DiceRoll();
    private Snake s = new Snake();
    private Ladder l = new Ladder();

    public void play(String n1, String n2, byte[] rolls, byte start) {
        System.out.println("\n--- " + n1 + " vs " + n2 + " ---");
        try {
            Movement p1 = new Movement(n1, s, l);
            Movement p2 = new Movement(n2, s, l);
            p1.setStart(start);
            p2.setStart(start);
            if (rolls == null) {
                while (!p1.move(d.roll()) && !p2.move(d.roll())) {}
                return;
            }
            for (int i = 0; i < rolls.length; i++) {
                Movement cur = p2;
                if (i % 2 == 0) { cur = p1; }
                if (cur.move(rolls[i])) { break; }
            }
        } catch (InvalidMoveException e) {
            System.out.println("error: " + e.getMessage());
        }
    }
}
