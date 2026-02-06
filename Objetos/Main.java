public class Main {
    public static void main (String[] args){
        Pokemon Pikachu = new Pokemon();
        Pikachu.nombre = "Pikachu";
        Pikachu.tipo = "electrico";
        Pikachu.nivel_Ataque = 20;
        Pikachu.ataque = "Impactrueno";

        Pikachu.mostrarInfo();
        Pikachu.mostraraqtaque();

        Pokemon Charmander = new Pokemon();
        Charmander.nombre = "Charmander";
        Charmander.tipo = "fuego";
        Charmander.nivel_Ataque = 25;
        Charmander.ataque = "Ascuas";

        Charmander.mostrarInfo();
        Charmander.mostraraqtaque();


    }
    
}
