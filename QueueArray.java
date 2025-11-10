public class QueueArray {
    int front, rear, size;
    int[] q;

    QueueArray(int capacity) {
        size = capacity;
        q = new int[size];
        front = rear = -1;
    }

    void enqueue(int data) {
        if (rear == size - 1) System.out.println("Queue Full");
        else {
            if (front == -1) front = 0;
            q[++rear] = data;
        }
    }

    void dequeue() {
        if (front == -1 || front > rear) System.out.println("Queue Empty");
        else System.out.println("Deleted: " + q[front++]);
    }

    void peek() {
        if (front == -1 || front > rear) System.out.println("Queue Empty");
        else System.out.println("Front: " + q[front]);
    }

    boolean isFull() { return rear == size - 1; }
    boolean isEmpty() { return front == -1 || front > rear; }

    void display() {
        if (isEmpty()) System.out.println("Queue Empty");
        else {
            for (int i = front; i <= rear; i++) System.out.print(q[i] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        QueueArray q = new QueueArray(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.display();
        q.dequeue();
        q.peek();
        q.display();
    }
}

