package io.muzoo.ssc;

public class Monster implements Named {
    private final String name;
    private final int hpMax;
    private int hp;
    private final int attackPower;

    public Monster(String name, int hpMax, int attackPower){
        this.name = name;
        this.hpMax = hpMax;
        this.hp = hpMax;
        this.attackPower = attackPower;
    }

    @Override public String getName() {return name;}
    public int getHp() {return hp;}
    public int getHpMax() {return hpMax;}
    public int getAttackPower() {return attackPower;}
    public boolean isAlive() {return hp > 0;}

    public void takeDamage(int amount){
        if (amount < 0) amount = 0;
        hp -= amount;
        if (hp < 0) hp = 0;
    }

}
