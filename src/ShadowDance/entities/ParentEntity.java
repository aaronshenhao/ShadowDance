package ShadowDance.entities;

import java.util.Collection;

abstract class ParentEntity<T extends Collection<Entity> & Iterable<Entity>> extends Entity {
    protected final T children;

    ParentEntity(T children) {
        this.children = children;
    }

    public void addChild(Entity child) {
        this.children.add(child);
    }

    public T getChildren() {
        return children;
    }
}