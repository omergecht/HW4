package il.ac.tau.cs.software1.starfleet.model;


import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.HashSet;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		List<Spaceship> sortedShips = new ArrayList<>(fleet);
		Collections.sort(sortedShips, new compByFirePowerAndCommissionYear()); // sorting the ships according to the comparator we wrote
		return sortedShips.stream().map(Spaceship::toString).toList(); // turning the list of ships into a list of their string representations
	}

	/**
	 * A comparator that compares two ships based on their fire power, commission year, and name
	 */
	public static class compByFirePowerAndCommissionYear implements Comparator<Spaceship> { 
		public int compare(Spaceship s1, Spaceship s2) {
			if (s1.getFirePower() != s2.getFirePower()) { // compare by fire power and commision year in descending order
				return Integer.compare(s2.getFirePower(), s1.getFirePower());
			} else if (s1.getCommissionYear() != s2.getCommissionYear()) {
				return Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
			} else {
				return s1.getName().compareTo(s2.getName()); // compare by name in ascending order
			}
		}
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map <String, Integer> instanceCountMap = new HashMap<>();
		for (Spaceship ship : fleet) { // for each ship in the fleet, we get its class name and increment the count in the map
			String className = ship.getClass().getSimpleName();
			instanceCountMap.put(className, instanceCountMap.getOrDefault(className, 0) + 1);
			}
		return instanceCountMap;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int totalCost = 0;
		for (Spaceship ship : fleet) {
			totalCost += ship.getAnnualMaintenanceCost();
		}
		return totalCost;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> weaponNames = new HashSet<>();
		for (Spaceship ship : fleet) {
			if (ship instanceof myAbstractBattleShip) { // if the ship is a battleship, we get its weapons and add their names to the set
				myAbstractBattleShip battleShip = (myAbstractBattleShip) ship;
				for (Weapon weapon : battleShip.getWeapon()) {
					weaponNames.add(weapon.getName());
				}
			}
		}
		return weaponNames;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> highestRankingOfficersMap = new HashMap<>();
		for (Spaceship ship : fleet) { // for each ship in the fleet, we find the highest ranking officer, if it exists, and add it to the map
			Officer highestRankingOfficer = null;
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					Officer officer = (Officer) crewMember;
					if (highestRankingOfficer == null || officer.getRank().compareTo(highestRankingOfficer.getRank()) > 0) {
						highestRankingOfficer = officer;
					}
				}
			}
			if (highestRankingOfficer != null) {
				highestRankingOfficersMap.put(highestRankingOfficer, ship);
			}
		}
		return highestRankingOfficersMap;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> rankCountMap = new HashMap<>();
		for (Spaceship ship : fleet) { // first we add all the ranks of officers in the fleet to the map, counting their occurrences
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					OfficerRank rank = ((Officer) crewMember).getRank();
					rankCountMap.put(rank, rankCountMap.getOrDefault(rank, 0) + 1);
				}
			}
		}
		List<Map.Entry<OfficerRank, Integer>> sortedEntries = new ArrayList<>(rankCountMap.entrySet());
		sortedEntries.sort((e1, e2) -> {
			int countComparison = e1.getValue().compareTo(e2.getValue()); // first try to sort by the number of occurrences
			if (countComparison != 0) {
				return countComparison;
			}
			return e1.getKey().compareTo(e2.getKey()); // if the number of occurrences is the same, sort by rank
		}); 
		return sortedEntries;
	}

}
