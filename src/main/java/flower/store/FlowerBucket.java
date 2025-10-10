package flower.store;
import java.util.List;
import java.util.ArrayList;

import lombok.Data;

@Data
public class FlowerBucket {
    private List<FlowerPack> flowerPacks;

    public FlowerBucket() {
        
        this.flowerPacks = new ArrayList<>();
    }
    public void addFlowerPack(FlowerPack flowerPack){
        flowerPacks.add(flowerPack);
    }
    public double getPrice() {
        return flowerPacks.stream()
        .mapToDouble(pack-> pack.getPrice()) // intermidiate opperation we can add other after that
        .sum();  // final operation we cannot add 
    }
    // метод сьорч ми хочемо знайти чи існують у флавер бакеті троянди
}
