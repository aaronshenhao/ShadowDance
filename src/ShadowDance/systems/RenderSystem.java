package ShadowDance.systems;

import ShadowDance.EntityManager;
import ShadowDance.TrackedEntitiesSet;
import ShadowDance.components.RenderComponent;
import ShadowDance.entities.*;
import ShadowDance.GameManager;
import bagel.Input;

public class RenderSystem extends GameSystem {
    TrackedEntitiesSet entities = EntityManager.trackEntitiesWith(RenderComponent.class);

    public RenderSystem(GameManager gameManager) {
        super(gameManager);
    }

    @Override
    public void update(Input input) {
        // Update and render everything
        for (Entity entity : entities) {
            entity.render();
        }

        for (Lane lane : gameManager.getLanes().values()) {
            lane.render();
            for (Entity note : lane.getChildren()) {
                note.render();
            }
        }

        for (Enemy enemy : gameManager.getEnemies()) {
            enemy.render();
        }

        for (Projectile projectile : gameManager.getProjectiles()) {
            projectile.render();
        }
    }
}
