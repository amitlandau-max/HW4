package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {

	private final List<Weapon> weapons;

	protected myAbstractBattleship(String name, int commissionYear, float maximalSpeed,
			Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
	}
    
	public List<Weapon> getWeapon() {
		return weapons;
	}

		@Override
	public int getFirePower() {
		int total = super.getFirePower();
		for (Weapon weapon : weapons) {
			total += weapon.getFirePower();
		}
		return total;
	}

		protected int getWeaponsCost() {
		int total = 0;
		for (Weapon weapon : weapons) {
			total += weapon.getAnnualMaintenanceCost();
		}
		return total;
	}

	@Override
	public String toString() {
		return super.toString()
				+ "\n\tWeaponArray=" + getWeapon();
	}

	
}