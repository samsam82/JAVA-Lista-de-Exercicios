package SamuelFelix;
import java.util.Scanner;
public class SFL26 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 26. Número primo com while");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        int i = 1, divisores = 0;

	        while (i <= num) {
	            if (num % i == 0)
	                divisores++;
	            i++;
	        }

	        if (divisores == 2)
	            System.out.println("É primo!");
	        else
	            System.out.println("Não é primo.");

	        sc.close();
	    }
	}

}
