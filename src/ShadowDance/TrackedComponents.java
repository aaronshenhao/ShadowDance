//package ShadowDance;
//
//import ShadowDance.components.Component;
//import ShadowDance.entities.Entity;
//
//import java.util.HashMap;
//import java.util.HashSet;
//import java.util.Iterator;
//import java.util.LinkedHashSet;
//
///**
// * Represents a set of tracked components from for entities in TrackedEntities. Its purpose is to keep an up-to-date
// * set of components of a specific type, for all entities in TrackedEntities. The order should correspond to the
// * entities. This allows systems to iterate directly over components, instead of getting the component each iteration
// * from each entity.
// */
//public class TrackedComponents<T extends Component> implements Iterable<T> {
//    private final LinkedHashSet<T> components = new LinkedHashSet<>();
//
//    void add(T component) {
//        components.add(component);
//    }
//
//    void remove(T component) {
//        components.remove(component);
//    }
//
//    /**
//     * Returns an iterator over the set of entities. Order is not guaranteed.
//     * @return an iterator over the set of entities.
//     */
//    @Override
//    public Iterator<T> iterator() {
//        return components.iterator();
//    }
//
//    /**
//     * Returns the number of entities being tracked in this set.
//     * @return the size of this set.
//     */
//    public int size() {
//        return components.size();
//    }
//}
