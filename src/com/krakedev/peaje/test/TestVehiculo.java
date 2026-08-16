package com.krakedev.peaje.test;

import com.krakedev.peaje.entidades.Conductor;
import com.krakedev.peaje.entidades.TagElectronico;
import com.krakedev.peaje.entidades.Vehiculo;
import com.krakedev.peaje.servicios.EstacionPeaje;
import com.krakedev.peaje.util.ImpresorUtil;

public class TestVehiculo {

    public static void main(String[] args) {

        System.out.println("=== 1. CREACIÓN DE OBJETOS BASE Y COMPOSICIÓN MANAUL ===");
        Conductor conductor1 = new Conductor("1723456789", "Evelyn", "Borja");
        TagElectronico tag1 = new TagElectronico("TAG-001");
        Vehiculo vehiculo1 = new Vehiculo("PCH-1234");
        
        
        vehiculo1.setPropietario(conductor1);
        vehiculo1.setTag(tag1);

        System.out.println("\n--- Prueba Método imprimir() Propio ---");
        vehiculo1.imprimir();

        System.out.println("--- Prueba ImpresorUtil.imprimirVehiculo() ---");
        ImpresorUtil.imprimirVehiculo(vehiculo1);

        System.out.println("=== 2. PRUEBAS DE MÉTODOS DE NEGOCIO (EstacionPeaje) ===");
        EstacionPeaje estacion = new EstacionPeaje();

        
        System.out.println("\n> Recargando saldo:");
        estacion.recargarTag(vehiculo1.getTag(), 10.00);

        
        System.out.println("\n> Cobrando peaje:");
        estacion.cobrarPeaje(vehiculo1);

        
        ImpresorUtil.imprimirVehiculo(vehiculo1);

        
        System.out.println("\n> Registrando segundo vehículo con servicio:");
        Conductor conductor2 = new Conductor("1798765432", "Carlos", "Pérez");
        Vehiculo vehiculo2 = estacion.registrarVehiculo("PBX-9999", "P", conductor2, "TAG-002");

        
        System.out.println("\n> Transferencia de saldo de TAG-001 a TAG-002:");
        estacion.transferirSaldoTag(vehiculo1.getTag(), vehiculo2.getTag(), 4.00);

        
        System.out.println("=== ESTADO FINAL DE LOS VEHÍCULOS ===");
        ImpresorUtil.imprimirVehiculo(vehiculo1);
        ImpresorUtil.imprimirVehiculo(vehiculo2);
    }
}