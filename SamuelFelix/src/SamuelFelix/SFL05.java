package SamuelFelix;
import java.util.Scanner;
public class SFL05 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 05. Notas e aprovação");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite a primeira nota: ");
	        double n1 = sc.nextDouble();
	        System.out.print("Digite a segunda nota: ");
	        double n2 = sc.nextDouble();

	        double media = (n1 + n2) / 2;

	        System.out.println("Média: " + media);

	        if (media >= 7)
	            System.out.println("Aprovado!");
	        else
	            System.out.println("Reprovado!");

	        sc.close();
	    }
	}

}
