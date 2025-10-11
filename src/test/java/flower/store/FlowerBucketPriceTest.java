package flower.store;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FlowerBucketPriceTest {

    private FlowerBucket flowerBucket;
    @BeforeEach
    public void setUp() {
        flowerBucket = new FlowerBucket();
    }

    @Test
    public void getPrice_ShouldReturnZero_ForEmptyBucket() {
        double actualPrice = flowerBucket.getPrice();

        assertEquals(0.0, actualPrice);
    }

    @Test
    public void getPrice_ShouldReturnCorrectPrice_ForSinglePack() {
        double pricePerFlower = 15.5;
        int quantity = 10;
        double expectedTotalPrice = 155.0;

        Flower flower = new Flower(43.5, FlowerColor.RED, pricePerFlower, FlowerType.ROSE);
        FlowerPack flowerPack = new FlowerPack(flower, quantity);
        flowerBucket.add(flowerPack);

        double actualPrice = flowerBucket.getPrice();

        assertEquals(expectedTotalPrice, actualPrice);
    }

    @Test
    public void getPrice_ShouldReturnCorrectSum_ForMultipleDifferentPacks() {
        Flower rose = new Flower(23.32, FlowerColor.RED, 20.0, FlowerType.ROSE);
        FlowerPack rosePack = new FlowerPack(rose, 5);

        Flower tulip = new Flower(14.5, FlowerColor.WHITE, 12.5, FlowerType.TULIP);
        FlowerPack tulipPack = new FlowerPack(tulip, 8);

        flowerBucket.add(rosePack);
        flowerBucket.add(tulipPack);
        
        double expectedTotalPrice = 200.0;

        double actualPrice = flowerBucket.getPrice();

        assertEquals(expectedTotalPrice, actualPrice);
    }

    @Test
    public void getPrice_ShouldIgnorePacks_WithZeroQuantity() {
        Flower chamomile = new Flower(12.4, FlowerColor.WHITE, 5.0, FlowerType.CHAMOMILE);
        FlowerPack chamomilePack = new FlowerPack(chamomile, 10);

        Flower rose = new Flower(10.00, FlowerColor.RED, 99.0, FlowerType.ROSE);
        FlowerPack emptyRosePack = new FlowerPack(rose, 0);

        flowerBucket.add(chamomilePack);
        flowerBucket.add(emptyRosePack);

        double actualPrice = flowerBucket.getPrice();

        assertEquals(50.0, actualPrice);
    }
}