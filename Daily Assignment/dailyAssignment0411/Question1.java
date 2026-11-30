package dailyAssignment0411;

import java.util.ArrayList;
import java.util.List;

class Product
{
    int productid;
    String productName;
    double price;
    int quantity;


    public Product(int productid,String productName,double price,int quantity)
    {
        this.productid=productid;
        this.productName=productName;
        this.price = price;
        this.quantity=quantity;
    }
}
public class Question1 {
    public static void main(String[] args)
    {
        Product p1 = new Product(101,"Laptop",55000,5);
        Product p2 = new Product(102,"Mouse",800,10);
        Product p3 = new Product(103,"Keyboard",1500,0);

        List<Product> list = new ArrayList<Product>();
        list.add(p1);
        list.add(p2);
        list.add(p3);


        for (Product products: list)
        {
            System.out.println
                    ("Product id : " + products.productid + "| Product Name : " + products.productName+ " | Product Price : " +products.price+ " | Product quantity : " +products.quantity);
        }
        System.out.println("\n***** products  quantity is less than 5********");
        for (Product products: list)
        {
            if(products.quantity >5)
            {
                System.out.println(products.productName);
            }
        }
        System.out.println("\n***** Displays most expensive product********");
        Product expensive = list.get(0);
        for (Product product : list)
        {
            if(product.price > expensive.price)
            {
                 expensive = product;

            }
        }
        System.out.println(expensive.productName);

        System.out.println("\n***** Total inventory Value *****");
        double totalIventory= 0;
        for(Product product : list)
        {
            totalIventory =totalIventory+  product.price* product.quantity;
        }
        System.out.println("Total Inventory : " + totalIventory);
        System.out.println("\n***** Updating value of Mouse *****");
        for(Product product : list)
        {
            if(product.productName .equals("Mouse"))
            {
                product.price =1000.00;
                System.out.println("Updated value of  " +product.productName + " : " + product.price );
            }

        }
       // ***** Remove product whose quantity is zero*******
       list.removeIf(product -> product.quantity==0 );
        System.out.println("\n ******Final Product*****");
       for (Product products : list)
       {
           System.out.println
                   ("Product id : " + products.productid + "| Product Name : " + products.productName+ " | Product Price : " +products.price+ " | Product quantity : " +products.quantity);
       }
        
    }
}
