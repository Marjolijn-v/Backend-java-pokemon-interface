import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;


public class FirePokemon extends Pokemon {

    List<String> attacks = Arrays.asList("Inferno", "Pyro Ball", "Fire Lash", "Flame Thrower" );

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);

    }

    @Override
    List<String> getAttacks() {
        return attacks;
    }

    @Override
    public String getType() {
        return "fire";
    }

    void damage(Pokemon enemy) {
        int damage;

        switch(enemy.getType().toLowerCase()) {

            case "grass":
                damage = 15;
                break;

            case "water":
                damage = 10;
                break;

            case "electric":
                damage = 5;
                break;

            default:
                damage = 2;
        }

        enemy.setHp(enemy.getHp() - damage);
        IO.println(enemy.getName() + " loses " + damage + " hp.");
    }

    void attack(String attackName, Pokemon name, Pokemon enemy){
        IO.println(name.getName() + " attacks " + enemy.getName() + " with " + attackName);
        damage(enemy);
        IO.println(enemy.getName() + " has " + enemy.getHp() + " left.");
    }


    void inferno(Pokemon name, Pokemon enemy){
       attack("Inferno", name, enemy);
    }

    void pyroBall(Pokemon name, Pokemon enemy){
        attack("Pyro Ball", name, enemy);
    }

    void fireLash(Pokemon name, Pokemon enemy){
        attack("Fire Lash", name, enemy);
    }

    void flameThrower(Pokemon name, Pokemon enemy){
       attack("Flame Thrower", name, enemy);
    }

}
