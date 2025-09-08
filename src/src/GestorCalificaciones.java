import java.util.Scanner;


class CalificacionInvalidaException extends Exception {
    public CalificacionInvalidaException(String mensaje) {
        super(mensaje);
    }
}

public 25class GestorCalificaciones {


    public static void validarCalificacion(int nota) throws CalificacionInvalidaException {
        if (nota < 0 || nota > 10) {
            throw new CalificacionInvalidaException(" Error: la calificación debe estar entre 0 y 10.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Ingrese la calificación del estudiante (0 a 10): ");
            int nota = sc.nextInt();


            validarCalificacion(nota);

            System.out.println("La calificación ingresada es válida: " + nota);

        } catch (CalificacionInvalidaException e) {
            System.out.println(e.getMessage());

        } catch (Exception e) {
            System.out.println(" Error: debe ingresar un número entero.");
        }

        sc.close();
    }
}