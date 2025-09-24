package DesignIIAssignment2;

import java.util.ArrayList;
import java.util.Random;

//Github repository:

public class HorrorCharacterApp {
    public static void main(String[] args) {
        ArrayList<HorrorCharacter> Monsters = new ArrayList<>();
        ArrayList<Transformable> transformables = new ArrayList<>();
        Vampire dio = new Vampire();
        Zombie jason = new Zombie();
        Werewolf lupin = new Werewolf();
        Random random = new Random();
        int victimNumber = -1;


        Monsters.add(dio);
        Monsters.add(jason);
        Monsters.add(lupin);
        transformables.add(dio);
        transformables.add(lupin);

        System.out.println("A Vampire, a Werewolf, and a Zombie all walk into a bar..");
        System.out.println("After a few rounds they all get to bragging about their attacks and abilities..");
        System.out.println("The zombie, not so confident then proclaims 'how about we all show each other what" +
                "we can do? How about you go first and then the werewolf and I'll go last.'");

        for(HorrorCharacter h : Monsters){
            victimNumber = random.nextInt(Monsters.size());
            if(victimNumber == Monsters.indexOf(h)) {
                while (victimNumber == Monsters.indexOf(h))
                    victimNumber = random.nextInt(Monsters.size());
            }
            h.attack(Monsters.get(victimNumber));
            h.flee();
        }

        System.out.println("Lupin, clearly pissed off because of Dio's incredible speed attempts a transformation!");
        System.out.println("Everyone's in the fight now!");

        for (Transformable t : transformables){
            t.transform();
        }

        for(HorrorCharacter h : Monsters){
            victimNumber = random.nextInt(Monsters.size());
            if(victimNumber == Monsters.indexOf(h)) {
                while (victimNumber == Monsters.indexOf(h))
                    victimNumber = random.nextInt(Monsters.size());
            }
            h.attack(Monsters.get(victimNumber));
            h.flee();
        }

    }
}
