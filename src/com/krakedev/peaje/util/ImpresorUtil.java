package com.krakedev.peaje.util;

import com.krakedev.peaje.entidades.Vehiculo;

public class ImpresorUtil {

    public static void imprimirVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            System.out.println("El vehículo ingresado es nulo.");
            return;
        }

        System.out.println("====== DETALLE DEL VEHÍCULO ======");
        System.out.println("Placa: " + vehiculo.getPlaca());
        System.out.println("Tipo: " + (vehiculo.getTipo().equals("L") ? "Liviano (L)" : "Pesado (P)"));

        if (vehiculo.getPropietario() != null) {
            System.out.println("Propietario: " + vehiculo.getPropietario().getNombre() + " " + vehiculo.getPropietario().getApellido());
            System.out.println("Cédula: " + vehiculo.getPropietario().getCedula());
        } else {
            System.out.println("Propietario: Sin asignar");
        }

        if (vehiculo.getTag() != null) {
            System.out.println("Tag ID: " + vehiculo.getTag().getIdTag());
            System.out.println("Saldo Disponible: $" + vehiculo.getTag().getSaldo());
            System.out.println("Estado Tag: " + (vehiculo.getTag().isActivo() ? "Activo" : "Inactivo"));
        } else {
            System.out.println("Tag: Sin asociar");
        }
        System.out.println("==================================");
    }
}