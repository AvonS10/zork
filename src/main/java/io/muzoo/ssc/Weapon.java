package io.muzoo.ssc;

public class Weapon extends Item {
    private final int damage;
    private final double hitChance;
    private final int hits;

    public Weapon(String name, String description, int damage, double hitChance, int hits){
        super(name, description);
        this.damage = damage;
        this.hitChance = clamp01(hitChance);
        this.hits = Math.max(1, hits);
    }

    public int getDamage(){
        return damage;
    }

    public Weapon(String name, String description, int damage, double hitChance){
        this(name, description, damage, hitChance, 1);
    }

    public Weapon(String name, String description, int damage){
        this(name, description, damage, 1.0, 1);
    }

    public double getHitChance(){
        return hitChance;
    }

    public int getHits(){
        return hits;
    }

    private static double clamp01(double value){
        if (value < 0) return 0;
        if (value > 1) return 1;
        return value;
    }
}
