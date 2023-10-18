//package ShadowDance;
//
//import ShadowDance.components.Component;
//
//import java.util.ArrayList;
//import java.util.Iterator;
//
///**
// * An iterator that returns a list of components corresponding to the target components in each entity. Should not
// * be instantiated directly. TrackedComponentsList uses this.
// */
//public class ComponentSetIterator implements Iterator<ArrayList<? extends Component>> {
//    private final ArrayList<Iterator<Component>> iterators = new ArrayList<>();
//    private final ArrayList<Class<? extends Component>> componentClasses = new ArrayList<>();
//    private ArrayList<Component> results = new ArrayList<>();
//
//    ComponentSetIterator(ArrayList<TrackedComponents> trackedComponentSet) {
//        // Create iterators
//        for (TrackedComponents trackedComponents : trackedComponentSet) {
//            iterators.add(trackedComponents.iterator());
//            componentClasses.add(trackedComponents.getComponentClass());
//            results.add(null);
//        }
//    }
//
//    /**
//     * Checks whether there are any more lists of components remaining.
//     * @return true if there are components remaining, else no.
//     */
//    @Override
//    public boolean hasNext() {
//        // Assuming that all component sets have the same number of components
//        return iterators.get(0).hasNext();
//    }
//
//    /**
//     * Gets the next list of components, all from a single entity.
//     * @return a list of components.
//     */
//    @Override
//    public ArrayList<? extends Component> next() {
//        for (int i = 0; i < iterators.size(); i++) {
//            results.set(i, componentClasses.get(i).cast(iterators.get(i).next()));
//        }
//        return results;
//    }
//}
