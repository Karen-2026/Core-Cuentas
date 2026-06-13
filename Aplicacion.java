import clases.CuentaBancaria;
import clases.Persona;

public class Aplicacion {
    public static void main(String[] args) {
        // Instancias de persona
        Persona antonio = new Persona ("Antonio", 28);
        Persona martina = new Persona ("Martina", 32);
        Persona ismael = new Persona ("Ismael", 38);
    
         // Instancias de cuenta bancaria
         CuentaBancaria cuentaAntonio = new CuentaBancaria(325, antonio);
         CuentaBancaria cuentaMartina = new CuentaBancaria(60, martina);
         CuentaBancaria cuentaIsmael = new CuentaBancaria(184, ismael);
    
        // Movimientos de la cuenta de Antonio
        System.out.println("\nMovimientos de la cuenta de Antonio");
        cuentaAntonio.depositar(35);
        System.out.println("Saldo de la cuenta: " + cuentaAntonio.getSaldo());
        cuentaAntonio.retirar(200);
        System.out.println("Saldo de la cuenta: " + cuentaAntonio.getSaldo());

         // Movimientos de la cuenta de Martina
        System.out.println("\nMovimientos de la cuenta de Martina");
        cuentaAntonio.depositar(110);
        System.out.println("Saldo de la cuenta: " + cuentaMartina.getSaldo());
        cuentaAntonio.retirar(70);
        System.out.println("Saldo de la cuenta: " + cuentaMartina.getSaldo());

         // Movimientos de la cuenta de Ismael
        System.out.println("\nMovimientos de la cuenta de Ismael");
        cuentaAntonio.depositar(116);
        System.out.println("Saldo de la cuenta: " + cuentaIsmael.getSaldo());
        cuentaAntonio.retirar(400);
        System.out.println("Saldo de la cuenta: " + cuentaIsmael.getSaldo());

        // Informacion de todas las cuentas
        CuentaBancaria.imprimeInformacionDeTodasLasCuentas(); 
    }
}
