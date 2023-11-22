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

  * view_operation (11) :
    1. Boutons up&down : la mise à jour de la visibilité des boutons n'est pas immédiate après l'appel de la méthode,
    il faut appuyer à nouveau dessus pour qu'ils se désactivent comme attendu (selon première ou dernière dépense).
  * add_operation (12) : 
    2. Les modifications apportées sur la repartition qu'on sauvegarde comme template ne s'applique qu'une seul fois.
    3. La position de la répartition change de position une fois on applique un template.
  * ...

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
