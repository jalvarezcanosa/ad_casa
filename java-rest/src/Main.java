public class Main {
    public static void main(String[] args) {
        MoviesDataProvider provider = new MoviesDataProvider();
        for (String lineOfMyArray : provider.getTwoColumns()) {
            System.out.println(lineOfMyArray);
        }
        System.out.println("=================================================");
        for (String arrayFrom1990 : provider.getColumnUsingWhere()) {
            System.out.println(arrayFrom1990);
        }
        System.out.println("=================================================");
        for (String arrayFromUSA : provider.getResultsIssue6()) {
            System.out.println(arrayFromUSA);
        }
        System.out.println("=================================================");
        for (String arrayId5 : provider.getResultIssue7()) {
            System.out.println(arrayId5);
        }
        System.out.println("=================================================");
        for (String arrayGenreId5 : provider.getResultIssue8()) {
            System.out.println(arrayGenreId5);
        }
        System.out.println("=================================================");
        for (String lineOfMyArray : provider.getResultIssue9()) {
            System.out.println(lineOfMyArray);
        }
        System.out.println("=================================================");
        for (String lineOfMyArray : provider.getResultIssue10()) {
            System.out.println(lineOfMyArray);
        }
        MoviesConnector moviesConnector = new MoviesConnector();
        moviesConnector.insertExampleFilm();
        moviesConnector.addDrama("Una batalla tras otra", 2025, 168, "us", "Un ex revolucionario, tras años apartado de la lucha, se ve obligado a volver a la acción para enfrentar a viejos enemigos en un ambiente cargado de tensión política, racismo y violencia militar... Adaptación modernizada de la novela Vineland, de Thomas Pynchon (1990), sobre los movimientos radicales de los años sesenta.");
        moviesConnector.modifyDurationByFilmId(135, 9);
        moviesConnector.setNewYearByFilmId(2026, 9);
        moviesConnector.wipeFilm(12);
        moviesConnector.closeConnection();
        SimpleREST myServer = new SimpleREST();
        myServer.runServer();
    }
}