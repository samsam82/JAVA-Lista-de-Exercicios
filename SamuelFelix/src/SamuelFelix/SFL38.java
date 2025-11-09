package SamuelFelix;
import java.util.Scanner;
public class SFL38 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 38. Somar até ultrapassar 100");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        int soma = 0;

	        do {
	            System.out.print("Digite um número: ");
	            int num = sc.nextInt();
	            soma += num;
	        } while (soma <= 100);

	        System.out.println("Soma final = " + soma);
	        sc.close();
	    }
	}

}
