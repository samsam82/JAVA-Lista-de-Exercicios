package SamuelFelix;
import java.util.Scanner;
public class SFL04 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 04. Pode votar?");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite sua idade: ");
	        int idade = sc.nextInt();

	        if (idade >= 16)
	            System.out.println("Você pode votar!");
	        else
	            System.out.println("Você ainda não pode votar.");

	        sc.close();
	    }
	}

}
