public class FichierTXT extends ElementFichier {

    public FichierTXT(String nom) {
        super(nom, "txt");
    }

    @Override
    public void decrire() {
        System.out.println("Fichier [" + type + "] : " + nom);
    }
}