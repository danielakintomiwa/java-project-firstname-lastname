public class ArrayQueue {

    // Instance variables
    private int[] queue;
    private int front;
    private int rear;
    private int size;

    public ArrayQueue() {
        queue = new int[20];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int value) {

        if (size < queue.length) {
            rear++;
            queue[rear] = value;
            size++;
        }

        System.out.println("Enqueued: " + value);
        System.out.println("Queue: " + this);
    }

    public int dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return -1;
        }

        int removed = queue[front];
        front++;
        size--;

        System.out.println("Dequeued: " + removed);
        System.out.println("Queue: " + this);

        return removed;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {

        String result = "[";

        for (int i = front; i <= rear; i++) {

            result += queue[i];

            if (i < rear) {
                result += ", ";
            }
        }

        result += "]";

        return result;
    }
}
