package SamuelFelix;
import java.util.Scanner;
public class SFL01 {
	

	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 01. Número positivo ou negativo");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        if (num > 0)
	            System.out.println("O número é positivo.");
	        else if (num < 0)
	            System.out.println("O número é negativo.");
	        else
	            System.out.println("O número é zero.");

	        sc.close();
	    }
	}


