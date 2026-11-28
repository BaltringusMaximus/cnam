//import java.util.ArrayList;
import java.io.PrintWriter;
import java.lang.Exception;
//import java.util.Objects;
//import java.util.HashSet;
public class Journal implements AutoCloseable
{
    private final String file;
    private PrintWriter output;
    public Journal(String file)throws Exception
    {
        this.file = file;
        this.output = new PrintWriter(file);
        System.out.println("Journal opened");       
    }
    public void ecrire(String ligne)
    {
        this.output.println(ligne);
        System.out.println("wrote a line");
    }
    @Override
    public void close()
    {
        System.out.println("closing file");
        this.output.close();
    }

}
public class td4ex4
{
    public static void main(String[] args)throws Exception {
        
        try(Journal testJournal = new Journal("C:/data/cnam/NFP101/code/java/javatest/td4ex4/td4ex4.txt"))
        {
            System.out.println("opened the journal");
            testJournal.ecrire("am I written if I throw the exception later?\n");
//            if (true){throw new Exception("throwing an exception because the exercise asks me to");} // have to put it in an if true statement otherwise we get a compile error !
            testJournal.ecrire("hmm I'm writing a line\n");
            testJournal.ecrire("how about writing a second line for the sake of the exercise?\n");
            
        }
        /*
       Journal testJournal = new Journal("C:/data/cnam/NFP101/code/java/javatest/td4ex4/td4ex4.txt");
       testJournal.ecrire("am I written if I throw the exception later?\n");
       testJournal.ecrire("hmm I'm writing a line\n");
       */


    }
}

/*
pre question 1:
le fichier contient bien toutes les lignes

pre question 2:
le fichier ne contient plus que la première ligne, l'instruction close étant appelée après le bloc Try, elle est bien executée.

question 1:
L'écriture ne se fait qu'à l'appel de close, le journal ne contient donc rien puisqu'on n'appelle jamais close. selon le cours:
Après l’exécution, le fichier td4ex4.txt existe, mais il est vide. Pour être efficace, un objet
PrintWriter accumule les données en mémoire et ne les écrit réellement dans le fichier que par
blocs, ou lorsqu’on le ferme avec la méthode close. Faute d’appel à close, les deux lignes ne sont
jamais écrites.

question 2:
le ramasse miette libère la mémoire, mais un objet tel que journal contient une ressource, les ressources doivent être libérées explicitement
"L’objet Journal détient une ressource : un fichier ouvert. D’autres objets détiennent une
connexion réseau ou une connexion à une base de données. Ces ressources doivent être libérées
explicitement, à un moment précis : pour que les données soient enregistrées, et parce qu’elles sont
limitées : un programme ne peut ouvrir qu’un nombre restreint de fichiers simultanément.
On ne peut pas compter sur le ramasse-miettes pour cela. Il ne s’occupe que de la mémoire,
et il intervient à un moment que le programmeur ne connaît pas, voire jamais si le programme se
termine avant." selon le cours

 */