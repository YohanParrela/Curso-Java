package secao08.aula74.entities;

public class Product {
    public String name;
    public Double price;
    public int quantity;

    public Double total(){
        return price * quantity;
    }

}
