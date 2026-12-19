# EVMS : système de gestion d'événements

Projet du module **Ingénierie Dirigée par les Modèles (IDM)**, filière IL, S3.

EVMS gère les événements d'un établissement : les enseignants qui les animent, les lieux où ils ont lieu, les participants et leurs inscriptions. Le projet suit la démarche IDM : on décrit le domaine une seule fois dans un métamodèle Ecore, puis on en tire le code Java, des éditeurs (arbre, diagramme, texte), un script SQL et une application Swing.

## Chaîne du projet

```
                 evms.ecore  (métamodèle)
                      │  evms.genmodel
                      ▼
        Code Java EMF : Model, Edit, Editor
                      │
      ┌───────────────┼────────────────┐
      ▼               ▼                ▼
 Éditeur arbre   Diagramme Sirius   Langage Xtext
   (.evms)          (.aird)          (.evmsdsl)
      └───────────────┼────────────────┘
                      ▼
           Modèle .evms (XMI)
           │                 │
           ▼                 ▼
  Acceleo → evms.sql     Application Swing
```

## Métamodèle

| Classe | Attributs | Références |
|---|---|---|
| `SystemeEvenements` | nom | contient enseignants, lieux, événements, participants, inscriptions |
| `Enseignant` | id, nom, prenom, email, telephone | evenements (0..*) |
| `Lieu` | id, nom, adresse, capacite | evenements (0..*) |
| `Evenement` | id, titre, description, dateDebut, dateFin | enseignant (1..1), lieu (1..1), inscriptions (0..*) |
| `Participant` | id, nom, prenom, email | inscriptions (0..*) |
| `Inscription` | id, dateInscription, statut | participant (1..1), evenement (1..1) |

## Organisation du dépôt

Chaque dossier est un projet (plug-in) Eclipse.

| Projet | Question de l'énoncé | Contenu |
|---|---|---|
| `evms` | 1 et 2 | Métamodèle `model/evms.ecore`, `evms.genmodel` et code Java généré |
| `evms.edit`, `evms.editor` | 2 et 3 | Éditeur arborescent généré par EMF |
| `evms.tests` | 2 | Squelettes de tests JUnit générés par EMF |
| `evms.design` | 4 | Éditeur graphique Sirius (`description/evms.odesign`) |
| `evms.dsl`, `evms.dsl.ide`, `evms.dsl.ui` | 5 | Langage textuel Xtext (`EvmsDsl.xtext`), validation, conversion en `.evms` |
| `evms.sql` | 6 | Génération du script SQL avec Acceleo (`generate.mtl`) |
| `evms.swing` | 7 | Application Java Swing qui utilise le code EMF généré |
| `evms.exemples` | 3 à 7 | Modèle d'exemple `universite.evms`, sa version texte `universite.evmsdsl` et le SQL généré `sql-gen/evms.sql` |

## Technologies

- Eclipse IDE 2025-09, Java 21
- EMF / Ecore (métamodèle, génération de code, format XMI)
- Sirius 7.6 (avec GMF Runtime), expressions AQL
- Xtext 2.40 (code `src-gen` généré avec Xtext 2.34)
- Acceleo 3.7 (langage MTL)
- Java Swing

## Installation

1. Installer Eclipse avec EMF, Sirius, Xtext et Acceleo (par exemple Eclipse Modeling Tools, puis *Help > Install New Software*).
2. Cloner le dépôt, puis dans Eclipse : *File > Import > General > Existing Projects into Workspace*, choisir le dossier cloné et cocher tous les projets.
3. Laisser *Project > Build Automatically* activé.

## Utilisation

**Éditeur en arbre, diagramme et langage texte.** Ils s'utilisent dans une deuxième Eclipse qui contient les plug-ins du projet : clic droit sur `evms.editor` > *Run As > Eclipse Application*, puis importer `evms.exemples` dans cette Eclipse.

- `universite.evms` s'ouvre dans l'éditeur en arbre.
- `representations.aird` > *Diagramme EVMS* affiche le diagramme Sirius, avec une palette pour créer les objets.
- `universite.evmsdsl` s'ouvre dans l'éditeur Xtext, avec complétion et erreurs signalées.

**Script SQL.** Clic droit sur `evms.sql/GenererSQL.launch` > *Run As*. Le script est écrit dans `evms.exemples/sql-gen/evms.sql` (tables, données et clés étrangères).

**Application Swing.** Clic droit sur `evms.swing/EvmsApp.launch` > *Run As*. L'application ouvre `universite.evms` et permet d'ajouter, modifier et supprimer chaque type d'objet, puis d'enregistrer.

## Règles métier

- La date de fin d'un événement est après sa date de début.
- La capacité d'un lieu est strictement positive et ne peut pas être dépassée (les inscriptions annulées ne comptent pas).
- Un participant ne s'inscrit qu'une fois à un même événement.
- Les adresses email sont valides.
- Un lieu ou un enseignant n'est pas pris deux fois sur le même créneau (application Swing).
- Un enseignant ou un lieu encore utilisé ne peut pas être supprimé (application Swing).

Plus de détails dans [LISEZMOI.md](LISEZMOI.md).
