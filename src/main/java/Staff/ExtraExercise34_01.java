package Staff;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.*;

public class ExtraExercise34_01 extends Application {
    // UI Controls
    private TextField tfId = new TextField();
    private TextField tfLastName = new TextField();
    private TextField tfFirstName = new TextField();
    private TextField tfMi = new TextField();
    private TextField tfAddress = new TextField();
    private TextField tfCity = new TextField();
    private TextField tfState = new TextField();
    private TextField tfTelephone = new TextField();
    private Label lblStatus = new Label("Please connect to database");

    // Database variables
    private Connection connection;
    private PreparedStatement viewStmt;
    private PreparedStatement insertStmt;
    private PreparedStatement updateStmt;

    @Override
    public void start(Stage primaryStage) {
        initializeDB();

        // Layout UI
        GridPane gridPane = new GridPane();
        gridPane.setHgap(5);
        gridPane.setVgap(5);
        gridPane.setAlignment(Pos.CENTER);

        // Header Status
        gridPane.add(lblStatus, 0, 0, 6, 1);

        // Row 1: ID
        gridPane.add(new Label("ID"), 0, 1);
        gridPane.add(tfId, 1, 1);

        // Row 2: Names
        gridPane.add(new Label("Last Name"), 0, 2);
        gridPane.add(tfLastName, 1, 2);
        gridPane.add(new Label("First Name"), 2, 2);
        gridPane.add(tfFirstName, 3, 2);
        gridPane.add(new Label("MI"), 4, 2);
        tfMi.setPrefColumnCount(2);
        gridPane.add(tfMi, 5, 2);

        // Row 3: Address
        gridPane.add(new Label("Address"), 0, 3);
        gridPane.add(tfAddress, 1, 3, 3, 1);

        // Row 4: City and State
        gridPane.add(new Label("City"), 0, 4);
        gridPane.add(tfCity, 1, 4);
        gridPane.add(new Label("State"), 2, 4);
        gridPane.add(tfState, 3, 4);

        // Row 5: Telephone
        gridPane.add(new Label("Telephone"), 0, 5);
        gridPane.add(tfTelephone, 1, 5);

        // Row 6: Buttons
        Button btView = new Button("View");
        Button btInsert = new Button("Insert");
        Button btUpdate = new Button("Update");
        Button btClear = new Button("Clear");

        HBox hBox = new HBox(10, btView, btInsert, btUpdate, btClear);
        hBox.setAlignment(Pos.CENTER);
        gridPane.add(hBox, 0, 6, 6, 1);

        // Button Event Handlers
        btView.setOnAction(e -> viewRecord());
        btInsert.setOnAction(e -> insertRecord());
        btUpdate.setOnAction(e -> updateRecord());
        btClear.setOnAction(e -> clearFields());

        Scene scene = new Scene(gridPane, 600, 300);
        primaryStage.setTitle("Staff Management System");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeDB() {
        try {
            // REPLACE 'your_password' with the password you set in MySQL Workbench
            String url = "jdbc:mysql://localhost:3306/staffdb";
            connection = DriverManager.getConnection(url, "root", "admin123");

            // Prepare Statements
            viewStmt = connection.prepareStatement("SELECT * FROM Staff WHERE id = ?");
            insertStmt = connection.prepareStatement("INSERT INTO Staff (id, lastName, firstName, mi, address, city, state, telephone) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            updateStmt = connection.prepareStatement("UPDATE Staff SET lastName = ?, firstName = ?, mi = ?, address = ?, city = ?, state = ?, telephone = ? WHERE id = ?");

            lblStatus.setText("Database connected successfully.");
        } catch (Exception ex) {
            lblStatus.setText("Connection failed: " + ex.getMessage());
        }
    }

    private void viewRecord() {
        try {
            viewStmt.setString(1, tfId.getText());
            ResultSet rs = viewStmt.executeQuery();
            if (rs.next()) {
                tfLastName.setText(rs.getString("lastName"));
                tfFirstName.setText(rs.getString("firstName"));
                tfMi.setText(rs.getString("mi"));
                tfAddress.setText(rs.getString("address"));
                tfCity.setText(rs.getString("city"));
                tfState.setText(rs.getString("state"));
                tfTelephone.setText(rs.getString("telephone"));
                lblStatus.setText("Record found for ID: " + tfId.getText());
            } else {
                lblStatus.setText("Record not found");
            }
        } catch (SQLException ex) {
            lblStatus.setText("View failed: " + ex.getMessage());
        }
    }

    private void insertRecord() {
        try {
            insertStmt.setString(1, tfId.getText());
            insertStmt.setString(2, tfLastName.getText());
            insertStmt.setString(3, tfFirstName.getText());
            insertStmt.setString(4, tfMi.getText());
            insertStmt.setString(5, tfAddress.getText());
            insertStmt.setString(6, tfCity.getText());
            insertStmt.setString(7, tfState.getText());
            insertStmt.setString(8, tfTelephone.getText());
            insertStmt.executeUpdate();
            lblStatus.setText("Record inserted successfully.");
        } catch (SQLException ex) {
            lblStatus.setText("Insert failed: " + ex.getMessage());
        }
    }

    private void updateRecord() {
        try {
            updateStmt.setString(1, tfLastName.getText());
            updateStmt.setString(2, tfFirstName.getText());
            updateStmt.setString(3, tfMi.getText());
            updateStmt.setString(4, tfAddress.getText());
            updateStmt.setString(5, tfCity.getText());
            updateStmt.setString(6, tfState.getText());
            updateStmt.setString(7, tfTelephone.getText());
            updateStmt.setString(8, tfId.getText());
            int count = updateStmt.executeUpdate();
            if (count > 0) lblStatus.setText("Record updated successfully.");
            else lblStatus.setText("ID not found.");
        } catch (SQLException ex) {
            lblStatus.setText("Update failed: " + ex.getMessage());
        }
    }

    private void clearFields() {
        tfId.clear();
        tfLastName.clear();
        tfFirstName.clear();
        tfMi.clear();
        tfAddress.clear();
        tfCity.clear();
        tfState.clear();
        tfTelephone.clear();
        lblStatus.setText("All fields cleared.");
    }

    public static void main(String[] args) {
        launch(args);
    }
}


