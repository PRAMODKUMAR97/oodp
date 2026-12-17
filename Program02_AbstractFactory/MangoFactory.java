public class MangoFactory implements ApparelFactory {
    public Apparel createProductA() {
        return new Dress();
    }

    public Apparel createProductB() {
        return new Sweater();
    }
}
