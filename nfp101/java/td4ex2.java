import java.util.ArrayList;
import java.util.Objects;
import java.util.HashSet;
import java.lang.IllegalArgumentException;
import java.lang.NullPointerException;
public class MutableTemperature
{
    private double celsius; // don't forget the private!!!!!
    public MutableTemperature(double celsius)
    {
        if (celsius < -273.15){throw new IllegalArgumentException("oopsie!, temperature must not be below absolute zero");}
        this.celsius = celsius;
    }
    public double getCelsius()
    {
        return this.celsius;
    }
    public void add(double degree)
    {
        if (this.celsius + degree < -273.15){throw new IllegalArgumentException("oopsie!, temperature must not be below absolute zero");}
        this.celsius += degree;
    }
    public double toFahrenheit()
    {
        return this.celsius*9/5+32;
    }
    public String toString()
    {
        return String.format("Current temperature = %.2f (%.2f)\n",this.celsius,this.toFahrenheit());
    }

}
public class MutableTemperatureWithCustomEqAndHash
{
    private double celsius; // don't forget the private!!!!
    public MutableTemperatureWithCustomEqAndHash(double celsius)
    {
        if (celsius < -273.15){throw new IllegalArgumentException("oopsie!, temperature must not be below absolute zero");}
        this.celsius = celsius;
    }
    public double getCelsius()
    {
        return this.celsius;
    }
    public void add(double degree)
    {
        if (this.celsius + degree < -273.15){throw new IllegalArgumentException("oopsie!, temperature must not be below absolute zero");}
        this.celsius += degree;
    }
    public double toFahrenheit()
    {
        return this.celsius*9/5+32;
    }
    public String toString()
    {
        return String.format("Current temperature = %.2f (%.2f)\n",this.celsius,this.toFahrenheit());
    }
    @Override
    public boolean equals(Object o)
    {
        if (this == o){return true;}
        if (o == null || o.getClass() != this.getClass()){return false;}
        MutableTemperatureWithCustomEqAndHash k = (MutableTemperatureWithCustomEqAndHash)o;
        if (k.celsius == this.celsius){return true;}
        return false;
    }
    @Override
    public int hashCode()
    {
        return Double.valueOf(this.celsius).hashCode(); //  both instructions return a different value, but these values both depend on the value of this.celsius
//        return Objects.hash(Double.valueOf(this.celsius));
    }

}
public class ImmutableTemperature
{
    private final double celsius; // don't forget the private!!!!!!!!!
    public ImmutableTemperature(double celsius)
    {
        if (celsius < -273.15){throw new IllegalArgumentException("oopsie!, temperature must not be below absolute zero");}
        this.celsius = celsius;
    }
    public double getCelsius()
    {
        return this.celsius;
    }
    public ImmutableTemperature add(double degree)
    {
        if (this.celsius + degree < -273.15){throw new IllegalArgumentException("oopsie!, temperature must not be below absolute zero");}
        ImmutableTemperature immutableTemperatureNew = new ImmutableTemperature(this.celsius+degree);
        return immutableTemperatureNew;
    }
    public double toFahrenheit()
    {
        return this.celsius*9/5+32;
    }
    public String toString()
    {
        return String.format("Current temperature = %.2f (%.2f)\n",this.celsius,this.toFahrenheit());
    }
    
    @Override
    public boolean equals(Object o)
    {
        if (this == o){return true;}
        if (o == null || o.getClass() != this.getClass()){return false;}
        ImmutableTemperature k = (ImmutableTemperature)o;
        if (k.celsius == this.celsius){return true;}
        return false;
    }
    @Override
    public int hashCode()
    {
        return Double.valueOf(this.celsius).hashCode(); //  both instructions return a different value, but these values both depend on the value of this.celsius
//        return Objects.hash(Double.valueOf(this.celsius));
    }
    
    
}

