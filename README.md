# Projet TGPR 2324 - Tricount

## Notes de version

### Liste des utilisateurs et mots de passe

  * login, password, role
  * boverhaegen@epfc.eu / Password1, / user
  * bepenelle@epfc.eu / Password1, / user
  * xapigeolet@epfc.eu / Password1, / user
  * mamichel@epfc.eu / Password1, / user
  * admin@epfc.eu / Password1, / admin
  

### Liste des bugs connus

1. (07/add_participant): l'ajout d'un participant sauve immédiatement en DB, même sans faire save. Impossibilité de revenir
    en arrière.
   2. (11/view_operation): Boutons up&down : la mise à jour de la visibilité des boutons n'est pas immédiate après l'appel
      de up ou down, il faut appuyer à nouveau dessus pour qu'ils se désactivent.
   3. (12/add_operation): Quand on fait "barre espace" sur une répartition, ça la désactive sans la remettre à zéro 
       par la même occasion.
   4. (15/apply_template): Lorsqu'on applique un template, la fenêtre change légèrement et le errorLabel de "at least one" 
       a changé d'emplacement (raison possible...)
   5. (15/apply_template): Une fois un template appliqué, les répartitions ne sont plus accessibles de façon normale ;
      et utiliser les flèches gauche droite sur une répartition change la répartition du dessus.
   6. (17/add_template): Quand on finit d'indiquer par des chiffres, le message d'erreur est erroné 
       (3 chars minimum)
   7. (17/add_template): Impossible de créer un template qui porterait le même nom que le template d'un autre tricount.
   8. (18/edit_template): Quand on finit d'indiquer par des chiffres, le message d'erreur est erroné
      (3 chars minimum).
   9. (18/edit_template): Note immédiatement une erreur lors d'une tentative de renommage.
   10. (18/edit_template): Impossible de créer un template qui porterait le même nom que le template d'un autre tricount.
   11. (22/edit_profile): Il est possible de mettre des espaces dans le nom de domaine (par exemple test@E  P  F  C.eu).
   12. (22/edit_profile): Il est possible d'introduire "  A" (espace/espace/A) en full name.

### Liste des fonctionnalités supplémentaires

  * AUCUNE pour l'instant.Mais il nous apparaissait pertinent
        d'envisager la mise en place de certaines fonctionnalités comme :
    1. Une fonctionnalité de "balance générale" pour un certain
       ensemble d'utilisateurs qui irait agréger les balances de tous les tricounts
       où ces utilisateurs sont présents.
    2. Développer le profil des utilisateurs pour y ajouter des statistiques du type :
	      -Participe à x tricounts
          -A créé x tricounts
	      -Doit x€ à y participants
	      -...
    3. Dans le même ordre d'idée, un listing récapitulatif des dépenses effectuées par un utilisateur

### Liste des UC de chaque étudiant

  * Hadrien : list_tricounts, change_password, add_tricount, delete_participant, logout
  * Basma : view_tricount, view_balance, edit_operation
  * Bruno : signup, login, edit_tricount, add_participant
  * Ilham : edit_profile, add_operation, view_template, delete_template
  * Kathline : profile, view_operation, delete_operation
  * Nelson : apply_template, add_template, edit_template, delete_tricount

...
