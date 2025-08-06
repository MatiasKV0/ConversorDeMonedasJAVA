package com.conversorMonedas.principal;

import com.conversorMonedas.api.ConsultaExchange;
import com.conversorMonedas.calculos.CalculaCambio;
import com.conversorMonedas.modelos.Menu;

public class Principal {
    public static void main(String[] args) {
        Menu menu = new Menu();
        ConsultaExchange consulta = new ConsultaExchange();
        CalculaCambio cambio = new CalculaCambio();

        while(menu.getItem()!=7){

            //menu
            menu.muestraMenu();
            menu.setItem();
            if (menu.getItem() == 7){
                break;
            }
            menu.setMonto();

            //api
            double valorConversion = consulta.buscaCotizacion(menu.getItem());

            //calculo
            cambio.setCambio(menu.getMonto(),valorConversion);

            //resultado
            System.out.printf("Su monto de %.2f %s es igual a %.2f %s%n",menu.getMonto(), consulta.getMoneda1(), cambio.getCambio(), consulta.getMoneda2());
        }

        System.out.println("Gracias por usar el conversor de monedas.");
    }
}
