const ideasData = {
    design: [
        "Créer une interface de application mobile inspirée du style brutaliste avec des couleurs néon.",
        "Redessiner le site web d'une institution publique locale en mode 'Dark Mode futuristic'.",
        "Imaginer une collection d'affiches minimalistes représentant les films cultes par leurs couleurs dominantes.",
        "Concevoir un système de design complet basé sur des formes géométriques organiques."
    ],
    tech: [
        "Développer une extension navigateur qui résume les articles de presse en 3 puces clés grâce à l'IA.",
        "Créer un jeu multijoueur minimaliste dans le terminal en ligne de commande (CLI).",
        "Coder un outil de tableau blanc collaboratif en temps réel avec WebSockets.",
        "Développer une application mobile de suivi d'habitudes avec des graphismes rétro inspirés de la GameBoy."
    ],
    writing: [
        "Écrire une nouvelle de science-fiction dont le protagoniste découvre qu'il est un PNJ dans un jeu vidéo.",
        "Rédiger un manifeste pour une société future où le temps est la seule monnaie d'échange.",
        "Imaginer le journal intime d'un astronaute seul sur une station spatiale abandonnée.",
        "Créer une série de micro-fictions de 100 mots basées sur des objets du quotidien."
    ],
    business: [
        "Lancer une micro-SaaS de génération automatique de newsletters thématiques pour créateurs de contenu.",
        "Créer une marketplace éco-responsable pour louer du matériel de bricolage entre voisins.",
        "Imaginer un service d'abonnement mystère de livres rares de seconde main.",
        "Proposer une plateforme de mise en relation entre artisans locaux et designers numériques."
    ]
};

const ideaText = document.getElementById('ideaText');
const generateBtn = document.getElementById('generateBtn');
const categorySelect = document.getElementById('categorySelect');

function getRandomIdea() {
    const selectedCategory = categorySelect.value;
    let pool = [];

    if (selectedCategory === 'all') {
        Object.values(ideasData).forEach(categoryArray => {
            pool.push(...categoryArray);
        });
    } else {
        pool = ideasData[selectedCategory] || [];
    }

    if (pool.length === 0) return "Aucune idée disponible dans cette catégorie.";

    const randomIndex = Math.floor(Math.random() * pool.length);
    
    // Animation d'effet de fondu
    ideaText.style.opacity = 0;
    setTimeout(() => {
        ideaText.textContent = pool[randomIndex];
        ideaText.style.opacity = 1;
    }, 200);
}

// Style CSS pour l'animation de transition
ideaText.style.transition = 'opacity 0.2s ease-in-out';

generateBtn.addEventListener('click', getRandomIdea);

// Générer une idée au chargement de la page
window.addEventListener('DOMContentLoaded', () => {
    getRandomIdea();
});
