document.addEventListener('DOMContentLoaded', () => {

    // --- 1. Gestion du bouton "Acheter" avec Spring Boot ---
    const buyButton = document.getElementById('btn-acheter');
    
    if (buyButton) {
        buyButton.addEventListener('click', async () => {
            
            // On demande confirmation à l'utilisateur
            const confirmPurchase = confirm('Voulez-vous valider cet achat ?');
            if (!confirmPurchase) return; // Si "Annuler", on arrête tout.

            // On récupère l'ID de la voiture depuis le bouton HTML
            const idAnnonce = buyButton.getAttribute('data-id-annonce');

            // On récupère l'ID du client RÉELLEMENT connecté (injecté par Thymeleaf).
            // S'il est vide, c'est que personne n'est connecté : on redirige vers la connexion.
            const idClientAttr = buyButton.getAttribute('data-id-client');
            if (!idClientAttr) {
                alert("Veuillez vous connecter pour effectuer un achat.");
                window.location.href = '/login';
                return;
            }
            const idClient = parseInt(idClientAttr);

            // On change le texte du bouton pour faire patienter l'utilisateur
            const texteOriginal = buyButton.innerHTML;
            buyButton.innerHTML = "Transaction en cours...";
            buyButton.disabled = true;

            try {
                // Le "facteur" s'en va : On envoie la requête à Spring Boot
                const reponse = await fetch('/api/achats', {
                    method: 'POST', // POST car on "envoie" une donnée pour créer un achat
                    headers: {
                        'Content-Type': 'application/json' // On prévient que le colis est du JSON
                    },
                    body: JSON.stringify({
                        idClient: idClient,
                        idAnnonce: parseInt(idAnnonce)
                    }) // C'est ici qu'on remplit le AchatRequest.java !
                });

                // On ouvre la réponse de Spring Boot (notre ApiResponse.java)
                const donnees = await reponse.json();

                // On vérifie le code de statut (200 = OK, 400 = Erreur)
                if (reponse.ok && donnees.success) {
                    // SUCCÈS ! L'achat a fonctionné.
                    alert("🎉 " + donnees.message);
                    
                    // On modifie l'interface pour montrer que c'est vendu
                    buyButton.innerHTML = "Véhicule Vendu";
                    buyButton.style.backgroundColor = "green";
                    buyButton.style.color = "white";
                    buyButton.style.borderColor = "green";
                } else {
                    // ÉCHEC : Pas assez d'argent ou déjà vendu
                    alert("❌ " + donnees.message);
                    
                    // On remet le bouton à la normale
                    buyButton.innerHTML = texteOriginal;
                    buyButton.disabled = false;
                }

            } catch (erreur) {
                // Si le serveur Spring Boot est éteint ou a planté
                alert("⚠️ Impossible de contacter le serveur. Veuillez réessayer plus tard.");
                console.error("Erreur serveur :", erreur);
                
                buyButton.innerHTML = texteOriginal;
                buyButton.disabled = false;
            }
        });
    }

    // --- 2. Gestion du bouton "Ajouter aux favoris" ---
    const favoriteButton = document.querySelector('.secondary-btn');
    let isFavorite = false; // État initial

    if (favoriteButton) {
        favoriteButton.addEventListener('click', () => {
            isFavorite = !isFavorite; // On inverse l'état
            
            if (isFavorite) {
                favoriteButton.innerHTML = '❤️ Dans vos favoris';
                // Changement de style dynamique
                favoriteButton.style.backgroundColor = '#7a0b1c';
                favoriteButton.style.color = '#ffffff';
            } else {
                favoriteButton.innerHTML = 'Ajouter aux favoris';
                // Retour au style initial
                favoriteButton.style.backgroundColor = '#ffffff';
                favoriteButton.style.color = '#7a0b1c';
            }
        });
    }

    // --- 3. Animation de la barre de recherche (Bonus UX) ---
    const searchIcon = document.querySelector('.search-icon');
    
    if (searchIcon) {
        searchIcon.addEventListener('click', () => {
            alert('La fonction de recherche globale sera bientôt connectée à la base de données !');
        });
    }

    // --- 4. Gestion du Menu Mobile (Bouton Hamburger) ---
    const menuBtn = document.querySelector('.menu-btn');
    
    if (menuBtn) {
        menuBtn.addEventListener('click', () => {
            // Ici, vous pourriez faire apparaître un menu latéral
            console.log('Ouverture du menu principal');
        });
    }
});