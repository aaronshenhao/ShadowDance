//package ShadowDance.entities;
//
//import java.util.Collection;
//
//public abstract class ParentEntity<T extends Collection<Entity>> extends Entity {
//    protected final T children;
//
//    ParentEntity(T children) {
//        this.children = children;
//    }
//
//    public void addChild(Entity child) {
//        this.children.add(child);
//    }
//
//    public void removeChild(Entity child) {
//        this.children.remove(child);
//    }
//
//    public T getChildren() {
//        return children;
//    }
//
//    public void clearChildren() {
//        children.clear();
//    }
//
//    @Override
//    public boolean isParent() {
//        return true;
//    }
//}