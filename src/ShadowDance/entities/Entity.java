package ShadowDance.entities;

import ShadowDance.components.Component;
import ShadowDance.util.Vector2D;
import bagel.Image;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;

/**
 * A generic class for entities. An entity has a sprite and a position. Basic getters, setters and rendering code
 * implemented.
 * <p>
 * Entities should ideally not know about each other, and interactions should be handled using systems.
 */
public abstract class Entity {
//    protected ParentEntity<?> parent;
    protected final HashMap<Class<? extends Component>, Component> components = new HashMap<>();

    protected Vector2D position = new Vector2D();

    public void update() {
    }

    public Vector2D getPos() {
        // Returns a new copy of the position, not a direct reference. Prevents bugs.
        return position.copy();
    }

    public void addToPos(Vector2D vec) {
        position.add(vec);
    }

    public void addToPos(double x, double y) {
        position.add(x, y);
    }

    public double getX() {
        return position.getX();
    }

    public double getY() {
        return position.getY();
    }

    public void setX(double x) {
        position.setX(x);
    }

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
    public <T extends Component> T getComponent(Class<T> componentClass) {
        return (T) components.get(componentClass);
    }

    public HashSet<Component> getComponents() {
        return new HashSet<>(components.values());
    }

    public HashSet<Class<? extends Component>> getComponentClasses() {
        return new HashSet<>(components.keySet());
    }
}
