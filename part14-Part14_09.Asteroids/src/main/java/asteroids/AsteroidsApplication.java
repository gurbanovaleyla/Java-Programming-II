
package asteroids;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AsteroidsApplication extends Application {

    public static final int WIDTH = 600;
    public static final int HEIGHT = 400;

    @Override
    public void start(Stage stage) {

        Pane pane = new Pane();
        pane.setPrefSize(WIDTH, HEIGHT);

        Ship ship = new Ship(WIDTH / 2, HEIGHT / 2);

        List<Asteroid> asteroids = new ArrayList<>();
        List<Projectile> projectiles = new ArrayList<>();

        Random random = new Random();

        for (int i = 0; i < 5; i++) {
            Asteroid asteroid;

            do {
                asteroid = new Asteroid(
                        random.nextInt(WIDTH),
                        random.nextInt(HEIGHT)
                );
            } while (asteroid.collide(ship));

            asteroids.add(asteroid);
        }

        Text pointsText = new Text(10, 20, "Points: 0");
        int[] points = {0};

        pane.getChildren().add(ship.getCharacter());

        asteroids.forEach(asteroid ->
                pane.getChildren().add(asteroid.getCharacter())
        );

        pane.getChildren().add(pointsText);

        Scene scene = new Scene(pane);

        Map<KeyCode, Boolean> pressedKeys = new HashMap<>();

        scene.setOnKeyPressed(event ->
                pressedKeys.put(event.getCode(), true)
        );

        scene.setOnKeyReleased(event ->
                pressedKeys.put(event.getCode(), false)
        );

        new AnimationTimer() {

            @Override
            public void handle(long now) {

                // Turn the ship
                if (pressedKeys.getOrDefault(KeyCode.LEFT, false)) {
                    ship.turnLeft();
                }

                if (pressedKeys.getOrDefault(KeyCode.RIGHT, false)) {
                    ship.turnRight();
                }

                // Accelerate the ship
                if (pressedKeys.getOrDefault(KeyCode.UP, false)) {
                    ship.accelerate();
                }

                // Shoot projectiles
                if (pressedKeys.getOrDefault(KeyCode.SPACE, false)
                        && projectiles.size() < 3) {

                    Projectile projectile = new Projectile(
                            (int) ship.getCharacter().getTranslateX(),
                            (int) ship.getCharacter().getTranslateY()
                    );

                    projectile.getCharacter().setRotate(
                            ship.getCharacter().getRotate()
                    );

                    projectile.accelerate();

                    projectile.setMovement(
                            projectile.getMovement().normalize().multiply(3)
                    );

                    projectiles.add(projectile);
                    pane.getChildren().add(projectile.getCharacter());
                }

                // Move the ship, asteroids, and projectiles
                ship.move();

                asteroids.forEach(Asteroid::move);
                projectiles.forEach(Projectile::move);

                // Check collision between ship and asteroids
                for (Asteroid asteroid : asteroids) {
                    if (ship.collide(asteroid)) {
                        stop();
                        return;
                    }
                }

                // Check collision between projectiles and asteroids
                for (Projectile projectile : projectiles) {

                    if (!projectile.isAlive()) {
                        continue;
                    }

                    for (Asteroid asteroid : asteroids) {

                        if (asteroid.isAlive()
                                && projectile.collide(asteroid)) {

                            projectile.setAlive(false);
                            asteroid.setAlive(false);

                            points[0] += 1000;
                            pointsText.setText("Points: " + points[0]);

                            break;
                        }
                    }
                }

                // Remove destroyed projectiles
                Iterator<Projectile> projectileIterator =
                        projectiles.iterator();

                while (projectileIterator.hasNext()) {
                    Projectile projectile = projectileIterator.next();

                    if (!projectile.isAlive()) {
                        pane.getChildren().remove(projectile.getCharacter());
                        projectileIterator.remove();
                    }
                }

                // Remove destroyed asteroids
                Iterator<Asteroid> asteroidIterator =
                        asteroids.iterator();

                while (asteroidIterator.hasNext()) {
                    Asteroid asteroid = asteroidIterator.next();

                    if (!asteroid.isAlive()) {
                        pane.getChildren().remove(asteroid.getCharacter());
                        asteroidIterator.remove();
                    }
                }

                // Add new asteroids occasionally
                if (Math.random() < 0.005) {

                    Asteroid asteroid = new Asteroid(WIDTH, HEIGHT);

                    if (!asteroid.collide(ship)) {
                        asteroids.add(asteroid);
                        pane.getChildren().add(asteroid.getCharacter());
                    }
                }
            }

        }.start();

        stage.setTitle("Asteroids!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    public static int partsCompleted() {
        return 4;
    }
}
