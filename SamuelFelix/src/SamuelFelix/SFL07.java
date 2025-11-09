package SamuelFelix;
import java.util.Scanner;
public class SFL07 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 07. Triângulo válido");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Lado A: ");
	        int a = sc.nextInt();
	        System.out.print("Lado B: ");
	        int b = sc.nextInt();
	        System.out.print("Lado C: ");
	        int c = sc.nextInt();

	        if (a + b > c && a + c > b && b + c > a)
	            System.out.println("Forma um triângulo válido!");
	        else
	            System.out.println("Não forma um triângulo.");

	        sc.close();
	    }
	}

}
