package flower.store;
import java.util.List;
public interface Product {
    // double getPrice();
    // // String getDescription();
    // List<FlowerType> getFlowerType();
    boolean matches(FlowerSpec spec);  
}
