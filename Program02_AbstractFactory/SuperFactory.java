public class SuperFactory {
    public static ApparelFactory getFactory(String brand) {
        switch (brand) {
            case "Nike":
                return new NikeFactory();
            case "Mango":
                return new MangoFactory();
            case "Biba":
                return new BibaFactory();
            default:
                throw new IllegalArgumentException("Unknown brand: " + brand);
        }
    }
}
