public class House {
    public String foundation;
    public String structure;
    public String roof;
    public String interior;

    public void setFoundation(String foundation) {
        this.foundation = foundation;
    }

    public void setStructure(String structure) {
        this.structure = structure;
    }

    public void setRoof(String roof) {
        this.roof = roof;
    }

    public void setInterior(String interior) {
        this.interior = interior;
    }

    public String toString() {
        return "House [foundation = " + foundation
                + ", structure = " + structure
                + ", roof = " + roof
                + ", interior = " + interior + "]";
    }
}
