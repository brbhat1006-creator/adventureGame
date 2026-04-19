import java.util.Scanner;
class story
{
    char Choice;
    Scanner S = new Scanner(System.in);
    void main()
    {
        
        System.out.println("You wake up on the floor of an old house. It's dark. The front door is locked. \nYou can hear something moving around inside.");
        System.out.println("Choose your decision... \n A. Pick up the metal rod near the fireplace and walk toward the sound. \n B. Ignore the sound and search the room for a way out \n C. Turn off your phone light and stay very still.");
        Choice = Character.toUpperCase(S.next().charAt(0));

        while(Choice!='A'&&Choice!='B'&&Choice!='C'){
            System.out.print("Invalid option entered... Please enter a valid option");
            Choice = Character.toUpperCase(S.next().charAt(0));
            System.out.println();

        }
        if(Choice=='A')
        {
            ChoiceA();

        }

    }

    void ChoiceA()
    {
        System.out.println("You walk toward the sound \nAt the end of the hall, there's a door. Light flickers under it. The sound stops the moment you get close.");
        System.out.println("Choose your decision \n 1. Kick it open \n 2. Open it slowly and look inside \n 3. Put your ear to the door and listen");
        Choice = Character.toUpperCase(S.next().charAt(0));
        while(Choice!='1'&&Choice!='2'&&Choice!='3'){
            System.out.print("Invalid option entered... Please enter a valid option");
            Choice = Character.toUpperCase(S.next().charAt(0));
            System.out.println();
        }
        System.out.println();
        if(Choice=='1')
        {
            System.out.println("Empty room. But a small wooden chair in the corner is slowly rocking. No wind. No one there.");
            System.out.println("Choose your decision \n 1. Walk up and stop the chair with your hand \n 2. Step back and shut the door");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("You grab the chair. It stops. Then you hear the rocking again — from directly behind you. \nOutcome: You Die...");
            else if(Choice=='2')
                System.out.println("You back away and shut the door. The handle turns from the inside. You run. \nOutcome: You Survive");
        }
        if(Choice=='2')
        {
            System.out.println("You looked inside \nSomeone is sitting in the corner, facing the wall. Still. But you can hear them breathing.");
            System.out.println("Choose your decision \n 1. Say something to them \n 2. Quietly back out and run");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("You speak to the figure. It slowly turns around. It has your face. \nOutcome: You learn the bitter truth - You died several years ago and you're trapped in a never-ending cycle of waking up and forgetting.");
            else if(Choice=='2')
                System.out.println("ou back out and run for the stairs. You find the front door unlocked. You don't remember it unlocking. \nOutcome: You Escape!");
        }
        if(Choice=='3')
        {
            System.out.println("You listened at the door \nA key slides out from under the door. From the other side. Slowly. Then nothing.");
            System.out.println("Choose your decision \n 1. Take the key and try the front door \n 2. Push the metal rod under the door and wait");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("The key fits the front door. You step outside. You're in the middle of nowhere. It's still dark. You walk anyway. \nOutcome: You Survive");
            else if(Choice=='2')
                System.out.println("Something grabs the rod from the other side and pulls it through. Then slides it back — bent in half. \nOutcome: You Die");
        }

    }
    void ChoiceB()
    {
        System.out.println("UnderDevelopement!");
        
    }
    void ChoiceC()
    {
        System.out.println("UnderDevelopement!");
    }
}
