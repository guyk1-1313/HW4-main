package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;



public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		Comparator<Spaceship> compare = new Comparator<Spaceship>() {
			public int compare(Spaceship a, Spaceship b) {
				int res = Integer.compare(a.getFirePower(), b.getFirePower());
				if (res==0) {
					int res2 = Integer.compare(a.getCommissionYear(), b.getCommissionYear());
					if (res2==0) {
						return a.getName().compareTo(b.getName());
					}
					return -res2;
				}
				return -res;
			}
		};
		List<Spaceship> lst = new ArrayList<Spaceship>(fleet);
		lst.sort(compare);
		List<String> result = new ArrayList<>();
		for(Spaceship ship : lst) {result.add(ship.toString());}
		return result;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String,Integer> result = new HashMap<>();
		for(Spaceship ship : fleet) {
			String class_name = ship.getClass().getSimpleName();
			int i = result.getOrDefault(class_name, 0);
			result.put(class_name, i+1);
		}
		return result;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int res = 0;
		for(Spaceship ship : fleet) {res += ship.getAnnualMaintenanceCost();}
		return res;
	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> result = new HashSet<String>();
		for(Spaceship ship : fleet){
			if (ship instanceof myBattleship) {
				myBattleship Bship = (myBattleship) ship;
				for (Weapon w : Bship.getWeapon()) {
					result.add(w.getName());
				}
			}
		}
		return result;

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
		float sumOfAges = 0f;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> result = new HashMap<>();
		Comparator<Officer> c = new Comparator<>() {
				public int compare(Officer katzin1, Officer katzin2) {
					return katzin1.getRank().compareTo(katzin2.getRank());
				}
		};
		for(Spaceship ship : fleet) {
			List<Officer> ktzinim = new ArrayList<>();
			for (CrewMember w : ship.getCrewMembers()) {
				if(w instanceof Officer) {ktzinim.add((Officer) w);}
			}
			ktzinim.sort(c);
			if (ktzinim.size()>0) {result.put(ktzinim.get(ktzinim.size()-1), ship);}
		}
		return result;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank,Integer> map = new HashMap<>();
		for(Spaceship ship : fleet){
			for(CrewMember c : ship.getCrewMembers()){
				if(c instanceof Officer){
					Officer officerC = (Officer) c;
					int i = map.getOrDefault(officerC.getRank(), 0);
					map.put(officerC.getRank(), i+1);
				}
			}
		}
		List<Map.Entry<OfficerRank,Integer>> lst = new ArrayList<>(); 
		for(Map.Entry<OfficerRank,Integer> entry : map.entrySet()){lst.add(entry);}

		Comparator<Map.Entry<OfficerRank,Integer>> c = new Comparator<>() {
			public int compare(Map.Entry<OfficerRank,Integer> a,Map.Entry<OfficerRank,Integer> b ){
				int res = Integer.compare(a.getValue(), b.getValue());
				if (res==0){
					int res1 = a.getKey().compareTo(b.getKey());
					return res1;
				}
				return res;
			}
		};

		lst.sort(c);
		return lst;
	}

}
