
package JUEGOPOKEMON;

public class Squirtlie extends pokemongo implements Agua{

    public Squirtlie() {
    }
    
    
    @Override
    protected void atacarPlacaje() {
        System.out.println("hola soy squirtlie y este es mi ataque placaje");
    }

    @Override
    protected void atacarArañazo() {
        System.out.println("hola soy squirtlie y este es mi ataque arañazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("hola soy squirtlie y este es mi ataque mordisco");
    }

    @Override
    public void atacarHidrobomba() {
        System.out.println("hola soy squirtlie y este es mi ataque hidrobomba");
    }

    @Override
    public void atacarBurbuja() {
        System.out.println("hola soy squirtlie y este es mi ataque burbuja");
    }

    @Override
    public void atacarPistolaAgua() {
        System.out.println("hola soy squirtlie y este es mi ataque pistolaagua");
    }
    
}
