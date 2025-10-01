public class Cliente {

    //Propiedades
    private int id;
    private String nombre;
    private int edad;

    //Constructor
    public Cliente(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    //Getters
    public int getId() { return id; }

    public  String getNombre() { return nombre;}

    public int getEdad() { return edad; }

    //Sobrescribir toString para imprimir bien el objeto
    @Override
    public String toString() { return "Cliente{id=" + id + ", nombre='" + nombre + "', edad=" + edad + "}"; }

}
