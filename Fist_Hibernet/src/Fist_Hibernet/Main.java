package Fist_Hibernet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // Crear SessionFactory usando configuración XML
        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // Abrir sesión
        Session session = factory.openSession();
        System.out.println("¡Conexión exitosa con la base de datos!");

        try {
           
        	// crear roles 
        	
//        	session.beginTransaction();

        //	Rol rolVendedor = new Rol();
        //rolVendedor.setNombreRol("Vendedor");

        	//Rol rolAuxiliar = new Rol();
        	//	rolAuxiliar.setNombreRol("Auxiliar");

        	// 	Rol rolGerente = new Rol();
        	//  	rolGerente.setNombreRol("Gerente");

        	//	Rol rolCliente = new Rol();
        	// 	rolCliente.setNombreRol("Cliente");

        	// 	session.save(rolVendedor);
        	// 	session.save(rolAuxiliar);
        	// 	session.save(rolGerente);
        	//session.save(rolCliente);

        	session.getTransaction().commit();

        	
        	// Consulta para obtener todos los usuarios
            List<Usuario> usuarios = session.createQuery("from Usuario", Usuario.class).list();
            
        
            // Imprime datos de cada usuario
            for (Usuario u : usuarios) {
                System.out.println("ID: " + u.getIdUsuario() + ", Nombre: " + u.getNombre()
                    + ", Correo: " + u.getCorreo());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            
        	// Consulta para obtener todos los roles
        	List<Rol> roles = session.createQuery("from Rol", Rol.class).list();

        	// Imprime datos de cada rol
        	for (Rol r : roles) {
        	    System.out.println("ID: " + r.getIdRol() + ", Nombre del rol: " + r.getNombreRol());
        	}      	
        	
        	// Cerrar sesión y factory
            session.close();
            factory.close();
        }
    }
}

   
