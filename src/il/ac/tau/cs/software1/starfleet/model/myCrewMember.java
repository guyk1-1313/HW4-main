package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myCrewMember implements CrewMember {

    private final String name;
    private int yearsInService;
    private int age;

    protected myCrewMember(int age, int yearsInService, String name) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    @Override // The name of the crew member. It is unique: no two crew members have the same name
	public String getName() {return this.name;}

	@Override // The age of the crew member, in Earth years
	public int getAge() {return this.age;}

	@Override // The number of years that the crew member has served in the fleet, in Earth years
	public int getYearsInService() {return this.yearsInService;}
    
    @Override //creating a new equals for crew members only
    public boolean equals(Object member) {
        if (!(member instanceof myCrewMember)) {return false;}
        myCrewMember Member = (myCrewMember) member;
        return Objects.equals(this.name, Member.name);
    }

    @Override //creating a new hash() for crew members
    public int hashCode() {return Objects.hashCode(this.name);}
}
