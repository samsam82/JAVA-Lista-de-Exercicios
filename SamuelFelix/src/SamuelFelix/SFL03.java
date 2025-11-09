package SamuelFelix;
import java.util.Scanner;
public class SFL03 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 03. Maior de dois números");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite o primeiro número: ");
	        int a = sc.nextInt();
	        System.out.print("Digite o segundo número: ");
	        int b = sc.nextInt();

	        if (a > b)
	            System.out.println("O maior é: " + a);
	        else if (b > a)
	            System.out.println("O maior é: " + b);
	        else
	            System.out.println("Os dois são iguais.");

	        sc.close();
	    }
	}

}
