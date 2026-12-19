package supplychain;


import java.util.ArrayList;
import java.util.List;

public class FactoryCreator {
    private String country;
    private final List<Warehouse> warehouses = new ArrayList<>();

    public FactoryCreator country(String country){
        this.country = country;
        return this;
    }
    public FactoryCreator warehouse(int stock, int employee) {
        Warehouse warehouse =  Warehouse.builder()
                .stock(stock)
                .employee(employee)
                .build();
        warehouses.add(warehouse);
        return this;
    }

    public Factory build(){
        return new Factory(country,warehouses);
    }
}
