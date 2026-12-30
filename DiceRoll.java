public class DiceRoll {
    private byte dice;

    public byte roll() {
        dice = (byte) (Math.random() * 6 + 1);
        if (dice < 1) {
            dice = 1;
        }
        if (dice > 6) {
            dice = 6;
        }
        System.out.println("dice: " + dice);
        return dice;
    }
}
