import random
class Pendu:
    _MOTS = ("OBJET","CLASSE","METHODE","ATTRIBUT","INSTANCE","REFERENCE","INTERFACE","PAQUETAGE","HERITAGE","MODULE")
    
    def __new__(self,essais,mot=None): #alternative way not to instantiate the class if improper arguments are passed. valueerror is still implemented below eventhough __new__ makes it redundant
        if mot == None or (mot.isascii() and mot.isalpha()):
            return super().__new__(self)
        else:
            print(f"improper argument input, couldn't instantiate the class")
            return

    def __init__(self, essais, mot=None):
        self.essais = essais
        self.essaisRestants = essais
        self._listCheck = []
        if mot != None:
            if mot.isascii() and mot.isalpha(): #redundant due to the __new__ check
                self.mot = mot.upper()
            else:
                raise ValueError("the chosen word isn't ASCII") 
        else:
            self.mot = self._MOTS[random.randint(0,len(self._MOTS)-1)]
        self.censoredWord = '_'*len(self.mot)

    
    def proposer(self,lettre):
        if self.game_over():
            print("game is already over!")
            return False
        if not (lettre.isascii() and lettre.isalpha()) or len(lettre) != 1: #isascii detects accents as well! https://www.reddit.com/r/learnpython/comments/wak5jg/how_to_detect_if_a_string_has_latinaccented/
            print("input is not a letter")
            return False
        lettre = lettre.upper()
        if lettre in self._listCheck:
            print("already checked!")
            return False
        self._listCheck.append(lettre)
        if lettre in self.mot:            
            self._update_word(lettre)
            return True
        else:
            self.essaisRestants -= 1
            return False
        
    def _update_word(self,lettre):
        
        for i in range(len(self.mot)):
            if self.mot[i] == lettre:
                self.censoredWord = self.censoredWord[:i] + lettre + self.censoredWord[i+1:]
        return self.censoredWord

    def game_won(self):
        if self.censoredWord == self.mot:
            return True
        else:
            return False

    def game_lost(self):
        if self.essaisRestants == 0:
            return True
        else:
            return False
    
    def game_over(self):
        if self.game_lost() or self.game_won():
            return True
        else:
            return False
    
    def mot_affiche(self):
        return f'{self.censoredWord}' 
    
    def mot_secret(self):
        if self.game_over():
            return f'{self.mot}'
        else: 
            raise RuntimeError("game not over yet!")

    def essais_restants(self):
        return self.essaisRestants
    
    def lettres_proposees(self):
        return [i for i in self._listCheck]

    def __str__(self):
        return f'is game over? {self.game_over()},word so far: {self.censoredWord},letters tested :{self._listCheck},remaining trys: {self.essais_restants()}'

def main():
    try:
        jeu = Pendu(10,"test")
    except Exception as e:
        print(e)
    while not jeu.game_over():
        print("please take a guess")
        jeu.proposer(input())
        print(jeu)
    jeu.proposer("z")
    print(jeu)
    print(jeu.mot_secret())
    print(jeu.mot_affiche())
    jeu.proposer("z")
    print(jeu.lettres_proposees())
    print("hello:)")

    #feature testing
    try:
        jeuIllegal = Pendu(10,"5w34rW0rD#")
    except Exception as e:
        print(e)
    jeuWin = Pendu(10,"wiin") #two i to check if the hidden words displays both
    jeuLose = Pendu(1,"LoSe")
    try:
        print(jeuWin.mot_secret())
    except Exception as e:
        print(e)
    jeuWin.proposer('_') # not a letter
    jeuWin.proposer('é') # diacritic
    jeuWin.proposer('w')
    print(jeuWin)
    jeuWin.proposer('w') # already tried
    print(jeuWin.mot_affiche())
    jeuWin.proposer('i')
    print(jeuWin)
    jeuWin.proposer('n')
    print(jeuWin)
    jeuLose.proposer('a')
    print(jeuLose)
    jeuWin.proposer('z') # game already over
    print(jeuLose.mot_secret())
    print(jeuLose)


if __name__ == '__main__':
    main()

'''
L'IA n'a pas été utilisée pour écrire ce code. En revanche, isAscii et __new__ ont pu être implémentées grâce à internet (stack, reddit...).
Plusieurs executions ont été nécessaires pour parvenir à un code fonctionnel.
'''