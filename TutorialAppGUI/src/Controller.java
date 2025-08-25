import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.util.*;
import java.util.function.UnaryOperator;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.event.EventHandler;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class Controller {
    private StackPane root;
    private Stage primaryStage;
    private Services serv, PLayList;
    private boolean OneItemSelected;
    
    public Controller(StackPane root, Stage primaryStage){
        this.root = root;
        this.primaryStage = primaryStage;
        this.serv = new Services();
        this.PLayList = new Services();
        this.serv.LoadFromFile();
    }
    
    public void MainMenu(){
        Button btnAdmin = new Button("Admin"), btnUser = new Button("User"), btnExit = new Button("Exit");
        Label message = new Label("Choose the execution mode:");
        VBox box = new VBox();
        
        box.setSpacing(10);
        box.getChildren().setAll(message, btnAdmin, btnUser, btnExit);
        root.getChildren().addAll(box);
        box.setAlignment(Pos.CENTER);

        this.primaryStage.setTitle("Main menu");  
        
        btnExit.setOnAction((ActionEvent event) -> {
            this.serv.SaveToFile();
            Platform.exit();
        });

        btnAdmin.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            AdminMenu();
        });

        btnUser.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            UserMenu();
        });
    }
    
    public void AdminMenu(){
        Button btnBack = new Button("Back"), btnAdd = new Button("Add tutorial"), btnUndo = new Button("Undo"), btnRedo = new Button("Redo");
        Button btnRemove = new Button("Remove tutorial"), btnUpdate = new Button("Update Tutorial");
        Label message = new Label("List of all tutorials:");
        ListView<String> list = new ListView<>();
        VBox box = new VBox();
        HBox btnBox = new HBox(), actionBox = new HBox();

        List<Tutorial> tutorials = this.serv.getList();
        for(Tutorial T : tutorials){
            list.getItems().add(T.toString());
        }
        actionBox.setSpacing(10);
        actionBox.setAlignment(Pos.CENTER);
        btnBox.setAlignment(Pos.CENTER);
        btnBox.setSpacing(10);
        actionBox.getChildren().addAll(btnUndo, btnRedo);
        btnBox.getChildren().addAll(btnAdd, btnRemove, btnUpdate);
        this.primaryStage.setTitle("Admin menu");
        box.getChildren().addAll(message, list, btnBox, actionBox, btnBack);
        this.root.getChildren().addAll(box);
        box.setAlignment(Pos.CENTER);
        box.setSpacing(10);
        list.setMaxSize(400, 250);

        btnAdd.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            AddMenu();
        });

        btnRemove.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            RemoveMenu();
        });

        btnUpdate.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            UpdateMenu();
        });
        
        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            MainMenu();
        });

        btnUndo.setOnAction((ActionEvent event) -> {
            try{
                this.serv.Undo();
            }
            catch(Exception e){

            }
            this.root.getChildren().clear();
            this.AdminMenu();
        });

        btnRedo.setOnAction((ActionEvent event) -> {
            try{
                this.serv.Redo();
            }
            catch(Exception e){

            }
            this.root.getChildren().clear();
            this.AdminMenu();
        });
    }

    public void AddMenu(){
        Button btnBack = new Button("Back"), btnDone = new Button("Done");
        Label error = new Label(), msg = new Label("Add a new Tutorial");
        VBox box = new VBox();
        HBox InputBox = new HBox();
        TextField tN = new TextField(), tP = new TextField(), tD = new TextField(), tLike = new TextField(), tL = new TextField();
        
        this.primaryStage.setTitle("Add menu");
        InputBox.getChildren().addAll(tN, tP, tD, tLike, tL);
        tN.setPromptText("Input Title");
        tP.setPromptText("Input presenter");
        tD.setPromptText("Input duration");
        tLike.setPromptText("Input nr likes");
        tL.setPromptText("Input link");
        InputBox.setSpacing(10);
        box.setSpacing(10);
        box.getChildren().addAll(msg, InputBox, error, btnDone, btnBack);
        this.root.getChildren().addAll(box);
        box.setAlignment(Pos.CENTER);

        UnaryOperator<TextFormatter.Change> filter = change -> {
            String text = change.getText();
 
            if (text.matches("^[0-9]*$")) { 
                return change;
            }
        
            return null;
        };
        tLike.setTextFormatter(new TextFormatter<String>(filter));
        tD.setTextFormatter(new TextFormatter<String>(filter));
        tL.setMaxSize(70, 10);
        tP.setMaxSize(70, 10);
        tLike.setMaxSize(70, 10);
        tN.setMaxSize(70, 10);
        tD.setMaxSize(70, 10);
        InputBox.setAlignment(Pos.CENTER);

        btnDone.setOnAction((ActionEvent event) -> {
            if(tN.getText().isEmpty() || tP.getText().isEmpty() || tL.getText().isEmpty() || tLike.getText().isEmpty() || tD.getText().isEmpty())
            error.setText("All fields must be non-empty !");
            else
            {
                String title = tN.getText(), presenter = tP.getText(), link = tL.getText();
                int nrLikes = Integer.parseInt(tLike.getText()), duration = Integer.parseInt(tD.getText());

                try{
                    this.serv.add(new Tutorial(title, presenter, duration, nrLikes, link), true);
                    error.setText("The tutorial was added succesfully !");
                }
                catch (Exception e){
                    error.setText(e.getMessage());
                }
            }
        });

        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            AdminMenu();
        });
    }

    public void RemoveMenu(){
        Button btnBack = new Button("Back"), btnDone = new Button("Done");
        Label msg = new Label("Remove a Tutorial by it's link"), error = new Label();
        TextField tLink = new TextField();
        VBox box = new VBox();

        this.primaryStage.setTitle("Remove menu");
        box.setAlignment(Pos.CENTER);
        tLink.setPromptText("Input the link");
        tLink.setMaxSize(300, 10);
        box.getChildren().addAll(msg, tLink, error, btnDone, btnBack);
        this.root.getChildren().addAll(box);
        box.setSpacing(10);

        btnDone.setOnAction((ActionEvent event) -> {
            if(tLink.getText().isEmpty())error.setText("The field cannot be left empty !");
            else
            {
                try{
                    String link = tLink.getText();
                    this.serv.remove(link, true);
                    error.setText("The tutorial was deleted succesfully !");
                }
                catch (Exception e){
                    error.setText(e.getMessage());
                }
            }
        });

        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            AdminMenu();
        });
    }

    public void UpdateMenu(){
        Button btnBack = new Button("Back"), btnDone = new Button("Done");
        VBox box = new VBox();
        Label error = new Label(), msg = new Label("Insert Tutorial's link and it's new info");
        HBox InputBox = new HBox();
        TextField tOL = new TextField(), tN = new TextField(), tP = new TextField(), tD = new TextField(), tLike = new TextField(), tL = new TextField();
        
        this.primaryStage.setTitle("Update menu");
        InputBox.getChildren().addAll(tOL, tN, tP, tD, tLike, tL);
        tN.setPromptText("Input Title");
        tP.setPromptText("Input presenter");
        tD.setPromptText("Input duration");
        tLike.setPromptText("Input nr likes");
        tL.setPromptText("Input link");
        tOL.setPromptText("Input old link");
        InputBox.setSpacing(10);
        box.setSpacing(10);
        box.getChildren().addAll(msg, InputBox, error, btnDone, btnBack);
        this.root.getChildren().addAll(box);
        box.setAlignment(Pos.CENTER);

        tL.setMaxSize(70, 10);
        tP.setMaxSize(70, 10);
        tLike.setMaxSize(70, 10);
        tN.setMaxSize(70, 10);
        tD.setMaxSize(70, 10);
        InputBox.setAlignment(Pos.CENTER);
        tOL.setMaxSize(70, 10);

        UnaryOperator<TextFormatter.Change> filter = change -> {
        String text = change.getText();
 
            if (text.matches("^[0-9]*$")) {
                return change;
            }
        
            return null;
        };
        tLike.setTextFormatter(new TextFormatter<String>(filter));
        tD.setTextFormatter(new TextFormatter<String>(filter));

        btnDone.setOnAction((ActionEvent event) -> {
            if(tOL.getText().isEmpty() || tN.getText().isEmpty() || tP.getText().isEmpty() || tL.getText().isEmpty() || tLike.getText().isEmpty() || tD.getText().isEmpty())
            error.setText("All fields must be non-empty !");
            else
            {
                String title = tN.getText(), presenter = tP.getText(), link = tL.getText(), oldLink = tOL.getText();
                int nrLikes = Integer.parseInt(tLike.getText()), duration = Integer.parseInt(tD.getText());

                try{
                    this.serv.Update(oldLink, new Tutorial(title, presenter, duration, nrLikes, link), true);
                    error.setText("The tutorial was updated succesfully !");
                }
                catch (Exception e){
                    error.setText(e.getMessage());
                }
            }
        });

        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            AdminMenu();
        });
    }

    public void UserMenu(){
        Button btnBack = new Button("Back"), btnDone = new Button("Search"), btnLink = new Button("Open link"), btnLike = new Button("Like"), btnPLaylist = new Button(), btnview = new Button("See playlist");
        VBox box = new VBox();
        HBox Buttons = new HBox(), play = new HBox();
        ListView<String> list = new ListView<>();
        Label msg = new Label("Search by presenter"), error = new Label();
        TextField tf = new TextField();
        Services ItemsInList = new Services();

        for(Tutorial T: serv.getList())
        {
            list.getItems().add(T.toString());
            ItemsInList.add(T, true);
        }

        this.OneItemSelected = false;
        tf.setMaxSize(300, 10);
        play.setSpacing(10);
        play.getChildren().addAll(btnview);
        Buttons.getChildren().addAll(btnLike, btnLink);
        Buttons.setSpacing(10);
        Buttons.setAlignment(Pos.CENTER);
        box.setSpacing(10);
        tf.setPromptText("Input presenter name");
        this.primaryStage.setTitle("User menu");
        box.getChildren().addAll(msg, tf, list, error, btnDone, Buttons, play, btnBack);
        this.root.getChildren().addAll(box);
        box.setAlignment(Pos.CENTER);
        list.setMaxSize(400, 250);
        play.setAlignment(Pos.CENTER);

        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            MainMenu();
        });

        btnDone.setOnAction((ActionEvent event) -> {
            list.getItems().clear();
            ItemsInList.EmptyList();

            for(Tutorial T: serv.getList())
            if(T.getPresenter().equals(tf.getText()))
            {
                list.getItems().add(T.toString());
                ItemsInList.add(T, true);
            }
            if(list.getItems().size() == 0)error.setText("The given presenter doesn't exist !");
        });

        btnLike.setOnAction((ActionEvent event) -> {

            if(this.OneItemSelected)
            {
                int index = list.getSelectionModel().getSelectedIndex();
                this.serv.LikeVideo(ItemsInList.getList().get(index).getLink());

                list.getItems().clear();
                for(Tutorial T: ItemsInList.getList())
                list.getItems().add(T.toString());
            }
        });

        btnLink.setOnAction((ActionEvent event) -> {
            
            if(this.OneItemSelected)
            {
                int index = list.getSelectionModel().getSelectedIndex();
                Runtime rt = Runtime.getRuntime();
                String url = ItemsInList.getList().get(index).getLink();
                try{
                    rt.exec("rundll32 url.dll,FileProtocolHandler " + url);
                }
                catch (Exception e){ 
                    error.setText("The url can't be opened !");
                }
            }
        });

        list.getSelectionModel().selectedItemProperty().addListener((ObservableValue<? extends String> obs, String oldSelection, String newSelection) -> {
            if(newSelection != null){
                int index = list.getSelectionModel().getSelectedIndex();
                if(!this.PLayList.search(ItemsInList.getList().get(index).getLink()))btnPLaylist.setText("Add to playlist");
                else btnPLaylist.setText("Remove from playlist");

                box.getChildren().clear();
                play.getChildren().clear();
                play.getChildren().addAll(btnPLaylist, btnview);
                box.getChildren().addAll(msg, tf, list, error, btnDone, Buttons, play, btnBack);
                this.OneItemSelected = true;
            }
        });

        btnPLaylist.setOnAction((ActionEvent event) -> {
            int index = list.getSelectionModel().getSelectedIndex();

            if(btnPLaylist.getText().equals("Remove from playlist"))
            {
                this.PLayList.remove(ItemsInList.getList().get(index).getLink(), true);
                btnPLaylist.setText("Add to playlist");
            }
            else 
            {
                this.PLayList.add(ItemsInList.getList().get(index), true); 
                btnPLaylist.setText("Remove from playlist");
            }
        });

        btnview.setOnAction((ActionEvent action) -> {
            this.root.getChildren().clear();
            TableMenu();
        });
    }

    public void TableMenu(){
        TableView tableView = new TableView();
        Button btnBack = new Button("Back");
        VBox box = new VBox();

        this.primaryStage.setTitle("PLaylist Menu");
        TableColumn<Tutorial, String> column1 = new TableColumn<>("Title");
        column1.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Tutorial, String> column2 = new TableColumn<>("Presenter");
        column2.setCellValueFactory(new PropertyValueFactory<>("presenter"));

        TableColumn<Tutorial, String> column3 = new TableColumn<>("Duration");
        column3.setCellValueFactory(new PropertyValueFactory<>("duration"));

        TableColumn<Tutorial, String> column4 = new TableColumn<>("Nr likes");
        column4.setCellValueFactory(new PropertyValueFactory<>("nrLikes"));

        TableColumn<Tutorial, String> column5 = new TableColumn<>("Link");
        column5.setCellValueFactory(new PropertyValueFactory<>("link"));

        tableView.getColumns().add(column1);
        tableView.getColumns().add(column2);
        tableView.getColumns().add(column3);
        tableView.getColumns().add(column4);
        tableView.getColumns().add(column5);

        for(Tutorial T: this.PLayList.getList())
        tableView.getItems().add(T);
        box.getChildren().addAll(tableView, btnBack);
        box.setSpacing(10);
        box.setAlignment(Pos.CENTER);
        root.getChildren().addAll(box);
        tableView.setMaxSize(400, 250);

        btnBack.setOnAction((ActionEvent event) -> {
            this.root.getChildren().clear();
            UserMenu();
        });
    }
}
