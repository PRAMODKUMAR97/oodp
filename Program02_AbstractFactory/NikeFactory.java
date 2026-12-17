public class NikeFactory implements ApparelFactory {
    public Apparel createProductA() {
        return new Shoes();
    }

    public Apparel createProductB() {
        return new TShirt();
    }
}
