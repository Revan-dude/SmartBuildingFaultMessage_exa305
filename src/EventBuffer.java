import java.util.LinkedList;
import java.util.Queue;

public class EventBuffer {
    private Queue<BuildingEvent> queue;
    private int capacity;

    public EventBuffer(int capacity) {
        this.capacity = capacity;
        queue = new LinkedList<>();
    }

    public synchronized void put(BuildingEvent event) {
        while (queue.size() == capacity) {
            try {
                System.out.println(Thread.currentThread().getName() + " waits, because buffer is full");
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        System.out.println(Thread.currentThread().getName() + " creates " + event.toString());
        queue.add(event);
        notifyAll();
    }

    public synchronized BuildingEvent take() {
        while (queue.isEmpty()) {
            System.out.println(Thread.currentThread().getName() + " waits, because buffer is empty");
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        BuildingEvent event = queue.remove();
        notifyAll();
        return event;
    }

    public Queue<BuildingEvent> getQueue() {
        return queue;
    }

    public void setQueue(Queue<BuildingEvent> queue) {
        this.queue = queue;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
