import javafx.animation.*;
import javafx.scene.control.Alert;
import javafx.scene.layout.Pane;
import javafx.scene.media.AudioClip;
import javafx.scene.shape.Line;
import javafx.scene.text.Text;
import javafx.util.Duration;
import java.io.File;
import java.util.Random;

public class GameUI {

        Pane root = new Pane();
        Text scoreText = new Text();
        Text livesText = new Text();
        Text levelText = new Text();
        AudioClip hitSound;
        AudioClip missSound;
        AudioClip disappearSound;
        Timeline timeline;
        boolean gameOver;

    public GameUI(){
        root = new Pane();
        root.setPrefSize(800, 600);

        gameOver = false;


        scoreText = new Text();
        livesText = new Text();
        levelText = new Text();

        scoreText.setX(20);
        scoreText.setY(30);
        levelText.setX(20);
        levelText.setY(60);
        livesText.setX(20);
        livesText.setY(90);

      

        root.getChildren().addAll(
                scoreText,
                levelText,
                livesText
        );

        startGame();
        loadSounds();
        updateTexts();

            root.setOnMouseClicked(e -> {

            //call miss from gameLogic class
            playSound(missSound);
            updateTexts();
        });

    }


        private void loadSounds() {
            try{
                hitSound = new AudioClip(new File("hit.mp3").toURI().toString());
                missSound = new AudioClip(new File("miss.mp3").toURI().toString());
                disappearSound = new AudioClip(new File("disappear.mp3").toURI().toString());
            }
            catch(Exception  e){
                System.out.println("Sound loading error");
            }
        }


        private void createSpot(){
            Random random = new Random();
            Spot spot = new Spot("green_spot.png");

            double startX = random.nextInt(700) + 50;
            double startY = random.nextInt(500) + 50;
            double endX = random.nextInt(700) + 50;
            double endY = random.nextInt(500) + 50;

            spot.setCenterX(startX);
            spot.setCenterY(startY);
            root.getChildren().add(spot);


            Line line = new Line(startX, startY, endX, endY);

            double speed = 4; //subtract this with leve from gamelofic * 0.2

            if(speed < 1)
                speed = 1;

            PathTransition path = new PathTransition();

            path.setNode(spot);
            path.setPath(line);
            path.setDuration(Duration.seconds(speed));

            ScaleTransition scale = new ScaleTransition();

            scale.setNode(spot);
            scale.setDuration(Duration.seconds(speed));

            scale.setToX(0.25);
            scale.setToY(0.25);

            ParallelTransition parallel = new ParallelTransition();

            parallel.getChildren().addAll(path, scale);
            parallel.play();


            spot.setOnMouseClicked(e -> {
                e.consume();

                // from spot setClick to true and call hitPoint method from gameLogic
                spot.setClicked(true);
                playSound(hitSound);
                updateTexts();
            });

            parallel.setOnFinished(e -> {
                if(!spot.isClicked()){
                    root.getChildren().remove(spot);
                    playSound(disappearSound);
                    //call loosLife from gamelogic class
                    updateTexts();
                    //cheack if the game is over from gamelogic method then showGameOver
                }
            });
        }

        public void startGame(){
                timeline = new Timeline(new KeyFrame(Duration.seconds(0.5), e -> {
                if(!gameOver){
                    createSpot();
                }
            }));
            timeline.setCycleCount(Timeline.INDEFINITE);
                timeline.play();
        }

        private void playSound(AudioClip clip){
                try{
                    if(clip != null){
                        clip.play();
                    }
                }catch(Exception e){
                    System.out.println("something wrong while playing the sound");
                }
            }


            public Pane getRoot() {
                return root;
            }

            private void updateTexts(){

            }

            private void showGameOver(){
                if(gameOver)
                    return;



                gameOver = true;
                timeline.stop();
                Alert alert = new Alert(Alert.AlertType.INFORMATION);

                alert.setTitle("Game Over");
                alert.setHeaderText("Game Over");
                alert.setContentText("Final Score: 0"); //get score grom gameLogic class
                alert.show();
            }



}



