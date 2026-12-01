import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n= sc.nextInt();

      for (int i=1; i<=n; i++){
          //write the code for spaces
          for(int j= 1; j<=n-i; j++) {
            System.out.print(' ');
          }
          for (int j= 1; j <=i;j++){
            System.out.print(i);
            System.out.print(" ");
          }
          System.out.println();
        }
        System.out.println();
      }
}
