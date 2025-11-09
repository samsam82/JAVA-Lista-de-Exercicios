package SamuelFelix;
import java.util.Scanner;
public class SFL22 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 22. Soma de números até digitar zero");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        int num, soma = 0;

	        System.out.print("Digite um número (0 para parar): ");
	        num = sc.nextInt();

	        while (num != 0) {
	            soma += num;
	            System.out.print("Digite outro número (0 para parar): ");
	            num = sc.nextInt();
	        }

	        System.out.println("Soma total = " + soma);
	        sc.close();
	    }
	}

}
