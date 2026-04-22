public class ControlCenterConsumer implements Runnable{

    private int numberOfEventsToProcess;
    private final EventBuffer buffer;
    private Statistics statistics;

    public ControlCenterConsumer(int numberOfEventsToProcess, EventBuffer buffer) {
        this.numberOfEventsToProcess = numberOfEventsToProcess;
        this.buffer = buffer;
        this.statistics = new Statistics();
    }
    @Override
    public void run() {
        for(int i = 0; i < numberOfEventsToProcess; i++) {
            BuildingEvent event = buffer.take();
            processEvent(event);
        }

        System.out.println("Control Center processed all events!");
        statistics.printReport();
    }

    private void processEvent(BuildingEvent event) {
        statistics.record(event);

        System.out.println(Thread.currentThread().getName() + " processed " + event);

        if(event.isCritical()) {
            System.out.println("ALARM! Critical event found: " + event.getType() + " at " + event.getSource());
        }
    }
}
