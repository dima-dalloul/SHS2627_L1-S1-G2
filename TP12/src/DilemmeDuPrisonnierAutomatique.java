import java.util.Scanner;

public class DilemmeDuPrisonnierAutomatique {
    public static void main(String[] args){
        int     scoreJoueur1 = 0,
                scoreJoueur2 = 0,
                nombreTotalDeParties = 1000,
                nbVictoiresJoueur1 = 0,
                nbVictoiresJoueur2 = 0,
                nbEgalites = 0;
        char choixJoueur1, choixJoueur2;
        Scanner s = new Scanner(System.in);

        System.out.println("Bienvenu au Dilemme du Prisonnier");
        System.out.println("Nous allons voir le pourcentage de réussite des différentes stratégies");

        for(int i = 1; i < 5; i++){
            System.out.println("Joueur 1 - Stratégie " + i);
            for(int j = 1; j < 5; j++){
                System.out.println("Joueur 2 - Stratégie " + j);
                for(int k = 0; k < nombreTotalDeParties; k++){
                    for(int l = 0; l < 10; l++){
                        choixJoueur1 = stratgiePC(i, l, 10);
                        choixJoueur2 = stratgiePC(j, l, 10);
                        if(choixJoueur1 == 's' && choixJoueur2 == 's'){
                            scoreJoueur1++;
                            scoreJoueur2++;
                        } else if (choixJoueur1 == 's' && choixJoueur2 == 'd'){
                            scoreJoueur1 += 5;
                        } else if (choixJoueur1 == 'd' && choixJoueur2 == 's'){
                            scoreJoueur2 += 5;
                        } else if (choixJoueur1 == 'd' && choixJoueur2 == 'd'){
                            scoreJoueur1 += 3;
                            scoreJoueur2 += 3;
                        }
                    }
                    if(scoreJoueur1 < scoreJoueur2)
                        nbVictoiresJoueur1++;
                    else if(scoreJoueur2 < scoreJoueur1)
                        nbVictoiresJoueur2++;
                    else
                        nbEgalites++;
                }
                System.out.println("Score final - Stratégie " + i +  " vs Stratégie " + j);
                System.out.println("Victoires J1 : " + nbVictoiresJoueur1 /10 + "% - Victoires J2 : " + nbVictoiresJoueur2 /10 + "% - Égalités : " + nbEgalites /10 + "%");
                scoreJoueur1 = 0;
                scoreJoueur2 = 0;
                nbVictoiresJoueur1 = 0;
                nbVictoiresJoueur2 = 0;
                nbEgalites = 0;
            }
        }
    }

    public static char stratgiePC(int numeroStrategie, int partieEnCours, int nombreTotalParties){
        char choixPC = ' ';

        if(numeroStrategie == 1){
            // Silence total
            choixPC = 's';
        } else if(numeroStrategie == 2){
            // répondre systématiquement "silence" mais dénoncer au dernier coup
            if(partieEnCours != nombreTotalParties)
                choixPC = 's';
            else
                choixPC = 'd';
        } else if(numeroStrategie == 3){
            // Dénoncer toujours
            choixPC = 'd';
        } else if(numeroStrategie == 4){
            // rester silencieux au premier coup puis répondre comme le coup précédent de l’adversaire.
            if(partieEnCours != nombreTotalParties)
                choixPC = 'd';
            else
                choixPC = 's';
        } else {
            // Aléatoire
            double random = Math.random();
            if(random < 0.5)
                choixPC = 's';
            else
                choixPC = 'd';
        }
        return choixPC;
    }
}
