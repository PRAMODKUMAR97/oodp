public class Client {
    public static void main(String[] args) {
        HouseBuilder concreteHouseBuilder = new ConcreteHouseBuilder();
        Director director = new Director(concreteHouseBuilder);
        House house = director.constructHouse();
        System.out.println("House constructed: " + house);
    }
}
