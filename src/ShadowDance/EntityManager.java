package ShadowDance;

import ShadowDance.components.Component;
import ShadowDance.entities.Entity;
//import ShadowDance.entities.ParentEntity;

import java.util.*;

/**
 * This class keeps track of all entities in the game. Systems ask this class to keep track of entities which contain
 * a given set of components. This allows systems to easily maintain a reference to an up-to-date list of entities of
 * interest. Entities are ordered in the order they were added.
 */
public class EntityManager {
    private final LinkedHashSet<Entity> entities = new LinkedHashSet<>();
    private final HashMap<HashSet<Class<? extends Component>>, TrackedEntities> trackedComponentSets = new HashMap<>();

    /**
     * Start tracking entities with the given set of components, if not already tracking.
     * Returns a reference to the set of entities.
     *
     * @param components the set of components.
     * @return a set of tracked entities, which will automatically update itself.
     */
    public TrackedEntities trackEntitiesWith(Class<? extends Component>... components) {
        // Convert components to a set
        HashSet<Class<? extends Component>> componentSet = new HashSet<>(List.of(components));

        // If already tracking this set of components return the set.
        if (trackedComponentSets.containsKey(componentSet)) {
            return trackedComponentSets.get(componentSet);
        }

        // Track new set of entities that have these set of components
        return startTracking(componentSet);
    }

    /**
     * Generates a set of existing entities that contain the set of the given components.
     *
     * @param componentSet the set of components.
     * @return a set of tracked entities, which will automatically update itself.
     */
    private TrackedEntities startTracking(HashSet<Class<? extends Component>> componentSet) {
        TrackedEntities trackedEntities = new TrackedEntities(componentSet);

        // Get all entities that contain all components in the set of components.
        for (Entity entity : entities) {
            if (containsComponents(entity, componentSet)) {
                trackedEntities.add(entity);
            }
        }

        // Put it in tracked components sets map
        trackedComponentSets.put(componentSet, trackedEntities);
        return trackedEntities;
    }

    /**
     * Adds an entity properly, and checks if its components matches any tracked component sets.
     * @param entity the new entity.
     */
    public void addEntity(Entity entity) {
        // Add entity to tracked entities if it contains a set of tracked components
        for (Map.Entry<HashSet<Class<? extends Component>>, TrackedEntities> entry
                : trackedComponentSets.entrySet()) {
            HashSet<Class<? extends Component>> componentSet = entry.getKey();

            if (containsComponents(entity, componentSet)) {
                entry.getValue().add(entity);
            }
        }

        entities.add(entity);
    }

    private boolean containsComponents(Entity entity, HashSet<Class<? extends Component>> componentSet) {
        return entity.getComponentClasses().containsAll(componentSet);
    }
//
//    /**
//     * Removes an entity properly by unlinking any parents or children, as well as untracking it.
//     * @param entity the entity to remove.
//     */
//    public void removeEntity(ParentEntity<?> entity) {
//        stopTracking(entity);
//        unlinkParents(entity);
//        unlinkChildren(entity);
//        entities.remove(entity);
//    }

    public void removeEntity(Entity entity) {
        stopTracking(entity);
//        unlinkChildren(entity);
        entities.remove(entity);
    }

    private void stopTracking(Entity entity) {
        for (TrackedEntities entitySet : trackedComponentSets.values()) {
            entitySet.remove(entity);
        }
    }

//    private void unlinkParents(ParentEntity<?> entity) {
//        // Unlink parents
//        for (Entity child : entity.getChildren()) {
//            child.removeParent();
//        }
//    }
//
//    private void unlinkChildren(Entity entity) {
//        ParentEntity<?> parent = entity.getParent();
//        if (parent != null) {
//            parent.removeChild(entity);
//        }
//    }

    /**
     * Removes an entity properly by unlinking any parents or children (this feature has been removed).
     * This will also remove the entity if it is being tracked.
     * @param entities an iterable object containing a list of entities to remove.
     */
    public void removeEntities(Iterable<Entity> entities) {
        for (Entity entity : entities) {
            removeEntity(entity);
        }
    }
}
