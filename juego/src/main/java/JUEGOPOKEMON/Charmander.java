
package JUEGOPOKEMON;

public abstract class Charmander extends pokemongo implements Fuego{

    public Charmander() {
    }

    
    @Override
    protected void atacarPlacaje() {
        System.out.println("hola soy charmander y este es mi ataque placaje");
    }

    @Override
    protected void atacarArañazo() {
        System.out.println("hola soy charmander y este es mi ataque arañazo");
    }

    @Override
    protected void atacarMordisco() {
        System.out.println("hola soy charmander y este es mi ataque mordisco");
    }

    @Override
    public void atacarPuñofuego() {
        System.out.println("hola soy charmander y este es mi ataque puñofuego");
    }

    @Override
    public void atacarLanzallamas() {
        System.out.println("hola soy charmander y este es mi ataque lanzallamas");
    }

    @Override
    public void atacarAscuas() {
        System.out.println("hola soy charmander y este es mi ataque ascuas");
    }
    
}
