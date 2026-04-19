import java.util.Scanner;
class adventure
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
            ChoiceA();
        if(Choice=='B')
            ChoiceB();
        if(Choice=='C')
            ChoiceC();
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
                System.out.println("You back out and run for the stairs. You find the front door unlocked. You don't remember it unlocking. \nOutcome: You Escape!");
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
        System.out.println("You search the room \nYou find two things on the floor — a diary with your name on it, and a trapdoor leading down.");
        System.out.println("Choose your decision \n 1. Open the diary \n 2. Open the trapdoor and go down \n 3. Skip both and try to break a window");
        Choice = Character.toUpperCase(S.next().charAt(0));
        while(Choice!='1'&&Choice!='2'&&Choice!='3'){
            System.out.print("Invalid option entered... Please enter a valid option");
            Choice = Character.toUpperCase(S.next().charAt(0));
            System.out.println();
        }
        System.out.println();
        if(Choice=='1')
        {
            System.out.println("You open the diary \nIt's your handwriting. The entries describe this exact night — but they're dated ten years ago.");
            System.out.println("Choose your decision \n 1. Keep reading till the last page \n 2. Throw it in the fireplace");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("The last page is blank except for one line — 'you never left.' Your phone dies. The room looks different now. \nOutcome: You learn the bitter truth - You died several years ago and you're trapped in a never-ending cycle of waking up and forgetting.");
            else if(Choice=='2')
                System.out.println("The diary burns fast. The smoke spells something before it clears. You don't want to know what it said. \nOutcome: You Survive");
        }
        if(Choice=='2')
        {
            System.out.println("You went down into the basement \nTotal darkness. Then your phone buzzes. A message from an unknown number — 'stop. turn back.'");
            System.out.println("Choose your decision \n 1. Keep going \n 2. Go back up immediately");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("You go further. The basement has no end. You walk for what feels like hours. The stairs are gone. \nOutcome: You Die");
            else if(Choice=='2')
                System.out.println("You go back up. The trapdoor seals itself behind you. You find a window that's now open. You climb out. \nOutcome: You Escape!");
        }
        if(Choice=='3')
        {
            System.out.println("You tried to break the window \nThe glass won't break. But your reflection in it moves just a little slower than you do.");
            System.out.println("Choose your decision \n 1. Stand still and stare at it \n 2. Pull the curtain over it and look for another way out");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("You stand still and stare. After a long moment, your reflection smiles. You didn't. \nOutcome: You learn the bitter truth - You died several years ago and you're trapped in a never-ending cycle of waking up and forgetting.");
            else if(Choice=='2')
                System.out.println("You cover the mirror and find a side door hidden behind a shelf. It opens to the street outside. \nOutcome: You Escape!");
        }
    }

    void ChoiceC()
    {
        System.out.println("You kill your light and stay still \nIn the silence, you hear two voices. One sounds scared. The other doesn't sound like a person.");
        System.out.println("Choose your decision \n 1. Move toward the scared voice \n 2. Stay and try to make out what the other voice is saying \n 3. Shout out loud to let them know you're there");
        Choice = Character.toUpperCase(S.next().charAt(0));
        while(Choice!='1'&&Choice!='2'&&Choice!='3'){
            System.out.print("Invalid option entered... Please enter a valid option");
            Choice = Character.toUpperCase(S.next().charAt(0));
            System.out.println();
        }
        System.out.println();
        if(Choice=='1')
        {
            System.out.println("You move toward the scared voice \nIt leads you to a closed bathroom door. A child's voice from inside says — 'don't let it find you too.'");
            System.out.println("Choose your decision \n 1. Try to open the door \n 2. Ask them what's out here");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("The bathroom door opens. It's empty. Just a mirror on the wall — showing the room behind you. Someone is standing there. \nOutcome: You learn the bitter truth - You died several years ago and you're trapped in a never-ending cycle of waking up and forgetting.");
            else if(Choice=='2')
                System.out.println("The child goes quiet. Then whispers — 'it already found you. it found you before you woke up.' \nOutcome: You Die");
        }
        if(Choice=='2')
        {
            System.out.println("You stay and listen to the other voice \nIt's saying your name. Again and again. And it sounds exactly like you.");
            System.out.println("Choose your decision \n 1. Say something back \n 2. Run the other way");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("You say your name back to it. The voice stops. The house goes completely quiet. A door at the far end opens — daylight on the other side. \nOutcome: You Escape!");
            else if(Choice=='2')
                System.out.println("You run. The hallway keeps going. Longer than it should. You stop when you see the same door you started from. \nOutcome: You Die");
        }
        if(Choice=='3')
        {
            System.out.println("You shouted \nDead silence. Then every single door in the house slams open at the same time.");
            System.out.println("Choose your decision \n 1. Run through the nearest open door \n 2. Drop to the floor and don't move");
            Choice = Character.toUpperCase(S.next().charAt(0));
            while(Choice!='1'&&Choice!='2'){
                System.out.print("Invalid option entered... Please enter a valid option");
                Choice = Character.toUpperCase(S.next().charAt(0));
                System.out.println();
            }
            if(Choice=='1')
                System.out.println("You run through the door. Cold air hits you. You're outside. You turn back — there's no house. Just an empty field. \nOutcome: You Escape!");
            else if(Choice=='2')
                System.out.println("You drop and don't move. The doors stay open. Nothing comes. Hours pass. At first light, you crawl to the front door. It opens. \nOutcome: You Survive");
        }
    }
}
