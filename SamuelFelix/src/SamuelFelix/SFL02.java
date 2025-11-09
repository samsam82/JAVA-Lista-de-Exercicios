package SamuelFelix;
import java.util.Scanner;
public class SFL02 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 02. Par ou ímpar");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        if (num % 2 == 0)
	            System.out.println("O número é par.");
	        else
	            System.out.println("O número é ímpar.");

	        sc.close();
	    }
	}

}
