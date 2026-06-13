package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
   
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    public static ArrayList<CuentaBancaria>listaCuentasBancarias = new ArrayList<>();

    public CuentaBancaria (double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;

       Random numeroAleatorio = new Random();
       this.numeroCuenta = 100000 + numeroAleatorio.nextInt(900000);
       listaCuentasBancarias.add(this);
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public void depositar (double monto){
        this.saldo += monto;
        System.out.println("Deposito de: " + monto + " realizado con exito");
    }

    public void retirar(double monto){
        if (monto > 0 && this.saldo >= monto){
            this.saldo -= monto;
            System.out.println("Retiro de: " + monto + " realizado con exito");
        } else {
            System.out.println("Saldo en cuenta menor al solicitado");
        }
    }

    public void despliegaInformacion(){
        System.out.println("'\n---------Datos de la cuenta---------");
        System.out.println("Numero de la cuenta: " + this.numeroCuenta);
        System.out.println("Saldo de la cuenta: " + this.saldo);
        System.out.println("Titular de la cuenta: " + this.titular.getNombreCompleto());
        System.out.println("------------------------------------");
    }
    
    public static void imprimeInformacionDeTodasLasCuentas(){
        System.out.println("Informacion de todas las cuentas bancarias");
        for (CuentaBancaria cuenta : listaCuentasBancarias){
            cuenta.despliegaInformacion();
        }
    }
}
