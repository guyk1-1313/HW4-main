package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.Objects;


public abstract class mySpaceship implements Spaceship {
    private final String name;
    private final int commissionYear;
    private final float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    protected static final int BASE_FIRE_POWER = 10;

    protected mySpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    // The name of the ship. It is unique: no two ships have the same name
	public String getName(){return this.name;}

	// The year in which the ship was commissioned, in Earth years (for example, 2371)
	public int getCommissionYear(){return this.commissionYear;}

	// The maximal speed of the ship, between 0 and 10
	public float getMaximalSpeed(){return this.maximalSpeed;}

	// The fire power of the ship: every ship has a built-in fire power of 10,
	// and a battleship also has the fire power of the weapons that are installed on it
	public int getFirePower(){return BASE_FIRE_POWER;}

	// The crew members of the ship
	public Set<? extends CrewMember> getCrewMembers(){return this.crewMembers;}

    @Override //equals
    public boolean equals(Object ship) {
        if (!(ship instanceof Spaceship)) {return false;}
        Spaceship Ship = (Spaceship) ship;
        return Objects.equals(this.getName(), Ship.getName());
    }

    @Override //hashCode
    public int hashCode() {return Objects.hashCode(this.getName());}

    public String toString() {
        String class_name = this.getClass().getSimpleName();
        String result = class_name;
        result += "\n" + "\t" + "Name=" + this.getName();
        result += "\n" + "\t" + "CommissionYear=" + this.getCommissionYear();
        result += "\n" + "\t" + "MaximalSpeed=" + this.getMaximalSpeed();
        result += "\n" + "\t" + "FirePower=" + this.getFirePower();
        result += "\n" + "\t" + "CrewMembers=" + this.getCrewMembers().size();
        result += "\n" + "\t" + "AnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
        return result;


    }
}
