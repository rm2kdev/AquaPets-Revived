package com.bionicpanda.aquapets.game;

import java.util.ArrayList;

public class FishDefinition implements Cloneable, Comparable<FishDefinition> {

    public String id;
    public String name;
    public String category;
    public String graphicPath;
    public String iconName;
    public float maxSpeed;
    public float acceleration;
    public int parallaxLayer;
    public boolean isStationary;
    public float tankZonePreferred;
    public boolean prefersUpperTankZone;
    public float tankZoneElasticity;
    public String description;
    public String avoidFishId;
    public String harassFishId;
    public String rarity;
    public int displaySize;
    public boolean isNew = false;
    public int flockSize = 0;
    public ArrayList<String> acceptedFoodIds = new ArrayList<>();
    public ArrayList<String> schoolMateIds = new ArrayList<>();

    public int a() {
        return getRarityBaseValue();
    }

    public int getRarityBaseValue() {
        if (this.rarity.equalsIgnoreCase("common")) return 1;
        if (this.rarity.equalsIgnoreCase("uncommon")) return 5;
        if (this.rarity.equalsIgnoreCase("rare")) return 25;
        if (this.rarity.equalsIgnoreCase("gift")) return 0;
        return 75;
    }

    @Override
    public int compareTo(FishDefinition other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    public FishDefinition clone() {
        FishDefinition copy = new FishDefinition();
        copy.id = this.id;
        copy.name = this.name;
        copy.category = this.category;
        copy.graphicPath = this.graphicPath;
        copy.iconName = this.iconName;
        copy.maxSpeed = this.maxSpeed;
        copy.acceleration = this.acceleration;
        copy.parallaxLayer = this.parallaxLayer;
        copy.isStationary = this.isStationary;
        copy.tankZonePreferred = this.tankZonePreferred;
        copy.prefersUpperTankZone = this.prefersUpperTankZone;
        copy.tankZoneElasticity = this.tankZoneElasticity;
        copy.description = this.description;
        copy.flockSize = 0;
        copy.avoidFishId = this.avoidFishId;
        copy.harassFishId = this.harassFishId;
        copy.rarity = this.rarity;
        copy.displaySize = this.displaySize;
        copy.acceptedFoodIds = new ArrayList<>(this.acceptedFoodIds);
        copy.schoolMateIds = new ArrayList<>(this.schoolMateIds);
        copy.isNew = this.isNew;
        return copy;
    }
}
