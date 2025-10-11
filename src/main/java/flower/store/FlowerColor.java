package flower.store;

public enum FlowerColor {
    /**
     * Flower colors.
     */
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF");

    private final String stringRepresentation;

    FlowerColor(String stringRepresentation) {
        this.stringRepresentation = stringRepresentation;
    }
    // FlowerColor(String hexCode) {
    //     this.hexCode = hexCode;
    // }
    
    @Override
    public String toString() {
        return stringRepresentation;
    }
}
