#!/bin/bash

# Vérification si un dossier a été passé en paramètre
if [ -z "$1" ]; then
    echo "Usage: $0 /chemin/du/dossier"
    exit 1
fi

TARGET_DIR="$1"

# Vérifie si le dossier existe vraiment
if [ ! -d "$TARGET_DIR" ]; then
    echo "Erreur : Le dossier '$TARGET_DIR' n'existe pas."
    exit 1
fi

# Utilisation de find avec -depth pour renommer d'abord les fichiers, puis les dossiers parents
find "$TARGET_DIR" -depth ! -name "." | while read -r item; do
    # On extrait le chemin du dossier et le nom de l'élément
    dir=$(dirname "$item")
    base=$(basename "$item")
    
    # On convertit le nom en minuscules
    lower_base=$(echo "$base" | tr '[:upper:]' '[:lower:]')
    
    # Si le nom est déjà en minuscules, on ne fait rien
    if [ "$base" != "$lower_base" ]; then
        mv "$item" "$dir/$lower_base"
        echo "Renommé : $base -> $lower_base"
    fi
done

echo "Terminé ! Tous les fichiers et dossiers sont en minuscules."