package com.example.computerandfishstore.computer.parts;

import com.example.computerandfishstore.computer.classes.ComputerPart;
import com.example.computerandfishstore.computer.classes.Resolution;
import javafx.scene.image.Image;

import java.util.List;

/**
 * Typed class for Monitors.
 */
public class Monitor extends ComputerPart {

	private static final Image IMAGE = getImage("MONITOR.png");

	private final int screenWidth;
	private final int screenLength;
	private final Resolution resolution;

	/**
	 * Constructs a new Monitor.
	 * @param name The name of this Monitor.
	 * @param price The price of this Monitor.
	 * @param screenWidth The screen width of this Monitor.
	 * @param screenLength The screen length of this Monitor.
	 * @param resolution The resolution this Monitor displays.
	 */
	public Monitor(String name, double price, int screenWidth, int screenLength, Resolution resolution) {
		super(name, price);
		this.screenWidth = screenWidth;
		this.screenLength = screenLength;
		this.resolution = resolution;
	}

	/**
	 * @return The screen width of this Monitor.
	 */
	public int getScreenWidth() {
		return screenWidth;
	}

	/**
	 * @return The screen length of this Monitor.
	 */
	public int getScreenLength() {
		return screenLength;
	}

	/**
	 * @return The resolution this Monitor displays.
	 */
	public Resolution getResolution() {
		return resolution;
	}

	@Override
	public Image getImage() {
		return IMAGE;
	}

	@Override
	public List<String> getProperties() {
		return List.of(
			"Width: " + screenWidth,
			"Length: " + screenLength,
			"Resolution: " + resolution
		);
	}

	@Override
	public String toString() {
		return String.format(
			"%s%n%-20s%d%n%-20s%d%n%-20s%s",
			super.toString(),
			"Width: ", screenWidth,
			"Length: ", screenLength,
			"Resolution: ", resolution
		);
	}

}
