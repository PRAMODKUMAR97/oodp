public class BibaFactory implements ApparelFactory {
    public Apparel createProductA() {
        return new Saree();
    }

    public Apparel createProductB() {
        return new EthnicTop();
    }
}
