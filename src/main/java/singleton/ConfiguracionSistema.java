package singleton;

public class ConfiguracionSistema {

    private static ConfiguracionSistema instancia;

    private double impuesto;
    private String moneda;
    private double descuento;

    private ConfiguracionSistema() {
        this.impuesto = 0.19;
        this.moneda = "COP";
        this.descuento = 0.05;
    }

    public static ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public double getImpuesto() { return impuesto; }
    public void setImpuesto(double impuesto) { this.impuesto = impuesto; }

    public String getMoneda() { return moneda; }
    public void setMoneda(String moneda) { this.moneda = moneda; }

    public double getDescuento() { return descuento; }
    public void setDescuento(double descuento) { this.descuento = descuento; }

    @Override
    public String toString() {
        return "ConfiguracionSistema{impuesto=" + impuesto + ", moneda='" + moneda + "', descuento=" + descuento + "}";
    }
}
