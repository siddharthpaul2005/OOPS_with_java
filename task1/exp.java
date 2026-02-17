package task1;
import java.util.Scanner;
public class exp {

    public static void main(String[] args)
    {
        int index=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the index : ");
        index=sc.nextInt();

        int[] arr= {1,2,3,4,5,6,7,8,9};

        try{
            System.out.println("After accessing the "+ index +"th eelement we get :  "+arr[index] );
        }
        catch(ArrayIndexOutOfBoundsException err) 
        {
            System.out.println("Error: Invalid index! Please enter a value between 0 and " + (arr.length));

        }
        finally
        {
            System.out.println("The array access operation has concluded");
        }
        sc.close();
    }
}
