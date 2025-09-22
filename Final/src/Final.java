import java.util.Scanner;

public class Final {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bienvenido a la Feria de los numeros. ¿Cuantas monedas pago Pepito para entrar? ");
        int N = sc.nextInt();

        // 1. La torre de la suma
        int suma = 0;
        for (int i = 1; i <= N; i++) {
            if (i % 5 == 0) {
                suma += i;
            }
        }
        if (suma > 100) {
            System.out.println("Torre de la suma: La suma de los multiplos de 5 entre 1 y " + N + " es " + suma + ". Pepito gana un pase especial");
        } else {
            System.out.println("Torre de la suma: La suma de los multiplos de 5 entre 1 y " + N + " es " + suma + ". Pepito avanza al siguiente puesto.");
        }
        System.out.println("===================================================");

        // 2. La prueba de los naranjos
        int naranjas = 0;
        for (int i = 1; i <= N; i++) {
            if (i % 2 == 0) {
                naranjas += 2;
            } else {
                naranjas += 1;
            }
        }
        System.out.println("Prueba de los naranjos: Pepito obtiene " + naranjas + " naranjas en total.");
        System.out.println("===================================================");

        // 3. El Espejo encantado
        int invertido = 0;
        int temp = N;
        while (temp > 0) {
            invertido = invertido * 10 + temp % 10;
            temp /= 10;
        }
        System.out.println("Espejo encantado: El numero " + N + " invertido es " + invertido + ".");
        System.out.println("===================================================");

        // 4. La puerta de los digitos
        int pares = 0;
        int impares = 0;
        temp = N;
        while (temp > 0) {
            int dig = temp % 10;
            if (dig % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
            temp /= 10;
        }
        System.out.println("Puerta de los digitos: El numero " + N + " tiene " + pares + " digitos pares y " + impares + " digitos impares.");
        if (pares > impares) {
            System.out.println("Acceso concedido: Pepito logró salir de la feria");
            System.out.println("Pepito recorrio toda la feria y salió victorioso");
        } else {
            System.out.println("Acceso denegado: Pepito quedo atrapado.");
            System.out.println("Pepito no pudo salir de la feria. Inténtalo nuevamente");
        }
        System.out.println("===================================================");
        sc.close();
    }
}