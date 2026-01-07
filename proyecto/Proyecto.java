
package proyecto;


public class Proyecto {

 
    public static void main(String[] args) {
        
        Persona p1 = new Persona();
        
        p1.cedula = "123";
        p1.nombre = "dante";
        p1.apellido = "Redgrove";
        p1.edad = 22;
        p1.estatura = 1.75;
        
        Persona p2 = new Persona();
        p2.cedula = "456";
        p2.nombre = "Vergil";
        p2.apellido = "Sparda";
        p2.edad = 17;
        p2.estatura = 1.80;

        Persona p3 = new Persona();
        p3.cedula = "789";
        p3.nombre = "Nero";
        p3.apellido = "Sparda";
        p3.edad = 19;
        p3.estatura = 1.70;
        
        System.out.println(p1.nombre);
        System.out.println(p2.nombre);
        System.out.println(p3.nombre);
        
    }
    
}
