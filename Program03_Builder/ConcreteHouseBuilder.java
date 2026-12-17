public class ConcreteHouseBuilder implements HouseBuilder {
    private House house;

    public ConcreteHouseBuilder() {
        this.house = new House();
    }

    public void buildFoundation() {
        house.setFoundation("Concrete, Brick and Stone");
        System.out.println("ConcreteHouseBuilder: Foundation complete...");
    }

    public void buildStructure() {
        house.setStructure("Concrete and Steel");
        System.out.println("ConcreteHouseBuilder: Structure complete...");
    }

    public void buildRoof() {
        house.setRoof("Concrete and reinforced Steel");
        System.out.println("ConcreteHouseBuilder: Roof complete...");
    }

    public void buildInterior() {
        house.setInterior("Concrete finishing");
        System.out.println("ConcreteHouseBuilder: Interior complete...");
    }

    public House getHouse() {
        return this.house;
    }
}
