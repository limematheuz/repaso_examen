# Examen de pràctica Java i Git/GitHub

## Part 1 – Test

**1.** Què mostra aquest codi?

```java
int a = 5;
a += 3;
a = a * 2;
System.out.println(a);
```

A. 13
B. 16
C. 10
D. 8

**2.** Què mostra aquest codi?

```java
int dia = 3;
switch (dia) {
    case 1:
        System.out.println("Dilluns");
        break;
    case 3:
        System.out.println("Dimecres");
        break;
    default:
        System.out.println("Altre");
}
```

A. Dilluns
B. Altre
C. Dimecres i Altre
D. Dimecres

**3.** Quantes vegades s'executa `comptador++`?

```java
int comptador = 0;
for (int i = 1; i <= 3; i++) {
    for (int j = 1; j <= 2; j++) {
        comptador++;
    }
}
```

A. 6
B. 5
C. 3
D. 9

**4.** Què mostra aquest codi?

```java
int[] v = {2, 4, 6};
int suma = 0;
for (int n : v) {
    suma += n;
}
System.out.println(suma);
```

A. 6
B. 246
C. 12
D. 3

**5.** Què mostra aquest codi?

```java
ArrayList<String> l = new ArrayList<>();
l.add("a");
l.add("b");
l.add("c");
System.out.println(l.contains("b") + " " + l.indexOf("c"));
```

A. true 3
B. true 2
C. false 2
D. 1 2

**6.** Què mostra `"Barcelona".substring(3, 6)`?

A. `"Barc"`
B. `"rce"`
C. `"celo"`
D. `"cel"`

**7.** Tenim el mètode `static void saluda(String nom)`, que mostra "Hola" i el nom per pantalla. Quina crida és correcta?

A. `saluda("Ada");`
B. `String r = saluda("Ada");`
C. `saluda(Ada);`
D. `saluda.("Ada");`

**8.** Quina comanda mostra l'historial de commits?

A. `git status`
B. `git history`
C. `git log`
D. `git show-all`

**9.** Quina comanda canvia a la branca `dev`, que ja existeix?

A. `git branch dev`
B. `git checkout dev`
C. `git merge dev`
D. `git commit dev`

**10.** Què és `origin` en un repositori Git?

A. El nom per defecte del repositori remot
B. La primera branca que es crea
C. El primer commit del repositori
D. La carpeta on hi ha el codi font


---

## Part 2 – Enunciat

### Exercici 1 · Completa el codi (2 punts, 0,5 per buit)

**1.1 (Java)** Buscar el valor màxim d'un array:

```java
int[] v = {7, 2, 9, 4};
int max = v[0];
for (int i = 0; i < v.____(1)____; i++) {
    if (v[i] ____(2)____ max) {
        max = v[i];
    }
}
```

**1.2 (Java)** Mètode que retorna una salutació:

```java
public static ____(3)____ salutacio(String nom) {
    ____(4)____ "Hola " + nom;
}
```

### Exercici 2 · Preguntes curtes (3 punts, 1,5 per pregunta)

Respon en una o dues línies.

1. **(Java)** Quina diferència hi ha entre un array i un `ArrayList`? Posa un exemple de declaració de cadascun.
2. **(Git)** Explica què fan, en ordre, `git add`, `git commit` i `git push`.

### Exercici 3 · Escriu el codi (5 punts)

Pots respondre en **Java o en pseudocodi**. Els errors de sintaxi menors no penalitzen.

Tenim les temperatures màximes d'una setmana:

```java
double[] temps = {18.5, 24.0, 31.2, 27.8, 15.0, 33.1, 29.4};
```

1. Escriu el mètode `diesCalorosos(double[] temps, double llindar)`, que retorna quants dies han superat la temperatura `llindar`.
2. Des del `main`, crida el mètode amb un llindar de 28 graus i mostra el resultat.
3. També des del `main`, busca amb un bucle la temperatura més alta de la setmana i mostra-la.
