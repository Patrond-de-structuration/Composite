import java.util.List;

public abstract class ElementFichier {
    protected String nom;
    protected String type;

    public ElementFichier(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public abstract void decrire();

    public void ajouter(ElementFichier element) {
        throw new UnsupportedOperationException("Impossible d'ajouter un élément à un fichier simple.");
    }

    public void supprimer(ElementFichier element) {
        throw new UnsupportedOperationException("Impossible de supprimer un élément d'un fichier simple.");
    }

    public ElementFichier obtenir(int index) {
        throw new UnsupportedOperationException("Impossible d'obtenir un sous-élément sur un fichier simple.");
    }

    public String getNom() {
        return nom;
    }

    public String getType() {
        return type;
    }
}