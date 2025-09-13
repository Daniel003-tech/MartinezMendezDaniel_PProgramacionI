public class Perro extends Animal { //Clase de tipo objeto
    
    //Atributos, variables de clase o campos de instancia
    private String ladrido = "Woof";
    private double peso;

    public Perro(String nombre, String raza, double peso, String color){ //Primer metodo constructor
        super(nombre, raza, color);
        this.peso = peso;
    }

    public Perro(String nombre, String raza, String color){ //Segundo metodo constructor
        super(nombre, raza, color);
    }

    //Metodo getter para peso
    public double getPeso(){
        return peso;
    }

    //Metodo setter para peso
    public void setPeso(double peso){
        this.peso = peso;
    }

    //Metodo funcional
    public void Ladrar(){
        System.out.println(ladrido);
    }
 // Crear calse controlador y sobrecarga de metodos

 //Metodo funcional sobrecargado
    public void Ladrar(String ladrido){
        System.out.println(ladrido);
    }

}
