package ShadowDance.systems;

import ShadowDance.entities.*;
import ShadowDance.GameManager;
import bagel.Input;

public class RenderSystem extends GameSystem {
    public RenderSystem(GameManager gameManager) {
        super(gameManager);
    }

    @Override
    public void update(Input input) {
        // Update and render everything
        gameManager.getGuardian().render();

        for (Lane lane : gameManager.getLanes().values()) {
            lane.render();
            for (Note note : lane.getNotes()) {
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
