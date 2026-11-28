import copy
class Equipe:
    def __init__(self, nom, membres):
        self.nom = nom
        self.membres = membres
    
    def ajouter(self, membre):
        self.membres.append(membre)
    
    def __str__(self):
        return(f'nom = {self.nom}, membres = {[i for  i in self.membres]}')

def main():
    testTeam = Equipe("test",["Fred","Printhi","Romy"]) # Only the greatests of all time
    print(testTeam)
    originale = Equipe("Rouges", ["Alice", "Bob"])
    alias = originale
    superficielle = copy.copy(originale)
    profonde = copy.deepcopy(originale)
    originale.ajouter("Chloe")
#    originale.membres = []
    originale.nom = "Bleus"
    print(alias)
    print(superficielle )
    print(profonde)
if __name__ == '__main__':
    main()

'''
question 1:
prédictions des prints avant execution:
print(alias) donne : "nom = "Bleus", membres = ["Alice","Bob","Chloe"]"
print(superficielle) : "nom = "Bleus", membres = ["Alice","Bob","Chloe"]"
print(profonde) : "nom = "Rouges", membres = ["Alice","Bob"]"

Erreur! print(superficielle) donne "nom = Rouges, membres = ['Alice', 'Bob', 'Chloe']"
En effet, "copy" copie le plus haut "niveau" des objets, mais les sous objets références les sous objets initiaux-> le nom est bien copié, mais les éléments de la liste "membres" référencent les mêmes élements dans les deux cas.
ainsi, si on incluait la ligne "originale.membres = []" après la copie superficielle (et l'ajout de chloe), la copie "superficielle" contiendrait toujours la liste membre ["alice","bob"(,"chloe")], tandis que la liste membres originale serait redéfinie en []

question 2: 
on choisit PythonTutor:
alias -> Equipe_instance.nom = "Bleus" , Equipe_instance.membres->["Alice","Bob","Chloe"]
superficielle -> Equipe_instanca.nom = "Rouges", Equipe_instannce.membres^
profonde -> Equipe_instance.nom = "Rouges", Equipe_instance.membres->["Alice","Bob"]
les flèches (-> et ^) représentent des références vers un objet, l'égalité montre une affectation

question 3:
L'explication donnée en question 1 addresse précisement ce problème: copy copie le premier niveau des objets, si ceux-ci référencent des sous objets, leur référence est conservée.

correction: en fait la raison est que l'égalité affecte un nouvel objet à originale.nom, la copie superficielle référence toujours l'objet initial!
copy.copy copie bien l'objet Equipe, mais ses attributs références toujours les sous objets originaux. si on change la référence d'un attribut, ce changement n'affecte que l'objet équipe concerné, si on modifie un objet référencé par les deux équipes, alors ce changement affecte les deux Equipes
'''