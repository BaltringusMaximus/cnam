class Point:
    def __init__(self,x,y):
        self.x = x
        self.y = y

    def __str__(self):
        return f'({self.x},{self.y})'
        
    def __hash__(self):
        return hash((self.x,self.y))
    
    def __eq__(self,other):
        if not isinstance(other,Point): #second operand must be a TYPE , not self!!
            return NotImplemented
        if self.x == other.x and self.y == other.y:
            return True
        else:
            return False
    

    


def main():
    p1 = Point(1.0,2.0)
    p2 = Point(1.0,2.0)
    p3 = p1
    print(p1,p2)
    print("p1==p2 ",p1 == p2)
    print("p1 is p2 ",p1 is p2)
    print("p1 is p3 ",p1 is p3)
    print("p1 == p3 ",p1 == p3)
    print("p2 in {p1} ", p2 in {p1})
    print("p2 in [p1] ",p2 in [p1])

if __name__ == '__main__':
    main()


'''
question 1: les résultats p1 == p2, p2 in {p1}, p2 in [p1] deviennent faux, p2 n'appartient pas à {p1} ou [p1] puisque par défaut, l'opérateur == compare les valeurs des objets en eux mêmes, pas leurs attributs internes

question 2: le programme retourne une erreur "TypeError: cannot use 'Point' as a set element (unhashable type: 'Point')"
une bonne explication : https://levelup.gitconnected.com/understanding-hashing-and-equality-in-python-with-hash-and-eq-12f6da79e8ad
"If you define __eq__ without defining __hash__ the object becomes unhashable and an error will be thrown if you try to hash it. 
The reason for this is that if you define __eq__, the only valid reason should be that the default is isn’t appropriate anymore,
consequently, the default hash won’t be appropriate anymore either (since it by default has properties intended to be used with “is”-equality).

ou, plus formellement: https://elshad-karimov.medium.com/what-is-the-role-of-pythons-hash-and-eq-methods-2ade678c1565
The __hash__ method provides a way to generate a unique integer hash for an object. 
This is particularly important for data structures like dictionaries and sets, where objects are stored based on their hash values. 
For a class to be hashable, its instances must produce a consistent hash value, meaning that if two objects are equal (according to __eq__), 
they should have the same hash value.

on peut en déduire que __hash__ se base sur __eq__: le hash par défaut utilise donc le eq par défaut, si celui ci est redéfini, le hash par défaut n'est plus cohérent.
le hash par défaut utilisé pour construire un set ne serait plus adapté à la définition de l'objet.

question 3:

'''