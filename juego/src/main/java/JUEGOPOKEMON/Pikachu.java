
package JUEGOPOKEMON;

public class Pikachu extends pokemongo implements  Electrico{

    public Pikachu() {
    }

    
    @Override
    protected void atacarPlacaje() {
         System.out.println("hola soy pikachu y este es mi ataque placaje");
    }

    @Override
    protected void atacarArañazo() {
         System.out.println("hola soy pikachu y este es mi ataque arañazo");
    }

    @Override
    protected void atacarMordisco() {
         System.out.println("hola soy pikachu y este es mi ataque mordisco");
    }

    @Override
    public void atacarImpactrueno() {
         System.out.println("hola soy pikachu y este es mi ataque impactrueno");
    }

    @Override
    public void atacarPuñotrueno() {
         System.out.println("hola soy pikachu y este es mi ataque puñotrueno");
    }
    
}
