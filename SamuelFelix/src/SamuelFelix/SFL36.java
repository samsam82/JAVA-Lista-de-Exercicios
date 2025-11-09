package SamuelFelix;
import java.util.Scanner;
public class SFL36 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 36. Verificar se quer continuar");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        char resposta;

	        do {
	            System.out.println("Executando algo importante...");
	            System.out.print("Deseja continuar? (s/n): ");
	            resposta = sc.next().charAt(0);
	        } while (resposta == 's' || resposta == 'S');

	        System.out.println("Encerrado!");
	        sc.close();
	    }
	}

}
