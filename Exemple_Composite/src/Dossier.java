import java.util.ArrayList;
import java.util.List;

public class Dossier extends ElementFichier {
    private List<ElementFichier> enfants = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, "dossier");
    }

    @Override
    public void decrire() {
        System.out.println("Dossier [" + type + "] : " + nom);
        for (ElementFichier enfant : enfants) {
            enfant.decrire();
        }
    }

    @Override
    public void ajouter(ElementFichier element) {
        enfants.add(element);
    }

    @Override
    public void supprimer(ElementFichier element) {
        enfants.remove(element);
    }

    @Override
    public ElementFichier obtenir(int index) {
        return enfants.get(index);
    }
}