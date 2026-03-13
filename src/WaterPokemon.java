import java.util.Arrays;
import java.util.List;

public class WaterPokemon extends Pokemon{

    List<String> attacks = Arrays.asList("surf", "Hydro Pump", "Hydro Canon", "Rain Dance");

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    @Override
    public String getType() {
        return "water";
    }

    @Override
    List<String> getAttacks() {
        return attacks;
    }

    void damage(Pokemon enemy) {
        int damage;

        switch(enemy.getType().toLowerCase()) {

            case "fire":
                damage = 15;
                break;

            case "electric":
                damage = 10;
                break;

            case "grass":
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

    void surf(Pokemon name, Pokemon enemy){
        attack("Surf", name, enemy);
    }

    void hydroPump(Pokemon name, Pokemon enemy){
        attack("Hydro Pump", name, enemy);
    }

    void hydroCanon(Pokemon name, Pokemon enemy){
        attack("Hydro Canon", name, enemy);
    }

    void rainDance(Pokemon name, Pokemon enemy){
        attack("rainDance", name, enemy);
    }


}
