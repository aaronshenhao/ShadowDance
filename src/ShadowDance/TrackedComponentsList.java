//package ShadowDance;
//
//import ShadowDance.components.Component;
//
//import java.util.ArrayList;
//import java.util.Iterator;
//
///**
// * A list of TrackedComponents. Useful when you are looping over entities, and you want to work with multiple
// * components at once. The iterator will return a list of the target components in a single entity each iteration.
// * Each TrackedComponents object corresponds to a list of target components. Shouldn't instantiate this class directly.
// */
//public class TrackedComponentsList<T extends Component> implements Iterable<ArrayList<T>> {
//    private final ArrayList<TrackedComponents<T>> trackedComponentSet = new ArrayList<>();
//
//    void add(TrackedComponents<T> trackedComponents) {
//        trackedComponentSet.add(trackedComponents);
//    }
//
//    /**
//     * An iterator that yields a list of target components from a single entity each iteration.
//     * @return list of target components.
//     */
//    @Override
//    public Iterator<ArrayList<? extends Component>> iterator() {
//        return new ComponentSetIterator(trackedComponentSet);
//    }
//}
