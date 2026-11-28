import java.util.ArrayList;
import java.util.Objects;
import java.util.HashSet;
public class Point
{
    private int x,y;
    public Point(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    public String toString()
    {
        return String.format("(%d,%d)",this.x,this.y);
    }
    
    @Override
    public boolean equals(Object o)
    {
        if (this == o){return true;}
   //     if (this.getClass() != o.getClass() || o == null){return false;} put the OR the other way around to avoid nullpointer exceptions!
        if (o == null || this.getClass() != o.getClass() ){return false;} 
        Point k = (Point)o;                                                //don't forget to cast!!
        if (this.x == k.x && this.y == k.y){return true;}
        return false;
    }
    @Override
    public int hashCode()
    {
        return Objects.hash(this.x,this.y);
    }

}
public class td4ex1
{
    public static void main(String[] args)
    {
        Point p1 = new Point(1,2);
        Point p2 = new Point(1,2);
        Point p3 = p1;
        System.out.printf("\n%d , %d\n",p2.hashCode(),p1.hashCode());
        System.out.printf("%b",p2.equals(p1));

        System.out.printf("\n p1.equals(p2) %b",p1.equals(p2));
        System.out.printf("\n p1 == p2 %b",p1 == p2);
        System.out.printf("\n p1 == p3 %b",p1 == p3);
        System.out.printf("\n p1.equals(p3) %b",p1.equals(p3)); 
        ArrayList<Point> alP2 = new ArrayList<>();
        HashSet<Point> hsP2 = new HashSet<>();
        alP2.add(p2);
        hsP2.add(p2);
        System.out.printf("\nalp2 contains p1 %b",alP2.contains(p1));
        System.out.printf("\nhsP2 contains p1 %b",hsP2.contains(p1));
        System.out.printf("\n");
    }
}

/*
Question 1: 
en supprimant le HashCode, le HashSet ne contient plus "p1" car p1 et p2 n'ont plus la même valeur de hash.
En revancvhe, la liste contient toujours p1, parce qu'on vérifie l'égalité ".equals" entre p1 et p2, qui est établie avec la méthode customizée .equals().
Si on supprimait cette méthode, alp2 ne contiendrait plus p1!

Question 2:
On obtient une erreur: error: method does not override or implement a method from a supertype. En effet, l'annotation Override permet de remplacer une méthode de Superclasse,
si celle-ci n'est pas définie de la même façon, il n'y a rien à override: d'où l'erreur. il faut respecter la syntaxe (y compris des arguments) de la méthode de la superclasse.
 

*/