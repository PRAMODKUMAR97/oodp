public class ConsumerNewsLetterObserver implements Observer {
    public void notify(String news) {
        System.out.println("Consumer Newsletter Update: " + news);
    }
}
