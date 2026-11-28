package com.example.computerandfishstore.computer.classes;

import com.example.computerandfishstore.classes.Buildable.ComponentType;
import com.example.computerandfishstore.computer.components.*;
import com.example.computerandfishstore.computer.parts.Rig;

/**
 * Component types that make up a Rig.
 */
public enum RigComponentType implements ComponentType<Rig> {

	MOTHERBOARD("Motherboard", Motherboard.class, 1),
	CPU("CPU", CPU.class, 1),
	RAM("RAM", RAM.class, 1, 4),
	GPU("GPU", GPU.class, 1),
	STORAGE("Storage", Storage.class, 1, 10),
	CPU_COOLER("CPU Cooler", CPUCooler.class, 1),
	POWER_SUPPLY("Power Supply", PowerSupply.class, 1);

	private final String display;
	private final Class<? extends RigComponent> componentClass;
	private final int minimum;
	private final int maximum;

	/**
	 * Constructs a new RigComponentType.
	 * @param componentClass The class of the RigComponent associated with this RigComponentType.
	 * @param amount The amount of RigComponents for this RigComponentType requires to have to build a Rig.
	 */
	RigComponentType(String display, Class<? extends RigComponent> componentClass, int amount) {
		this(display, componentClass, amount, amount);
	}

	/**
	 * Constructs a new RigComponentType.
	 * @param componentClass The class of the RigComponent associated with this RigComponentType.
	 * @param minimum The minimum amount of RigComponents for this RigComponentType requires to have to build a Rig.
	 * @param maximum The maximum amount of RigComponents for this RigComponentType requires to have to build a Rig.
	 */
	RigComponentType(String display, Class<? extends RigComponent> componentClass, int minimum, int maximum) {
		this.display = display;
		this.componentClass = componentClass;
		this.minimum = minimum;
		this.maximum = maximum;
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
	public Class<? extends RigComponent> getComponentClass() {
		return componentClass;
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
