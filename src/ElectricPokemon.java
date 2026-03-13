import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon{

    List<String> attacks = Arrays.asList("Thunder Punch", "Electro Ball", "Thunder", "Volt Tackle");

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, level, hp, food, sound);
    }

    @Override
    public String getType() {
        return "electric";
    }

    @Override
    List<String> getAttacks() {
        return attacks;
    }

    void damage(Pokemon enemy) {
        int damage;

        switch(enemy.getType().toLowerCase()) {

            case "water":
                damage = 15;
                break;

            case "grass":
                damage = 10;
                break;

            case "fire":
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

    void thunderPunch(Pokemon name, Pokemon enemy){
        attack("Thunder Punch", name, enemy);
    }

    void electroBall(Pokemon name, Pokemon enemy){
        attack("Electro Ball", name, enemy);
    }

    void thunder(Pokemon name, Pokemon enemy){
        attack("Thunder", name, enemy);
    }

    void voltTackle(Pokemon name, Pokemon enemy){
        attack("Volt Tackle", name, enemy);
    }
}
