import java.util.Scanner;

public class class_assign_week1 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);

        int p;
        System.out.print("Enter password");
        p = s.nextInt();

        if(p == 43){
            System.out.print("\n Success");
        }else{
            System.out.print("\n Incorrect password \n");
            // define new password variable
            System.out.print("Enter correct password");
            int q;
            q = s.nextInt();
            /* put condition on password that if it is equal to 43 then print success otherwise assign t to q
            to continue the loop */
            while(q!=43){
                System.out.print("\n Incorrect password again \n");
                // define new password variable
                System.out.print("Enter correct password \n");
                int t;
                t = s.nextInt();
                if(t == 43){
                    System.out.print("\n Success");
                    // putting break to exit the loop if the password is correct
                    break;
                }else{
                    q=t;
                }

            }


        }
    }
}
