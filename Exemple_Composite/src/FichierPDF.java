public class FichierPDF extends ElementFichier {

    public FichierPDF(String nom) {
        super(nom, "pdf");
    }

    @Override
    public void decrire() {
        System.out.println("Fichier [" + type + "] : " + nom);
    }
}