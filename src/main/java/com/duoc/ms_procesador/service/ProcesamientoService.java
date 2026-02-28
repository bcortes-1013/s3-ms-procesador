package com.duoc.ms_procesador.service;

import com.duoc.ms_procesador.dto.UbicacionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import java.time.LocalTime;

@Service
public class ProcesamientoService {

  @Autowired
  private KafkaTemplate<String, Object> kafkaTemplate;

  // Tarea 2: Microservicio que consume la cola y genera mensaje al tópico 'horarios'
  @KafkaListener(topics = "ubicaciones_vehiculos", groupId = "grupo-procesador")
  public void procesarUbicacion(UbicacionDTO ubicacion) {
    System.out.println("<<< [MS_PROCESADOR] Recibida ubicación de: " + ubicacion.getIdBus());

    // Lógica simple para el flujo: Estimamos llegada en 15 minutos
    String llegadaEstimada = LocalTime.now().plusMinutes(15).toString();
    String mensajeHorario = "Bus: " + ubicacion.getIdBus() + " | Patente: " + ubicacion.getPatente() + 
      " | Llegada Estimada: " + llegadaEstimada;

    // Enviamos al segundo tópico
    kafkaTemplate.send("horarios", mensajeHorario);
    
    System.out.println(">>> [MS_PROCESADOR] Horario enviado al tópico 'horarios'");
  }
}