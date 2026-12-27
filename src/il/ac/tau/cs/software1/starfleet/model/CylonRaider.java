package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CylonRaider extends myBattleship {

	private static final int BASE_COST = 3500;
	private static final int CREW_RATE = 500;
	private static final int ENGINES_RATE = 1200;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		int engines_cost = (int) (ENGINES_RATE*getMaximalSpeed());
		int crew_cost = CREW_RATE*(this.getCrewMembers().size());
		return (BASE_COST + engines_cost + crew_cost + this.getWeaponsCost());
	}


	
}
