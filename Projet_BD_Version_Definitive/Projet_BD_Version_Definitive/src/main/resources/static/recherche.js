async function lancerRecherche() {
    const q       = document.getElementById('alpha').value;
    const marque  = document.getElementById('filtre-marque').value; //cherhcer l'option sélectionnée
    const prixMax = document.getElementById('filtre-prix-max').value;

    const params = new URLSearchParams();
    if (q)       params.append('q', q);
    if (prixMax) params.append('prixMax', prixMax);

    const response = await fetch('/api/annonces?' + params.toString());
    
    if (response.ok) {
        let resultats = await response.json();

        remplirMenuMarques(resultats);

        // Filtre marque côté JS
        if (marque) { //si une marque est sélectionnée
            resultats = resultats.filter(a => 
                a.vehicule.marque && a.vehicule.marque.nom_marque === marque //si la marque du véhicule correspond à celle choisie
            );
        }

        afficherVoitures(resultats);
    }
}

function afficherVoitures(annonces) {
    const container = document.getElementById('resultats');
    container.innerHTML = '';

    if (annonces.length === 0) {
        container.innerHTML = '<p>Aucun résultat trouvé.</p>';
        return;
    }

    for (const a of annonces) {
        const box = document.createElement('div');
        box.className = 'box';

        const estVendu = (a.statut === 'Vendu');

        box.style.cursor = 'pointer'; // Pour que la souris change de forme //

       //  On ajoute l'action de clic qui manquait //
        box.onclick = () => {
            window.location.href = `/annonce/${a.ID_annonce || a.id_annonce}`;
        };

        // Badge "VENDU" si l'annonce n'est plus disponible
        const badgeVendu = estVendu
            ? `<span style="position:absolute;top:10px;left:10px;background:#b00020;color:#fff;
                            padding:4px 10px;border-radius:6px;font-weight:bold;font-size:0.8rem;">VENDU</span>` //afficher vendu
            : '';

        box.style.position = 'relative'; //position du "vendu"

        box.innerHTML = `
            ${badgeVendu}
            <img src="/images/${a.photo}" alt="Photo" style="${estVendu ? 'opacity:0.55;' : ''}">
            <div class="box-infos">
                <h3>${a.vehicule.marque ? a.vehicule.marque.nom_marque : ''} ${a.vehicule.modele}</h3>
                <p class="annee-km">${a.vehicule.annee} • ${a.vehicule.kilometrage} km</p>
                <p class="prix">${a.prix_actuel} €</p>
            </div>
        `;
        container.appendChild(box);
    }
}

// Remplit le menu déroulant des marques à partir des annonces reçues (une seule fois).
// Les value du menu viennent directement de la base => la comparaison correspond toujours.
let menuMarquesRempli = false;
function remplirMenuMarques(annonces) {
    if (menuMarquesRempli) return;
    const select = document.getElementById('filtre-marque');
    if (!select) return;

    const marques = [...new Set(
        annonces
            .map(a => (a.vehicule && a.vehicule.marque) ? a.vehicule.marque.nom_marque : null)
            .filter(Boolean)
    )].sort();

    select.innerHTML = '<option value="">Toutes les marques</option>';
    for (const m of marques) {
        const opt = document.createElement('option');
        opt.value = m;
        opt.textContent = m;
        select.appendChild(opt);
    }
    menuMarquesRempli = true;
}

document.getElementById('alpha').addEventListener('input', lancerRecherche);
document.getElementById('filtre-marque').addEventListener('change', lancerRecherche);
document.getElementById('filtre-prix-max').addEventListener('input', lancerRecherche);

lancerRecherche();

//Gestion des alertes de sécurité
document.addEventListener('DOMContentLoaded', () => {
    const urlParams = new URLSearchParams(window.location.search);
    const error = urlParams.get('error');

    if (error === 'acces_compta_refuse') {
        alert("🔒 Accès refusé : Seul le service financier peut accéder à la comptabilité.");
    } else if (error === 'acces_admin_refuse') {
        alert("🔒 Accès refusé : Vous n'avez pas les droits d'administration.");
    }
});