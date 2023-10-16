package ShadowDance;

import ShadowDance.components.Component;
import ShadowDance.entities.Entity;
import ShadowDance.entities.ParentEntity;

import java.util.*;

public class EntityManager {
    private static final HashSet<Entity> entities = new HashSet<>();
    private static final HashMap<HashSet<Class<? extends Component>>, TrackedEntitiesSet> trackedComponentSets = new HashMap<HashSet<Class<? extends Component>>, TrackedEntitiesSet>();

    /**
     * Start tracking entities with the given set of components. Returns a reference to the set of entities.
     *
     * @param components the set of components.
     * @return a TrackedEntitiesSet, which will automatically update itself.
     */
    public static TrackedEntitiesSet trackEntitiesWith(Class<? extends Component>... components) {
        // Convert components to a set
        HashSet<Class<? extends Component>> componentSet = new HashSet<>(List.of(components));

        // If already tracking this set of components, skip.
        if (trackedComponentSets.containsKey(componentSet)) {
            return null;
        }

        // Track new set of entities that have these set of components
        return startTracking(componentSet);
    }

    /**
     * Generates a set of existing entities that contain the set of the given components.
     *
     * @param componentSet the set of components.
     * @return a TrackedEntitiesSet, which will automatically update itself.
     */
    private static TrackedEntitiesSet startTracking(HashSet<Class<? extends Component>> componentSet) {
        HashSet<Entity> trackedEntities = new HashSet<>();

        // Get all entities that contain all components in the set of components.
        for (Entity entity : entities) {
            if (containsComponents(entity, componentSet)) {
                trackedEntities.add(entity);
            }
        }

        // Create new set of tracked entities and return it
        TrackedEntitiesSet trackedEntitiesSet = new TrackedEntitiesSet(trackedEntities);
        trackedComponentSets.put(componentSet, trackedEntitiesSet);

        return trackedEntitiesSet;
    }

    /**
     * Returns tracked entities with the given components. If no matches, will return an empty TrackedEntitiesSet.
     * If the set of components is not currently being tracked, it returns null.
     *
     * @param components
     * @return
     */
    public static TrackedEntitiesSet getTrackedEntitiesWith(Class<? extends Component>... components) {
        // Convert components to a set
        HashSet<Class<? extends Component>> componentSet = new HashSet<>(List.of(components));

        // Return any matching entity sets which contains the components
        return trackedComponentSets.get(componentSet);
    }

    /**
     * Adds an entity properly, and checks if its components matches any tracked component sets.
     * @param entity the new entity.
     */
    public static void addEntity(Entity entity) {
        // Add entity to tracked entities if it contains a set of tracked components
        for (Map.Entry<HashSet<Class<? extends Component>>, TrackedEntitiesSet> entry
                : trackedComponentSets.entrySet()) {
            HashSet<Class<? extends Component>> componentSet = entry.getKey();

            if (containsComponents(entity, componentSet)) {
                entry.getValue().add(entity);
            }
        }

        entities.add(entity);
    }

    private static boolean containsComponents(Entity entity, HashSet<Class<? extends Component>> componentSet) {
        return entity.getComponentClasses().containsAll(componentSet);
    }

    /**
     * Removes an entity properly by unlinking any parents or children, as well as untracking it.
     * @param entity the entity to remove.
     */
    public static void removeEntity(ParentEntity<?> entity) {
        stopTracking(entity);
        unlinkParents(entity);
        unlinkChildren(entity);
        entities.remove(entity);
    }

    /**
     * Removes an entity properly by unlinking any parents or children.
     * @param entity the entity to remove.
     */
    public static void removeEntity(Entity entity) {
        stopTracking(entity);
        unlinkChildren(entity);
        entities.remove(entity);
    }

    private static void stopTracking(Entity entity) {
        for (TrackedEntitiesSet entitySet : trackedComponentSets.values()) {
            entitySet.remove(entity);
        }
    }

    private static void unlinkParents(ParentEntity<?> entity) {
        // Unlink parents
        for (Entity child : entity.getChildren()) {
            child.removeParent();
        }
    }

    private static void unlinkChildren(Entity entity) {
        ParentEntity<?> parent = entity.getParent();
        if (parent != null) {
            parent.removeChild(entity);
        }
    }
}
