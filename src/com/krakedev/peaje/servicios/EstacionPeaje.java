package com.krakedev.peaje.servicios;

import com.krakedev.peaje.entidades.Conductor;
import com.krakedev.peaje.entidades.TagElectronico;
import com.krakedev.peaje.entidades.Vehiculo;
import com.krakedev.peaje.util.ValidadorUtil;

public class EstacionPeaje {

    private int codigoEstacion;
    private double tarifaLiviano;
    private double tarifaPesado;

    // Constructor inicializando atributos según guía
    public EstacionPeaje() {
        this.codigoEstacion = 500;
        this.tarifaLiviano = 1.00;
        this.tarifaPesado = 2.50;
    }

    // Getters y Setters
    public int getCodigoEstacion() {
        return codigoEstacion;
    }

    public void setCodigoEstacion(int codigoEstacion) {
        this.codigoEstacion = codigoEstacion;
    }

    public double getTarifaLiviano() {
        return tarifaLiviano;
    }

    public void setTarifaLiviano(double tarifaLiviano) {
        this.tarifaLiviano = tarifaLiviano;
    }

    public double getTarifaPesado() {
        return tarifaPesado;
    }

    public void setTarifaPesado(double tarifaPesado) {
        this.tarifaPesado = tarifaPesado;
    }

    // --- MÉTODOS DE NEGOCIO ---

    // 1. Registrar vehículo con composición
    public Vehiculo registrarVehiculo(String placa, String tipo, Conductor conductor, String idTag) {
        if (!ValidadorUtil.esTipoValido(tipo)) {
            System.out.println(" Error: Tipo de vehículo inválido (" + tipo + "). Debe ser 'L' o 'P'.");
            return null;
        }

        Vehiculo vehiculo = new Vehiculo(placa);
        vehiculo.setTipo(tipo);
        vehiculo.setPropietario(conductor);

        TagElectronico tag = new TagElectronico(idTag);
        vehiculo.setTag(tag);

        System.out.println(" Vehículo registrado exitosamente.");
        return vehiculo;
    }

    // 2. Recargar Tag
    public boolean recargarTag(TagElectronico tag, double monto) {
        if (!ValidadorUtil.esMontoValido(monto)) {
            System.out.println(" Error: El monto de recarga debe ser mayor a cero.");
            return false;
        }
        if (tag == null) {
            System.out.println(" Error: Tag no válido.");
            return false;
        }

        tag.setSaldo(tag.getSaldo() + monto);
        System.out.println(" Recarga exitosa de $" + monto + ". Nuevo saldo: $" + tag.getSaldo());
        return true;
    }

    // 3. Cobrar peaje
    public boolean cobrarPeaje(Vehiculo vehiculo) {
        if (vehiculo == null || vehiculo.getTag() == null) {
            System.out.println(" Error: Vehículo o Tag no registrado.");
            return false;
        }

        TagElectronico tag = vehiculo.getTag();

        if (!tag.isActivo()) {
            System.out.println(" Error: El Tag está inactivo.");
            return false;
        }

        double tarifa = vehiculo.getTipo().equals("P") ? tarifaPesado : tarifaLiviano;

        if (tag.getSaldo() < tarifa) {
            System.out.println(" Error: Saldo insuficiente ($" + tag.getSaldo() + "). Tarifa requerida: $" + tarifa);
            return false;
        }

        tag.setSaldo(tag.getSaldo() - tarifa);
        System.out.println(" Cobro realizado ($" + tarifa + "). Saldo restante: $" + tag.getSaldo());
        return true;
    }

    // 4. Transferir saldo entre Tags
    public boolean transferirSaldoTag(TagElectronico origen, TagElectronico destino, double monto) {
        if (!ValidadorUtil.esMontoValido(monto)) {
            System.out.println(" Error: El monto a transferir debe ser mayor a cero.");
            return false;
        }
        if (origen == null || destino == null) {
            System.out.println(" Error: Uno o ambos Tags son nulos.");
            return false;
        }

        if (origen.getSaldo() < monto) {
            System.out.println(" Error: Saldo insuficiente en Tag origen.");
            return false;
        }

        origen.setSaldo(origen.getSaldo() - monto);
        destino.setSaldo(destino.getSaldo() + monto);
        System.out.println(" Transferencia exitosa de $" + monto + " de Tag " + origen.getIdTag() + " a Tag " + destino.getIdTag());
        return true;
    }
}
