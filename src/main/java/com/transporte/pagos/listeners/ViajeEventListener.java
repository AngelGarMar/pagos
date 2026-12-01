package com.transporte.pagos.listeners;

import com.transporte.pagos.entities.Viaje;
import com.transporte.pagos.models.EventoPago;
import com.transporte.pagos.repositories.ViajeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.ZoneId;

@RequiredArgsConstructor
@Component
@Slf4j
public class ViajeEventListener { //1 se crea para recibir el evento viaje desde el micro viajes
    private final RabbitTemplate rabbitTemplate;

    @Autowired
    private ViajeRepository viajeRepository;

    @RabbitListener(queues = "viaje-queue")
    public void handleViajeEvent(EventoPago eventoPago) { //1
        log.info("viaje recibido en pagos. viaje: {}, cliente: {}, usuario: {}, costo: {}, estatus: {}", eventoPago.viajeId(), eventoPago.clienteId(),
                eventoPago.usuarioId(), eventoPago.costo(), eventoPago.estatus());
        Viaje viaje = Viaje.builder()
                .viajeId(eventoPago.viajeId())
                .clienteId(eventoPago.clienteId())
                .usuarioId(eventoPago.usuarioId())
                .costo(eventoPago.costo())
                .estatus(eventoPago.estatus())
                .creado(Timestamp.valueOf(LocalDateTime.now(ZoneId.of("America/Mexico_City"))))
                .build();
        log.info("se comienza a guardar el viaje");
        Viaje viajeSaved = viajeRepository.save(viaje);
        log.info("el viaje se guardó con id {}", viajeSaved.getId());
    }
}
