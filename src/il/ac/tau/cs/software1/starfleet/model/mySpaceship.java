package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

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




    
}
