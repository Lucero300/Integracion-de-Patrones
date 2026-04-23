package main;

import decorator.*;
import factory.FabricaPedidos;
import factory.Pedido;
import observer.NotificadorCliente;
import observer.NotificadorLogistica;
import singleton.ConfiguracionSistema;
import strategy.EnvioEstandar;
import strategy.EnvioExpress;
import strategy.EnvioProgramado;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   SISTEMA DE ENTREGAS A DOMICILIO");
        System.out.println("========================================\n");

        System.out.println("--- [SINGLETON] Configuración del Sistema ---");
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        System.out.println("Config inicial: " + config);
        config.setMoneda("USD");
        ConfiguracionSistema config2 = ConfiguracionSistema.getInstancia();
        System.out.println("¿Misma instancia? " + (config == config2)); 
        System.out.println();

        System.out.println("--- [FACTORY] Creación de Pedidos ---");
        Pedido pedidoNacional = FabricaPedidos.crearPedido("NACIONAL", "P001", "Lucero García", 2.5, 150);
        Pedido pedidoInternacional = FabricaPedidos.crearPedido("INTERNACIONAL", "P002", "Carlos Ruiz", 5.0, 3000, "México");
        System.out.println();

        System.out.println("--- [OBSERVER] Suscribiendo Observadores ---");
        NotificadorCliente notifCliente = new NotificadorCliente("Lucero García");
        NotificadorLogistica notifLogistica = new NotificadorLogistica();

        pedidoNacional.agregarObservador(notifCliente);
        pedidoNacional.agregarObservador(notifLogistica);
        System.out.println("Observadores suscritos al pedido P001.");
        System.out.println();

        System.out.println("--- [STRATEGY] Cálculo de Costo de Envío ---");

        pedidoNacional.setEstrategiaEnvio(new EnvioEstandar());
        System.out.printf("Costo (Estándar): $%.2f %s%n",
                pedidoNacional.calcularCostoEnvio(), ConfiguracionSistema.getInstancia().getMoneda());

        pedidoNacional.setEstrategiaEnvio(new EnvioExpress());
        System.out.printf("Costo (Express): $%.2f %s%n",
                pedidoNacional.calcularCostoEnvio(), ConfiguracionSistema.getInstancia().getMoneda());

        pedidoNacional.setEstrategiaEnvio(new EnvioProgramado("2025-06-01"));
        System.out.printf("Costo (Programado): $%.2f %s%n",
                pedidoNacional.calcularCostoEnvio(), ConfiguracionSistema.getInstancia().getMoneda());
        System.out.println();

        System.out.println("--- [OBSERVER] Cambios de Estado del Pedido ---");
        pedidoNacional.cambiarEstado("EN_PREPARACION");
        pedidoNacional.cambiarEstado("ENVIADO");
        pedidoNacional.cambiarEstado("ENTREGADO");
        System.out.println();

        System.out.println("--- [DECORATOR] Notificaciones Extendidas ---");

        Notificacion notif = new NotificacionBase("lucero@email.com");

        notif = new DecoradorLogging(notif);

        notif = new DecoradorCifrado(notif);

        notif = new DecoradorReintento(notif, 2);

        System.out.println("Tipo de notificación: " + notif.getDescripcion());
        System.out.println();
        notif.enviar("Tu pedido P001 ha sido ENTREGADO exitosamente.");

        System.out.println("\n========================================");
        System.out.println("   FIN DEL SISTEMA");
        System.out.println("========================================");
    }
}
