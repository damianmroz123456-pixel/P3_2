import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Podaj symbol: ");
    char s = input.next().charAt(0);
    System.out.print("Podaj n: ");
    int n = input.nextInt();
    for (int i = 0; i < n; i++){
      for (int j = 0; j < n; j++){
        if (i == 0 || i == n-1 || j == 0 || j == n-1) {
          System.out.print(s + " ");
        }
        else {
          System.out.print("  ");
        }
      }
      System.out.println();
    }
    input.close();
  }
}