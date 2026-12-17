public class CompanyNewsLetterObserver implements Observer {
    public void notify(String news) {
        System.out.println("Company Newsletter Update: " + news);
    }
}
