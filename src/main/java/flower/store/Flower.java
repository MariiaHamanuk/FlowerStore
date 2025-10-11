package flower.store;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
public class Flower implements Product {
    @Getter
    private double sepalLength;
    private FlowerColor color;
    @Getter
    private double price;
    @Getter
    private FlowerType flowerType;
    public String getColor() {
        return color.toString();
    }
    public Flower(Flower other) {
        this.color = other.color;
        this.flowerType = other.flowerType;
        this.price = other.price;
        this.sepalLength = other.sepalLength;
    }
    @Override
    public boolean matches(FlowerSpec spec) {
        return spec.matches(this);
    }
}
