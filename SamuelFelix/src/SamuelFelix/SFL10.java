package SamuelFelix;
import java.util.Scanner;
public class SFL10 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 10. Ano bissexto");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite o ano: ");
	        int ano = sc.nextInt();

	        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0))
	            System.out.println("Ano bissexto!");
	        else
	            System.out.println("Ano comum.");

	        sc.close();
	    }
	}

}
