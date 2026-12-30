public class GenericList<T> {
    T[] Head = (T[]) new Object[10];
    T[] Tail = (T[]) new Object[10];

    int count;

    public void add(T Head ,T Tail){
        this.Head[count]=Head;
        this.Tail[count]=Tail;
        count++;
    }
    public T get(int Head){
        for (int i = 0; i < count; i++) {
            if (this.Head[i] != null && this.Head[i].equals(Head)) {
                return this.Tail[i];
            }
        }
        return null;
    }
}
