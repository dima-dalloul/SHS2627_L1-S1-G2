// Le jeu de la vie (Conway)
import java.awt.Color;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class JeuDeLaVieBasic {

	final static int GSIZE = 32; // taille de la grille

	public static void initializeGridVersionClassique(boolean[][] grille) {
		// initialisation de la grille
		for (int i = 0; i < GSIZE; i++) {
			for (int j = 0; j < GSIZE; j++) {
				grille[i][j] = false;
			}
		}

		// Initialisation du planeur / glider
		grille[3][1] = true;
		grille[4][2] = true;
		grille[2][3] = true;
		grille[3][3] = true;
		grille[4][3] = true;
	}

	public static void drawGrid(boolean[][] grille, PixelScreen screen) {
		// affiche la grille
		for (int i = 0; i < GSIZE; i++) {
			for (int j = 0; j < GSIZE; j++) {
				if (grille[i][j])
					screen.updatePixel(i, j, Color.BLACK);
				else
					screen.updatePixel(i, j, Color.WHITE);
			}
		}
	}

	public static boolean[][] updateGridVersionClassique(boolean[][] grille) {
		// calcule l'état suivant de la grille
		boolean[][] update = new boolean[GSIZE][GSIZE];
		for(int i = 0; i < grille.length; i++){
			for(int j = 0; j < grille[i].length; j++){
				// Règle 1 : Une case morte possédant exactement trois voisines vivantes
				//parmi les 8 devient vivante (elle naît), sinon elle reste morte.
				if(grille[i][j] == false && countAliveNeighbors(grille, i, j) == 3){
					update[i][j] = true;
				}

				// Règle 2 : Une case vivante possédant deux ou trois voisines vivantes le
				//reste, sinon elle meurt
				else if(grille[i][j] == true && (
						(countAliveNeighbors(grille, i, j) == 2)) ||
						((countAliveNeighbors(grille, i, j) == 3))
				) {
					update[i][j] = true;
				} else {
					update[i][j] = false;
				}

			}
		}
		return(update);
	}

	public static void main(String[] args) throws IOException {
		boolean[][] grille = new boolean[GSIZE][GSIZE];

		// Version classique du jeu de la vie
		//initializeGridVersionClassique(grille);

		// Version Highlife du jeu de la vie
		//initializeGridVersionHighLife(grille);

		// Version classique du jeu de la vie avec import fichier
		initializeGridVersionClassiqueAvecImportFichier(grille);

		PixelScreen viewer = new PixelScreen(GSIZE, GSIZE,16);
		System.out.println(countAliveNeighbors(grille,2,2));
		while(true) {
			drawGrid(grille,viewer);
			viewer.refreshAfter(64);

			// Mise à jour selon la version classique du jeu de la vie
			grille=updateGridVersionClassique(grille);

			// Mise à jour selon la version Highlife du jeu de la vie
			//grille=updateGridVersionHighLife(grille);
		}
	}

	public static int countAliveNeighbors(boolean[][] grille, int positionI, int positionJ){
    	int totalVoisinsVivants = 0;
		// Case (i-1, j-1)
		if(positionI > 0 && positionJ > 0 && grille[positionI-1][positionJ-1] == true)
			totalVoisinsVivants++;

		// Case (i-1, j)
		if(positionI > 0 && grille[positionI-1][positionJ] == true)
			totalVoisinsVivants++;

		// Case (i-1, j+1)
		if(positionI > 0 && positionJ < (GSIZE - 1) && grille[positionI-1][positionJ+1] == true)
			totalVoisinsVivants++;

		// Case (i, j-1)
		if(positionJ > 0 && grille[positionI][positionJ-1] == true)
			totalVoisinsVivants++;

		// Case (i, j+1)
		if(positionJ < (GSIZE - 1) && grille[positionI][positionJ+1] == true)
			totalVoisinsVivants++;

		// Case (i+1, j-1)
		if(positionI < (GSIZE - 1) && positionJ > 0 && grille[positionI+1][positionJ-1] == true)
			totalVoisinsVivants++;

		// Case (i+1, j)
		if(positionI < (GSIZE - 1) && grille[positionI+1][positionJ] == true)
			totalVoisinsVivants++;

		// Case (i+1, j+1)
		if(positionI < (GSIZE - 1) && positionJ < (GSIZE - 1) && grille[positionI+1][positionJ+1] == true)
			totalVoisinsVivants++;

		return totalVoisinsVivants;
	}

	/**
	 * Initialisation de la grille selon la version Highlife du jeu de la vie
	 * @param grille
	 */
	public static void initializeGridVersionHighLife(boolean[][] grille) {
		// initialisation de la grille
		for (int i = 0; i < GSIZE; i++) {
			for (int j = 0; j < GSIZE; j++) {
				grille[i][j] = false;
			}
		}

		// Initialisation du planeur / glider
		grille[4][3] = true;
		grille[5][3] = true;
		grille[6][3] = true;
		grille[3][4] = true;
		grille[3][5] = true;
		grille[3][6] = true;
	}

	/**
	 * Mise à jour de la grille selon la version Highlife du jeu de la vie
	 * @param grille
	 * @return
	 */
	public static boolean[][] updateGridVersionHighLife(boolean[][] grille) {
		// calcule l'état suivant de la grille
		boolean[][] update = new boolean[GSIZE][GSIZE];
		for(int i = 0; i < grille.length; i++){
			for(int j = 0; j < grille[i].length; j++){
				// Règle 1 : une cellule morte y naît à l'étape suivante si elle est entourée de 3 ou 6 voisines vivantes.
				if(grille[i][j] == false && (
						countAliveNeighbors(grille, i, j) == 3 ||
						countAliveNeighbors(grille, i, j) == 6)
				){
					update[i][j] = true;
				}

				// Règle 2 : une cellule vivante survit à l'étape suivante si elle est entourée de deux ou trois cellules
				// vivantes
				else if(grille[i][j] == true && (
						countAliveNeighbors(grille, i, j) == 2 ||
						countAliveNeighbors(grille, i, j) == 3)
				){
					update[i][j] = true;
				} else {
					update[i][j] = false;
				}
			}
		}
		return(update);
	}


	/**
	 * Initialisation du jeu de la vie avec un import fichier
	 * @param grille
	 */
	public static void initializeGridVersionClassiqueAvecImportFichier(boolean[][] grille) throws IOException {
		FileReader fr = new FileReader("grille-texte.txt");
		BufferedReader br = new BufferedReader(fr);

		String ligne = br.readLine();

		// initialisation de la grille
		for (int i = 0; i < GSIZE; i++) {
			for (int j = 0; j < GSIZE; j++) {
				if(ligne != null && j < ligne.length() && ligne.charAt(j) == 'O')
					grille[i][j] = true;
				else
					grille[i][j] = false;
			}

			ligne = br.readLine();
		}

		// fermeture des flux de lecture
		br.close();
		fr.close();
	}
}