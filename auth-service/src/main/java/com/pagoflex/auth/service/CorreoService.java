package com.pagoflex.auth.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class CorreoService {

    private static final Logger log = LoggerFactory.getLogger(CorreoService.class);

    private final JavaMailSender mailSender;
    private final String remitente;

    public CorreoService(JavaMailSender mailSender, @Value("${spring.mail.username:}") String remitente) {
        this.mailSender = mailSender;
        this.remitente = remitente;
    }

    public boolean enviarCodigoRecuperacion(String destino, String codigo) {
        if (remitente == null || remitente.isBlank()) {
            log.warn("El envío de correos no está configurado (MAIL_USERNAME vacío)");
            return false;
        }
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setFrom(remitente);
        mensaje.setTo(destino);
        mensaje.setSubject("PagoFlex: tu código para recuperar la clave");
        mensaje.setText("Hola.\n\nTu código para crear una nueva clave en PagoFlex es: " + codigo
                + "\n\nVence en 15 minutos y sirve una sola vez. Si no lo pediste, puedes ignorar este mensaje.");
        try {
            mailSender.send(mensaje);
            return true;
        } catch (MailException e) {
            log.warn("No se pudo enviar el correo a {}: {}", destino, e.getMessage());
            return false;
        }
    }
}
