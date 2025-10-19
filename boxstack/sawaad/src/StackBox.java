public class StackBox<T> {
    private static final int START_SIZE = 4;
    private T[] data;
    private int topIndex;

    public StackBox() {
        this(START_SIZE);
    }

    public StackBox(int capacity) {
        data = (T[]) new Object[capacity];
        topIndex = 0;
    }

    public void insert(T value) {
        if (topIndex == data.length) {
            grow();
        }
        data[topIndex++] = value;
    }

    public T delete() {
        if (isClear())
            throw new RuntimeException("Stack is empty, cannot delete!");

        T temp = data[--topIndex];
        data[topIndex] = null;
        return temp;
    }

    public T viewTop() {
        if (isClear())
            throw new RuntimeException("Stack is empty!");
        return data[topIndex - 1];
    }

    public boolean isClear() {
        return topIndex == 0;
    }

    public int total() {
        return topIndex;
    }

    public String printStack() {
        if (isClear()) {
            return "No elements inside stack!";
        }
        StringBuilder sb = new StringBuilder("Stack items (bottom → top): ");
        for (int i = 0; i < topIndex; i++) {
            sb.append(data[i]);
            if (i < topIndex - 1) sb.append(", ");
        }
        return sb.toString();
    }

    private void grow() {
        int newLength = data.length * 2;
        T[] newArr = (T[]) new Object[newLength];
        for (int i = 0; i < data.length; i++) {
            newArr[i] = data[i];
        }
        data = newArr;
    }

    public static void main(String[] args) {
        StackBox<String> stack = new StackBox<>(2);

        stack.insert("Sawaad");
        stack.insert("Somalia");
        stack.insert("Technology");

        System.out.println(stack.printStack());
        System.out.println("Top: " + stack.viewTop());
        System.out.println("Total: " + stack.total());

        stack.delete();
        System.out.println("After delete: " + stack.printStack());
    }
}
