import javax.swing.plaf.nimbus.State;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MoviesConnector {
    private Connection connection;

    public MoviesConnector() {
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";
        try{
            this.connection = DriverManager.getConnection(connectionStr);
        }catch (SQLException e){
            throw new RuntimeException();
        }
    }

    public void closeConnection() {
        try {
            this.connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertExampleFilm() {
        try {
            Statement statement = this.connection.createStatement();
            int affectedRows = statement.executeUpdate("INSERT INTO TMovies (title, year, duration, countryIso3166, genre, synopsis) VALUES ('Inside Out', 2015, 94, 'us', 'animation', 'Riley es una chica que disfruta o padece toda clase de sentimientos. Aunque su vida ha estado marcada por la Alegría, también se ve afectada por otro tipo de emociones. Lo que Riley no entiende muy bien es por qué motivo tiene que existir la Tristeza en su vida. Una serie de acontecimientos hacen que Alegría y Tristeza se mezclen en un peligroso viaje que dará un vuelco al mundo de Riley')");

            if (affectedRows == 1) {
                System.out.println("Se ha insertado una nueva fila satisfactoriamente");
            } else {
                System.out.println("Parece que ha habido un problema");
            }
            statement.close();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean addDrama(String title, int year, int duration, String countryCode, String synopsis) {
        try{
            Statement statement = this.connection.createStatement();
            int affectedRows = statement.executeUpdate("Insert into TMovies (title, year, duration, countryIso3166, genre, synopsis) VALUES ('" + title + "', '"+ year + "', '"+ duration + "', '"+ countryCode + "', 'drama', '"+ synopsis + "')" );
            statement.close();
            if (affectedRows == 1) {
                return true;
            }else{
                return false;
            }
        }catch (SQLException e){
            throw new RuntimeException();
        }
    }

    public boolean modifyDurationByFilmId(int newDuration, int filmId){
        try{
            Statement statement = this.connection.createStatement();
            int affectedRows = statement.executeUpdate("UPDATE TMovies set duration ="+ newDuration + " where id =" +filmId );

            statement.close();

            if (affectedRows == 1){
                return true;
            }else{
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean setNewYearByFilmId(int newYear, int filmId) {
        try{
            Statement statement = this.connection.createStatement();
            int affectedRows = statement.executeUpdate("UPDATE TMovies set year ="+ newYear + " where id =" +filmId );

            statement.close();

            if (affectedRows == 1){
                return true;
            }else{
                return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean wipeFilm(int filmId) {
        try{
            Statement statement = this.connection.createStatement();
            int affectedRows = statement.executeUpdate("DELETE from TMovies where id ="+ filmId);
            statement.close();

            if (affectedRows == 1){
                return true;
            }else{
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

