public class Movement {
    private byte pos;
    private String name;
    private boolean won;
    private Snake s;
    private Ladder l;

    public Movement(String name, Snake s, Ladder l) throws InvalidMoveException {
        if (name == null || name.trim().equals("")) {
            throw new InvalidMoveException("name is empty");
        }
        this.name = name;
        this.s = s;
        this.l = l;
    }

    public void setStart(byte p) throws InvalidMoveException {
        if (p < 0 || p > 100) {
            throw new InvalidMoveException("wrong position");
        }
        pos = p;
    }

    public boolean move(byte step) throws InvalidMoveException {
        if (step < 1 || step > 6) {
            throw new InvalidMoveException("dice must be 1 to 6");
        }
        if (won) return true;
        if (pos + step > 100) {
            System.out.println(name + " stays at " + pos);
            return false;
        }
        byte temp = (byte) (pos + step);
        System.out.println(name + " moved " + pos + " to " + temp);
        byte sPos = s.jump(temp);
        if (sPos != temp) pos = sPos;
        else pos = l.jump(temp);
        if (pos == 100) {
            won = true;
            System.out.println("winner is " + name);
        }
        return won;
    }
}
