import java.util.ArrayList;
//import java.util.Objects;
//import java.util.HashSet;
public class Equipe
{
    private String nom;
    private ArrayList<String> membres;
    public Equipe(String nom, ArrayList<String> membres)
    {
        this.nom = nom;
        this.membres = new ArrayList<>(membres);
    }
    public Equipe(Equipe autre)
    {
        this.nom = autre.nom;
//        this.membres = autre.membres; /// for testing purpose, this would make the arrayList "membres" in common between the copied and original "Equipe"
        this.membres = new ArrayList<>(autre.membres); // prevent superficial copy, this.membres = autre.membres would create a superficial copy
    }
    public void ajouter(String membre)
    {
        this.membres.add(membre);
    }
    public String toString()
    {
        String tempMembres = "";
        for (String i : this.membres)
        {
            tempMembres = tempMembres.concat(i).concat(" "); // don't forget to add "tempMembres = " before the start of the expression, otherwise it'll simply create a new string without reaffecting the original
        }
        return String.format("%s = %s",this.nom, tempMembres);
    }
}
public class td4ex3
{
    public static void main(String[] args) {
        ArrayList<String> testAL = new ArrayList<>();
        testAL.add("Frederic");testAL.add("Printhi");testAL.add("Romy"); // have to manually initialize it, other methods involve using different classes of list https://stackoverflow.com/questions/1005073/initialization-of-an-arraylist-in-one-line, but they are fixed size
        Equipe test = new Equipe("test",testAL);
        System.out.println(test.toString());
        Equipe test2 = new Equipe(test);
        System.out.println(test2.toString());
        test2.ajouter("Karol");
        System.out.println("appended a new member to test2, let's see what happens!");
        System.out.println(test.toString());
        System.out.println(test2.toString());

    }
}

/*
question partie 2:
le membre ajouté serait inclu dans les deux "Equipe"s! concernant la nécessité ou non de copier les chaines contenues:
"L’expression new ArrayList<>(liste) crée une nouvelle liste contenant les mêmes éléments.
Si le constructeur de copie avait écrit this.membres = autre.membres;, il aurait fait une copie
superficielle, avec le même défaut que pour la grille." selon le cours

corrigé: 
Question. Avec this.membres = autre.membres;, le constructeur ferait une copie superfi-
cielle : les deux équipes partageraient la même liste, et les deux affichages donneraient Rouges
[Alice, Bob, Chloe]. Il est inutile de copier les chaînes contenues dans la liste, car la classe
String est non mutable : les partager ne présente aucun risque. De même, l’attribut nom peut être
partagé.

Il faut donc comprendre qu'il n'est pas nécessaire de copier des attributs immuables, ceux ci ne pourront pas être changés dans tout les cas et ne présentent pas de problèmes de sécurité / intégrité

*/