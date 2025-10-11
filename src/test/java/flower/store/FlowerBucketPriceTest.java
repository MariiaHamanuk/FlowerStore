package flower.store;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FlowerBucketPriceTest {
    private final double FIRST_SEPAL = 23.32;
    private final double SECOND_SEPAL = 14.5;
    private final double FIRST_PRICE = 20.00;
    private final double SECOND_PRICE = 12.5;
    private final double THIRD_PRICE = 0.00;

    private final int FIRST_QUANTITY = 8;
    private final double PRICE_PER_FLOWER = 15.5;
    private final int QUANTITY = 10;
    private final double TOTAL = 155.0;
    private final double SEPAL = 43.5;
    private FlowerBucket flowerBucket;
    @BeforeEach
    public void setUp() {
        flowerBucket = new FlowerBucket();
    }

    @Test
    public void getPrice_ShouldReturnZero_ForEmptyBucket() {
        double actualPrice = flowerBucket.getPrice();

        assertEquals(THIRD_PRICE, actualPrice);
    }

    @Test
    public void getPrice_ShouldReturnCorrectPrice_ForSinglePack() {
        Flower flower = new Flower(SEPAL, FlowerColor.RED, PRICE_PER_FLOWER, FlowerType.ROSE);
        FlowerPack flowerPack = new FlowerPack(flower, QUANTITY);
        flowerBucket.add(flowerPack);

        double actualPrice = flowerBucket.getPrice();

        assertEquals(TOTAL, actualPrice);
    }

    @Test
    public void getPrice_ShouldReturnCorrectSum_ForMultipleDifferentPacks() {

        Flower rose = new Flower(FIRST_SEPAL, FlowerColor.RED, FIRST_PRICE, FlowerType.ROSE);
        FlowerPack rosePack = new FlowerPack(rose, QUANTITY);

        Flower tulip = new Flower(SECOND_SEPAL, FlowerColor.WHITE, SECOND_PRICE, FlowerType.TULIP);
        FlowerPack tulipPack = new FlowerPack(tulip, FIRST_QUANTITY);

        flowerBucket.add(rosePack);
        flowerBucket.add(tulipPack);
        
        double expectedTotalPrice = 300.0;

        double actualPrice = flowerBucket.getPrice();

        assertEquals(expectedTotalPrice, actualPrice);
    }

}