public class td4ex2
{
    public static void main(String[] args) {
        System.out.println("hello!");

        ImmutableTemperature tempI = null;
        ImmutableTemperature tempI2 = null;
        MutableTemperature tempM = null;
        try
        {
            tempM = new MutableTemperature(20);
        }

        catch (IllegalArgumentException e)
        {
            System.out.println(e);
        }
        try
        {
            tempI = new ImmutableTemperature(20);
        }
        catch (IllegalArgumentException e)
        {
            System.out.println(e);
        }
        tempI2 = tempI.add(5);
        System.out.printf("temp I 2 %s\n",tempI2.toString()); // just to check if a new immutable object is created...
        try //crammed up into a large try block for convenience..
        {
            System.out.printf("temp M %s , tempI %s\n",tempM.toString(),tempI.toString());
            System.out.printf("tempI.hasCode() = %d\n",tempI.hashCode());
            
            System.out.printf("tempI2.hasCode() = %d\n",tempI2.hashCode());
            try
            {
                tempM.add(-566);
            }
            catch (IllegalArgumentException e)
            {
                System.out.println(e);
            }
            
            tempM.add(5);
            
            tempI.add(5);
            System.out.printf("tempI.hashCode() = %d\n",tempI.hashCode());
            System.out.printf("temp M %s , tempI %s\n",tempM.toString(),tempI.toString());
        }
        catch (NullPointerException e)
        {
            System.out.println(e);
        }
        MutableTemperatureWithCustomEqAndHash tempMC1 = new MutableTemperatureWithCustomEqAndHash(20);
        MutableTemperatureWithCustomEqAndHash tempMC2 = tempMC1;
        HashSet<MutableTemperatureWithCustomEqAndHash> testHashSet = new HashSet<>();
        ArrayList<MutableTemperatureWithCustomEqAndHash> testArrayList = new ArrayList<>();
        testHashSet.add(tempMC1);
        testArrayList.add(tempMC1);
        System.out.println(testHashSet.contains(tempMC1)); // true
        System.out.println(testArrayList.contains(tempMC1)); // true
        System.out.println(testArrayList.contains(tempMC2)); // true
        tempMC1.add(5);
        System.out.println(testHashSet.contains(tempMC1)); // FALSE! new hash value
        System.out.println(testArrayList.contains(tempMC2)); // true!
        System.out.println(testArrayList.contains(tempMC1)); // true
        
        System.out.println("out");


    }
}

/*
Question 1:
Dans la version mutable, l'objet lui même est modifié, y compris son attribut celsius!, l'appel de "add" ne modifie pas le nombre d'objets.

correction: 
Dans la version mutable, add modifie l’objet et renvoie sa propre référence : après
m2 = m.add(5), les variables m et m2 désignent le même objet. Il n’existe qu’un seul objet, qui
vaut d´esormais 25 °C : la ≪ température originale ≫ n’existe plus. Dans la version non mutable,
add crée un second objet : il y en a deux, et l’original est intact.

Question 2:
en python, rien ne garantit à 100% que les attributs ne soient pas mutables, par convention, on indique un objet immuable par un préfixe underscore.
On peut également utiliser l'anotation @dataclass(frozen=True) en amont de la déclaration de la classe.

correction:
Rien, dans le langage : on peut toujours écrire t.celsius = 50. La classe est
non mutable parce qu’aucune de ses méthodes ne modifie l’état de l’objet. C’est une propriété
de la conception de la classe, que le programmeur qui l’utilise doit respecter. Le chapitre sur
l’encapsulation montrera comment le signaler (pr´efixe ) ou le contrˆoler (propri´et´es).

Question 3:
Les objets immuables ne peuvent pas être modifiés au cours de leur vie, ça garantit que si on introduit une méthode pour customiser sa valeur de hash, 
cette dernière sera constante au cours du programme.
Pour un objet muable, cette valeur peut changer au cours du temps, ce qui pose problème lorsque l'objet est inclus dans un HashSet (ou tout objet dont les éléments sont organisés par valeur de hash).

correction:
L’objet a été rangé dans le casier correspondant au code de hachage de 20 °C. Après la modi-
fication, on le cherche dans le casier qui correspond à 25 °C, où il n’est pas. C’est pourquoi seuls
des objets non mutables devraient servir d’éléments d’ensembles ou de clés de dictionnaires.
*/