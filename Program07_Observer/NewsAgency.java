import java.util.ArrayList;
import java.util.List;

public class NewsAgency implements Subject {
    private List<Observer> observers = new ArrayList<>();

    public void registerObserver(Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObserver(String news) {
        for (Observer observer : observers) {
            observer.notify(news);
        }
    }

    public void publishNews(String news) {
        System.out.println("Publishing News: " + news);
        notifyObserver(news);
    }
}
