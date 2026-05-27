package io.muzoo.ssc;

public class Item {
    private final String name;
    private final String description;

    public Item(String name, String description){
        this.name = name;
        this.description = description;
    }

    public String getName() {return name;}
    public String getDescription() {return description;}

    public boolean matches(String query){
        return query != null && name.equalsIgnoreCase(query.trim());
    }
}
