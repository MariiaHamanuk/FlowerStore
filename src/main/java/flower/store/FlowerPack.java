package flower.store;

import lombok.Data;

@Data
public class FlowerPack implements Product {
    private Flower flower;
    private int quantity;
    public double getPrice() {
        return flower.getPrice() * quantity;
    }
    public void setFlower(Flower flower) {
        this.flower = new Flower(flower);
    }
    public FlowerPack(Flower flower, int quantity) {
        this.flower = new Flower(flower);
        this.quantity = quantity;
    }
    
    @Override
    public boolean matches(FlowerSpec spec) {
        return spec.matches(this.getFlower());
    }
}
