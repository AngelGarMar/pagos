package com.transporte.pagos.models;

import com.transporte.pagos.enums.PagoStatus;

public record EventoPago(
        Integer viajeId,
        Integer clienteId,
        Integer usuarioId,
        Double costo,
        PagoStatus estatus
) {
}
