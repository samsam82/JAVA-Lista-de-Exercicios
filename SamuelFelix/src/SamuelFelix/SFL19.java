package SamuelFelix;
import java.util.Scanner;
public class SFL19 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 19. Verificar se um número é primo");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        int divisores = 0;
	        for (int i = 1; i <= num; i++) {
	            if (num % i == 0)
	                divisores++;
	        }

	        if (divisores == 2)
	            System.out.println("O número é primo!");
	        else
	            System.out.println("O número não é primo.");

	        sc.close();
	    }
	}

}
