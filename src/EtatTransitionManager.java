import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class EtatTransitionManager {
    private final List<Transition> transitions;

    private EtatTransitionManager(List<Transition> transitions) {
        this.transitions = transitions;
    }

    public void verifierTransisition(Compte compte){
        Optional<Transition> transition = transitions.stream()
                .filter(t -> t.estApplicable(compte))
                .findFirst();
        transition.ifPresent(
                t -> compte.setEtat(t.creerNouvelEtat())
        );
    }

    public static class Builder{
        private List<Transition> transitions = new ArrayList<>();

        public Builder addTransition(Class<? extends EtatCompte> from,Class<? extends EtatCompte> to,Predicate<Compte> condition){
            transitions.add(new Transition(from,to,condition));
            return this;
        }

        public EtatTransitionManager build(){
            return new EtatTransitionManager(transitions);
        }
    }


}
