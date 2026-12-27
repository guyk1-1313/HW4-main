package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public abstract class myBattleship extends mySpaceship {
    
    private List<Weapon> weapons;

    protected myBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
        }
    
    public List<Weapon> getWeapon() {return this.weapons;}

    @Override
    public int getFirePower() {
        int result = BASE_FIRE_POWER;
        for(Weapon w : weapons) {result+=w.getFirePower();}
        return result;
    }
    protected int getWeaponsCost(){
        int result = 0;
        for(Weapon w : weapons) {result+=w.getAnnualMaintenanceCost();}
        return result;
    }

    @Override
    public String toString(){
       String result = super.toString();
       result += "\n" + "\t" + "WeaponArray=[";
       if (this.getWeapon().size()>0) {
        for(Weapon w : this.getWeapon()) {
            result += w.toString() + ", ";
        }
        result = result.substring(0, result.length()-2);
    }
       return result + "]";

    }
}
