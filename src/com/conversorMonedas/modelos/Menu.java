package com.conversorMonedas.modelos;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    private int item;
    private double monto;
    private int band = 0;

    Scanner scanner = new Scanner(System.in);

    public int getItem() {
        return item;
    }

    public void setItem() {
        do{
            if (band == 1){
                this.muestraMensaje();
            }
            try{
                this.item = scanner.nextInt();
                band = 1;
            }
            catch (InputMismatchException e){
                scanner.nextLine();
                band = 1;
            }
        }while (this.item < 1 || this.item > 7);
        band=0;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto() {
        System.out.println("Ingrese el monto a convertir:");
        do{
            if (band == 1){
                this.muestraMensaje();
            }
            try{
                this.monto = scanner.nextDouble();
                band = 1;
            }
            catch (InputMismatchException e){
                scanner.nextLine();
                band = 1;
            }
        }while (this.monto <= 0);
        band=0;
    }

    public void muestraMenu(){
        String menu = """
                ********************
                CONVERSOR DE MONEDAS
                Seleccione una opcion valida:
                1-ARS -> USD
                2-USD -> ARS
                3-ARS -> EUR
                4-EUR -> ARS
                5-ARS -> BRL
                6-BRL -> ARS
                7-Salir""";
        System.out.println(menu);
    }

    public void muestraMensaje(){
        System.out.println("Error, intente nuevamente.");
    }

}
