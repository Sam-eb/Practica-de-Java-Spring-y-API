package unidad_9;

public class PracticaEnum{
    EjemploEnum estado = EjemploEnum.PENDIENTE;

    String mensaje = switch (estado){
        case PENDIENTE -> "esperando pago";
        case PAGADO -> "preparando pedido";
        case ENVIADO -> "pedido en camino";
        case ENTREGADO -> "Pedido entregado";
        case CANELADO -> "Pedido cancelado";
    };
}