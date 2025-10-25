import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.channels.AcceptPendingException;
import java.util.LinkedList;
import java.util.Queue;

import javax.swing.event.ChangeListener;
import javax.swing.text.html.parser.Element;
import javafx.application.Platform;
import javafx.beans.value.ObservableValue;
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
import javafx.scene.layout.HBox;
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
    private String difficulty, lastMove, currentTab;
    private GridPane Map;
    private int[][] MapCopy;
    private int CharacterRow, CharacterColumn, gridLength, gridWidth;
    private Boolean MapAlreadyBuild, ShowHelpPath;
    private double WindowLength, WindowWidth;

    public Controller(StackPane root, Scene scene, Stage primaryStage){
        this.primaryStage = primaryStage;
        this.root = root;
        this.scene = scene;
        this.difficulty = "Easy";
        this.CharacterColumn = 0;
        this.CharacterRow = 0;
        this.ShowHelpPath = false;
        this.MapAlreadyBuild = false;
        this.lastMove = "";
        this.currentTab = "";
        this.WindowLength = 900;
        this.WindowWidth = 600;
    }

    public void MainMenu(){
        Button btnExit = new Button("Exit"), btnStart = new Button("Start new game"), btnOptions = new Button("Options");
        VBox MenuButtons = new VBox(), FullMenu = new VBox(), TextBox = new VBox(), elementsOnPage = new VBox();
        Label message = new Label("Choose your next option:");

        this.currentTab = "MainMenu";
        if(this.MapAlreadyBuild)btnStart.setText("Continue Game");
        TextBox.getChildren().addAll(message);
        TextBox.setAlignment(Pos.CENTER);
        MenuButtons.getChildren().addAll(btnStart, btnOptions);
        FullMenu.getChildren().addAll(TextBox, MenuButtons, btnExit);
        FullMenu.setAlignment(Pos.CENTER);
        FullMenu.setSpacing(30);
        MenuButtons.setSpacing(10);
        MenuButtons.setAlignment(Pos.CENTER);
        this.root.getChildren().addAll(elementsOnPage);
        this.primaryStage.setTitle("Main menu");
        FullMenu.setMaxSize(200, 250);
        FullMenu.setMinSize(200, 250);
        TextBox.setMaxSize(200, 50);
        TextBox.setMinSize(200, 50);
        elementsOnPage.setAlignment(Pos.TOP_CENTER);
        elementsOnPage.setSpacing(10);

        try{
            InputStream input1 = getClass().getResourceAsStream("/Images/GamePad.png");
            InputStream input2 = getClass().getResourceAsStream("/Images/Title.png");
            Image GamePad = new Image(input1), GameTitle = new Image(input2);

            if(this.MapAlreadyBuild)elementsOnPage.getChildren().add(new ImageView(GamePad));
            else elementsOnPage.getChildren().add(new ImageView(GameTitle));
        }catch(Exception ex){
            System.out.println("The GamePad image wasn't found !");
        }

        elementsOnPage.getChildren().add(FullMenu);

        try{
            InputStream input = getClass().getResourceAsStream("/Images/ButtonBackground1.png");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            btnOptions.setBackground(background);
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

        btnOptions.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.OptionsMenu();
        });

        scene.widthProperty().addListener(new javafx.beans.value.ChangeListener<Number>() {
            @Override public void changed(ObservableValue<? extends Number> observableValue, Number oldSceneWidth, Number newSceneWidth) {
                //System.out.println("Width: " + newSceneWidth);
                if(currentTab.equals("GameMenu")){
                    root.getChildren().clear();
                    GameMenu();
                }

                WindowWidth = (Double)newSceneWidth;
                //scene.widthProperty().removeListener(this);
            }
        });
    }

    public void OptionsMenu(){
        Button btnDifficulty = new Button("Choose difficulty"), btnHelpPath = new Button(), btnBack = new Button("Back");
        Label mesLabel = new Label("Options:");        
        VBox FullMenu = new VBox(), twobuttons = new VBox(), elementsOnPage = new VBox();

        if(!this.ShowHelpPath)btnHelpPath.setText("Show help path");
        else btnHelpPath.setText("Don't show help path");

        this.currentTab = "OptionsMenu";
        this.primaryStage.setTitle("Options Menu");
        twobuttons.getChildren().addAll(btnDifficulty, btnHelpPath);
        FullMenu.getChildren().addAll(mesLabel, twobuttons, btnBack);
        twobuttons.setSpacing(10);
        FullMenu.setSpacing(30);
        twobuttons.setAlignment(Pos.CENTER);
        FullMenu.setAlignment(Pos.CENTER);
        this.root.getChildren().addAll(elementsOnPage);
        FullMenu.setMaxSize(200, 250);
        FullMenu.setMinSize(200, 250);
        mesLabel.setMaxSize(200, 50);
        mesLabel.setMinSize(200, 50);
        mesLabel.setAlignment(Pos.CENTER);
        elementsOnPage.setSpacing(10);
        elementsOnPage.setAlignment(Pos.TOP_CENTER);

        try{
            InputStream input = getClass().getResourceAsStream("/Images/ButtonBackground1.png");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            btnBack.setBackground(background);
            btnHelpPath.setBackground(background);
            btnDifficulty.setBackground(background);
        }catch(Exception ex){
            System.out.println("The button image wasn't found !");
        }

        try{
            InputStream input = getClass().getResourceAsStream("/Images/Gear.png");
            Image Gear = new Image(input);

            elementsOnPage.getChildren().add(new ImageView(Gear));
        }catch(Exception ex){
            System.out.println("The gear image wasn't found !");
        }

        elementsOnPage.getChildren().add(FullMenu);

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

            mesLabel.setBackground(background);
        }catch(Exception ex){
            System.out.println("The PlankForText image wasn't found !");
        }

        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.MainMenu();
        });

        btnHelpPath.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.ShowHelpPath = !this.ShowHelpPath;
            this.OptionsMenu();
        });

        btnDifficulty.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.DifficultyMenu();
        });
    }

    public void DifficultyMenu(){
        Button btnBack = new Button("Back"), btnEasy = new Button("Easy"), btnMedium = new Button("Medium"), btnHard = new Button("Hard"), btnExtreme = new Button("Extreme");
        Label DifficultyText = new Label("The current difficulty is: " + this.difficulty);
        VBox difficulties = new VBox(), FullMenu = new VBox(), TextBox = new VBox(), elementsOnPage = new VBox();
        HBox twoDiff1 = new HBox(), twoDiff2 = new HBox();

        twoDiff1.getChildren().addAll(btnEasy, btnMedium);
        twoDiff2.getChildren().addAll(btnHard, btnExtreme);
        twoDiff1.setSpacing(10);
        twoDiff2.setSpacing(10);
        twoDiff1.setAlignment(Pos.CENTER);
        twoDiff2.setAlignment(Pos.CENTER);
        difficulties.getChildren().addAll(twoDiff1, twoDiff2);
        TextBox.getChildren().addAll(DifficultyText);
        TextBox.setAlignment(Pos.CENTER);
        DifficultyText.setAlignment(Pos.CENTER);
        FullMenu.getChildren().addAll(TextBox, difficulties, btnBack);
        difficulties.setSpacing(10);
        difficulties.setAlignment(Pos.CENTER);
        FullMenu.setAlignment(Pos.CENTER);
        FullMenu.setSpacing(30);
        this.root.getChildren().addAll(elementsOnPage);
        this.primaryStage.setTitle("Difficulty Menu");
        FullMenu.setMaxSize(200, 250);
        FullMenu.setMinSize(200, 250);
        TextBox.setMaxSize(200, 50);
        TextBox.setMinSize(200, 50);
        this.currentTab = "DifficultyMenu";
        elementsOnPage.setSpacing(10);
        elementsOnPage.setAlignment(Pos.TOP_CENTER);

        try{
            InputStream input = getClass().getResourceAsStream("/Images/Hearth.png");
            Image Hearth = new Image(input);

            elementsOnPage.getChildren().add(new ImageView(Hearth));
        }catch(Exception ex){
            System.out.println("The hearth image wasn't found !");
        }

        elementsOnPage.getChildren().add(FullMenu);

        try{
            InputStream input = getClass().getResourceAsStream("/Images/ButtonBackground1.png");
            Image Plank = new Image(input);

            BackgroundImage backgroundimage = new BackgroundImage(Plank, BackgroundRepeat.NO_REPEAT, BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
            Background background = new Background(backgroundimage);

            btnBack.setBackground(background);
            btnEasy.setBackground(background);
            btnMedium.setBackground(background);
            btnHard.setBackground(background);
            btnExtreme.setBackground(background);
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
            this.OptionsMenu();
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

        btnExtreme.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            this.difficulty = "Extreme";
            this.MapAlreadyBuild = false;
            this.DifficultyMenu();
        });
    }

    public void GameMenu(){
        Button btnBack = new Button("Back");
        VBox Grid = new VBox(), elements = new VBox();
        Map = new GridPane();

        this.currentTab = "GameMenu";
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
                if (keyEvent.getCode() == KeyCode.LEFT || keyEvent.getCode() == KeyCode.A) {
                    int newRow = this.CharacterRow, newColumn = this.CharacterColumn - 1;

                    if(Valid(newRow, newColumn)){
                        this.CharacterColumn--;
                        this.lastMove = "left";
                        this.BuildGrid();
                    }
                }
                else if (keyEvent.getCode() == KeyCode.DOWN || keyEvent.getCode() == KeyCode.S) {
                    int newRow = this.CharacterRow + 1, newColumn = this.CharacterColumn;

                    if(Valid(newRow, newColumn)){
                        this.CharacterRow++; 
                        this.lastMove = "down";
                        this.BuildGrid();
                    }
                }
                else if (keyEvent.getCode() == KeyCode.UP || keyEvent.getCode() == KeyCode.W) {
                    int newRow = this.CharacterRow - 1, newColumn = this.CharacterColumn;

                    if(Valid(newRow, newColumn)){
                        this.CharacterRow--;
                        this.lastMove = "up";
                        this.BuildGrid();
                    }
                }
                else if (keyEvent.getCode() == KeyCode.RIGHT || keyEvent.getCode() == KeyCode.D) {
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
            //this.scene.widthProperty().removeListener();
            this.MainMenu();
        });
