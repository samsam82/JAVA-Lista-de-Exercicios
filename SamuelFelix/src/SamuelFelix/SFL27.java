package SamuelFelix;
import java.util.Scanner;
public class SFL27 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 27. Quantidade de números ímpares digitados");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        int contador = 0, i = 1;

	        while (i <= 10) {
	            System.out.print("Digite o " + i + "º número: ");
	            int num = sc.nextInt();
	            if (num % 2 != 0)
	                contador++;
	            i++;
	        }

	        System.out.println("Quantidade de ímpares: " + contador);
	        sc.close();
	    }
	}

}
