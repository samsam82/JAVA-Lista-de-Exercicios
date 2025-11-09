package SamuelFelix;
import java.util.Scanner;
public class SFL24 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 24. Verificar se um número é positivo");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        int num;

	        do {
	            System.out.print("Digite um número positivo: ");
	            num = sc.nextInt();
	        } while (num <= 0);

	        System.out.println("Número positivo digitado: " + num);
	        sc.close();
	    }
	}

}
