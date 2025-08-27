import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.channels.AcceptPendingException;
import java.util.LinkedList;
import java.util.Queue;

import javax.swing.text.html.parser.Element;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Pair;
import javafx.application.Application; 
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene; 
import javafx.scene.text.Text; 
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent; 

class Controller{
    private Stage primaryStage;
    private StackPane root;
    private Scene scene;
    private String difficulty, lastMove;
    private GridPane Map;
    private int[][] MapCopy;
    private int CharacterRow, CharacterColumn, gridLength, gridWidth;
    private Boolean MapAlreadyBuild;

    public Controller(StackPane root, Scene scene, Stage primaryStage){
        this.primaryStage = primaryStage;
        this.root = root;
        this.scene = scene;
        this.difficulty = "Easy";
        this.CharacterColumn = 0;
        this.CharacterRow = 0;
        this.MapAlreadyBuild = false;
        this.lastMove = "";
    }

    public void MainMenu(){
        Button btnExit = new Button("Exit"), btnStart = new Button("Start new game"), btnDifficulty = new Button("Choose difficulty");
        VBox MenuButtons = new VBox(), FullMenu = new VBox(), TextBox = new VBox();
        Label message = new Label("Choose your next option:");

        if(this.MapAlreadyBuild)btnStart.setText("Continue Game");
        TextBox.getChildren().addAll(message);
        TextBox.setAlignment(Pos.CENTER);
        MenuButtons.getChildren().addAll(btnStart, btnDifficulty);
        FullMenu.getChildren().addAll(TextBox, MenuButtons, btnExit);
        FullMenu.setAlignment(Pos.CENTER);
        FullMenu.setSpacing(30);
        MenuButtons.setSpacing(10);
        MenuButtons.setAlignment(Pos.CENTER);
        this.root.getChildren().addAll(FullMenu);
        this.primaryStage.setTitle("Main menu");
        FullMenu.setMaxSize(200, 250);
        TextBox.setMaxSize(200, 50);
        TextBox.setMinSize(200, 50);

        try{
            InputStream input = getClass().getResourceAsStream("/Images/ButtonBackground1.png");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            btnDifficulty.setBackground(background);
            btnExit.setBackground(background);
            btnStart.setBackground(background);
        }catch(Exception ex){
            System.out.println("The button image wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/GameIcon.jpg");
            Image GameIcon = new Image(input);
            this.primaryStage.getIcons().add(GameIcon);

        }catch(Exception ex){
            System.out.println("The game icon wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/WoodPlank.jpg");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            FullMenu.setBackground(background);
        }catch(Exception ex){
            System.out.println("The WoodPlank image wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/PlankForText.jpg");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            TextBox.setBackground(background);
        }catch(Exception ex){
            System.out.println("The PlankForText image wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/BigGrass.png");
            Image image = new Image(input);
            BackgroundImage backgroundimage = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);
            this.root.setBackground(background);
        } catch(Exception ex){System.out.println("Error while loading BigGrass image !");}

        btnExit.setOnAction((ActionEvent event) -> {
            Platform.exit();
        });

