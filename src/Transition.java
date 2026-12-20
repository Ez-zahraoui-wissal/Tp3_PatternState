import java.util.function.Predicate;

public class Transition {
    private Class<? extends EtatCompte> from;
    private Class<? extends EtatCompte> to;
    private Predicate<Compte> condition;

    public Transition(Class<? extends EtatCompte> from,Class<? extends EtatCompte> to,Predicate<Compte> condition){
        this.from = from;
        this.to = to;
        this.condition = condition;
    }

    public boolean estApplicable(Compte compte){
        return from.equals(compte.getEtatName().getClass())  && condition.test(compte);
    }

    public EtatCompte creerNouvelEtat(){
        try{
            return to.getDeclaredConstructor().newInstance();
        }catch(Exception e){
            throw new RuntimeException("Impossible de créer le nouvel état!");
        }
    }
}
