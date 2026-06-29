//récuperer l'input, button et chat window
const input = document.getElementById('input_message');
const btn = document.getElementById('button_send');
const chatWindow = document.querySelector('.chat_window');

//contient les réponses chattroll et pouvoir être modifier pour en fnction de la langue
let trollReplies = [
    "Alors... je vais regarder ça. Ah en fait non je ne sais pas t'aider",
    "Désolé, j'ai la flemme de travailler aujourd'hui. A la prochaine fois bisous.",
    "Je suis dans l'incapacité de vous aider, aidez-vous vous même.",
    "Erreur 404 : Aucune aide n'est disponible.",
    "C'est ton dernier mot ? Parce que je sais pas quoi faire..."
];

//Les traductions
const translations = {
    FR: {
        "titre": "Robert votre assistant",
        "placeholder": "Demande tout ce que tu veux à Robert...",
        "bot_replies": [
            "Alors... je vais regarder ça. Ah en fait non je ne sais pas t'aider",
            "Désolé, j'ai la flemme de travailler aujourd'hui. A la prochaine fois bisous.",
            "Je suis dans l'incapacité de vous aider, aidez-vous vous même.",
            "Erreur 404 : Aucune aide n'est disponible.",
            "C'est ton dernier mot ? Parce que je sais pas quoi faire..."
        ]
    },
    EN: {
        "titre": "Robert your assistant",
        "placeholder": "Ask Robert whatever you want...",
        "bot_replies": [
            "So... let me look into that. Ah actually no, I can't help you.",
            "Sorry, too lazy to work today. See you next time, kisses.",
            "I am unable to help you, help yourself.",
            "Error 404: No help available.",
            "Is that your final answer? Because I have no idea what to do..."
        ]
    }
};


// fonction pour le choix de la langue
const setLanguage = (language) => {
    const elements = document.querySelectorAll("[data-key]");
    
    elements.forEach(element => {
        const key = element.getAttribute("data-key");
        const text = translations[language][key];
        
        if (text) {
            if (element.tagName === "INPUT") {
                element.placeholder = text; //remplace input 
            } else {
                element.innerText = text; //remplace le reste
            }
        }
    });

    //les phrases du bot par celles de la bonne langue 
    trollReplies = translations[language]["bot_replies"];
};

//on récupère la langue choisie
const langSelect = document.getElementById("select_language");
langSelect.addEventListener("change", (e) => {
    setLanguage(e.target.value);
});


function addMessage(text, type) {
    const balise_message = document.createElement('div'); //vu qu'on modifie pas le code html on crée une balise div
    balise_message.classList.add('bubble', type); //pour qu'il récupère son style css
    balise_message.innerText = text; //le texte qu'on envoie au chat
    chatWindow.appendChild(balise_message); //pour ajouter dans le chat   
    
    // S'il y a trop de message cela défile le chat tout seul
    chatWindow.scrollTop = chatWindow.scrollHeight; 
}

btn.addEventListener('click', () => {
    const msg = input.value;
    if (msg.trim() !== "") {
        // On affiche le message du user
        addMessage(msg, 'user-msg');
        input.value = ""; // On vide l'input

        // Le chat prend 2sec avant de répondre
        setTimeout(() => {
            const randomReply = trollReplies[Math.floor(Math.random() * trollReplies.length)]; //prend un rendom en arrondissant vers le bas par à la longueur de trollreplies
            addMessage(randomReply, 'bot-msg');
        }, 2000);
    }
});
