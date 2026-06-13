error id: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core%20Cuentas/Aplicacion.java:java/lang/System#
file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core%20Cuentas/Aplicacion.java
empty definition using pc, found symbol in pc: java/lang/System#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 753
uri: file://<HOME>/Documentos/Beca%20Java%20Skill%20Banco%20de%20Chile/Estudio%20JAVA/Cores/Core%20Cuentas/Aplicacion.java
text:
```scala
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
        @@System.out.println("SAldo de la cuenta: " + cuentaAntonio.getSaldo());
        cuentaAntonio.retirar(200);
        System.out.println("Saldo ");

    }
    
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/System#