# 🐛 Exercice de Débogage — `GestionEtudiants.java`

> **Diplôme Développeur Web — Module Java | Projet n°1 : Débogage**

---

## 🎯 Objectif

Le fichier `GestionEtudiants.java` est une classe Java censée gérer les notes d'un étudiant et produire son bulletin scolaire.

**Il contient 6 bugs.** Certains provoquent une erreur à l'exécution, d'autres produisent silencieusement un résultat incorrect.

Votre mission : **identifier, expliquer et corriger chacun d'entre eux.**

---

## 📋 Consignes

1. **Lisez le code en entier** avant de modifier quoi que ce soit.
2. Pour chaque bug trouvé, complétez le tableau de rapport ci-dessous.
3. Corrigez le code directement dans le fichier source.
4. Vérifiez que le programme se compile **sans erreur** (`javac GestionEtudiants.java`).
5. Vérifiez que l'exécution produit un résultat **cohérent** (`java GestionEtudiants`).

---

## 📝 Tableau de rapport (à compléter)

| # | Méthode concernée | Ligne(s) | Type de bug | Description du problème | Correction apportée |
|---|---|---|---|---|---|
| 1 | `ajouterNote()` | ~ | Logique | | |
| 2 | `calculerMoyenne()` | ~ | Type / Calcul | | |
| 3 | `getMeilleureNote()` | ~ | Runtime | | |
| 4 | `estMemeEtudiant()` | ~ | Comparaison | | |
| 5 | `afficherBulletin()` | ~ | Structure | | |
| 6 | *(à vous de le trouver)* | ~ | Logique | | |

> 💡 Le type de bug peut être : **Logique**, **Runtime (crash)**, **Comparaison**, **Type de donnée**, **Structure de contrôle**.

---

## 🔍 Indices

> Ne lisez les indices que si vous êtes bloqué(e). Essayez d'abord par vous-même !

<details>
<summary>💡 Indice 1 — Sur les comparaisons de chaînes</summary>

En Java, l'opérateur `==` compare les **références mémoire** de deux objets, pas leur contenu.  
Pour comparer le contenu de deux `String`, utilisez toujours la méthode `.equals()`.

```java
// ❌ Mauvais
"bonjour" == autreChaine

// ✅ Correct
"bonjour".equals(autreChaine)
```

</details>

<details>
<summary>💡 Indice 2 — Sur les calculs numériques</summary>

En Java, diviser deux valeurs de type `int` donne toujours un résultat **entier**, même si le résultat réel est décimal. La partie décimale est simplement tronquée.

```java
int a = 5, b = 2;
System.out.println(a / b);        // Affiche 2 (pas 2.5 !)
System.out.println((double) a / b); // Affiche 2.5 ✅
```

Posez-vous la question : quel est le type de `somme` dans `calculerMoyenne()` ?  
Et quel est le type retourné par `notes.size()` ?

</details>

<details>
<summary>💡 Indice 3 — Sur les boucles et les limites de tableaux</summary>

Les indices d'une liste Java vont de `0` à `taille - 1`.  
Une boucle `for` qui itère **jusqu'à** `liste.size()` (inclus) ira **un cran trop loin** et provoquera une `IndexOutOfBoundsException`.

```java
// ❌ Déclenche une exception si i atteint notes.size()
for (int i = 0; i <= notes.size(); i++)

// ✅ Correct
for (int i = 0; i < notes.size(); i++)
```

</details>

---

## ✅ Résultat attendu après correction

Une fois tous les bugs corrigés, l'exécution doit produire :

```
===== BULLETIN =====
Étudiant : Alice Martin
Notes    : [0.0, 12.5, 16.0, 9.0]
Moyenne  : 9.375
Mention  : Insuffisant
Un soutien est recommandé.
====================

Vérification nom : true
Meilleure note   : 16.0
```

> ⚠️ Le résultat peut légèrement varier selon votre correction du bug n°1 (note = 0).  
> Justifiez votre choix dans votre rapport.

---

## 📚 Notions Java abordées

- Types primitifs vs types objets (`int`, `double`, `String`)
- Comparaison de chaînes (`.equals()` vs `==`)
- Division entière et conversion de types (*cast*)
- Bornes de boucle et `IndexOutOfBoundsException`
- Structure `switch` et mot-clé `break`
- Valeurs limites et cas particuliers (ex. : note = 0)

---

## 🚀 Bonus (facultatif)

- Ajoutez une méthode `getNoteMinimale()` correctement implémentée.
- Gérez le cas où la liste de notes est vide dans `getMeilleureNote()`.
- Refactorisez `getMention()` pour utiliser un `switch` à la place des `if/else`.

---

*Bon courage ! 🎓*
