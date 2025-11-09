package SamuelFelix;
import java.util.Scanner;
public class SFL15 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 15. Fatorial de um número");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        long fat = 1;
	        for (int i = 1; i <= num; i++) {
	            fat *= i;
	        }

	        System.out.println("Fatorial de " + num + " = " + fat);

	        sc.close();
	    }
	}

}
