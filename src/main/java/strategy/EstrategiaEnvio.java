package strategy;

public interface EstrategiaEnvio {
    double calcularCosto(double pesoKg, double distanciaKm);
    String getNombre();
}
