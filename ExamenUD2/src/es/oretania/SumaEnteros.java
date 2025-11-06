package es.oretania;

public class SumaEnteros {
           public static void main(String)[] args { --En esta linea me sale un error--
        	   try {
        		   int[] numeros = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        		   int resultado = calcularSuma(numeros);
        		   System.out.println("La suma total es : " + resultado);
        		   } catch (Excepction e) { 
        			   
        		   }
}
         public static int calcularSum(int[] valores) throws Exception {
        	 int suma = 0;
        	 for (int i = 0; i <= valores.length; i++) {
        		 suma += valores[i];
        	 }
        	 return suma;
        	 --La suma total debería ser 55--
        	 --No he encontrado el error--
         }
         }