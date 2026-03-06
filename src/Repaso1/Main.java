package Repaso1;
import java.util.Scanner;


public class Main {
	
	  static Scanner sc = new Scanner(System.in);

	    public static void main(String[] args) {

	        int opcion;

	        do {
	            mostrarMenu();
	            opcion = sc.nextInt();

	            switch (opcion) {
	                case 1 -> Ejercicio1();
	                case 2 -> ejercicio2();
	                case 3 -> ejercicio3();
	                case 4 -> ejercicio4();
	                case 5 -> ejercicio5();
	                case 6 -> ejercicio6();
	                case 7 -> ejercicio7();
	                case 8 -> ejercicio8();
	                case 9 -> ejercicio9();
	                case 10 -> ejercicio10();
	                case 11 -> ejercicio11();
	                case 12 -> ejercicio12();
	                case 13 -> ejercicio13();
	                case 14 -> ejercicio14();
	                case 15 -> ejercicio15();
	                case 16 -> ejercicio16();
	                case 17 -> ejercicio17();
	                case 18 -> ejercicio18();
	                case 19 -> ejercicio19();
	                case 20 -> ejercicio20();
	                case 21 -> System.out.println("Programa finalizado.");
	                default -> System.out.println("Opción inválida.");
	            }

	        } while (opcion != 0);

	        sc.close();
	    }

	    public static void mostrarMenu() {
	        System.out.println("\n========= MENÚ GENERAL =========");
	        for (int i = 1; i <= 20; i++) {
	            System.out.println(i + ". Ejercicio " + i);
	        }
	        System.out.println("21. Salir");
	        System.out.print("Seleccione una opción: ");
	    }

	    // ================= PARTE 1 =================

	    public static void Ejercicio1() {
	        System.out.print("Ingrese un número: ");
	        int n = sc.nextInt();
	        int suma = 0;
	        for (int i = 1; i <= n; i++)
	            if (i % 4 == 0) suma += i;
	        System.out.println("Suma: " + suma);
	    }

	    public static void ejercicio2() {
	        System.out.print("Ingrese un número: ");
	        int n = sc.nextInt();
	        long fact = 1;
	        for (int i = 1; i <= n; i++) fact *= i;
	        System.out.println("Factorial: " + fact);
	    }

	    public static void ejercicio3() {
	        System.out.print("Cantidad de números: ");
	        int n = sc.nextInt();
	        int pos = 0, neg = 0, cero = 0;

	        for (int i = 0; i < n; i++) {
	        	System.out.println("Ingrese un número:");
	            double num = sc.nextDouble();
	        	
	            if (num > 0) pos++;
	            else if (num < 0) neg++;
	            else cero++;
	        }

	        System.out.println("Positivos: " + pos);
	        System.out.println("Negativos: " + neg);
	        System.out.println("Ceros: " + cero);
	    }

	    public static void ejercicio4() {
	        System.out.print("Ingrese un número: ");
	        int n = sc.nextInt();
	        int suma = 0, cont = 0;

	        for (int i = 1; i <= n; i++)
	            if (i % 2 == 0) { suma += i; cont++; }

	        if (cont > 0)
	            System.out.println("Promedio: " + (double)suma/cont);
	        else
	            System.out.println("No hay pares.");
	    }

	    public static void ejercicio5() {
	    	System.out.println("Ingrese un número:");
	        int n = Math.abs(sc.nextInt());
	        int suma = 0;
	        while (n > 0) {
	            suma += n % 10;
	            n /= 10;
	        }
	        System.out.println("Suma dígitos: " + suma);
	    }

	    // ================= PARTE 2 =================

	    public static void ejercicio6() {
	    	System.out.println("Ingrese un número:");
	        int n = sc.nextInt();
	        if (n % 7 == 0 && n % 11 == 0)
	            System.out.println("Es múltiplo de 7 y 11.");
	        else if (n % 7 == 0)
	            System.out.println("Es múltiplo de 7.");
	        else if (n % 11 == 0)
	            System.out.println("Es múltiplo de 11.");
	        else
	            System.out.println("No es múltiplo de 7 ni de 11.");
	        }

	    public static void ejercicio7() {
	    	System.out.println("Ingrese un número:");
	        int n = sc.nextInt();
	        System.out.println("======Números divisibles entre 3====");
	        for (int i = 1; i <= n; i++)
	            if (i % 3 == 0 && i % 2 != 0)
	                System.out.println(i);
	        
	    }

	    public static void ejercicio8() {
	    	System.out.println("Ingrese la hora:");
	        int h = sc.nextInt();
	        if (h >= 0 && h <= 11) System.out.println("Mañana");
	        else if (h <= 17) System.out.println("Tarde");
	        else if (h <= 23) System.out.println("Noche");
	        else System.out.println("Hora inválida");
	    }

