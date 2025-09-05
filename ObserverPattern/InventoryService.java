package ObserverPattern;
import DataModels.Order;

public class InventoryService implements OrderObserver{

    @Override
    public void update(Order order) {
        System.out.println("[OrderId] Inventory updated for order"+ order.orderId());
    }
    
}
