package org.example.modelos;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Venta {
    private int idVenta;
    private String folio;
    private LocalDate fechaVenta;
    private LocalTime horaVenta;
    private String estatusVenta;
    private double subtotalSinIVA;
    private double totalConIVA;
    private String metodoPago;
    private int idCliente;
    private List<DetalleVenta> detalles;

    public Venta() {
        this.detalles = new ArrayList<>();
    }

    public Venta(int idVenta, String folio, LocalDate fechaVenta,
                 LocalTime horaVenta, String estatusVenta, double subtotalSinIVA,
                 double totalConIVA, String metodoPago, int idCliente) {
        this.idVenta = idVenta;
        this.folio = folio;
        this.fechaVenta = fechaVenta;
        this.horaVenta = horaVenta;
        this.estatusVenta = estatusVenta;
        this.subtotalSinIVA = subtotalSinIVA;
        this.totalConIVA = totalConIVA;
        this.metodoPago = metodoPago;
        this.idCliente = idCliente;
        this.detalles = new ArrayList<>();
    }

    public int getIdVenta() { return idVenta; }
    public void setIdVenta(int idVenta) { this.idVenta = idVenta; }

    public String getFolio() { return folio; }
    public void setFolio(String folio) { this.folio = folio; }

    public LocalDate getFechaVenta() { return fechaVenta; }
    public void setFechaVenta(LocalDate fechaVenta) { this.fechaVenta = fechaVenta; }

    public LocalTime getHoraVenta() { return horaVenta; }
    public void setHoraVenta(LocalTime horaVenta) { this.horaVenta = horaVenta; }

    public String getEstatusVenta() { return estatusVenta; }
    public void setEstatusVenta(String estatusVenta) { this.estatusVenta = estatusVenta; }

    public double getSubtotalSinIVA() { return subtotalSinIVA; }
    public void setSubtotalSinIVA(double subtotalSinIVA) { this.subtotalSinIVA = subtotalSinIVA; }

    public double getTotalConIVA() { return totalConIVA; }
    public void setTotalConIVA(double totalConIVA) { this.totalConIVA = totalConIVA; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public List<DetalleVenta> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleVenta> detalles) { this.detalles = detalles; }
}