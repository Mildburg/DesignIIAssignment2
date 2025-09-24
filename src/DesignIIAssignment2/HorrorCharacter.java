package DesignIIAssignment2;

import java.util.ArrayList;

public abstract class HorrorCharacter {
    public ArrayList<Vulnerability> vulnerabilities;
    private String name;
    private int health;

    void attack(HorrorCharacter victim){}

    void flee(){}

    public ArrayList<Vulnerability> getVulnerabilities() {
        return vulnerabilities;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(!(name.isEmpty()))
            this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if(health > 0)
            this.health = health;
    }
}//end class
