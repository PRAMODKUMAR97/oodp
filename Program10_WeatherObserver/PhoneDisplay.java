public class PhoneDisplay implements Observer {
    private String weather;

    public void update(String weather) {
        this.weather = weather;
        display();
    }

    public void display() {
        System.out.println("Phone Display: Current weather is " + weather);
    }
}