        btnStart.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.GameMenu();
        });

        btnDifficulty.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.DifficultyMenu();
        });
    }

    public void DifficultyMenu(){
        Button btnBack = new Button("Back"), btnEasy = new Button("Easy"), btnMedium = new Button("Medium"), btnHard = new Button("Hard");
        Label DifficultyText = new Label("The current difficulty is: " + this.difficulty);
        VBox difficulties = new VBox(), FullMenu = new VBox(), TextBox = new VBox();

        difficulties.getChildren().addAll(btnEasy, btnMedium, btnHard);
        TextBox.getChildren().addAll(DifficultyText);
        TextBox.setAlignment(Pos.CENTER);
        DifficultyText.setAlignment(Pos.CENTER);
        FullMenu.getChildren().addAll(TextBox, difficulties, btnBack);
        difficulties.setSpacing(10);
        difficulties.setAlignment(Pos.CENTER);
        FullMenu.setAlignment(Pos.CENTER);
        FullMenu.setSpacing(30);
        this.root.getChildren().addAll(FullMenu);
        this.primaryStage.setTitle("Difficulty Menu");
        FullMenu.setMaxSize(200, 250);
        TextBox.setMaxSize(200, 50);
        TextBox.setMinSize(200, 50);

        try{
            InputStream input = getClass().getResourceAsStream("/Images/ButtonBackground1.png");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            btnBack.setBackground(background);
            btnEasy.setBackground(background);
            btnMedium.setBackground(background);
            btnHard.setBackground(background);
        }catch(Exception ex){
            System.out.println("The button image wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/WoodPlank.jpg");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            FullMenu.setBackground(background);
        }catch(Exception ex){
            System.out.println("The WoodPlank image wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/PlankForText.jpg");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            TextBox.setBackground(background);
        }catch(Exception ex){
            System.out.println("The PlankForText image wasn't found !");
        }

        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.MainMenu();
        });

        btnEasy.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.difficulty = "Easy";
            this.MapAlreadyBuild = false;
            this.DifficultyMenu();
        });

        btnMedium.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.difficulty = "Medium";
            this.MapAlreadyBuild = false;
            this.DifficultyMenu();
        });

        btnHard.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.difficulty = "Hard";
            this.MapAlreadyBuild = false;
            this.DifficultyMenu();
        });
    }

    public void GameMenu(){
        Button btnBack = new Button("Back");
        VBox Grid = new VBox(), elements = new VBox();
        Map = new GridPane();

        Grid.getChildren().addAll(Map);
        Grid.setSpacing(30);
        Grid.setAlignment(Pos.CENTER);
        this.primaryStage.setTitle("Game on " + this.difficulty + " difficulty");
        elements.getChildren().addAll(Grid, btnBack);
        elements.setSpacing(30);
        elements.setAlignment(Pos.CENTER);
        this.root.getChildren().addAll(elements);

        BuildGrid();

        try{
            InputStream input = getClass().getResourceAsStream("/Images/ButtonBackground1.png");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            btnBack.setBackground(background);
        }catch(Exception ex){
            System.out.println("The button image wasn't found !");
        }

        try{
            scene.setOnKeyReleased(keyEvent -> {
                if (keyEvent.getCode() == KeyCode.LEFT) {
                    int newRow = this.CharacterRow, newColumn = this.CharacterColumn - 1;

                    if(Valid(newRow, newColumn)){
                        this.CharacterColumn--;
                        this.lastMove = "left";
                        this.BuildGrid();
                    }
                }
                else if (keyEvent.getCode() == KeyCode.DOWN) {
                    int newRow = this.CharacterRow + 1, newColumn = this.CharacterColumn;

                    if(Valid(newRow, newColumn)){
                        this.CharacterRow++; 
                        this.lastMove = "down";
                        this.BuildGrid();
                    }
                }
                else if (keyEvent.getCode() == KeyCode.UP) {
                    int newRow = this.CharacterRow - 1, newColumn = this.CharacterColumn;

                    if(Valid(newRow, newColumn)){
                        this.CharacterRow--;
                        this.lastMove = "up";
                        this.BuildGrid();
                    }
                }
                else if (keyEvent.getCode() == KeyCode.RIGHT) {
                    int newRow = this.CharacterRow, newColumn = this.CharacterColumn + 1;

                    if(Valid(newRow, newColumn)){
                        this.CharacterColumn++;
                        this.lastMove = "right";
                        this.BuildGrid();
                    }
                }
            });

        }catch (Exception ex){
            System.out.println("File not found !");
        }

        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.MainMenu();
        });
    }

    public void BuildGrid(){
        this.Map.getChildren().clear();

        if(this.difficulty.equals("Easy")){gridLength = 10; gridWidth = 10;}
        else if(this.difficulty.equals("Medium")){gridLength = 10; gridWidth = 30;}
        else {gridLength = 20; gridWidth = 40;}

        if(!this.MapAlreadyBuild)
        {
            this.MapCopy = new int[100][100];
            this.CharacterColumn = 0;
            this.CharacterRow = 0;
        }

        Map.setAlignment(Pos.CENTER);
        
        try{
            InputStream input = getClass().getResourceAsStream("/Images/Rock.png");
            Image Rock1 = new Image(input);
            
            InputStream input1 = getClass().getResourceAsStream("/Images/SmalRock.png");
            Image Rock2 = new Image(input1);

            InputStream input2 = getClass().getResourceAsStream("/Images/CharacterFromFront.png");
            Image CharacterFromFront = new Image(input2);

            InputStream input3 = getClass().getResourceAsStream("/Images/Tree1.png");
            Image Tree1 = new Image(input3);

            InputStream input4 = getClass().getResourceAsStream("/Images/Space.png");
            Image Space = new Image(input4);

            InputStream input5 = getClass().getResourceAsStream("/Images/CharacterFromLeft.png");
            Image CharacterFromLeft = new Image(input5);

            InputStream input6 = getClass().getResourceAsStream("/Images/CharacterFromRight.png");
            Image CharacterFromRight = new Image(input6);

            InputStream input7 = getClass().getResourceAsStream("/Images/Trophy.png");
            Image Trophy = new Image(input7);

            InputStream input8 = getClass().getResourceAsStream("/Images/Flowers.png");
            Image Flowers = new Image(input8);

            InputStream input9 = getClass().getResourceAsStream("/Images/BigRock.png");
            Image Rock3 = new Image(input9);
            
            InputStream input10 = getClass().getResourceAsStream("/Images/Tree2.png");
            Image Tree2 = new Image(input10);

            InputStream input11 = getClass().getResourceAsStream("/Images/Tree3.png");
            Image Tree3 = new Image(input11);

            if(!this.MapAlreadyBuild)
            {
                for(int i=0;i<gridLength;i++)
                for(int j=0;j<gridWidth;j++)
                {
                    MapCopy[i][j] = 0;
                    int RandomNum = (int)(Math.random() * 101);
                    if((RandomNum % 5 == 0 || RandomNum % 11 == 0 || RandomNum % 13 == 0) && (i != 0 || j != 0) && (i != gridLength-1 || j != gridWidth-1))
                    {
                        if(RandomNum % 8 == 0)MapCopy[i][j] = 1;
                        else if(RandomNum % 8 == 1)MapCopy[i][j] = 2;
                        else if(RandomNum % 8 == 2 || RandomNum % 8 == 3)MapCopy[i][j] = 3;
                        else if(RandomNum % 8 == 4 || RandomNum % 8 == 5)MapCopy[i][j] = 4;
                        else if(RandomNum % 8 == 6) MapCopy[i][j] = 5;
                        else MapCopy[i][j] = 6;
                    }
                    else 
                    {
                        if(RandomNum % 6 == 0 && i != this.gridLength - 1 && j != this.gridWidth - 1)this.MapCopy[i][j] = -1;
                    }
                }
            }

            //Generate grid depending on the position of the character's position
            int leftmost_j = this.CharacterColumn-10, rightmost_j = this.CharacterColumn+10;
            int leftmost_i = this.CharacterRow-5, rightmost_i = this.CharacterRow+5;
            if(leftmost_j < 0){rightmost_j -= leftmost_j; leftmost_j = 0;}
            if(rightmost_j >= this.gridWidth)
            {
                if(leftmost_j > 0)leftmost_j = Math.max(0, leftmost_j - (rightmost_j - this.gridWidth));
                rightmost_j = this.gridWidth - 1;
            }

            if(leftmost_i < 0){rightmost_i -= leftmost_i; leftmost_i = 0;}
            if(rightmost_i >= this.gridLength)
            {
                if(leftmost_i > 0)leftmost_i = Math.max(0, leftmost_i - (rightmost_i - this.gridLength));
                rightmost_i = this.gridLength - 1;
            }

            for(int i=leftmost_i;i<=rightmost_i;i++)
            for(int j=leftmost_j;j<=rightmost_j;j++)
            {   
                if(this.MapCopy[i][j] == -1)Map.add(new ImageView(Flowers), j-leftmost_j, i-leftmost_i);
                else if(this.MapCopy[i][j] == 1)Map.add(new ImageView(Rock1), j-leftmost_j, i-leftmost_i);
                else if(this.MapCopy[i][j] == 2)Map.add(new ImageView(Rock2), j-leftmost_j, i-leftmost_i);
                else if(this.MapCopy[i][j] == 3)Map.add(new ImageView(Tree1), j-leftmost_j, i-leftmost_i);
                else if(this.MapCopy[i][j] == 4)Map.add(new ImageView(Tree2), j-leftmost_j, i-leftmost_i);
                else if(this.MapCopy[i][j] == 5)Map.add(new ImageView(Rock3), j-leftmost_j, i-leftmost_i);
                else if(this.MapCopy[i][j] == 6)Map.add(new ImageView(Tree3), j-leftmost_j, i-leftmost_i);
                else if(i != this.CharacterRow || j != this.CharacterColumn)this.Map.add(new ImageView(Space), j-leftmost_j, i-leftmost_i);
            }
            
            this.MapAlreadyBuild = true;
            if(this.lastMove.equals("right"))Map.add(new ImageView(CharacterFromRight), this.CharacterColumn-leftmost_j, this.CharacterRow-leftmost_i);
            else if(this.lastMove.equals("left"))Map.add(new ImageView(CharacterFromLeft), this.CharacterColumn-leftmost_j, this.CharacterRow-leftmost_i);
            else Map.add(new ImageView(CharacterFromFront), this.CharacterColumn-leftmost_j, this.CharacterRow-leftmost_i);
            if(rightmost_j == this.gridWidth - 1 && rightmost_i == this.gridLength - 1)this.Map.add(new ImageView(Trophy), gridWidth - 1 - leftmost_j, gridLength - 1 - leftmost_i);

        }catch(Exception ex){
            System.out.println("The image wasn't found !");
        }
        //System.out.println(this.CharacterRow + " " + this.CharacterColumn + "   " + this.gridLength + " " + this.gridWidth);

        if(this.CharacterRow == this.gridLength - 1 && this.CharacterColumn == this.gridWidth - 1){
            this.root.getChildren().clear();
            this.EndMenu();
        }

        if(!this.Check_if_Stage_can_be_Beaten())
        {
            this.MapAlreadyBuild = false;
            this.BuildGrid();
        }
    }

    public void EndMenu(){
        VBox FullMenu = new VBox(), buttons = new VBox(), TextBox = new VBox();
        Label WinMessage = new Label("You Won !");
        Button btnRetry = new Button("Play again"), btnMainMenu = new Button("Back to Main Menu");

        TextBox.getChildren().addAll(WinMessage);
        FullMenu.getChildren().addAll(TextBox, buttons);
        buttons.getChildren().addAll(btnRetry, btnMainMenu);
        FullMenu.setSpacing(30);
        buttons.setSpacing(10);
        TextBox.setAlignment(Pos.CENTER);
        FullMenu.setAlignment(Pos.CENTER);
        buttons.setAlignment(Pos.CENTER);
        this.primaryStage.setTitle("End Menu");
        this.root.getChildren().addAll(FullMenu);
        TextBox.setMaxSize(200, 50);
        TextBox.setMinSize(200, 50);
        buttons.setMaxSize(200, 200);
        FullMenu.setMaxSize(200, 250);

        try{
            InputStream input = getClass().getResourceAsStream("/Images/ButtonBackground1.png");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            btnRetry.setBackground(background);
            btnMainMenu.setBackground(background);
        }catch(Exception ex){
            System.out.println("The button image wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/WoodPlank.jpg");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            FullMenu.setBackground(background);
        }catch(Exception ex){
            System.out.println("The WoodPlank image wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/PlankForText.jpg");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            TextBox.setBackground(background);
        }catch(Exception ex){
            System.out.println("The PlankForText image wasn't found !");
        }

        btnMainMenu.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.MainMenu();
        });

        btnRetry.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.MapAlreadyBuild = false;
            this.GameMenu();
        });
    }

    public boolean Valid(int row, int column){
        //System.out.println(row + " " + column + " " + this.MapCopy[row][column]);
        if(row >= 0 && column >= 0 && row < this.gridLength && column < this.gridWidth && this.MapCopy[row][column] <= 0)return true;
        return false;
    }

    public boolean Check_if_Stage_can_be_Beaten(){
        Pair<Integer, Integer> element = new Pair<>(0, 0);
        Queue<Pair<Integer, Integer> > q = new LinkedList<>();
        boolean[][] presenceMatrix = new boolean[this.gridLength][this.gridWidth];

        for(int i=0;i<this.gridLength;i++)
        for(int j=0;j<this.gridWidth;j++)
        presenceMatrix[i][j] = false;

        q.add(element);
        while(!q.isEmpty()){
            element = q.remove();
            int row = element.getKey(), column = element.getValue();

            if(Valid(row-1, column) && !presenceMatrix[row-1][column]){
                q.add(new Pair<Integer,Integer>(row-1, column));
                presenceMatrix[row-1][column] = true;
            }

            if(Valid(row+1, column) && !presenceMatrix[row+1][column]){
                q.add(new Pair<Integer,Integer>(row+1, column));
                presenceMatrix[row+1][column] = true;
            }
            
            if(Valid(row, column-1) && !presenceMatrix[row][column-1]){
                q.add(new Pair<Integer,Integer>(row, column-1));
                presenceMatrix[row][column-1] = true;
            }

            if(Valid(row, column+1) && !presenceMatrix[row][column+1]){
                q.add(new Pair<Integer,Integer>(row, column+1));
                presenceMatrix[row][column+1] = true;
            }
            
            if(this.gridLength - 1 == row && this.gridWidth - 1 == column)
            return true;
        }

        return false;
    }
}