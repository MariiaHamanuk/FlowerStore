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
public class Flower {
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
    public Flower(Flower other){
        this.color = other.color; //якщо ми працюємо тут з таким самим класом але тут нам навіть не потрібні гетери і сетери
        this.flowerType = other.flowerType;
        this.price = other.price;
        this.sepalLength = other.sepalLength;// все що тут є є мютебл тому нам не треба було робити діп копію
    }
}
