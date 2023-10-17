package ShadowDance;

import ShadowDance.entities.Entity;

import java.util.HashSet;
import java.util.Iterator;

/**
 * Represents a set of tracked entities from EntityManager. Entities are updated continuously from EntityManager.
 */
public class TrackedEntitiesSet implements Iterable<Entity> {
    private final HashSet<Entity> entities;

    public TrackedEntitiesSet(HashSet<Entity> entities) {
        this.entities = entities;
    }

    void add(Entity entity) {
        entities.add(entity);
    }

    void remove(Entity entity) {
        entities.remove(entity);
    }

    @Override
    public Iterator<Entity> iterator() {
        return entities.iterator();
    }

    public int size() {
        return entities.size();
    }
}
