import java.io.*;

public class TP9 {
    public static void main(String[] args) throws IOException{
        System.out.println("Annuaire Java");

        ajouter("MARIE 645345");
        ajouter("LEO 223112") ;

        afficher();

        System.out.println(rechercher("MARIE"));
    }

    public static void ajouter(String s) throws IOException{
        FileWriter fw = new FileWriter("annuaire.txt", true);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(s);
        bw.newLine();
        bw.close();
    }

    public static void afficher() throws IOException{
        FileReader fr = new FileReader("annuaire.txt");
        BufferedReader br = new BufferedReader(fr);

        // Je récupère la première ligne
        String ligne = br.readLine();

       while(ligne != null){
           System.out.println(ligne);
           ligne = br.readLine();
       }
    }

    public static String rechercher(String nom) throws IOException {
        String numero = "";

        FileReader fr = new FileReader("annuaire.txt");
        BufferedReader br = new BufferedReader(fr);

        // Je récupère la première ligne
        String ligne = br.readLine();

        while (ligne != null && numero.equals("")) {
            String nomExtraitDepuisLigne = ligne.substring(0, nom.length());

            if (nomExtraitDepuisLigne.equals(nom)) {
                numero = ligne.substring(nom.length() + 1);     // + 1 c'est pour sauter l'espace entre le nom et le numéro
            }

            ligne = br.readLine();
        }

        if (numero.equals(""))
            return "INEXISTANT";
        else
            return numero;
    }
}
