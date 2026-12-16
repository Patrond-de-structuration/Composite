


public class FichierWord extends ElementFichier {

    public FichierWord(String nom) {
        super(nom, "word");
    }

    @Override
    public void decrire() {
        System.out.println("Fichier [" + type + "] : " + nom);
    }
}