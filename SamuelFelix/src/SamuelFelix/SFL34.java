package SamuelFelix;
import java.util.Scanner;
public class SFL34 {
	

	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 34. Tabuada com do...while");
	        System.out.println("*************************************");

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Digite um número: ");
	        int num = sc.nextInt();

	        int i = 1;
	        do {
	            System.out.println(num + " x " + i + " = " + (num * i));
	            i++;
	        } while (i <= 10);

	        sc.close();
	    }
	}

}
