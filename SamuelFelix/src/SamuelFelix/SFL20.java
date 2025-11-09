package SamuelFelix;
import java.util.Scanner;
public class SFL20 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 20. Números de Fibonacci (n termos)");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Quantos termos deseja exibir? ");
	        int n = sc.nextInt();

	        int a = 0, b = 1;

	        System.out.print("Sequência: ");
	        for (int i = 1; i <= n; i++) {
	            System.out.print(a + " ");
	            int soma = a + b;
	            a = b;
	            b = soma;
	        }

	        sc.close();
	    }
	}

}
