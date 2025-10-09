import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class MoviesDataProvider {

    public MoviesDataProvider() {
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";

        try {
            Connection conn = DriverManager.getConnection(connectionStr);
            System.out.println("Successfully connected");

            Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery("SELECT title FROM TMovies");
            while (result.next()) {
                // Para cada fila, imprimimos la primera (y única) columna tipo VARCHAR que hay
                System.out.println(result.getString(1));
            }

            conn.close(); // Cerramos la conexión
            System.out.println("Connection closed");

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<String> getTwoColumns(){
        ArrayList<String> finalResult = new ArrayList<>();
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";
        try{
            Connection conn = DriverManager.getConnection(connectionStr);

            Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery("SELECT title, genre FROM TMovies");

            while(result.next()) {
                String firstColumnValue = result.getString(1);
                String secondColumValue = result.getString(2);
                String concatenated = firstColumnValue + ", " + secondColumValue;
                finalResult.add(concatenated);
            }

            conn.close();
        }catch (SQLException e) {
            throw new RuntimeException();
        }
        return finalResult;
    }

    public ArrayList<String> getColumnUsingWhere() {
        ArrayList<String> finalResult = new ArrayList<>();
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";
        try{
            Connection conn = DriverManager.getConnection(connectionStr);

            Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery("SELECT title from TMovies where year>1990");

            while(result.next()) {
                String columnValue = result.getString(1);
                finalResult.add(columnValue);
            }

            conn.close();
        }catch (SQLException e){
            throw  new RuntimeException();
        }
        return finalResult;
    }

    public ArrayList<String> getResultsIssue6() {
        ArrayList<String> finalResult = new ArrayList<>();
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";

        try{
            Connection conn = DriverManager.getConnection(connectionStr);

            Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery("SELECT title, year, duration from TMovies where countryIso3166=\"US\"");

            while(result.next()){
                String firstColumnValue = result.getString(1);
                String secondColumnValue = result.getString(2);
                String thirdColumnValue = result.getString(3);
                String concatenated = firstColumnValue + "-" + secondColumnValue + "-" + thirdColumnValue;
                finalResult.add(concatenated);
            }

            conn.close();
        }catch (SQLException e){
            throw new RuntimeException();
        }

        return finalResult;
    }

    public ArrayList<String> getResultIssue7() {
        ArrayList<String> finalResult = new ArrayList<>();
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";

        try{
            Connection conn = DriverManager.getConnection(connectionStr);
            Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery("Select title from TMovies where id=5");

            while(result.next()){
                String columnValue = result.getString(1);
                finalResult.add(columnValue);
            }

        }catch (SQLException e){
            throw new RuntimeException();
        }

        return finalResult;
    }

    public ArrayList<String> getResultIssue8() {
        ArrayList<String> finalResult = new ArrayList<>();
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";

        try{
            Connection conn = DriverManager.getConnection(connectionStr);
            Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery("Select genre from TMovies where id=5");

            while(result.next()){
                String columnValue = result.getString(1);
                finalResult.add(columnValue);
            }

        }catch (SQLException e){
            throw new RuntimeException();
        }

        return finalResult;
    }

    public ArrayList<String> getResultIssue9() {
        ArrayList<String> finalResult = new ArrayList<>();
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";

        try{
            Connection conn = DriverManager.getConnection(connectionStr);
            Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery("Select id, title from TMovies where year>1986 or duration<151");

            while(result.next()){
                String firstColumnValue = result.getString(1);
                String secondColumnValue = result.getString(2);
                String concatenated = firstColumnValue + "-" + secondColumnValue;
                finalResult.add(concatenated);
            }

        }catch (SQLException e){
            throw new RuntimeException();
        }

        return finalResult;
    }

    public ArrayList<String> getResultIssue10() {
        ArrayList<String> finalResult = new ArrayList<>();
        String connectionStr = "jdbc:sqlite:db/sqlite3/movies.db";

        try{
            Connection conn = DriverManager.getConnection(connectionStr);
            Statement statement = conn.createStatement();
            ResultSet result = statement.executeQuery("Select id, title from TMovies where year>1986 and duration<151");

            while(result.next()){
                String firstColumnValue = result.getString(1);
                String secondColumnValue = result.getString(2);
                String concatenated = firstColumnValue + "-" + secondColumnValue;
                finalResult.add(concatenated);
            }

        }catch (SQLException e){
            throw new RuntimeException();
        }

        return finalResult;
    }
}


