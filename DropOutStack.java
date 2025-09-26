public class DropOutStack<T> {
    private T[] data;
    private int capacity;
    private int top;     // index of next insert
    private int count;   // number of elements stored

    @SuppressWarnings("unchecked")
    public DropOutStack(int capacity) {
        this.capacity = capacity;
        data = (T[]) new Object[capacity];
        top = 0;
        count = 0;
    }

    public void push(T element) {
        data[top] = element;
        top = (top + 1) % capacity;
        if (count < capacity) {
            count++;
        }
    }

    public T pop() {
        if (isEmpty()) throw new RuntimeException("Stack is empty");
        top = (top - 1 + capacity) % capacity;
        T elem = data[top];
        data[top] = null;
        count--;
        return elem;
    }

    public T peek() {
        if (isEmpty()) throw new RuntimeException("Stack is empty");
        int idx = (top - 1 + capacity) % capacity;
        return data[idx];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    public int capacity() {
        return capacity;
    }

    // quick demo
    public static void main(String[] args) {
        DropOutStack<Integer> s = new DropOutStack<>(3);

        s.push(1);
        s.push(2);
        s.push(3);
        System.out.println(s.peek()); // 3

        s.push(4); // drops 1
        System.out.println(s.pop()); // 4
        System.out.println(s.pop()); // 3
        System.out.println(s.pop()); // 2
    }
}
