package com.pagoflex.auth.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.mail.MailSendException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

class CorreoServiceTest {

    private final JavaMailSender mailSender = mock(JavaMailSender.class);

    @Test
    void enviaElCodigoAlCorreoDelUsuario() {
        CorreoService service = new CorreoService(mailSender, "remitente@correo.ejemplo");

        assertTrue(service.enviarCodigoRecuperacion("crojas@correo.ejemplo", "123456"));

        ArgumentCaptor<SimpleMailMessage> captor = ArgumentCaptor.forClass(SimpleMailMessage.class);
        verify(mailSender).send(captor.capture());
        SimpleMailMessage mensaje = captor.getValue();
        assertEquals("remitente@correo.ejemplo", mensaje.getFrom());
        assertEquals("crojas@correo.ejemplo", mensaje.getTo()[0]);
        assertTrue(mensaje.getText().contains("123456"));
    }

    @Test
    void sinRemitenteConfiguradoNoEnvia() {
        CorreoService service = new CorreoService(mailSender, "");

        assertFalse(service.enviarCodigoRecuperacion("crojas@correo.ejemplo", "123456"));
        verify(mailSender, never()).send(any(SimpleMailMessage.class));
    }

    @Test
    void siElServidorDeCorreoFallaDevuelveFalso() {
        CorreoService service = new CorreoService(mailSender, "remitente@correo.ejemplo");
        doThrow(new MailSendException("sin conexión")).when(mailSender).send(any(SimpleMailMessage.class));

        assertFalse(service.enviarCodigoRecuperacion("crojas@correo.ejemplo", "123456"));
    }
}
