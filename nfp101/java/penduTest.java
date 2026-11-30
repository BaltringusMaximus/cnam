import java.util.*;
import java.util.regex.Pattern;
import java.lang.*;
import java.nio.charset.StandardCharsets;
import java.text.*;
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
        this.essais = essais;
        this.essaisRestants  = this.essais;
        this.chosenWord = mot.toUpperCase();
        this.displayableWord = new String(new char[chosenWord.length()]).replace('\0','_');
        System.out.printf("\nExcellent choice and welcome to the Hangman game! you have %d trys left\nGame on!\n",this.essais);
    }
    private int essaisRestants()
    {
        return this.essaisRestants;
    }
    public boolean proposer(char letter)
    {
        /*
        String str = new String();
        try{str = new String(String.valueOf(letter).getBytes("UTF-8"),"ISO-8859-1");System.out.println(str);}
        catch (Exception e){System.out.println("e");}
        */
        if(this.GameOver()){System.out.println("Game is already over!");return false;}
        if(!Character.isLetter(letter) || (letter == '�')){System.out.println("Oops! it seems the character you have input isn't a letter^^\nTry again!");return false;} // https://stackoverflow.com/questions/4047808/what-is-the-best-way-to-tell-if-a-character-is-a-letter-or-number-in-java-withou
        Character upperCaseCharacter = Character.toUpperCase(letter);
        if(this.checkedCharacters.contains(upperCaseCharacter)){System.out.println("You have already tried this character");return false;}
        if(this.chosenWord.indexOf(upperCaseCharacter) != -1)
        {
            System.out.println("Hit! the character is indeed present:)");
            System.out.printf("\n%d remaining trys\n",this.essaisRestants());
            this.checkedCharacters.add(upperCaseCharacter);
            this.updateDisplayableWord(upperCaseCharacter);
            this.GameWon();
            return true;
        }
        else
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
    public boolean GameWonPrint()
    {
        if (!this.chosenWord.equals(this.displayableWord)){return false;}
        else{System.out.printf("\nCongratulations!! you guessed the word:D %s\n",this.toString());return this.GameWon();}
    }
    public boolean GameLostPrint()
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
    public boolean GameOverPrint()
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
        PenduGame test = new PenduGame(10);
        Scanner scanner = new Scanner(System.in,StandardCharsets.ISO_8859_1);
        try{System.out.printf("\ncheating... %s\n",test.motSecret());}
        catch(Exception e){System.out.println(e);}
        while (!test.GameOver())
        {
            System.out.println("please take a guess:");
            test.proposer(scanner.next().charAt(0));
            /*
            try{test.proposer(new String(scanner.next().getBytes("UTF-8"),"ISO-8859-1").charAt(0));}
            catch (Exception e){System.out.println(e);}
            */
//            test.proposer(new String(Character.valueOf(scanner.next().charAt(0)).getBytes("UTF-8"),"ISO-8859-1")); //https://codegym.cc/fr/groups/posts/fr.420.existe-t-il-nextchar-dans-la-classe-scanner-en-java-
            System.out.println(test.motAffiche());
            System.out.println(test.toString());            
        }
        scanner.close();
        test.GameOverPrint();
        System.out.println("out of the game");
        System.out.printf("\nthe hidden word was %s\n",test.motSecret());
        System.out.println(test.toString());
        return;        
    }
}

/*
L'IA n'a pas été utilisée pour ce devoir, mais stackExchange et d'autres ressources en ligne l'ont été. Les sources utilisées sont indiqueés en commentaire après les lignes de code concernées.
Plusieurs compilations ont été nécessaire avant de parvenir à un programme fonctionnel.
URL dump des sources utilisées:
https://stackoverflow.com/questions/20217551/check-if-a-string-matches-specific-regular-expression

*/