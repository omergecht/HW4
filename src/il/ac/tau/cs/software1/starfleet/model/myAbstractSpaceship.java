package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    protected String name;
    protected int commissionYear;
    protected float maximalSpeed;
    static final int BASE_FIRE_POWER = 10;
    protected Set<? extends CrewMember> crewMembers;

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCommissionYear() {
        return commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    @Override
    public int getFirePower() {
        return BASE_FIRE_POWER;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    } 

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        myAbstractSpaceship that = (myAbstractSpaceship) obj;
        return name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    public String toString() {
        return this.getClass().getSimpleName() + "\n\tName=" + name + "\n\tCommissionYear=" + commissionYear + "\n\tMaximalSpeed=" + maximalSpeed
         + "\n\tFirePower=" + getFirePower() + "\n\tCrewMembers=" + crewMembers.size() + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
