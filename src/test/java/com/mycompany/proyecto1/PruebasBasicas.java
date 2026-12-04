package com.mycompany.proyecto1;
import java.io.*;
import java.time.LocalTime;

/** Comprobaciones sin dependencias adicionales; ejecutar con -ea. */
public class PruebasBasicas {
    public static void main(String[] args) throws Exception {
        if (Tarifas.calcular(650, 30) != 325) throw new AssertionError("Tarifa");
        if (Tarifas.calcular(600, 15) != 150) throw new AssertionError("Tarifa");
        Parqueo p = new Parqueo("Demo", "08:00", "18:00", 600, 15, 2000);
        p.agregarEspacio(new Espacios(1)); p.agregarEspacio(new Espacios(1));
        if (p.getEspacios().size() != 1) throw new AssertionError("Duplicados");
        Espacios e = p.estaEspacio(1);
        e.setPlacaCarro("DEMO1"); e.setDisponible(false); e.setHora(LocalTime.now()); e.setTiempo(15);
        if (e.consultarEspacio() != 1) throw new AssertionError("Ocupación");
        e.setTiempo(0);
        if (e.consultarEspacio() != 2 || e.getDisponible()) throw new AssertionError("Vencimiento");
        Usuario u = new Usuario(); u.agregarCarro(new Carro("DEMO1", "Demo", "Demo"));
        u.agregarCarro(new Carro("DEMO1", "Demo", "Demo"));
        if (u.getCarros().size()!=1 || !u.verificarCarroPorPlaca("demo1")) throw new AssertionError("Placa");
        Inspector i = new Inspector("Demo","Demo",11111111,"demo@example.invalid","Demo","2026-01-01","demo","1234","demo");
        if (i.getMultas() == null) throw new AssertionError("Multas");
        ByteArrayOutputStream b = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(b)) { out.writeObject(u); out.writeObject(i); out.writeObject(p); }
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(b.toByteArray()))) {
            if (((Usuario)in.readObject()).getCarros().size()!=1) throw new AssertionError("Persistencia");
            if (((Inspector)in.readObject()).getMultas()==null) throw new AssertionError("Persistencia inspector");
            if (((Parqueo)in.readObject()).getEspacios().size()!=1) throw new AssertionError("Persistencia parqueo");
        }
        System.out.println("Pruebas básicas correctas");
    }
}
