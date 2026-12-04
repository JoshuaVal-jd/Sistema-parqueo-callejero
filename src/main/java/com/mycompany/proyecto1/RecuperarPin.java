/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyecto1;
import java.security.SecureRandom;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

/**
 *
 * @author jxdga
 */
public class RecuperarPin {
    String id;
    String pin;
    String correo;
    
    /**
     *
     * @param id
     * @param pin
     * @param correo
     */
    public RecuperarPin(String id,String pin,String correo){
        this.id=id;
        this.pin=pin;
        this.correo=correo;
    }
    public RecuperarPin(String correo){
        this.correo=correo;
    }

    /**
     *
     * @return
     */
    public String getCorreo(){
        return correo;
    }

    /**
     *
     * @param id
     * @param pin
     * @param correo
     */
    public void setInfo(String id,String pin,String correo){
        this.id=id;
        this.pin=pin;
        this.correo=correo;
    }
    
    /**
     *
     * @return
     */
    public static String generarStringRandom(){
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz1234567890";
        StringBuilder pin = new StringBuilder(4);
        SecureRandom rand = new SecureRandom();
        
        for (int i = 0; i < 4; i++){
            int indice = rand.nextInt(caracteres.length());
            pin.append(caracteres.charAt(indice));
        }
        return pin.toString();
    }

    /**
     *
     */
    public void RecobrarPin(){
        Administrador admin = Proyecto1.buscarAdminPorId(id);
        if (admin == null) throw new IllegalStateException("Cuenta no encontrada.");
        String nuevoPin = generarStringRandom();
        enviarCorreo(admin.getCorreo(), "Recuperación de PIN", "PIN temporal: " + nuevoPin);
        admin.setPin(nuevoPin);
        Proyecto1.guardarListaEnArchivo1();
    }

    /**
     *
     */
    public void RecobrarPin2(){
        Usuario user = Proyecto1.buscarUsuarioPorId(id);
        if (user == null) throw new IllegalStateException("Cuenta no encontrada.");
        String nuevoPin = generarStringRandom();
        enviarCorreo(user.getCorreo(), "Recuperación de PIN", "PIN temporal: " + nuevoPin);
        user.setPin(nuevoPin);
        Proyecto1.guardarListaEnArchivo2();
    }
    public void RecobrarPin3(){
        Inspector inspector = Proyecto1.buscarInspectorPorId(id);
        if (inspector == null) throw new IllegalStateException("Cuenta no encontrada.");
        String nuevoPin = generarStringRandom();
        enviarCorreo(inspector.getCorreo(), "Recuperación de PIN", "PIN temporal: " + nuevoPin);
        inspector.setPin(nuevoPin);
        Proyecto1.guardarListaEnArchivo3();
    }
    public void CorreoInfoAdmin(){
        Proyecto1.getConfig();
        String nuevoPin=generarStringRandom();
        String asunto="Actualizacion de la configuracion";
        String cuerpo="Use este nuevo pin para ingresar a su cuenta y guardelo para futuros ingresos a la misma:   "+nuevoPin;
        enviarCorreo(correo,asunto,cuerpo);
    }
    
    /**
     *
     * @param destinatario
     * @param asunto
     * @param cuerpo
     */
    public void enviarCorreo(String destinatario, String asunto, String cuerpo) {
        // Configurar las propiedades del servidor SMTP (Gmail en este caso)
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Credenciales de la cuenta desde donde se enviará el correo
        final String username = System.getenv("PARKING_SMTP_USER");
        final String password = System.getenv("PARKING_SMTP_PASSWORD");
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new IllegalStateException("Correo no configurado. Defina PARKING_SMTP_USER y PARKING_SMTP_PASSWORD.");
        }
        props.put("mail.smtp.starttls.required", "true");
        props.put("mail.smtp.ssl.checkserveridentity", "true");
        props.put("mail.smtp.connectiontimeout", "10000");
        props.put("mail.smtp.timeout", "10000");

        // Crear una sesión autenticada con el servidor SMTP
        Session session = Session.getInstance(props, new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            // Crear el mensaje
            Message mensaje = new MimeMessage(session);
            mensaje.setFrom(new InternetAddress(username));
            mensaje.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            mensaje.setSubject(asunto);
            mensaje.setText(cuerpo);

            // Enviar el mensaje
            Transport.send(mensaje);

            System.out.println("Correo enviado con éxito!");

        } catch (MessagingException e) {
            throw new IllegalStateException("No se pudo enviar el correo. El PIN no fue cambiado.", e);
        }
    }

}
