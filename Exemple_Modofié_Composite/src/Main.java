public class Main {
    public static void main(String[] args) {
        ElementFichier racine = new Dossier("racine");
        ElementFichier docs = new Dossier("documents");
        ElementFichier notes = new FichierTXT("notes.txt");
        ElementFichier cours = new FichierPDF("cours.pdf");
        ElementFichier readme = new FichierTXT("lisezmoi.txt");

        docs.ajouter(notes);
        docs.ajouter(cours);

        racine.ajouter(docs);
        racine.ajouter(readme);

        // Appel uniforme : affiche toute l'arborescence
        racine.decrire();

        // Récupérer le 2e élément (index 1) de 'racine'
        System.out.println("--- 2e élément de racine ---");
        racine.obtenir(1).decrire();
    }
}