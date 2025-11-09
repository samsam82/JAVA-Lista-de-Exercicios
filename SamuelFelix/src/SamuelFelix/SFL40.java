package SamuelFelix;
import java.util.Scanner;
public class SFL40 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 40. Cálculo de fatorial com do...while");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        int i = 1, fat = 1;

	        do {
	            fat *= i;
	            i++;
	        } while (i <= num);

	        System.out.println("Fatorial de " + num + " = " + fat);
	        sc.close();
	    }
	}

}
