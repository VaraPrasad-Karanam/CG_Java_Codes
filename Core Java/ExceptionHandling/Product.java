package ExceptionHandling;

public class Product {
    int id;
    String name;
    double price;
    int quantity;
    public Product(int id,String name,double price, int quantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public static void main(String[] args) {
        Inventory iv = new Inventory();
        Product s1 = new Product(101, "Laptop", 45000, 10);
        Product s2 = new Product(102, "Mouse", 500, 20);
        try{
            iv.addProduct(s1);
            iv.displayProducts();
            iv.sellProduct(101, 3);
            iv.displayProducts();
        }catch(Exception e){
            System.out.println(e.getLocalizedMessage());
        }
    }
}
class Inventory{
    Product[] arr = new Product[5];
    int count;

    public void addProduct(Product p) throws InvalidProductException{
        if(count>= arr.length){
            throw new InvalidProductException("Inventory is full");
        }
        if(p.price<=0){
            throw new InvalidProductException("price is less than 0");
        }
        if(p.quantity<0){
            throw new InvalidProductException("quantity is less than 0");
        }
        for(int i=0;i<count;i++){
            if(arr[i].id == p.id){
                throw new InvalidProductException("Product Id already exists");
            } 
        }
        arr[count]=p;
        count++;
        System.out.println("product added successfully");
    }
    public void sellProduct(int id,int quantity) throws ProductNotFoundException, InsufficientStockException{
        for(int i=0;i<count;i++){
            if(id == arr[i].id){
                if(quantity > arr[i].quantity){
                    throw new InsufficientStockException("Insufficent stocks");
                }else{
                    arr[i].quantity -= quantity;
                    System.out.println("sold quantity:"+ quantity);
                    System.out.println("product sold successfully");
                    return ;
                }
            } 
        }
        throw new ProductNotFoundException("product not found");
    }
    public void displayProducts(){
        for(int i=0;i<count;i++){
            System.out.println(arr[i].id + " - " + arr[i].name + " - " + arr[i].price + " - " + arr[i].quantity);
        }
    }
}
class InvalidProductException extends Exception{
    public InvalidProductException(String msg){
        super(msg);
    }
}
class InsufficientStockException extends Exception{
    public InsufficientStockException(String msg){
        super(msg);
    }
}
class ProductNotFoundException extends Exception{
    public ProductNotFoundException(String msg){
        super(msg);
    }
}
