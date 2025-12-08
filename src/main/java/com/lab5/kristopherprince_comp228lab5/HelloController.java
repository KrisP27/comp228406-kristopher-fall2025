package com.lab5.kristopherprince_comp228lab5;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import java.sql.*;
import javafx.beans.property.*;

public class HelloController {
    @FXML private TextField firstNameField, lastNameField;
    @FXML private TextField addressField, postalField, provinceField, phoneField;
    @FXML private TextField scoreField, playerIdField;

    @FXML private ComboBox<String> gameList;

    @FXML private TableView<InfoRow> infoTable;
    @FXML private TableColumn<InfoRow, String> game;
    @FXML private TableColumn<InfoRow, Integer> score;
    @FXML private TableColumn<InfoRow, String> date;

    private Connection connection;

    public HelloController() {}

    @FXML
    private void initialize() {
        try {
            connection = DriverManager.getConnection(
                "jdbc:postgresql://aws-1-us-east-2.pooler.supabase.com:5432/postgres?sslmode=require",
                        "postgres.mcgddpbprzhaexjqmscu",
                    "SuperGrumpyBear27"
            );

            connection.setAutoCommit(true);

            loadGames();

            game.setCellValueFactory(data -> data.getValue().gameProperty());
            score.setCellValueFactory(data -> data.getValue().scoreProperty().asObject());
            date.setCellValueFactory(data -> data.getValue().dateProperty());
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadGames() {
        try {
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT game_title FROM Game");
            ResultSet resultSet = preparedStatement.executeQuery();

            ObservableList<String> list = FXCollections.observableArrayList();
            while (resultSet.next()) {
                list.add(resultSet.getString(1));
            }

            gameList.setItems(list);
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void insertPlayer() {
        try {
            String insertPlayer = """
                    INSERT INTO Player (first_name, last_name, address, postal_code, province, phone_number)
                    VALUES (?, ?, ?, ?, ?, ?) RETURNING player_id
                    """;

            PreparedStatement preparedStatement = connection.prepareStatement(insertPlayer);
            preparedStatement.setString(1, firstNameField.getText());
            preparedStatement.setString(2, lastNameField.getText());
            preparedStatement.setString(3, addressField.getText());
            preparedStatement.setString(4, postalField.getText());
            preparedStatement.setString(5, provinceField.getText());
            preparedStatement.setString(6, phoneField.getText());

            ResultSet resultSet = preparedStatement.executeQuery();
            resultSet.next();
            int playerId = resultSet.getInt(1);

            PreparedStatement preparedStatement1 = connection.prepareStatement(
                    "INSERT INTO PlayerAndGame (player_id, game_id, playing_date, score) " +
                        "VALUES (?, (SELECT game_id FROM Game WHERE game_title=?), CURRENT_DATE, ?)"
            );

            preparedStatement1.setInt(1, playerId);
            preparedStatement1.setString(2, gameList.getValue());
            preparedStatement1.setInt(3, Integer.parseInt(scoreField.getText()));
            preparedStatement1.executeUpdate();

            showInfo("New ID: " + playerId);
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void updatePlayer() {
        try {
            int playerId = Integer.parseInt(playerIdField.getText());
            int newScore = Integer.parseInt(scoreField.getText());
            String newGame = gameList.getValue();

            String sql = """
                    UPDATE Player SET first_name = ?, last_name = ?, address = ?, postal_code = ?, province = ?, phone_number = ?
                    WHERE player_id = ?                          
                    """;

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, firstNameField.getText());
            preparedStatement.setString(2, lastNameField.getText());
            preparedStatement.setString(3, addressField.getText());
            preparedStatement.setString(4, postalField.getText());
            preparedStatement.setString(5, provinceField.getText());
            preparedStatement.setString(6, phoneField.getText());
            preparedStatement.setInt(7, playerId);
            preparedStatement.executeUpdate();

            String pagSql = """
                    UPDATE PlayerAndGame SET  score = ?, game_id = (SELECT game_id FROM Game WHERE game_title = ?)
                    WHERE player_id = ? AND playing_date = CURRENT_DATE
                    """;

            PreparedStatement preparedStatement1 = connection.prepareStatement(pagSql);
            preparedStatement1.setInt(1, newScore);
            preparedStatement1.setString(2, newGame);
            preparedStatement1.setInt(3, playerId);

            int rowsUpdated = preparedStatement1.executeUpdate();

            if (rowsUpdated > 0) {
                showInfo("Update Successful");
            }

            else {
                showInfo("Update Failed");
            }
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void loadUpdate() {
        try {
            int playerId = Integer.parseInt(playerIdField.getText());

            PreparedStatement preparedStatement = connection.prepareStatement(
                    "SELECT first_name, last_name, address, postal_code, province, phone_number FROM Player WHERE player_id = ?"
            );

            preparedStatement.setInt(1, playerId);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                firstNameField.setText(resultSet.getString("first_name"));
                lastNameField.setText(resultSet.getString("last_name"));
                addressField.setText(resultSet.getString("address"));
                postalField.setText(resultSet.getString("postal_code"));
                provinceField.setText(resultSet.getString("province"));
                phoneField.setText(resultSet.getString("phone_number"));
            }

            else {
                showInfo("No player found");
            }
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void report() {
        try {
            int playerId = Integer.parseInt(playerIdField.getText());

            ObservableList<InfoRow> rows = FXCollections.observableArrayList();

            PreparedStatement preparedStatement = connection.prepareStatement("""
                SELECT g.game_title, pag.score, pag.playing_date
                FROM PlayerAndGame pag
                JOIN Game g on g.game_id = pag.game_id
                WHERE pag.player_id = ?
                """);

            preparedStatement.setInt(1, playerId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                rows.add(new InfoRow(
                        resultSet.getString(1),
                        resultSet.getInt(2),
                        resultSet.getString(3)
                ));
            }

            infoTable.setItems(rows);
        }

        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION, message);
        alert.show();
    }

    public static class InfoRow {
        private final StringProperty game;
        private final IntegerProperty score;
        private final StringProperty date;

        public InfoRow(String game, Integer score, String date) {
            this.game = new SimpleStringProperty(game);
            this.score = new SimpleIntegerProperty(score);
            this.date = new SimpleStringProperty(date);
        }

        public StringProperty gameProperty() {
            return game;
        }

        public IntegerProperty scoreProperty() {
            return score;
        }

        public StringProperty dateProperty() {
            return date;
        }
    }

    @FXML
    public void loadAndDisplay() {
        loadUpdate();
        report();
    }
}
