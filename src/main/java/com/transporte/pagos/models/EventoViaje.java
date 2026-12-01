package com.transporte.pagos.models;

import com.transporte.pagos.enums.PagoStatus;

public record EventoViaje(
        Integer viajeId,
        PagoStatus estatus,
        Double costo
) {
}
