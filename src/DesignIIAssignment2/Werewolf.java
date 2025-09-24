package DesignIIAssignment2;

import java.util.ArrayList;

public class Werewolf extends HorrorCharacter implements Transformable {
    private boolean transformed;

    public Werewolf(){
        vulnerabilities = new ArrayList<>();
        vulnerabilities.add(Vulnerability.SILVER);
        vulnerabilities.add(Vulnerability.SUNLIGHT);
        setName("Remus Lupin");
        setHealth(100);
        transformed = false;
    }

    public boolean getTransformed() {
        return transformed;
    }

    public void setTransformed(boolean transformed) {
        this.transformed = transformed;
    }

    @Override
    public void attack(HorrorCharacter victim){
        if(transformed){
            System.out.println(getName() + " lunges and bites at " + victim.getName() + "!");
        }
        else{
            System.out.println(getName() + " pulls out his wand and casts a spell throwing " + victim.getName());
        }
    }

    @Override
    public void transform(){
        System.out.println(getName() + " turns into a large werewolf!");
        transformed = true;
    }

    @Override
    public void flee(){
        if(transformed)
            System.out.println(getName() + " howls and sprints back into the dense forest!");
        else
            System.out.println(getName() + " panics and runs back into the darkness.");
    }
}//end class
