package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;

public abstract class myBattleShip extends myAbstractSpaceship {
    protected Set<Weapon> weapons;

    public myBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, Set<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public Set<Weapon> getWeapons() {
        return weapons;
    }

    @Override
    public int getFirePower() {
        int totalFirePower = BASE_FIRE_POWER;
        for (Weapon weapon : weapons) {
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }
    
}
