package flower.store;
// import FlowerPack;

// public class Main {
//     Flower f1 = new Flower();
//     f1.setFlower(FlowerType.ROSE);

//     FlowerPack fp = new FlowerPack();
//     fp.setFlower(f1);
//     FlowerBucket flowerBucket = new FlowerBucket();
//     flowerBucket.addFlowerPack(flowerPack);
    
// }
public class Main {
    public static void main(String[] args) {
        Flower flower = new Flower();
        flower.setColor(FlowerColor.RED);
        flower.setSepalLength(10);
        flower.setPrice(100);
        flower.setFlowerType(FlowerType.ROSE);

        FlowerPack flowerPack = new FlowerPack(flower, 11);
        flowerPack.setFlower(flower);
        flowerPack.setQuantity(11);

        FlowerBucket flowerBucket = new FlowerBucket();
        flowerBucket.addFlowerPack(flowerPack);

        System.out.println(flowerBucket.getPrice());

        flower.setPrice(1);
        Store store = new Store();
 
        System.out.println(flowerBucket.getPrice());
        System.out.println(flower.getColor());
    }
}