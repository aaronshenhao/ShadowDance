package ShadowDance.systems;

import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.PositionComponent;
import ShadowDance.components.RenderComponent;
import ShadowDance.entities.*;
import ShadowDance.GameManager;
import ShadowDance.util.Vector2D;
import bagel.Input;

import javax.swing.text.Position;

/**
 * This system handles the rendering of all entities with RenderComponent. It renders their sprite at their position,
 * as well as apply any draw options. This way allows the rendering logic or library to be changed easily, without
 * having to modify the entities themselves. It is also possible to create apply special rendering effects by
 * creating attaching a different render component to an entity, and creating a new system to handle it.
 */
public class RenderSystem extends GameSystem {
    final TrackedEntitiesSet entities = entityManager.trackEntitiesWith(RenderComponent.class);

    public RenderSystem(GameManager gameManager) {
        super(gameManager);
    }

    /**
     * Renders all objects using the Bagel library.
     * @param input
     */
    @Override
    public void update(Input input) {
        // Render everything
        for (Entity entity : entities) {
            RenderComponent renderComponent = entity.getComponent(RenderComponent.class);
            PositionComponent posComponent = entity.getComponent(PositionComponent.class);

            if (renderComponent.hasDrawOptions()) {
                renderComponent.getSprite().draw(posComponent.getX(), posComponent.getY(),
                                                 renderComponent.getDrawOptions());
            } else {
                renderComponent.getSprite().draw(posComponent.getX(), posComponent.getY());
            }
        }
    }
}
