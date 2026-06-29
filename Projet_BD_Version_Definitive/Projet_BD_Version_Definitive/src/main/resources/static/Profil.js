const translations = {
    
    FR: {
        "titre":      "Mon Compte",
        "prenom":     "Prénom :",
        "nom":        "Nom :",
        "email":      "Email :",
        "cree":       "Créé le :",
        "solde":      "Solde de votre compte",
        "vehicules":  "Mes véhicules achetés",
        "aucunAchat": "Aucun achat effectué pour le moment.",
        "retour":     "← Retour au Catalogue",
    },
    
    EN: {
        "titre":      "My Account",
        "prenom":     "First name :",
        "nom":        "Last name :",
        "email":      "Email :",
        "cree":       "Created on :",
        "solde":      "Account balance",
        "vehicules":  "My purchased vehicles",
        "aucunAchat": "No purchase made yet.",
        "retour":     "← Back to Catalogue",
    },
};

const setLanguage = (language) => {
    const elements = document.querySelectorAll("[data-key]");
    elements.forEach(element => {
        const key = element.getAttribute("data-key");
        const text = translations[language][key];
        if (text) {
            element.innerText = text;
        }
    });
};

const langSelect = document.getElementById("select_language");
langSelect.addEventListener("change", (e) => {
    const selectedLanguage = e.target.value;
    setLanguage(selectedLanguage);
});