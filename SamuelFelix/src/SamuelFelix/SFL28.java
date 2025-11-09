package SamuelFelix;

public class SFL28 {
	public class SFL {
	    public static void main(String[] args) {
	        System.out.println("*************************************");
	        System.out.println("*Aluno samuel felix lisboa - 0023745");
	        System.out.println("*Classe SFL - 28. Soma dos pares entre 1 e 100");
	        System.out.println("*************************************");

	        int i = 1, soma = 0;

	        while (i <= 100) {
	            if (i % 2 == 0)
	                soma += i;
	            i++;
	        }

	        System.out.println("Soma dos pares = " + soma);
	    }
	}

}
