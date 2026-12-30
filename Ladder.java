import java.util.HashMap;

public class Ladder extends Jump {
    // HashMap is used for fast lookup by position
    private HashMap<Byte, Byte> ladders = new HashMap<>();

    public Ladder() {
        ladders.put((byte) 1, (byte) 38);
        ladders.put((byte) 4, (byte) 14);
        ladders.put((byte) 9, (byte) 31);
        ladders.put((byte) 21, (byte) 42);
        ladders.put((byte) 28, (byte) 84);
        ladders.put((byte) 51, (byte) 67);
        ladders.put((byte) 80, (byte) 100);
    }

    public byte jump(byte pos) {
        if (pos < 0 || pos > 100) {
            return pos;
        }
        if (ladders.containsKey(pos)) {
            byte top = ladders.get(pos);
            System.out.println("ladder climb " + pos + " to " + top);
            return top;
        } else {
            return pos;
        }
    }
}
