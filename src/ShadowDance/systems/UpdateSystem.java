package ShadowDance.systems;

import ShadowDance.entities.*;
import ShadowDance.GameManager;
import bagel.Input;

public class UpdateSystem extends GameSystem {
    public UpdateSystem(GameManager gameManager) {
        super(gameManager);
    }

    @Override
    public void update(Input input) {
        // Update and render everything

        for (Lane lane : gameManager.getLanes().values()) {
            lane.update();
            for (Entity note : lane.getChildren()) {
                note.update();
            }
        }

        for (Enemy enemy : gameManager.getEnemies()) {
            enemy.update();
        }

        for (Projectile projectile : gameManager.getProjectiles()) {
            projectile.update();
        }
    }
}