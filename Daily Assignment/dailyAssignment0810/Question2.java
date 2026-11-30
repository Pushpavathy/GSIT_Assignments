package dailyAssignment0810;

public class Question2 {
    public static void main(String[] args) {
        int num = 1;
        do {
            {
                if (num > 15) {
                    break;
                }
                else if (num % 2 != 0) {
                    System.out.println(num);
                    num++;
                } else if (num % 2 == 0) {
                    num++;
                    continue;
                }

            }


        } while (num <= 20);
    }
}
