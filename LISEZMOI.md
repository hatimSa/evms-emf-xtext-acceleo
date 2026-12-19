# Projet EVMS : mode d'emploi

## Contenu

| Projet | Rôle (étape de l'énoncé) |
|---|---|
| `evms` | Métamodèle `model/evms.ecore` + code Java généré (étapes 1 et 2) |
| `evms.edit`, `evms.editor` | Éditeur arborescent EMF généré (étapes 2 et 3) |
| `evms.design` | Éditeur graphique Sirius, viewpoint « EVMS » (étape 4) |
| `evms.dsl`, `evms.dsl.ide`, `evms.dsl.ui` | DSL Xtext, fichiers `.evmsdsl` (étape 5) |
| `evms.sql` | Générateur SQL Acceleo 3 (étape 6) |
| `evms.swing` | Application Java Swing (étape 7) |
| `evms.exemples` | Modèle d'exemple (`universite.evms`, `universite.evmsdsl`) et SQL généré (`sql-gen/evms.sql`) |

## Ce qui a changé dans le métamodèle

- Nouvelle classe racine `SystemeEvenements` (attribut `nom`) qui contient tous les objets :
  `enseignants`, `lieux`, `evenements`, `participants`, `inscriptions` (containment 0..*).
  Sans elle, l'éditeur arborescent ne pouvait créer qu'un seul objet sans enfants.
- `evms.ecore`, `evms.genmodel` et `evms.aird` sont regroupés dans `evms/model/`.
  L'ancien dossier `model/` de haut niveau (métamodèle vide) et le `META-INF` en double sont supprimés.
- Le code Model / Edit / Editor a été régénéré (aucun code manuel n'existait).

## Importer dans Eclipse

1. Si l'ancien projet de haut niveau `evms` (celui qui avait `model/evms.aird` vide) est dans le workspace,
   supprimez-le du workspace **sans** cocher « Delete project contents on disk ».
2. *File > Import > General > Existing Projects into Workspace*, dossier racine = ce dossier `evms`,
   cochez tous les projets.
3. Si vous voulez régénérer le code EMF : ouvrez `evms/model/evms.genmodel`, clic droit sur la racine > *Generate All*.

## Étape 3 : éditeur arborescent

1. Clic droit sur `evms.editor` > *Run As > Eclipse Application*.
2. Dans l'Eclipse lancé, importez le projet `evms.exemples` et ouvrez `universite.evms` :
   l'arbre affiche le système, ses enseignants, lieux, événements, participants et inscriptions.
3. Pour un nouveau modèle : *File > New > Other > Example EMF Model Creation Wizards > Evms Model*,
   objet racine **Systeme Evenements**, puis clic droit > *New Child*.

## Étape 4 : éditeur graphique (Sirius)

Dans l'Eclipse lancé (le plugin `evms.design` y est chargé) :

1. `evms.exemples` est un *Modeling Project* : ouvrez `representations.aird`.
2. Dans *Representations*, viewpoint **EVMS** > *Diagramme EVMS* > *New*, choisissez `Systeme Evenements`.
3. Le diagramme montre enseignants (bleu), lieux (vert), événements (jaune), participants (orange),
   les liens « anime par », « a lieu à » et les inscriptions (lien rouge participant → événement).
   La palette permet de créer chaque objet, une inscription (participant → événement),
   et d'affecter un enseignant ou un lieu à un événement.

Pour le diagramme du métamodèle lui-même : ouvrez `evms/model/evms.aird`, puis *New Representation > Entities* sur le package `evms`.

## Étape 5 : DSL Xtext

- Grammaire : `evms.dsl/src/evms/dsl/EvmsDsl.xtext`. Elle réutilise le métamodèle EVMS : un fichier `.evmsdsl` donne directement un `SystemeEvenements`.
- Le code Xtext (`src-gen`) a été généré avec Xtext 2.34. Si votre version est différente, clic droit sur
  `GenerateEvmsDsl.mwe2` > *Run As > MWE2 Workflow* pour le régénérer.
- Dans l'Eclipse lancé, ouvrez `evms.exemples/universite.evmsdsl` (acceptez la conversion en projet Xtext).
  L'éditeur propose la complétion, signale les erreurs (dates incohérentes, capacité ≤ 0, double inscription,
  email invalide, id en double) et, à chaque sauvegarde, écrit `src-gen/universite.evms` (même modèle au format XMI).
- Les objets sont référencés par leur id : `enseignant 1`, `lieu 101`, `participant 301`...

## Étape 6 : SQL avec Acceleo

- Template : `evms.sql/src/evms/sql/main/generate.mtl`. Les tables, colonnes et clés étrangères sont déduites
  du métamodèle (EClass / EAttribute / EReference) et les `INSERT` des objets du modèle.
- Lancement : clic droit sur `evms.sql/GenererSQL.launch` > *Run As* (ou *Run As > Acceleo Application* sur `generate.mtl`,
  modèle `evms.exemples/universite.evms`, cible `evms.exemples/sql-gen`).
- Résultat : `evms.exemples/sql-gen/evms.sql`, testé sur H2 en modes PostgreSQL et MySQL.

## Étape 7 : application Swing

- Clic droit sur `evms.swing/EvmsApp.launch` > *Run As* : l'application s'ouvre sur `universite.evms`.
- Onglets Événements, Inscriptions, Participants, Enseignants, Lieux, avec Ajouter / Modifier / Supprimer
  (double-clic = modifier) et *Fichier > Ouvrir / Enregistrer* au format `.evms`.
- Règles appliquées : date de fin après le début, lieu non occupé et enseignant libre sur le créneau,
  capacité du lieu respectée (les inscriptions ANNULEE ne comptent pas), pas de double inscription,
  email valide, suppression impossible d'un enseignant ou d'un lieu encore utilisé.

## Point d'attention : les id

`id` est déclaré comme identifiant EMF (`iD=true`) dans toutes les classes. Dans un fichier `.evms`,
deux objets de types différents ne doivent donc **pas** avoir le même id (sinon les références se mélangent).
L'exemple utilise des plages séparées (1.. enseignants, 101.. lieux, 201.. événements, 301.. participants, 401.. inscriptions)
et l'application Swing attribue toujours un id libre dans tout le fichier.
