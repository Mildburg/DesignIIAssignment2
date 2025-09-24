package DesignIIAssignment2;

import java.util.ArrayList;

public class Zombie extends HorrorCharacter{

    public Zombie(){
        vulnerabilities = new ArrayList<>();
        vulnerabilities.add(Vulnerability.FIRE);
        vulnerabilities.add(Vulnerability.HOLY_WATER);
        setName("Jason Voorhees");
        setHealth(150);
    }

    @Override
    public void attack(HorrorCharacter victim){
        System.out.println(getName() + " swipes at " + victim.getName() + " with incredible speed and force!");
    }

    @Override
    public void flee(){
        System.out.println(getName() + " slowly sinks back into the lake from whence he came.");
    }


}//end class
