/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.relojdigital;

/**
 *
 * @author HP
 */
public class Relojdigital {

    private int hora;
    private int minuto;
    private int segundo;
    private boolean modo24Horas;
      public static void main(String[] args) {
      }

   
    public Relojdigital() {
        hora = 0;
        minuto = 0;
        segundo = 0;
        modo24Horas = true;
    }

    
    public Relojdigital(int hora, int minuto, int segundo) {

        if (hora < 0 || hora > 23 ||
            minuto < 0 || minuto > 59 ||
            segundo < 0 || segundo > 59) {

            throw new IllegalArgumentException("Hora no válida");
        }

        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
        this.modo24Horas = true;
    }

 
    public void avanzarSegundo() {

        segundo++;

        if (segundo == 60) {
            segundo = 0;
            minuto++;
        }

        if (minuto == 60) {
            minuto = 0;
            hora++;
        }

        if (hora == 24) {
            hora = 0;
        }
    }

  
    public void cambiarModo(boolean modo) {
        modo24Horas = modo;
    }

  
    public String obtenerHoraFormateada() {

        if (modo24Horas) {
            return String.format("%02d:%02d:%02d",
                    hora, minuto, segundo);
        }

        int hora12 = hora % 12;

        if (hora12 == 0) {
            hora12 = 12;
        }

        String periodo = (hora < 12) ? "AM" : "PM";

        return String.format("%02d:%02d:%02d %s",
                hora12, minuto, segundo, periodo);
    }
}