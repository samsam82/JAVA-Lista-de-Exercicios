package SamuelFelix;
import java.util.Scanner;
public class SFL39 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 39. Ler números positivos até digitar negativo");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        int num;

	        do {
	            System.out.print("Digite um número positivo (negativo para parar): ");
	            num = sc.nextInt();
	            if (num >= 0)
	                System.out.println("Você digitou: " + num);
	        } while (num >= 0);

	        System.out.println("Fim do programa!");
	        sc.close();
	    }
	}

}
