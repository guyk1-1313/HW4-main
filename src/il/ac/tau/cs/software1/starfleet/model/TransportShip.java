package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends mySpaceship {
	private int cargoCapacity;
	private int passengerCapacity;
	private static final int BASE_COST = 3000;
	private static final int CARGO_RATE = 5;
	private static final int PASSENGER_RATE = 3;
	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}

	// The total cost of maintaining the ship for a year.
	// It is computed in a different way for every kind of ship.
	public int getAnnualMaintenanceCost(){return (BASE_COST + CARGO_RATE*cargoCapacity + PASSENGER_RATE*passengerCapacity);}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {return this.cargoCapacity;}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {return this.passengerCapacity;}

	@Override
	public String toString(){
		String result = super.toString();
		result += "\n" + "\t" + "CargoCapacity=" + this.getCargoCapacity();
		result += "\n" + "\t" + "PassengerCapacity=" + this.getPassengerCapacity();
		return result;
	}
}
