import java.util.Scanner;

public class DilemmeDuPrisonnier {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int     scoreUtilisateur = 0,
                scorePC = 0,
                strategiePC = 4;    // Changer le numéro pour changer la stratégie

        System.out.println("Bienvenu au Dilemme du Prisonnier");
        System.out.println("Choisissez la lettre s pour Silence ou d pour Dénoncer");

        for(int i = 1; i < 11; i++){
            // Je récupère le choix utilisateur (juste la première lettre)
            System.out.println("(s)ilence ou (d)enonciation ?");
            char choixUtilsateur = s.nextLine().charAt(0);

            // Stratégies PC
            char choixPC;
            if(strategiePC == 1){
                // Stratégie 1 : Silence de la part du PC
                choixPC = 's';
            } else if(strategiePC == 2){
                // Stratégie 2 : répondre systématiquement "silence" mais dénoncer au dernier coup
                if(i < 11){
                    choixPC = 's';
                } else {
                    choixPC = 'd';
                }
            } else if(strategiePC == 3){
                // Stratégie 3 : dénoncer systématiquement
                choixPC = 'd';
            } else if(strategiePC == 4){
                // Stratégie 4 : rester silencieux au premier coup puis répondre comme le coup précédent de l’adversaire
                if(i < 11){
                    choixPC = 'd';
                } else {
                    choixPC = 's';
                }
            } else {
                // Je fais jouer l'aléatoire pour le PC
                double aleatoire = Math.random();
                if(aleatoire < 0.5){
                    choixPC = 's';
                } else {
                    choixPC = 'd';
                }
            }

            if(choixUtilsateur == 's' && choixPC == 's'){
                // Silence des 2 parts
                scoreUtilisateur++;
                scorePC++;
                System.out.println(i + ": Vous restez silencieux, je reste silencieux. Joueur : " + scoreUtilisateur + " Ordi : " + scorePC);
            } else if (choixUtilsateur == 's' && choixPC == 'd'){
                // Silence de ma part, PC qui dénonce
                scoreUtilisateur += 5;
                System.out.println(i + ": Vous restez silencieux, je vous dénonce. Joueur : " + scoreUtilisateur + " Ordi : " + scorePC);
            } else if (choixUtilsateur == 'd' && choixPC == 's'){
                // Silence de PC, je dénonce
                scorePC += 5;
                System.out.println(i + ": Vous me dénoncez, je reste silencieux. Joueur : " + scoreUtilisateur + " Ordi : " + scorePC);
            } else {
                // On se dénonce mutuellement
                scoreUtilisateur += 3;
                scorePC += 3;
                System.out.println(i + ": Vous me dénoncez, je vous dénonce. Joueur : " + scoreUtilisateur + " Ordi : " + scorePC);
            }
        }
    }
}