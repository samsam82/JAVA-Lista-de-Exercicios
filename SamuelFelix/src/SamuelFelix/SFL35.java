package SamuelFelix;
import java.util.Scanner;
public class SFL35 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 35. Média de notas com do...while");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        double nota, soma = 0;
	        int contador = 0;

	        do {
	            System.out.print("Digite uma nota (-1 para parar): ");
	            nota = sc.nextDouble();
	            if (nota != -1) {
	                soma += nota;
	                contador++;
	            }
	        } while (nota != -1);

	        if (contador > 0)
	            System.out.println("Média = " + (soma / contador));
	        else
	            System.out.println("Nenhuma nota válida foi digitada.");

	        sc.close();
	    }
	}

}
