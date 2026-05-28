package io.muzoo.ssc;

import java.util.*;

public class Player {
    private final String name;
    private final int hpMax;
    private int hp;
    private int attackPower;
    private final List<Item> inventory = new ArrayList<>();

    public Player(String name, int hpMax, int attackPower){
        this.name = name;
        this.hpMax = hpMax;
        this.hp = hpMax;
        this.attackPower = attackPower;
    }

    public String getName(){
        return name;
    }

    public int getHp(){
        return hp;
    }

    public int getHpMax(){
        return hpMax;
    }

    public int getAttackPower(){
        return attackPower;
    }

    public boolean isAlive(){
        return hp > 0;
    }

    public void addItem(Item item) {inventory.add(item);}
    public void removeItem(Item item) {inventory.remove(item);}
    public Optional<Item> findItem(String name){
        return Named.find(inventory, name);
    }

    public List<Item> getInventory() {return Collections.unmodifiableList(inventory);
    }

    public int takeDamage(int amount){
        if (amount < 0) amount = 0;
        int before = hp;
        hp -= amount;
        if (hp < 0) hp = 0;
        return before - hp;
    }

    public void heal(int amount){
        if (amount < 0) amount = 0;
        hp += amount;
        if (hp > hpMax) hp = hpMax;
    }

    public void restoreFull(){
        hp = hpMax;
    }

    public void gainAttackPower(int amount){
        if (amount < 0) amount = 0;
        attackPower += amount;
    }
}
