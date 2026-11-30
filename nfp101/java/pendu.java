import java.util.*;
import java.lang.*;
public class PenduGame
{
    private int indexOfRandomWord; // added for readability, not necessary
    private int essais;
    private int essaisRestants;
    private String chosenWord;
    private String displayableWord;
    private List<Character> checkedCharacters = new ArrayList<>(Arrays.asList()); // changed arrayList to list as per exercise's requirement https://www.baeldung.com/java-init-list-one-line
    private static final List<String> MOTS = List.of("OBJET", "CLASSE", "METHODE", "ATTRIBUT", "INSTANCE","REFERENCE", "INTERFACE", "PAQUETAGE", "HERITAGE", "MODULE");
    private static final Random HASARD = new Random();
    public PenduGame(int essais)
    {
        this.essais = essais;
        this.essaisRestants  = this.essais;
        this.indexOfRandomWord = HASARD.nextInt(MOTS.size()-1);
        this.chosenWord = MOTS.get(indexOfRandomWord);
        this.displayableWord = new String(new char[chosenWord.length()]).replace('\0','_'); //https://stackoverflow.com/questions/2804827/create-a-string-with-n-characters
        System.out.printf("\nWelcome to the Hangman game! a random word will be picked from the dictionnary, you have %d trys left\nGame on!\n", this.essais);
    }
    public PenduGame(int essais, String mot)
    {
        if (!mot.matches("[a-zA-Z]+")){throw new IllegalArgumentException("word chosen isn't a letter");}
        this.essais = essais;
        this.essaisRestants  = this.essais;
        this.chosenWord = mot.toUpperCase();
        this.displayableWord = new String(new char[chosenWord.length()]).replace('\0','_');
        System.out.printf("\nExcellent choice and welcome to the Hangman game! you have %d trys left\nGame on!\n",this.essais);
    }
    public int essaisRestants()
    {
        return this.essaisRestants;
    }
    public boolean proposer(char letter)
    {
        if(this.GameOver()){System.out.println("Game is already over!");return false;} // Game over case
//        if(!Character.isLetter(letter)){System.out.println("Oops! it seems the character you have input isn't a letter^^\nTry again!");return false;} // https://stackoverflow.com/questions/4047808/what-is-the-best-way-to-tell-if-a-character-is-a-letter-or-number-in-java-withou already checked case
        if(!(String.valueOf(letter)).matches("[a-zA-Z]")){System.out.println("Oops! it seems the character you have input isn't a letter^^\nTry again!");return false;} // even better with regex https://stackoverflow.com/questions/5238491/check-if-string-contains-only-letters
        Character upperCaseCharacter = Character.toUpperCase(letter);
        if(this.checkedCharacters.contains(upperCaseCharacter)){System.out.println("You have already tried this character");return false;} //already checked case
        if(this.chosenWord.indexOf(upperCaseCharacter) != -1)
        {
            System.out.println("Hit! the character is indeed present:)");
            System.out.printf("\n%d remaining trys\n",this.essaisRestants());
            this.checkedCharacters.add(upperCaseCharacter);
            this.updateDisplayableWord(upperCaseCharacter);
            this.GameWon();
            return true;
        }
        else //miss case
        {
            System.out.println("It's a miss!");
            this.checkedCharacters.add(upperCaseCharacter);
            this.essaisRestants -= 1;
            System.out.printf("\n%d remaining trys\n",this.essaisRestants());
            this.GameLost();
            return false;
        }
    }
    public String motAffiche()
    {
        return String.format("Censored word: %s",this.displayableWord);
    }
    private void updateDisplayableWord(Character letter)
        {
            String newDisplayableWord = new String();
            for (int i = 0;i<this.chosenWord.length();i++)
            {
                if(this.chosenWord.charAt(i) == letter.charValue()){newDisplayableWord = newDisplayableWord + letter.charValue();}
                else {newDisplayableWord = newDisplayableWord + this.displayableWord.charAt(i);}
            }
            this.displayableWord = newDisplayableWord;
            return;
    }
    public boolean GameWonPrint() //helper method
    {
        if (!this.chosenWord.equals(this.displayableWord)){return false;}
        else{System.out.printf("\nCongratulations!! you guessed the word:D %s\n",this.toString());return this.GameWon();}
    }
    public boolean GameLostPrint() //helper method
    {
        if(this.essaisRestants()==0){System.out.println("Game lost:/");return this.GameLost();}
        else{return false;}
    }
    public boolean GameWon()
    {
        if (!this.chosenWord.equals(this.displayableWord)){return false;}
        else{return true;}
    }
    public boolean GameLost()
    {
        if(this.essaisRestants()==0){return true;}
        else{return false;}
    }
    public boolean GameOver()
    {
        if(this.GameLost()||this.GameWon()){return true;}
        else{return false;}
    }
    public boolean GameOverPrint()//helper method
    {
        if(this.GameLost()){return this.GameLostPrint();}
        if(this.GameWon()){return this.GameWonPrint();}
        else{return false;}
    }
    public String motSecret()
    {
        if(!this.GameOver()){throw new IllegalArgumentException("caught you trying to cheat;)");}
        return String.format("secret word: %s",this.chosenWord);
    }
    public List<Character> lettresProposees()
    {
        List<Character> checkedCharactersCopy = new ArrayList<>(Arrays.asList());
        Character lettre;
        for (Character c : checkedCharacters)
        {
            lettre = Character.valueOf(c.charValue());
            checkedCharactersCopy.add(lettre);
        }
        return checkedCharactersCopy;
    }
    @Override
    public String toString()
    {
        String checkedCharaString = new String();
        for (Character c : checkedCharacters)
        {
            checkedCharaString = checkedCharaString + ' ' + c.charValue();
        }
//        System.out.println(Arrays.toString(checkedCharacters.toArray())); // can also be used https://stackoverflow.com/questions/10168066/how-to-print-out-all-the-elements-of-a-list-in-java
        return String.format("Mot = %s Essais restants = %d Lettres proposees : %s",this.displayableWord,this.essaisRestants,checkedCharaString);
    }
}
public class pendu
{
    public static void main(String[] args) 
    {
        System.out.println("Bonsoir ou bonjour! bienvenue dans le programme test du Pendu:)");
        PenduGame test = new PenduGame(6);
        Scanner scanner = new Scanner(System.in);
        try{System.out.printf("\ncheating... %s\n",test.motSecret());}
        catch(Exception e){System.out.println(e);} 
        while (!test.GameOver())
        {
            System.out.println("please take a guess:");
            test.proposer(scanner.next().charAt(0)); //https://codegym.cc/fr/groups/posts/fr.420.existe-t-il-nextchar-dans-la-classe-scanner-en-java-
            System.out.println(test.motAffiche());
            System.out.println(test.essaisRestants());
            System.out.println(test.lettresProposees());
            System.out.println(test.toString());            
        }
        scanner.close();
        test.GameOverPrint();
        System.out.println("out of the game");
        System.out.printf("\nthe hidden word was %s\n",test.motSecret());
        System.out.println(test.toString());
        //features testing:
        System.out.println(test.lettresProposees());
        test.lettresProposees().add('Z');
        System.out.println(test.lettresProposees());
        PenduGame testWin = new PenduGame(3,"test");
        testWin.proposer('t');testWin.proposer('e');testWin.proposer('s');
        PenduGame testLose = new PenduGame(1,"test");
        testLose.proposer('a');testLose.proposer('b');
        testLose.GameOverPrint();
        System.out.println(testLose.toString());
        testWin.GameOverPrint();
        System.out.println(testWin.toString());
        testWin.proposer('a');testLose.proposer('c');
        System.out.println(testWin.lettresProposees());
        testWin.lettresProposees().add('z');
        System.out.println(testWin.lettresProposees());
        return;        
    }
}

/*
L'IA n'a pas été utilisée pour ce devoir, mais stackExchange et d'autres ressources en ligne l'ont été. Les sources utilisées sont indiqueés en commentaire après les lignes de code concernées.
Plusieurs compilations ont été nécessaire avant de parvenir à un programme fonctionnel.

*/