package dailyAssignment0810;

public class Question1 {
    public static void main(String[] args)
    {
     int choice =3;
     int a = 20;
     int b=5;
     int c;
     do {
         {
             switch (choice) {
                 case 1:
                     c = a + b;
                     System.out.println("Addition : " + c);
                     break;
                 case 2:
                     c = a - b;
                     System.out.println("Subraction : " + c);
                     break;
                 case 3:
                     c = a * b;
                     System.out.println("Multiplication : " + c);
                     break;
                 case 4:
                     c = a / b;
                     System.out.println("Division : " + c);
                     break;
                 case 5:
                     System.out.println("EXIT");
                     break;
                 default:
                     System.out.println("Invalid choice");

             }
         }
    choice =5;
     } while(choice != 5);


    }
}
