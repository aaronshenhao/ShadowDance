package ShadowDance.systems;

import ShadowDance.EntityManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.RenderComponent;
import ShadowDance.entities.*;
import ShadowDance.GameManager;
import bagel.DrawOptions;
import bagel.Input;

public class RenderSystem extends GameSystem {
    TrackedEntitiesSet entities = entityManager.trackEntitiesWith(RenderComponent.class);

    public RenderSystem(GameManager gameManager) {
        super(gameManager);
    }

    @Override
    public void update(Input input) {
        // Update and render everything
        for (Entity entity : entities) {
            RenderComponent renderComponent = entity.getComponent(RenderComponent.class);

            if (renderComponent.hasDrawOptions()) {
                renderComponent.getSprite().draw(entity.getX(), entity.getY(), renderComponent.getDrawOptions());
            } else {
                renderComponent.getSprite().draw(entity.getX(), entity.getY());
            }
        }
    }
}
