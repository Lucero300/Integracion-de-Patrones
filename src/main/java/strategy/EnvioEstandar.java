package strategy;

import singleton.ConfiguracionSistema;

public class EnvioEstandar implements EstrategiaEnvio {

    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        double base = (pesoKg * 1500) + (distanciaKm * 50);
        return base * (1 + config.getImpuesto()) * (1 - config.getDescuento());
    }

    @Override
    public String getNombre() {
        return "Envío Estándar (3-5 días)";
    }
}
