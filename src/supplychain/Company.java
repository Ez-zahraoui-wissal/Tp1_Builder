package supplychain;

import java.util.List;

public class Company {
    private final String ceo;
    private final List<Factory> factories;

    Company(String ceo,List<Factory> factories){
        this.ceo = ceo;
        this.factories = List.copyOf(factories);
    }

    public static CompanyCreator builder(){
        return new CompanyCreator();
    }

    public String report() {
        StringBuilder result = new StringBuilder();
        result.append(ceo.replaceAll("\\s+", ""));
        result.append(":|");

        for(int i = 0; i < factories.size(); i++){
            Factory factory = factories.get(i);
            String country = factory.getCountry().substring(0,1).toUpperCase();
            if (i > 0){
                result.append(",");
            }
            result.append(country).append(":<");

            List<Warehouse> warehouses = factory.getWarehouses();
            for(int j = 0; j < warehouses.size(); j++){
                Warehouse warehouse = warehouses.get(j);

                if(j > 0){
                    result.append(",");
                }

                result.append(country)
                        .append("e")
                        .append(j + 1)
                        .append(":")
                        .append(warehouse.getStock())
                        .append("-")
                        .append(warehouse.getEmployee());
            }
            result.append(">");

        }
        result.append("|");
        return result.toString();
    }

    public int currentProductionCapacity(){
        int total = 0;
        for(Factory factory : factories){
            for(Warehouse warehouse : factory.getWarehouses()){
                total += warehouse.getStock();
            }
        }
        return total;
    }
}
