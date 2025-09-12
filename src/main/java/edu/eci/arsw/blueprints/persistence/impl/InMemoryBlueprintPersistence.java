package edu.eci.arsw.blueprints.persistence.impl;

import edu.eci.arsw.blueprints.model.Blueprint;
import edu.eci.arsw.blueprints.model.Point;
import edu.eci.arsw.blueprints.persistence.BlueprintPersistenceException;
import edu.eci.arsw.blueprints.persistence.BlueprintsPersistence;
import edu.eci.arsw.blueprints.persistence.Tuple;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InMemoryBlueprintPersistence implements BlueprintsPersistence {

    private final Map<Tuple<String, String>, Blueprint> blueprints = new HashMap<>();

    public InMemoryBlueprintPersistence() {
        // >=3 planos, con >=2 del mismo autor
        Point[] pts1 = new Point[]{ new Point(40, 40), new Point(15, 15) };
        Blueprint bp1 = new Blueprint("autor1", "plano1", pts1);

        Point[] pts2 = new Point[]{ new Point(10, 10), new Point(20, 20) };
        Blueprint bp2 = new Blueprint("autor1", "plano2", pts2);

        Point[] pts3 = new Point[]{ new Point(30, 30), new Point(60, 60) };
        Blueprint bp3 = new Blueprint("autor2", "plano3", pts3);

        blueprints.put(new Tuple<>(bp1.getAuthor(), bp1.getName()), bp1);
        blueprints.put(new Tuple<>(bp2.getAuthor(), bp2.getName()), bp2);
        blueprints.put(new Tuple<>(bp3.getAuthor(), bp3.getName()), bp3);
    }

    @Override
    public void saveBlueprint(Blueprint bp) throws BlueprintPersistenceException {
        Tuple<String, String> key = new Tuple<>(bp.getAuthor(), bp.getName());
        if (blueprints.containsKey(key)) {
            throw new BlueprintPersistenceException(
                    "Blueprint already exists: " + bp.getAuthor() + "/" + bp.getName()
            );
        }
        blueprints.put(key, bp);
    }

    @Override
    public Blueprint getBlueprint(String author, String bprintname) {
        // case-insensitive
        for (Map.Entry<Tuple<String, String>, Blueprint> e : blueprints.entrySet()) {
            if (e.getKey().getElem1().equalsIgnoreCase(author)
                    && e.getKey().getElem2().equalsIgnoreCase(bprintname)) {
                return e.getValue();
            }
        }
        return null;
    }

    @Override
    public Set<Blueprint> getBlueprintsByAuthor(String author) {
        Set<Blueprint> out = new HashSet<>();
        for (Map.Entry<Tuple<String, String>, Blueprint> e : blueprints.entrySet()) {
            if (e.getKey().getElem1().equalsIgnoreCase(author)) {
                out.add(e.getValue());
            }
        }
        return out;
    }

    @Override
    public Set<Blueprint> getAllBlueprints() {
        return new HashSet<>(blueprints.values());
    }

    // Si tu interfaz ya declara estos (Parte II), aquí van:
    @Override
    public void updatePoints(String author, String bprintname, List<Point> newPoints)
            throws BlueprintPersistenceException {
        Tuple<String, String> foundKey = null;
        Blueprint original = null;

        for (Map.Entry<Tuple<String, String>, Blueprint> e : blueprints.entrySet()) {
            if (e.getKey().getElem1().equalsIgnoreCase(author)
                    && e.getKey().getElem2().equalsIgnoreCase(bprintname)) {
                foundKey = e.getKey();
                original = e.getValue();
                break;
            }
        }
        if (original == null) {
            throw new BlueprintPersistenceException("Blueprint not found: " + author + "/" + bprintname);
        }
        Point[] pts = (newPoints == null) ? new Point[]{} : newPoints.toArray(new Point[0]);
        Blueprint updated = new Blueprint(original.getAuthor(), original.getName(), pts);
        blueprints.put(foundKey, updated);
    }

    @Override
    public boolean deleteBlueprint(String author, String bprintname) {
        Tuple<String, String> toRemove = null;
        for (Tuple<String, String> k : blueprints.keySet()) {
            if (k.getElem1().equalsIgnoreCase(author) && k.getElem2().equalsIgnoreCase(bprintname)) {
                toRemove = k;
                break;
            }
        }
        if (toRemove != null) {
            blueprints.remove(toRemove);
            return true;
        }
        return false;
    }
}

