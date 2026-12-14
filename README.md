# 🚀 Manp - Projet Hybride (Android & Web)

Bienvenue sur le dépôt officiel du projet **Manp**. Ce dépôt héberge une application mobile Android native ainsi qu'une application web interactive moderne.

---

## 📋 Table des matières
1. [Architecture du Projet](#-architecture-du-projet)
2. [Application Mobile Android](#-application-mobile-android)
3. [Application Web Statique](#-application-web-statique)
4. [CI/CD & GitHub Actions](#-cicd--github-actions)
5. [Auteur & Contribution](#-auteur--contribution)

---

## 🏛️ 1. Architecture du Projet

Le dépôt est structuré de la manière suivante :
- **`/app`** : Code source complet de l'application Android native (Kotlin / XML).
- **`.github/workflows/`** : Pipelines d'intégration continue (GitHub Actions).
- **Racine du dépôt** : Fichiers de l'application Web (`index.html`, `style.css`, `script.js`).

---

## 📱 2. Application Mobile Android (Kotlin)

L'application Android propose un quiz interactif dynamique.

### 🛠️ Prérequis techniques
- **Android Studio** (dernière version recommandée)
- **JDK 17** ou supérieur
- **SDK Android** (API 24 minimum, API 34 recommandée)

### 🚀 Lancement en local
1. Clonez le dépôt :
   ```bash
   git clone https://github.com/nps-nelson/manp.git
   ```
2. Ouvrez le dossier du projet dans **Android Studio**.
3. Laissez Gradle synchroniser les dépendances.
4. Lancez l'application sur un émulateur ou un appareil physique.

---

## 🌐 3. Application Web Statique

Le projet inclut également une version web interactive légère et rapide.

- **🌍 URL en ligne (GitHub Pages)** : [https://nps-nelson.github.io/manp/](https://nps-nelson.github.io/manp/)

### 💻 Lancement en local (Web)
Aucune installation complexe n'est requise :
1. Ouvrez le fichier `index.html` directement dans votre navigateur web, ou
2. Utilisez l'extension **Live Server** sur Visual Studio Code pour un rechargement automatique à chaque modification.

---

## ⚙️ 4. CI/CD & GitHub Actions

Le projet utilise **GitHub Actions** pour automatiser la construction et le déploiement :
- **Compilation Android** : À chaque `push` sur la branche `main`, un workflow compile l'application et génère un APK Debug.
  - *Pour récupérer l'APK* : Allez dans l'onglet **Actions** du dépôt GitHub $\rightarrow$ Sélectionnez la dernière exécution $\rightarrow$ Téléchargez l'artefact `app-debug`.
- **GitHub Pages** : Le site web statique est automatiquement publié et mis à jour en ligne.

---

## 👥 5. Auteur & Contribution

Projet développé et maintenu par **nps-nelson**. Les contributions, suggestions et signalements de bugs sont les bienvenus via les *Issues* et *Pull Requests*.
