
package JUEGOPOKEMON;

public class Bulbasur extends pokemongo implements planta{

    public Bulbasur() {
    }

    
    
    @Override
    protected void atacarPlacaje() {
        System.out.println("hola soy Bulbasur y este es mi ataque placaje");
    }

    @Override
    protected void atacarArañazo() {
        System.out.println("hola soy Bulbasur y este es mi ataque arañazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("hola soy Bulbasur y este es mi ataque mordisco");
    }

    @Override
    public void atacarDrenaje() {
        System.out.println("hola soy Bulbasur y este es mi ataque drenaje");

    }

    @Override
    public void atacarParalizar() {
        System.out.println("hola soy Bulbasur y este es mi ataque paralizar");
    }
}