package il.ac.tau.cs.software1.starfleet.model;
import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleShip extends myAbstractSpaceship {
    protected List<Weapon> weapons;

    public myAbstractBattleShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapons() {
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
    
    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + weapons.toString();
    }
}
