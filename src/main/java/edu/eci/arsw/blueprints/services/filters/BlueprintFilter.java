package edu.eci.arsw.blueprints.services.filters;

import java.util.Set;

import edu.eci.arsw.blueprints.model.Blueprint;

public interface BlueprintFilter {
    // Para un solo plano
    Blueprint applyOne(Blueprint bp);

    // Para un conjunto de planos
    Set<Blueprint> apply(Set<Blueprint> blueprints);
}
