import java.util.HashMap;

public class Snake extends Jump {
    // HashMap is used for fast lookup by position
    private HashMap<Byte, Byte> snakes = new HashMap<>();

    public Snake() {
        snakes.put((byte) 16, (byte) 6);
        snakes.put((byte) 47, (byte) 26);
        snakes.put((byte) 49, (byte) 11);
        snakes.put((byte) 62, (byte) 19);
        snakes.put((byte) 87, (byte) 24);
        snakes.put((byte) 95, (byte) 75);
        snakes.put((byte) 98, (byte) 78);
    }

    public byte jump(byte pos) {
        if (pos < 0 || pos > 100) {
            return pos;
        }
        if (snakes.containsKey(pos)) {
            byte tail = snakes.get(pos);
            System.out.println("snake bite " + pos + " to " + tail);
            return tail;
        } else {
            return pos;
        }
    }
}
