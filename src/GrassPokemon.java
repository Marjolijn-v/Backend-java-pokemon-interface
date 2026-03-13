import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon{

    List<String> attacks = Arrays.asList("Leaf Storm", "Solar Beam", "Leech Seed", "Leaf Blade");

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    @Override
    public String getType() {
        return "grass";
    }

    @Override
    List<String> getAttacks() {
        return attacks;
    }

    void damage(Pokemon enemy) {
        int damage;

        switch(enemy.getType().toLowerCase()) {

            case "electric":
                damage = 15;
                break;

            case "fire":
                damage = 10;
                break;

            case "water":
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

    public void leafStorm(Pokemon name, Pokemon enemy){
        attack("Leaf Storm", name, enemy);
    }

    public void solarBeam(Pokemon name, Pokemon enemy){
        attack("Solar Beam", name, enemy);
    }

    public void leechSeed(Pokemon name, Pokemon enemy){
        attack("Leech Seed", name, enemy);
    }

    public void leafBlade(Pokemon name, Pokemon enemy){
        attack("Leaf Blade", name, enemy);
    }

}
