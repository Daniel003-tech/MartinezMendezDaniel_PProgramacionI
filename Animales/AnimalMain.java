public class AnimalMain{
    public static void main(String[] args){
    
        Perro perro1 = new Perro("Simba", "Pitbull", 61, "Negro");

        Perro perro2 = new Perro("Mufasa", "Pastor Aleman", "Cafe");

        Pez pez1 = new Pez("Nemo", "Pez Payaso", "Salada", "Naranja");
    

    //Campos de instancia
    System.out.println("Nombre de Perro 1: " + perro1.getNombre());
    System.out.println("Raza de Perro 1: " + perro1.getRaza());
    System.out.print("Ladrido: ");
    perro1.Ladrar("grrrr");
    System.out.println("Peso de Perro 1: " + perro1.getPeso() + "\n");

    //Perro 2
    System.out.println("Nombre de Perro 2: " + perro2.getNombre());
    System.out.println("Raza de Perro 2: " + perro2.getRaza());
    System.out.print("Ladrido: ");
    perro2.Ladrar();
    perro2.setPeso(56);
    System.out.println("Peso de Perro 2: " + perro2.getPeso() + "\n");

    //Pez 1
    System.out.println("Nombre de Pez 1: " + pez1.getNombre());
    System.out.println("Raza del Pez 1: " + pez1.getRaza());
    System.out.println("Tipo de Agua del Pez 1: " + pez1.getTipoAgua());
    System.out.println("Color del pez: " + pez1.getColor());

    //Superclases Vs Subclases
    //UML Diagrama
    //OBJECT, LA SUPER CLASE DE JAVA
    //ENCAPUSLAMIENTO
    }
}