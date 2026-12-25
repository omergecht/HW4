package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A colonial viper: a fast battleship whose crew members are all human.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class ColonialViper extends myAbstractBattleShip {
	static final int BASE_MAINTENANCE_COST = 4000; // The base annual maintenance cost of a transport ship


	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int weaponPrice = 0;
		for (Weapon weapon : weapons) {
			weaponPrice += weapon.getAnnualMaintenanceCost();
		}
		return BASE_MAINTENANCE_COST + weaponPrice + 500*((int) getMaximalSpeed()) + 500*crewMembers.size();
	}
}
