
package com.mycompany.proyecto1;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author jxdga
 */
// Punto de entrada de la aplicación de escritorio.
public class Proyecto1 {
        private static ArrayList<Administrador> listaAdmins = new ArrayList<>();
        private static ArrayList<Usuario> listaUsuarios = new ArrayList<>();
        private static ArrayList<Inspector> listaInspectores = new ArrayList<>();
        static Parqueo parqueo = new Parqueo("","","",0,0,0);
        static RecuperarPin pinOlvidado = new RecuperarPin("","","");

    /**
     *
     * @param args
     */
    public static void main(String[] args) {
        
        parqueo = leer("Configuracion.txt", parqueo);
        listaAdmins = leer("Administradores.txt", listaAdmins);
        listaUsuarios = leer("Usuarios.txt", listaUsuarios);
        listaInspectores = leer("Inspectores.txt", listaInspectores);
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
        
    }

    /**
     *
     * @return
     */
    @SuppressWarnings("unchecked")
    private static <T> T leer(String archivo, T valorInicial) {
        java.io.File f = new java.io.File(archivo);
        if (!f.isFile() || f.length() == 0) return valorInicial;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(f))) {
            return (T) in.readObject();
        } catch (IOException | ClassNotFoundException | ClassCastException e) {
            throw new IllegalStateException("No se pudo leer " + archivo + ". Revise sus datos antes de continuar.", e);
        }
    }

    public static ArrayList<Usuario> getListaUsuarios(){
        return listaUsuarios;
    }

    /**
     *
     * @return
     */
    public static Usuario buscarUsuarioPorPlaca(String placa) {
        for (Usuario usuario : listaUsuarios) {
            if (usuario.verificarCarroPorPlaca(placa)) return usuario;
        }
        return null;
    }

    public static boolean Adminvacia(){
        if (listaAdmins.isEmpty()){
            return true;
        }
        return false;
    }

    /**
     *
     * @return
     */
    public static boolean Usuariovacia(){
        if (listaUsuarios.isEmpty()){
            return true;
        }
        return false;
    }

    /**
     *
     * @return
     */
    public static boolean Inspectorvacia(){
        if (listaInspectores.isEmpty()){
            return true;
        }
        return false;
    }

    /**
     *
     * @param a
     * @return
     */
    public static boolean agregarAdmin(Administrador a) {
    for (Administrador admin : listaAdmins) {
        if (admin.getId().equals(a.getId())) {
            System.out.print("\nYa existe un administrador con la misma ID\n");
            return false;
        }
    }
    listaAdmins.add(a);
    System.out.print("\nSe agregó correctamente\n");
    return true;
}

    /**
     *
     * @param a
     * @return
     */
    public static boolean agregarInspector(Inspector a) {
    for (Inspector inspector : listaInspectores) {
        if (inspector.getId().equals(a.getId())) {
            System.out.print("\nYa existe un inspector con la misma ID\n");
            return false;
        }
    }
    listaInspectores.add(a);
    System.out.print("\nSe agregó correctamente\n");
    return true;
}

    /**
     *
     * @param a
     * @return
     */
    public static boolean agregarUsuario(Usuario a) {
    for (Usuario user : listaUsuarios) {
        if (user.getId().equals(a.getId())) {
            System.out.print("\nYa existe un usuario con la misma ID\n");
            return false;
        }
    }
    listaUsuarios.add(a);
    System.out.print("\nSe agregó correctamente\n");
    return true;
}

    /**
     *
     * @param nombre
     * @return
     */
    public static Administrador buscarAdminPorNombre(String nombre) {
        for (Administrador admin : listaAdmins) {
            if (admin.getNombre().equalsIgnoreCase(nombre)) {
                return admin;
            }
        }
        return null; // Retorna null si no se encuentra
    }

    /**
     *
     * @param nombre
     * @return
     */
    public static Inspector buscarInspectorPorNombre(String nombre) {
        for (Inspector inspector : listaInspectores) {
            if (inspector.getNombre().equalsIgnoreCase(nombre)) {
                return inspector;
            }
        }
        return null; // Retorna null si no se encuentra
    }

    /**
     *
     * @param nombre
     * @return
     */
    public static Usuario buscarUsuarioPorNombre(String nombre) {
        for (Usuario usuario : listaUsuarios) {
            if (usuario.getNombre().equalsIgnoreCase(nombre)) {
                return usuario;
            }
        }
        return null; // Retorna null si no se encuentra
    }

    /**
     *
     * @param nombre
     */
    public static void eliminarAdminPorNombre(String nombre) {
        int indice=0;
        for (Administrador admin : listaAdmins) {
            if (admin.getNombre().equalsIgnoreCase(nombre)) {
                listaAdmins.remove(indice);
                break;
            }
            indice++;
        }
    }

    /**
     *
     * @param nombre
     */
    public static void eliminarInspectorPorNombre(String nombre) {
        int indice=0;
        for (Inspector inspector : listaInspectores) {
            if (inspector.getNombre().equalsIgnoreCase(nombre)) {
                listaInspectores.remove(indice);
                break;
            }
            indice++;
        }
    }

    /**
     *
     * @param nombre
     */
    public static void eliminarUsuarioPorNombre(String nombre) {
        int indice=0;
        for (Usuario usuario : listaUsuarios) {
            if (usuario.getNombre().equalsIgnoreCase(nombre)) {
                listaUsuarios.remove(indice);
                break;
            }
            indice++;
        }
    }

    /**
     *
     * @return
     */
    public static Parqueo getParqueo(){
        return parqueo;
    }

    /**
     *
     * @param id
     * @param pin
     * @return
     */
    public static int validarAdminPorIdYPin(String id, String pin) {
    if (listaAdmins.isEmpty()) {
        return 0; // Retorna 0 si la lista está vacía
    }
    
    for (Administrador admin : listaAdmins) {
        if (admin.getId().equals(id)) {
            if (admin.getPin().equals(pin)) {
                return 2; // Retorna 2 si coinciden el ID y el PIN
            } else {
                return 1; // Retorna 1 si el ID coincide pero el PIN no
            }
        }
    }
    
    return 0; // Retorna 0 si no se encuentra el ID
    }

    /**
     *
     * @param id
     * @param pin
     * @return
     */
    public static int validarUsuarioPorIdYPin(String id, String pin) {
    if (listaUsuarios.isEmpty()) {
        return 0; // Retorna 0 si la lista está vacía
    }
    
    for (Usuario user : listaUsuarios) {
        if (user.getId().equals(id)) {
            if (user.getPin().equals(pin)) {
                return 2; // Retorna 2 si coinciden el ID y el PIN
            } else {
                return 1; // Retorna 1 si el ID coincide pero el PIN no
            }
        }
    }
    
    return 0; // Retorna 0 si no se encuentra el ID
    }

    /**
     *
     * @param id
     * @param pin
     * @return
     */
    public static int validarInspectorPorIdYPin(String id, String pin) {
    if (listaInspectores.isEmpty()) {
        return 0; // Retorna 0 si la lista está vacía
    }
    
    for (Inspector inspector : listaInspectores) {
        if (inspector.getId().equals(id)) {
            if (inspector.getPin().equals(pin)) {
                return 2; // Retorna 2 si coinciden el ID y el PIN
            } else {
                return 1; // Retorna 1 si el ID coincide pero el PIN no
            }
        }
    }
    
    return 0; // Retorna 0 si no se encuentra el ID
    }
    
    /**
     *
     * @param id
     * @return
     */
    public static Administrador buscarAdminPorId(String id) {
    for (Administrador admin : listaAdmins) {
        if (admin.getId().equals(id)) {
            return admin;
        }
    }
    return null; // Retorna null si no se encuentra el ID
    }

    /**
     *
     * @param id
     * @return
     */
    public static Usuario buscarUsuarioPorId(String id) {
    for (Usuario user : listaUsuarios) {
        if (user.getId().equals(id)) {
            return user;
        }
    }
    return null; // Retorna null si no se encuentra el ID
    }

    /**
     *
     * @param id
     * @return
     */
    public static Inspector buscarInspectorPorId(String id) {
    for (Inspector inspector : listaInspectores) {
        if (inspector.getId().equals(id)) {
            return inspector;
        }
    }
    return null; // Retorna null si no se encuentra el ID
    }
    
    /**
     *
     * @return
     */
    public static RecuperarPin getRecuperarPin(){
        return pinOlvidado;
    }

    /**
     *
     * @return
     */
    public static RecuperarPin getRecuperarPin2(){
        return pinOlvidado;
    }

    /**
     *
     * @return
     */
    public static Parqueo getConfig(){
        return parqueo;
    }
    
    /**
     *
     * @param id
     * @param pin
     * @return
     */
    public static Administrador validarAdminPorIdYPin2(String id, String pin) {
    if (listaAdmins.isEmpty()) {
        return null; // Retorna 0 si la lista está vacía
    }
    
    for (Administrador admin : listaAdmins) {
        if (admin.getId().equals(id) && java.util.Objects.equals(admin.getPin(), pin)) {
            return admin;
        }
    }
    
    return null; // Retorna 0 si no se encuentra el ID
    }

    /**
     *
     * @param id
     * @param pin
     * @return
     */
    public static Usuario validarUsuarioPorIdYPin2(String id, String pin) {
    if (listaUsuarios.isEmpty()) {
        return null; // Retorna 0 si la lista está vacía
    }
    
    for (Usuario user : listaUsuarios) {
        if (user.getId().equals(id) && user.getPin().equals(pin)) {
            return user;
        }
    }
    
    return null; // Retorna 0 si no se encuentra el ID
    }

    /**
     *
     * @param id
     * @param pin
     * @return
     */
    public static Inspector validarInspectorPorIdYPin2(String id, String pin) {
    if (listaInspectores.isEmpty()) {
        return null; // Retorna 0 si la lista está vacía
    }
    
    for (Inspector inspectores : listaInspectores) {
        if (inspectores.getId().equals(id) && java.util.Objects.equals(inspectores.getPin(), pin)) {
            return inspectores;
        }
    }
    
    return null; // Retorna 0 si no se encuentra el ID
    }
    
    /**
     *
     * @param id
     * @param pin
     * @return
     */
    public static Usuario validarUsuarioPorIdYPin3(String id, String pin) {
    if (listaUsuarios.isEmpty()) {
        return null;
    }
    
    for (Usuario user : listaUsuarios) {
        if (user.getId().equals(id)) {
            if (user.getPin().equals(pin)) {
                return user;
            }
        }
    }
    return null;
    }
    
    /**
     *
     */
    public static void guardarListaEnArchivo1() {
        try (FileOutputStream fileOut = new FileOutputStream("Administradores.txt");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(listaAdmins);
            System.out.println("Lista de espacios guardada en espacios.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public static void guardarListaEnArchivo2() {
        try (FileOutputStream fileOut = new FileOutputStream("Usuarios.txt");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(listaUsuarios);
            System.out.println("Lista de espacios guardada en espacios.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     *
     */
    public static void guardarListaEnArchivo3() {
        try (FileOutputStream fileOut = new FileOutputStream("Inspectores.txt");
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {
            out.writeObject(listaInspectores);
            System.out.println("Lista de espacios guardada en espacios.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
