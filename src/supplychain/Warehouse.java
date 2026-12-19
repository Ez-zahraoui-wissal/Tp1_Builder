package supplychain;

public class Warehouse {
    private final int stock;
    private  final int employee;

    Warehouse(int stock, int employee) {
        this.stock = stock;
        this.employee = employee;
    }

    public int getStock(){
        return stock;
    }
    public int getEmployee(){
        return employee;
    }

    public static WarehouseCreator builder() {
        return new WarehouseCreator();
    }
}
