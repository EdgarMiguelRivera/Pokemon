//atributos
public class Pokemon{
    String nombre;
    String tipo;
    int nivel_Ataque;
    String ataque;

    //metodo
    void mostrarInfo(){
        System.out.println("El nombe es: "+nombre);
        System.out.println("El tipo es: "+tipo);
        System.out.println("El nivel de ataque es: "+nivel_Ataque);
    }

    void mostraraqtaque(){
        System.out.println(" "+nombre+" usa el ataque : "+ataque);
    }
    
}