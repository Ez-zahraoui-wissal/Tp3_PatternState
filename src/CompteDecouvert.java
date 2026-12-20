public class CompteDecouvert implements EtatCompte{

    @Override
    public int deposer(int solde, int montant){
        return solde + montant;
    }

    @Override
    public int retirer(int solde, int montant){
        return solde - montant;
    }
}
