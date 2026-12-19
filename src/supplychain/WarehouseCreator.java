package supplychain;

public class WarehouseCreator {
    private int stock;
    private int employee;

    public WarehouseCreator stock(int stock){
        this.stock = stock;
        return this;
    }
    public WarehouseCreator employee(int employee){
        this.employee = employee;
        return this;
    }
    public Warehouse build(){
        return new Warehouse(stock,employee);
    }
}