	    // ================= PARTE 3 =================

	    public static void ejercicio9() {
	    	System.out.println("Ingrese un número:");
	        int n = sc.nextInt();
	       
	        System.out.println("Número romano:");
	        switch (n) {
	            case 1 -> System.out.println("I");
	            case 2 -> System.out.println("II");
	            case 3 -> System.out.println("III");
	            case 4 -> System.out.println("IV");
	            case 5 -> System.out.println("V");
	            default -> System.out.println("Fuera de rango");
	        }
	        
	    }

	    public static void ejercicio10() {
	    	System.out.println("Selecione una opción:");
	        System.out.println("1. Suma");
	        System.out.println("2. Resta");
	        System.out.println("3. Multiplicación");
	    	
	        int op = sc.nextInt();
	        System.out.println("Ingrese primer número:");
	        double a = sc.nextDouble();
	        System.out.println("Ingrese segundo número:");
	        double b = sc.nextDouble();

	        switch (op) {
	            case 1 -> System.out.println(a + b);
	            case 2 -> System.out.println(a - b);
	            case 3 -> System.out.println(a * b);
	            default -> System.out.println("Opción inválida");
	        }
	    }

	    // ================= PARTE 4 =================

	    public static void ejercicio11() {
	    	System.out.println("Ingrese primer número:");
	        double a = sc.nextDouble();
	        System.out.println("Ingrese segundo número:");
	        double b = sc.nextDouble();
	        System.out.println("Mayor: " + Math.max(a,b));
	        System.out.println("Menor: " + Math.min(a,b));
	        System.out.println("Diferencia: " + Math.abs(a-b));
	    }

	    public static void ejercicio12() {
	    	System.out.println("Ingrese un número:");
	        double n = sc.nextDouble();
	        for (int i = 1; i <= 10; i++)
	            System.out.println(n + " / " + i + " = " + (n/i));
	    }

	    public static void ejercicio13() {
	    	System.out.println("Ingrese un número:");
	        int n = Math.abs(sc.nextInt());
	        int cont = 0;
	        while (n > 0) {
	            if ((n % 10) % 2 == 0) cont++;
	            n /= 10;
	        }
	        System.out.println("Dígitos pares: " + cont);
	    }

	    public static void ejercicio14() {
	    	System.out.println("Ingrese un número:");
	        int n = sc.nextInt();
	        int suma = 0, k = 0;
	        while (suma < n) {
	            k++;
	            suma += k;
	        }
	        System.out.println(suma == n ? "Es triangular" : "No es triangular");
	    }

	    public static void ejercicio15() {
	    	System.out.println("¿Cuántos números va a ingresar?:");
	        int n = sc.nextInt();
	        double suma = 0;
	        int cont = 0;

	        for (int i = 0; i < n; i++) {
	        	 System.out.print("Ingrese número: ");
	             
	            double num = sc.nextDouble();
	            if (num < 0) { suma += num; cont++; }
	        }

	        if (cont > 0)
	            System.out.println("Promedio negativos: " + suma/cont);
	        else
	            System.out.println("No hay negativos");
	    }

	    // ================= PARTE 5 =================

	    public static void ejercicio16() {
	    	System.out.print("Ingrese número: ");
	        int n = sc.nextInt();
	        System.out.print("Multiplos: ");
	        for (int i = 1; i <= n; i++)
	            System.out.println(6 * i);
	    }

	    public static void ejercicio17() {
	    	System.out.print("Ingrese número: ");
	        int n = sc.nextInt();
	        if (n > 0 && (n & (n - 1)) == 0)
	            System.out.println("Es potencia de 2");
	        else
	            System.out.println("No es potencia de 2");
	    }

	    public static void ejercicio18() {
	    	System.out.print("Ingrese número: ");
	        int n = sc.nextInt();
	        int inv = 0, num = Math.abs(n);
	        while (num > 0) {
	            inv = inv * 10 + num % 10;
	            num /= 10;
	        }
	        if (n < 0) inv *= -1;
	        System.out.println("Invertido: " + inv);
	    }

	    public static void ejercicio19() {
	    	System.out.print("Ingrese número: ");
	        int n = sc.nextInt();
	        int suma = n * (n + 1) / 2;
	        System.out.println(suma % 2 == 0 ? "PAR" : "IMPAR");
	    }

	    public static void ejercicio20() {
	    	System.out.print("Ingrese la temperatura en Celsius: ");
	        double c = sc.nextDouble();
	        double f = (c * 9 / 5) + 32;
	        System.out.println("Fahrenheit: " + f);
	    }
	}


