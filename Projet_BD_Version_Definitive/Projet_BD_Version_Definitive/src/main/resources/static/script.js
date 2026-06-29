const container = document.getElementById('container');
const registerBtn = document.getElementById('register');
const loginBtn = document.getElementById('login');

registerBtn.addEventListener('click', () => {
    container.classList.add("active");
});

loginBtn.addEventListener('click', () => {
    container.classList.remove("active");
});

//les traductions de chaque texte, mot, lien, du login, etc
const translations = {
    EN: {
        "Title-website": "Login",
        "title-create": "Create account",
        "title-user": "User",
        "paragr": "Enter your details to sign in",
        "paragr2": "Create an account with your info",
        "commentaire1": "or use your email for registration",
        "commentaire2": "or use your email password",
        "Sign-in": "Sign In",
        "connexion": "Create account",
        "already-account": "Already have an account?",
        "no-account": "Don't have an account?",
        "placeholder-name": "Lastname",
        "placeholder-firstname": "Firstname",
        "placeholder-email": "Email",
        "placeholder-password": "Password",
    },
    FR: {
        "Title-website": "Connexion",
        "title-create": "Créer un compte",
        "title-user": "Utilisateur",
        "paragr": "Entrez vos détails pour vous connecter",
        "paragr2": "Créez un compte avec vos infos",
        "commentaire1": "ou utilisez votre email pour vous enregistrer",
        "commentaire2": "ou utilisez votre email et mot de passe",
        "Sign-in": "Se connecter",
        "connexion": "Créer un compte",
        "already-account": "Vous avez déjà un compte ?",
        "no-account": "Vous n'avez pas de compte ?",
        "placeholder-name": "Nom",
        "placeholder-firstname": "Prénom",
        "placeholder-email": "Email",
        "placeholder-password": "Mot de passe",
    }
};

//la fonction qui prend language en paramètre soit EN soit FR
const setLanguage = (language) => {
    
    // on recherche les balises, etc qui ont un data-keyS
    const elements = document.querySelectorAll("[data-key]");
    
    //parcours les elements de la liste const elements
    elements.forEach(element => {
        
        //lit la valeur de l'étiquette data-key
        const key = element.getAttribute("data-key");
        const text = translations[language][key];
        
        //vérifie si une traduciton existe
        if (text) {
            
            // Gestion spéciale pour les inputs (placeholder)
            if (element.tagName === "INPUT") {
                element.placeholder = text; //change le placeholder
            } else {
                element.innerText = text; //change le reste (titre, button, etc)
            }
        }
    });
};

//Les deux menus de langue
const langSelect  = document.getElementById("EN-FR");
const langSelect2 = document.getElementById("EN-FR2");

//Une seule fonction : traduit ET synchronise les deux menus
function changerLangue(language) {
    setLanguage(language);
    langSelect.value  = language;   // met à jour le menu de gauche
    langSelect2.value = language;   // met à jour le menu de droite
}
// On écoute le changement de sélection
langSelect.addEventListener("change", (e) => {
    
    // On récupère le choix de la langue de la page
    e.preventDefault();

    //Applique la traduction de la page
    changerLangue(e.target.value);
});

// On écoute le changement de sélection
langSelect2.addEventListener("change", (e) => {
    
    // On récupère le choix de la langue de la page
    e.preventDefault();
    
    //Applique la traduction de la page
    changerLangue(e.target.value);
});