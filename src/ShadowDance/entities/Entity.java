package ShadowDance.entities;

import ShadowDance.components.Component;
import ShadowDance.util.Vector2D;
import bagel.Image;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

/**
 * A generic class for entities. An entity is composed of a position, and a set of components. These components allow
 * the addition or removal of functionality or behaviours. The logic for the behaviours is implemented in systems,
 * which act on entities with specific components.
 * <p>
 * This allows entities to be completely decoupled from each other, and from a specific framework or library. Entities
 * are highly extensible, as new behaviours can be added by just attaching new components, and writing the logic in a
 * system that acts upon those components.
 * <p>
 * This class is not abstract as it is entirely possible to create a unique entity by just instantiating this class
 * and adding the desired components. Derived classes act more as factories, providing a convenient way to instantiate
 * a standardized set of components.
 */
public class Entity {
//    protected ParentEntity<?> parent;
    protected final HashMap<Class<? extends Component>, Component> components = new HashMap<>();

    protected Vector2D position = new Vector2D();

    /**
     * Returns a copy of the position vector. Returning a copy reduces weird bugs.
     * @return a copy of the position vector.
     */
    public Vector2D getPos() {
        return position.copy();
    }

    /**
     * Adds the given vector to the current position.
     * @param vec a vector.
     */
    public void addToPos(Vector2D vec) {
        position.add(vec);
    }

    /**
     * Adds the given coordinates to the current position.
     * @param x the x-coordinate.
     * @param y the y-coordinate.
     */
    public void addToPos(double x, double y) {
        position.add(x, y);
    }

    /**
     * Returns the x-coordinate of the position.
     * @return the x-coordinate.
     */
    public double getX() {
        return position.getX();
    }

    /**
     * Returns the y-coordinate of the position.
     * @return the y-coordinate.
     */
    public double getY() {
        return position.getY();
    }

    /**
     * Sets the x-coordinate of the position.
     * @param x the x-coordinate.
     */
    public void setX(double x) {
        position.setX(x);
    }

    /**
     * Sets the y-coordinate of the position.
     * @param y the y-coordinate.
     */
    public void setY(double y) {
        position.setY(y);
    }

//    public ParentEntity<?> getParent() {
//        return parent;
//    }
//
//    public void removeParent() {
//        parent = null;
//    }
//
//    public boolean isParent() {
//        return false;
//    }
//
//    public void addChild(Entity child) {
//        throw new UnsupportedOperationException("Tried to add a child to a non-parent entity.");
//    }
//
//    public void removeChild(Entity child) {
//        throw new UnsupportedOperationException("Tried to remove a child of a non-parent entity.");
//
//    }
//
//    public Collection<Entity> getChildren() {
//        throw new UnsupportedOperationException("Tried to get children of a non-parent entity.");
//    }
//
//    public void clearChildren() {
//        throw new UnsupportedOperationException("Tried to clear children of a non-parent entity.");
//    }

    /**
     * Adds the given components to the entity.
     * @param components the components to add.
     */
    public void addComponents(Component... components) {
        for (Component component : components) {
            this.components.put(component.getClass(), component);
        }
    }

    /**
     * Returns the specified component. Returns null if it doesn't exist.
     * @param componentClass a component, given as Component.class.
     * @return the component, if there is one.
     */
    public <T extends Component> T getComponent(Class<T> componentClass) {
        return (T) components.get(componentClass);
    }

    /**
     * Gets the components as a hashset.
     * @return the hashset of components.
     */
    public HashSet<Component> getComponents() {
        return new HashSet<>(components.values());
    }

    /**
     * Returns all component classes (not instances, but the classes themselves).
     * @return a hashset of component classes.
     */
    public HashSet<Class<? extends Component>> getComponentClasses() {
        return new HashSet<>(components.keySet());
    }
}
