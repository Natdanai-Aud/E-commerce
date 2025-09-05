package FactoryMethodPattern;
/**
 * Factory สำหรับสร้างอ็อบเจกต์ Shipment
 */
public class ShipmentFactory {
    public Shipment creteShipment(String type){
        if ("STANDARD".equalsIgnoreCase(type)) {
            return new StandardShipment();
        } else if("EXPRESS".equalsIgnoreCase(type)){
            return new ExpressShipment();
        }
        throw new IllegalArgumentException("Unknow shipment");
        
    }
}
