package io.muzoo.ssc;

public class Item implements Named{
    private final String name;
    private final String description;

    public Item(String name, String description){
        this.name = name;
        this.description = description;
    }

    @Override public String getName() {return name;}
    public String getDescription() {return description;}

}
