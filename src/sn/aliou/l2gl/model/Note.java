package sn.aliou.l2gl.model;

public class Note {

    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public Note(Etudiant e, Module m, double valeur) {
        if (e == null)
            throw new IllegalArgumentException("Etudiant null");
        if (m == null)
            throw new IllegalArgumentException("Module null");
        if (valeur < 0 || valeur > 20)
            throw new IllegalArgumentException("Note invalide");

        this.etudiant = e;
        this.module = m;
        this.valeur = valeur;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20)
            throw new IllegalArgumentException("Note invalide");
        this.valeur = valeur;
    }

    public double points() {
        return valeur * module.getCoefficient();
    }

    @Override
    public String toString() {
        return "Note{etudiant=" + etudiant.getMatricule() +
                ", module=" + module.getCode() +
                ", valeur=" + valeur +
                ", points=" + points() + "}";
    }
}