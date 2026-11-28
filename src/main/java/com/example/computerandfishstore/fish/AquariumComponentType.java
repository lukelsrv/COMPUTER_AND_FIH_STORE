package com.example.computerandfishstore.fish;

import com.example.computerandfishstore.classes.Buildable.ComponentType;

/**
 * Component types that make up an Aquarium.
 */
public enum AquariumComponentType implements ComponentType<Aquarium> {

	TANK("Fish Tank", FishTank.class, 1, 1),
	TANK_WATER("Water", TankWater.class, 1, 1),
	FISH("Fish", Fish.class, 0, 1000);

	private final String display;
	private final Class<? extends AquariumComponent> componentClass;
	private final int minimum;
	private final int maximum;

	/**
	 * Constructs a new AquariumComponentType.
	 * @param componentClass The class of the AquariumComponent associated with this AquariumComponentType.
	 * @param minimum The minimum amount of AquariumComponents for this AquariumComponentType requires to have to build an Aquarium.
	 * @param maximum The maximum amount of AquariumComponents for this AquariumComponentType requires to have to build an Aquarium.
	 */
	AquariumComponentType(String display, Class<? extends AquariumComponent> componentClass, int minimum, int maximum) {
		this.display = display;
		this.componentClass = componentClass;
		this.minimum = minimum;
		this.maximum = maximum;
	}

	@Override
	public Class<? extends AquariumComponent> getComponentClass() {
		return componentClass;
	}

	@Override
	public int getMinimum() {
		return minimum;
	}

	@Override
	public int getMaximum() {
		return maximum;
	}

	@Override
	public String getDisplay() {
		return display;
	}

	@Override
	public String toString() {
		return String.format(
			"%-20s%s%n%-20s%s%n%-20s%s%n%-20s%s",
			"Display: ", display,
			"Component Class: ", componentClass.getSimpleName(),
			"Minimum: ", minimum,
			"Maximum: ", maximum
		);
	}

}
