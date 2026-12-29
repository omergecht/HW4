package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Fighter extends myAbstractBattleShip {
	static final int BASE_MAINTENANCE_COST = 2500; // The base annual maintenance cost of a transport ship

	// You may change the type of the parameter crewMembers to Set<? extends CrewMember>
	public Fighter(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int weaponPrice = 0;
		for (Weapon weapon : weapons) {
			weaponPrice += weapon.getAnnualMaintenanceCost();
		}
		return BASE_MAINTENANCE_COST + weaponPrice + (int)(1000*getMaximalSpeed());
	}
}
