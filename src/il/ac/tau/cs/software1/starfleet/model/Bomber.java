package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A bomber: a large and heavy battleship, with technicians that maintain its weapons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class Bomber extends myBattleship {

	private static final int BASE_COST = 5000;
	private int technicians;

	public Bomber(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons, int numberOfTechnicians) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.technicians = numberOfTechnicians;
	}

	

	@Override
	public int getAnnualMaintenanceCost() {return (BASE_COST + (this.getWeaponsCost())*(10-this.getNumberOfTechnicians())/10);}

	// The number of technicians on the ship (between 0 and 5)
	public int getNumberOfTechnicians() {return this.technicians;}

	@Override
	public String toString(){
		String res = super.toString();
		res += "\n" + "\t" + "NumberOfTechnicians=" + this.getNumberOfTechnicians();
		return res;
	}
}
