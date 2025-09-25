package DesignIIAssignment2;

import java.util.ArrayList;
import java.util.Random;

//Github repository: https://github.com/Mildburg/DesignIIAssignment2

/**
 * Application for the HorrorCharacters. Shows polymorphism through inheritance and interfaces.
 * @author - Alex Gessner
 */

public class HorrorCharacterApp {
    public static void main(String[] args) {

        /**
         * Creates new ArrayLists and the different horror character objects.
         * Includes a random object and int to get a random victim for the attack methods.
         */
        ArrayList<HorrorCharacter> Monsters = new ArrayList<>();
        ArrayList<Transformable> transformables = new ArrayList<>();
        Vampire dio = new Vampire();
        Zombie jason = new Zombie();
        Werewolf lupin = new Werewolf();
        Random random = new Random();
        int victimNumber;


        /**
         * Adds the objects to their appropriate Arrays. Sorts by inheritance and interfaces.
         */

        Monsters.add(dio);
        Monsters.add(jason);
        Monsters.add(lupin);
        transformables.add(dio);
        transformables.add(lupin);

        System.out.println("A Vampire, a Werewolf, and a Zombie all walk into a bar..");
        System.out.println("After a few rounds they all get to bragging about their attacks and abilities..");
        System.out.println("The zombie, not so confident then proclaims 'how about we all show each other what" +
                "we can do? How about you go first and then the werewolf and I'll go last.'");

        /**
         * Iterates through the HorrorCharacters in the array having them both attack and flee.
         */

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

        /**
         * Iterates through the characters implementing Transformable and has them Transform.
         * Iterates through the HorrorCharacter Array again displaying the changed methods based on transformations.
         */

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
