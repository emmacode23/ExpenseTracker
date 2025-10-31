# Expense Tracker CLI

Un gestionnaire de dépenses en ligne de commande développé en Java pour suivre et gérer vos finances personnelles.

## 📋 Fonctionnalités

### Fonctionnalités principales
- ✅ **Ajouter** des dépenses avec description et montant
- ✅ **Modifier** des dépenses existantes
- ✅ **Supprimer** des dépenses par ID
- ✅ **Lister** toutes les dépenses dans un tableau formaté
- ✅ **Résumé total** de toutes les dépenses
- ✅ **Résumé mensuel** pour des mois spécifiques

### Fonctionnalités avancées
- 🏷️ **Catégories de dépenses** avec filtrage
- 🛡️ **Gestion des erreurs** pour les entrées invalides
- 💾 **Persistance des données** via fichier JSON
- 📊 **Gestion des catégories** avec listing
- 🔍 **Filtres multiples** par mois et catégorie

## 🚀 Installation et Utilisation

### Prérequis
- Java 8 ou supérieur
- Terminal/Invite de commande

### Compilation
```bash
# Compiler tous les fichiers Java
javac ExpenseTracker.java Expense.java ExpenseManager.java FileHandler.java
```

### Utilisation
```bash
# Ajouter une dépense
java ExpenseTracker add --description "Déjeuner" --amount 20 --category "Nourriture"

# Lister toutes les dépenses
java ExpenseTracker list

# Obtenir le résumé total
java ExpenseTracker summary

# Résumé pour un mois spécifique (1-12)
java ExpenseTracker summary --month 8

# Lister les dépenses par catégorie
java ExpenseTracker list --category "Nourriture"

# Modifier une dépense
java ExpenseTracker update --id 1 --description "Petit-déjeuner" --amount 15

# Supprimer une dépense
java ExpenseTracker delete --id 2

# Voir toutes les catégories
java ExpenseTracker categories
```

## 📝 Commandes Disponibles

### `add` - Ajouter une dépense
```bash
java ExpenseTracker add --description <description> --amount <montant> [--category <catégorie>]
```
**Paramètres requis:**
- `--description` : Description de la dépense
- `--amount` : Montant (doit être positif)

**Paramètre optionnel:**
- `--category` : Catégorie (défaut: "General")

### `list` - Lister les dépenses
```bash
java ExpenseTracker list [--category <catégorie>] [--month <1-12>]
```
**Paramètres optionnels:**
- `--category` : Filtrer par catégorie
- `--month` : Filtrer par mois (1-12)

### `update` - Modifier une dépense
```bash
java ExpenseTracker update --id <id> [--description <desc>] [--amount <amt>] [--category <cat>]
```
**Paramètre requis:**
- `--id` : ID de la dépense à modifier

**Paramètres optionnels:**
- `--description` : Nouvelle description
- `--amount` : Nouveau montant
- `--category` : Nouvelle catégorie

### `delete` - Supprimer une dépense
```bash
java ExpenseTracker delete --id <id>
```
**Paramètre requis:**
- `--id` : ID de la dépense à supprimer

### `summary` - Résumé des dépenses
```bash
java ExpenseTracker summary [--month <1-12>] [--category <catégorie>]
```
**Paramètres optionnels:**
- `--month` : Résumé pour un mois spécifique
- `--category` : Résumé pour une catégorie spécifique

### `categories` - Lister les catégories
```bash
java ExpenseTracker categories
```

## 📊 Format de Sortie

### Liste des dépenses
```
# ID  Date       Description          Amount      Category
# --- ---------- -------------------- ----------  ----------
# 1   2024-08-06 Déjeuner             $20.00      Nourriture
# 2   2024-08-06 Essence              $45.50      Transport
```

### Résumé
```
Total expenses: $65.50
Total expenses for August: $65.50
Total expenses for category 'Nourriture': $20.00
```

## 🗃️ Structure des Données

Les données sont sauvegardées dans un fichier `expenses.json` :
```json
[
  {"id":1,"description":"Déjeuner","amount":20.00,"date":"2024-08-06","category":"Nourriture"},
  {"id":2,"description":"Essence","amount":45.50,"date":"2024-08-06","category":"Transport"}
]
```

## 🛠️ Gestion des Erreurs

L'application gère les erreurs suivantes :
- ❌ Montants négatifs ou nuls
- ❌ Descriptions vides
- ❌ IDs de dépenses inexistants
- ❌ Mois invalides (hors 1-12)
- ❌ Paramètres manquants
- ❌ Format de nombre invalide

## 📁 Structure du Projet

```
ExpenseTracker/
├── src/
│   ├── ExpenseTracker.java      # Interface CLI principale
│   ├── Expense.java             # Modèle de données
│   ├── ExpenseManager.java      # Logique métier
│   └── FileHandler.java         # Gestion de la persistance
├── expenses.json                # Fichier de données (auto-généré)
└── README.md                    # Ce fichier
```

## 🔧 Architecture

- **ExpenseTracker.java** : Point d'entrée de l'application, gestion des commandes CLI
- **Expense.java** : Classe modèle représentant une dépense
- **ExpenseManager.java** : Logique métier pour la gestion des dépenses
- **FileHandler.java** : Gestion de la lecture/écriture des données JSON

## 💡 Exemples Complets

### Scénario typique
```bash
# Ajouter plusieurs dépenses
java ExpenseTracker add --description "Courses" --amount 85.30 --category "Alimentation"
java ExpenseTracker add --description "Cinéma" --amount 12.50 --category "Loisirs"
java ExpenseTracker add --description "Loyer" --amount 650.00 --category "Logement"

# Voir le résumé
java ExpenseTracker summary

# Lister les dépenses de loisirs
java ExpenseTracker list --category "Loisirs"

# Modifier une dépense
java ExpenseTracker update --id 2 --amount 15.00

# Voir le résumé du mois courant
java ExpenseTracker summary --month 8
```

## 🎯 Prochaines Améliorations

- [ ] Définir des budgets mensuels par catégorie
- [ ] Alertes de dépassement de budget
- [ ] Export des données en CSV
- [ ] Graphiques et statistiques avancées
- [ ] Interface web complémentaire
- [ ] Synchronisation cloud

## 📄 Licence

Projet éducatif open-source - Libre utilisation et modification