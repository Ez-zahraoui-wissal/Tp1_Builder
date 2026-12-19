package supplychain;

import java.util.ArrayList;
import java.util.List;

public class CompanyCreator {
    private String ceo;
    private final List<Factory> factories = new ArrayList<>();

    public CompanyCreator ceo(String ceo){
        this.ceo = ceo;
        return this;
    }

    public CompanyCreator factory(String country, String... values){
        if(values.length % 2 != 0){
            throw new IllegalArgumentException("Chaque etrepot doit avoir un stock et un nombre d'employés!");
        }
        FactoryCreator factoryBuilder = Factory.builder().country(country);

        for(int i = 0; i < values.length; i+=2){
            int stock = Integer.parseInt(values[i]);
            int employees = Integer.parseInt(values[i+1]);
            factoryBuilder.warehouse(stock, employees);
        }
        Factory factory = factoryBuilder.build();
        factories.add(factory);
        return this;
    }

    public Company build(){
        if(ceo == null || ceo.isBlank()){
            throw new IllegalStateException("Le ceo est obligatoire!");
        }
        if(factories.isEmpty()){
            throw new IllegalStateException("L'entreprise doit posséder au moins une usine!");
        }
        return new Company(ceo,factories);
    }

}
