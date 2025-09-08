import java.util.Scanner;


class AsientoOcupadoException extends Exception {
    public AsientoOcupadoException(String mensaje) {
        super(mensaje);
    }
}


class AsientoInvalidoException extends Exception {
    public AsientoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

public class ReservaCine {
    private boolean[] asientos;
    private int capacidad;

    public ReservaCine(int capacidad) {
        this.capacidad = capacidad;
        this.asientos = new boolean[capacidad];
    }


    public void reservarAsiento(int numero) throws AsientoOcupadoException, AsientoInvalidoException {
        if (numero < 0 || numero >= capacidad) {
            throw new AsientoInvalidoException(" Error: el asiento ingresado no es válido.");
        }
        if (asientos[numero]) {
            throw new AsientoOcupadoException(" Error: el asiento " + numero + " ya está ocupado.");
        }
        asientos[numero] = true;
        System.out.println("Reserva exitosa en el asiento: " + numero);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ReservaCine cine = new ReservaCine(5);

        try {
            System.out.print("Ingrese el número de asiento a reservar (0 a 4): ");
            int num = sc.nextInt();

            cine.reservarAsiento(num);

        } catch (AsientoOcupadoException | AsientoInvalidoException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(" Error: debe ingresar un número entero.");
        }

        sc.close();
    }
}