/* 
        scene.heightProperty().addListener(new javafx.beans.value.ChangeListener<Number>() {
            @Override public void changed(ObservableValue<? extends Number> observableValue, Number oldSceneHeight, Number newSceneHeight) {
                //System.out.println("Height: " + newSceneHeight);
                if(currentTab.equals("GameMenu")){
                    root.getChildren().clear();
                    GameMenu();
                }

                WindowLength = (Double)newSceneHeight;
                scene.widthProperty().removeListener(this);
            }
        });*/
    }

    public void BuildGrid(){
        this.Map.getChildren().clear();

        if(this.difficulty.equals("Easy")){gridLength = 10; gridWidth = 10;}
        else if(this.difficulty.equals("Medium")){gridLength = 10; gridWidth = 30;}
        else if(this.difficulty.equals("Hard")){gridLength = 20; gridWidth = 40;}
        else {gridLength = 40; gridWidth = 60;}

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
                this.lastMove = "";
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

            if(!this.Check_if_Stage_can_be_Beaten())
            {   
                this.MapAlreadyBuild = false;
                this.BuildGrid();
            }

            //Generate grid depending on the position of the character's position
            int leftmost_j = this.CharacterColumn-Math.max(2, (int)this.WindowWidth/90), rightmost_j = this.CharacterColumn+Math.max(2, (int)this.WindowWidth/90);
            int leftmost_i = this.CharacterRow-Math.max(5, (int)this.WindowLength/180), rightmost_i = this.CharacterRow+Math.max(5, (int)this.WindowLength/180);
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

            if(this.ShowHelpPath){
                try{
                    InputStream input12 = getClass().getResourceAsStream("/Images/Path.png");
                    Image Path = new Image(input12);

                    int[][] Matrix = new int[100][100];
                    this.CalculateOptimalPath(Matrix);
                    this.AddHelpPath(Matrix, leftmost_i, leftmost_j, rightmost_i, rightmost_j, Path);

                }catch(Exception ex){
                    System.out.println("The helping path image wasn't found !");
                }
            }

        }catch(Exception ex){
            System.out.println("The image wasn't found !");
        }

        if(this.CharacterRow == this.gridLength - 1 && this.CharacterColumn == this.gridWidth - 1){
            this.root.getChildren().clear();
            this.EndMenu();
        }
    }

    public void CalculateOptimalPath(int[][] Matrix){
        Queue<Pair<Integer, Integer> > q = new LinkedList<>();
        Pair<Integer, Integer> position = new Pair<Integer, Integer>(this.gridLength - 1, this.gridWidth - 1);
        Matrix[this.gridLength - 1][this.gridWidth - 1] = 1;
        q.add(position);

        while(!q.isEmpty()){
            position = q.remove();
            int row = position.getKey(), column = position.getValue();

            if(Valid(row-1, column) && Matrix[row-1][column] == 0){
                q.add(new Pair<Integer,Integer>(row-1, column));
                Matrix[row-1][column] = Matrix[row][column] + 1;
            }

            if(Valid(row+1, column) && Matrix[row+1][column] == 0){
                q.add(new Pair<Integer,Integer>(row+1, column));
                Matrix[row+1][column] = Matrix[row][column] + 1;
            }
            
            if(Valid(row, column-1) && Matrix[row][column-1] == 0){
                q.add(new Pair<Integer,Integer>(row, column-1));
                Matrix[row][column-1] = Matrix[row][column] + 1;
            }

            if(Valid(row, column+1) && Matrix[row][column+1] == 0){
                q.add(new Pair<Integer,Integer>(row, column+1));
                Matrix[row][column+1] = Matrix[row][column] + 1;
            }
        }
    }

    public void AddHelpPath(int[][] Matrix, int leftmost_i, int leftmost_j, int rightmost_i, int rightmost_j, Image PathSquare){
        int row = this.CharacterRow, column = this.CharacterColumn;

        while(row != this.gridLength - 1 || column != this.gridWidth - 1)
        {
            if(row >= leftmost_i && row <= rightmost_i && column >= leftmost_j && column <= rightmost_j)
            this.Map.add(new ImageView(PathSquare), column - leftmost_j, row - leftmost_i);

            if(Valid(row-1, column) && Matrix[row-1][column] == Matrix[row][column] - 1){
                row--;
            }
            else if(Valid(row+1, column) && Matrix[row+1][column] == Matrix[row][column] - 1){
                row++;
            }
            else if(Valid(row, column-1) && Matrix[row][column-1] == Matrix[row][column] - 1){
                column--;
            }
            else if(Valid(row, column+1) && Matrix[row][column+1] == Matrix[row][column] - 1){
                column++;
            }
        }

        if(row >= leftmost_i && row <= rightmost_i && column >= leftmost_j && column <= rightmost_j)
            this.Map.add(new ImageView(PathSquare), column - leftmost_j, row - leftmost_i);
    }

    public void EndMenu(){
        VBox FullMenu = new VBox(), buttons = new VBox(), TextBox = new VBox(), elementsOnTab = new VBox();
        Label WinMessage = new Label("You Won !");
        Button btnRetry = new Button("Play again"), btnMainMenu = new Button("Back to Main Menu");

        this.currentTab = "EndMenu";
        this.lastMove = "";
        TextBox.getChildren().addAll(WinMessage);
        FullMenu.getChildren().addAll(TextBox, buttons);
        buttons.getChildren().addAll(btnRetry, btnMainMenu);
        FullMenu.setSpacing(30);
        buttons.setSpacing(10);
        TextBox.setAlignment(Pos.CENTER);
        FullMenu.setAlignment(Pos.CENTER);
        buttons.setAlignment(Pos.CENTER);
        this.primaryStage.setTitle("End Menu");
        this.root.getChildren().addAll(elementsOnTab);
        TextBox.setMaxSize(200, 50);
        TextBox.setMinSize(200, 50);
        buttons.setMaxSize(200, 200);
        FullMenu.setMaxSize(200, 250);
        FullMenu.setMinSize(200, 250);
        elementsOnTab.setSpacing(10);
        elementsOnTab.setAlignment(Pos.TOP_CENTER);

        try{
            InputStream input = getClass().getResourceAsStream("/Images/Cup.png");
            Image Cup = new Image(input);

            elementsOnTab.getChildren().add(new ImageView(Cup));
        }catch(Exception ex){
            System.out.println("The cup image wasn't found !");
        }

        elementsOnTab.getChildren().addAll(FullMenu);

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