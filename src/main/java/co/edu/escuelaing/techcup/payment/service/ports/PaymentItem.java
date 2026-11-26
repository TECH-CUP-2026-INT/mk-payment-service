package co.edu.escuelaing.techcup.payment.service.ports;

import co.edu.escuelaing.techcup.payment.service.PaymentOrder;

import java.math.BigDecimal;

/**
 * Item de la compra que viaja a Mercado Pago en {@code additional_info.items}.
 *
 * <p>El motor de prevención de fraude usa estos datos para validar la
 * transacción: mientras más precisa sea la información, menor la probabilidad
 * de rechazos. Una orden de pago equivale a un solo item, la inscripción de un
 * equipo a un torneo.</p>
 *
 * @param id          identificador único del item; se usa el {@code enrollmentId}
 *                    para que sea estable y rastreable
 * @param title       nombre corto del producto
 * @param description qué se está pagando, con equipo y torneo
 * @param categoryId  categoría de industria del item en Mercado Pago
 * @param quantity    unidades vendidas; siempre 1 por inscripción
 * @param unitPrice   precio unitario; coincide con el monto de la orden
 */
public record PaymentItem(String id, String title, String description, String categoryId,
        Integer quantity, BigDecimal unitPrice) {

    private static final String ENROLLMENT_FEE_TITLE = "Inscripción a torneo TECH-CUP";

    /**
     * Construye el item de la inscripción a partir de la orden. El precio
     * unitario es el monto de la orden con cantidad 1, así
     * {@code quantity * unit_price} siempre cuadra con {@code transaction_amount}.
     */
    public static PaymentItem enrollmentFee(PaymentOrder paymentOrder, String categoryId) {
        return new PaymentItem(
                paymentOrder.getEnrollmentId(),
                ENROLLMENT_FEE_TITLE,
                "Inscripción del equipo %s al torneo %s"
                        .formatted(paymentOrder.getTeamId(), paymentOrder.getTournamentId()),
                categoryId,
                1,
                paymentOrder.getAmount());
    }
}
