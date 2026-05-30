package org.example.modelos;

public class Producto {
    private int idProducto;
    private String nombre;
    private String numeroSerie;
    private String descripcion;
    private double precioVenta;
    private int cantidadActual;
    private int cantidadMinima;
    private boolean esBajoPedido;
    private String paisProcedencia;
    private String fabricante;
    private double pesoGramos;
    private double largo;
    private double ancho;
    private double profundidad;
    private int duracionGarantiaDias;
    private String tipoProducto;
    private String rutaImagen;
    private int idProveedor;

    public Producto() {}

    public Producto(int idProducto, String nombre, String numeroSerie,
                    String descripcion, double precioVenta, int cantidadActual,
                    int cantidadMinima, boolean esBajoPedido, String paisProcedencia,
                    String fabricante, double pesoGramos, double largo, double ancho,
                    double profundidad, int duracionGarantiaDias, String tipoProducto,
                    String rutaImagen, int idProveedor) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.numeroSerie = numeroSerie;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.cantidadActual = cantidadActual;
        this.cantidadMinima = cantidadMinima;
        this.esBajoPedido = esBajoPedido;
        this.paisProcedencia = paisProcedencia;
        this.fabricante = fabricante;
        this.pesoGramos = pesoGramos;
        this.largo = largo;
        this.ancho = ancho;
        this.profundidad = profundidad;
        this.duracionGarantiaDias = duracionGarantiaDias;
        this.tipoProducto = tipoProducto;
        this.rutaImagen = rutaImagen;
        this.idProveedor = idProveedor;
    }

    // Getters y Setters
    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }

    public int getCantidadActual() { return cantidadActual; }
    public void setCantidadActual(int cantidadActual) { this.cantidadActual = cantidadActual; }

    public int getCantidadMinima() { return cantidadMinima; }
    public void setCantidadMinima(int cantidadMinima) { this.cantidadMinima = cantidadMinima; }

    public boolean isEsBajoPedido() { return esBajoPedido; }
    public void setEsBajoPedido(boolean esBajoPedido) { this.esBajoPedido = esBajoPedido; }

    public String getPaisProcedencia() { return paisProcedencia; }
    public void setPaisProcedencia(String paisProcedencia) { this.paisProcedencia = paisProcedencia; }

    public String getFabricante() { return fabricante; }
    public void setFabricante(String fabricante) { this.fabricante = fabricante; }

    public double getPesoGramos() { return pesoGramos; }
    public void setPesoGramos(double pesoGramos) { this.pesoGramos = pesoGramos; }

    public double getLargo() { return largo; }
    public void setLargo(double largo) { this.largo = largo; }

    public double getAncho() { return ancho; }
    public void setAncho(double ancho) { this.ancho = ancho; }

    public double getProfundidad() { return profundidad; }
    public void setProfundidad(double profundidad) { this.profundidad = profundidad; }

    public int getDuracionGarantiaDias() { return duracionGarantiaDias; }
    public void setDuracionGarantiaDias(int duracionGarantiaDias) { this.duracionGarantiaDias = duracionGarantiaDias; }

    public String getTipoProducto() { return tipoProducto; }
    public void setTipoProducto(String tipoProducto) { this.tipoProducto = tipoProducto; }

    public String getRutaImagen() { return rutaImagen; }
    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }

    public int getIdProveedor() { return idProveedor; }
    public void setIdProveedor(int idProveedor) { this.idProveedor = idProveedor; }
}