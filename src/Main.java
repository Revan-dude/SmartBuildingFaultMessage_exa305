public class Main {

    static void main(String[] args) throws InterruptedException {
        EventBuffer buffer = new EventBuffer(5);

        Thread sensor1 = new Thread(new SensorProducer(8, buffer, "Sensor-1"));
        Thread sensor2 = new Thread(new SensorProducer(8, buffer, "Sensor-2"));
        Thread sensor3 = new Thread(new SensorProducer(8, buffer, "Sensor-3"));
        Thread sensor4 = new Thread(new SensorProducer(8, buffer, "Sensor-4"));
        Thread consumer = new Thread(new ControlCenterConsumer(32, buffer));

        sensor1.start();
        sensor2.start();
        sensor3.start();
        sensor4.start();
        consumer.start();

        sensor1.join();
        sensor2.join();
        sensor3.join();
        sensor4.join();
        consumer.join();
    }
}
