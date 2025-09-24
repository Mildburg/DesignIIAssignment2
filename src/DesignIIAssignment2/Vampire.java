package DesignIIAssignment2;

import java.util.ArrayList;

public class Vampire extends HorrorCharacter implements Transformable{
    private boolean transformed;

    public Vampire(){
        vulnerabilities = new ArrayList<>();
        vulnerabilities.add(Vulnerability.SUNLIGHT);
        vulnerabilities.add(Vulnerability.HOLY_WATER);
        setName("Dio");
        setHealth(200);
        transformed = false;
    }

    @Override
    public void attack(HorrorCharacter victim){
        if (transformed){
            System.out.println(getName() + " throws knives at " + victim.getName() + "!");
        }
        else {
            System.out.println(getName() + " bites " + victim.getName() + "!");
        }
    }
    @Override
    public void transform(){
        System.out.println(getName() + " calls out his stand!");
        transformed = true;
    }

    @Override
    public void flee(){
        if(transformed){
            System.out.println(getName() + " uses time stop to teleport away!");
        }
        else{
            System.out.println(getName() + " uses his speed to run away!");
        }

    }
    public boolean getTransformed() {
        return transformed;
    }

    public void setTransformed(boolean transformed) {
        this.transformed = transformed;
    }
}//end class
