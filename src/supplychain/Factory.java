package supplychain;

import java.util.List;

public class Factory {
    private final String country;
    private final List<Warehouse> warehouses;

    Factory(String country,List<Warehouse> warehouses){
        this.country = country;
        this.warehouses = List.copyOf(warehouses);
    }

    public String getCountry() {
        return country;
    }
    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public static FactoryCreator builder(){
        return new FactoryCreator();
    }
}
