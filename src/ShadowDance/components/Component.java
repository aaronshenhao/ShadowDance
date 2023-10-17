package ShadowDance.components;

/**
 * A Component encapsulates the data required for a specific functionality of an Entity, and allow for an Entity's
 * behaviour to be easily modified by attaching or removing components. The logic is implemented in a GameSystem,
 * which acts upon all entities with a specific component, or sets of components. It can also function as an identifier.
 * It shouldn't contain complex methods or logic.
 * <p>
 * This approach also decouples entities to other entities, as they do not interact with each other directly.
 * Entity-entity interactions are handled in the corresponding GameSystems.
 */
public abstract class Component {
}
