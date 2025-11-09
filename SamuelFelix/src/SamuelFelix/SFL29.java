package SamuelFelix;
import java.util.Scanner;
public class SFL29 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 29. Contar dígitos de um número");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número positivo: ");
	        int num = sc.nextInt();

	        int contador = 0;

	        while (num > 0) {
	            num /= 10;
	            contador++;
	        }

	        System.out.println("Quantidade de dígitos: " + contador);
	        sc.close();
	    }
	}

}
