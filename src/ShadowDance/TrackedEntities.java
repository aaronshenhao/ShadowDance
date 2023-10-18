package ShadowDance;

import ShadowDance.components.Component;
import ShadowDance.entities.Entity;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/**
 * Represents a set of tracked entities from EntityManager which share a set of components. Its purpose is to keep an
 * up-to-date set of entities, to pass into systems. Entities are ordered in the order they were added. It assumes the
 * entities added all share the same set of target components.
 */
public class TrackedEntities implements Iterable<Entity> {
    private final HashSet<Class<? extends Component>> targetComponents;
    private final LinkedHashSet<Entity> entities = new LinkedHashSet<>();
//    private final HashMap<Class<? extends Component>, TrackedComponents<Component>> trackedComponents = new HashMap<>();

    /**
     * Create a new tracked entities set. Should only be constructed from Entity manager, thus it is package-private.
     * All entities which contains the components in componentSet are continuously kept track of in this class by
     * EntityManager.
     *
     * @param targetComponents entities in this class are tracked based on having these components.
     */
    TrackedEntities(HashSet<Class<? extends Component>> targetComponents) {
        this.targetComponents = targetComponents;
    }

    void add(Entity entity) {
        entities.add(entity);
//        addComponents(entity);
    }

    void remove(Entity entity) {
        entities.remove(entity);
//        removeComponents(entity);
    }

//    /**
//     * Starts tracking this component, if not  already. This will return a TrackComponents object, which
//     * contains an up-to-date list of components corresponding to the tracked entities. The order should be the same.
//     *
//     * @param component the component to start tracking.
//     */
//    public <T extends Component> TrackedComponents<T> trackComponent(Class<T> component) {
//        // If already tracking this component, return the components
//        if (trackedComponents.containsKey(component)) {
//            return trackedComponents.get(component);
//        }
//
//        // Otherwise, start tracking the new component
//        return trackNewComponent(component);
//    }
//
//    /**
//     * Starts tracking these components, if not already. This will return a TrackedComponentsList object, which
//     * is basically a list of TrackedComponents, which returns an iterator that contains all the given components for
//     * a particular entity. This is convenient when you need to get multiple components of an entity at once.
//     *
//     * @param components the components to start tracking.
//     */
//    public <T extends Component> TrackedComponentsList<T> trackComponents(Class<T>... component) {
//        TrackedComponentsList trackedComponentsList = new TrackedComponentsList();
//
//        // Adds all the TrackedComponents to TrackedComponentsList
//        for (Class<? extends Component> component : components) {
//            trackedComponentsList.add(trackComponent(component));
//        }
//
//        return trackedComponentsList;
//    }
//
//    /**
//     * Gets all the entities with this component and returns a new TrackedComponent class with the components.
//     *
//     * @param component the component to track.
//     * @return a TrackComponent class, which contains all the components.
//     */
//    private <T extends Component> TrackedComponents<T> trackNewComponent(Class<T> component) {
//        // Check that the component is being tracked (entities must have the component).
//        if (!targetComponents.contains(component)) {
//            throw new IllegalArgumentException("TrackedEntities asked to track a component which it is not tracking.");
//        }
//
//        TrackedComponents<T> newTrackedComponents = new TrackedComponents<T>();
//
//        // Check for the entities with the given component
//        for (Entity entity : entities) {
//            newTrackedComponents.add(entity.getComponent(component));
//        }
//
//        // Add it to our list of tracked components
//        trackedComponents.put(component, newTrackedComponents);
//        return newTrackedComponents;
//    }
//
//    /**
//     * Adds the entity's components to any tracked component lists.
//     *
//     * @param entity the entity.
//     */
//    private void addComponents(Entity entity) {
//        for (Component component : entity.getComponents()) {
//            Class<? extends Component> componentClass = component.getClass();
//            if (trackedComponents.containsKey(componentClass)) {
//                trackedComponents.get(componentClass).add(component);
//            }
//        }
//    }
//
//    /**
//     * Remove the entity's components from any tracked component lists.
//     *
//     * @param entity the entity.
//     */
//    private void removeComponents(Entity entity) {
//        for (Component component : entity.getComponents()) {
//            Class<? extends Component> componentClass = component.getClass();
//            if (trackedComponents.containsKey(componentClass)) {
//                trackedComponents.get(componentClass).remove(component);
//            }
//        }
//    }

    /**
     * Returns an iterator over the set of entities. Order is not guaranteed.
     *
     * @return an iterator over the set of entities.
     */
    @Override
    public Iterator<Entity> iterator() {
        return entities.iterator();
    }

    /**
     * Returns the number of entities being tracked in this set.
     *
     * @return the size of this set.
     */
    public int size() {
        return entities.size();
    }
}
