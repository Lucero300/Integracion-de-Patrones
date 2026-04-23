package strategy;

import singleton.ConfiguracionSistema;

public class EnvioExpress implements EstrategiaEnvio {

    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        double base = (pesoKg * 3000) + (distanciaKm * 120);
        return base * (1 + config.getImpuesto()) * (1 - config.getDescuento());
    }

    @Override
    public String getNombre() {
        return "Envío Express (24h)";
    }
}