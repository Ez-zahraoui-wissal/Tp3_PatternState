public class Compte {
    private int solde;
    EtatCompte etat;
    EtatTransitionManager manager;

    public Compte(EtatTransitionManager manager) {
        this.solde = 0;
        this.etat= new CompteNormal();
        this.manager = manager;
    }

    public Compte(int solde, EtatCompte etat, EtatTransitionManager manager) {
        this.solde = solde;
        this.etat = etat;
        this.manager = manager;
    }

    public int getSolde() {
        return solde;
    }
    public EtatCompte getEtat() {
        return etat;
    }
    public String getEtatName() {
        return etat.getClass().getSimpleName();
    }
    public void setEtat(EtatCompte etat) {
        this.etat = etat;
    }

    public void deposer(int montant) {
        etat.deposer(solde,montant);
        manager.verifierTransisition(this);
    }

    public void retirer(int montant) {
        etat.retirer(solde,montant);
        manager.verifierTransisition(this);
    }
}
