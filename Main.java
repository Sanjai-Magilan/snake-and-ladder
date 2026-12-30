public class Main {
    public static void main(String[] args) {
        Board b = new Board();
        b.play("Alice", "Bob", null, (byte) 0);
        b.play("Raj", "Sam", new byte[]{4, 1, 2, 3}, (byte) 0);
        b.play("Maya", "Leo", new byte[]{5, 2, 3}, (byte) 97);
        b.play("Eve", "Dan", new byte[]{7}, (byte) 0);
        b.play("", "Dan", new byte[]{3}, (byte) 0);
    }
}
