public class Main {
    public static void main(String[] args) {
        MoviesDataProvider provider = new MoviesDataProvider();
        for (String lineOfMyArray : provider.getTwoColumns()) {
            System.out.println(lineOfMyArray);
        }
        for (String lineOfMyArray : provider.getColumnUsingWhere()) {
            System.out.println(lineOfMyArray);
        }
        for (String lineOfMyArray : provider.getResultsIssue6()) {
            System.out.println(lineOfMyArray);
        }
        System.out.println(provider.getResultIssue7());

        System.out.println(provider.getResultIssue8());

        for (String lineOfMyArray : provider.getResultsIssue9()) {
            System.out.println(lineOfMyArray);
        }
        for (String lineOfMyArray : provider.getResultsIssue10()) {
            System.out.println(lineOfMyArray);
        }
        MoviesConnector moviesConnector = new MoviesConnector();
        moviesConnector.insertExampleFilm();
        moviesConnector.addDrama("Una batalla tras otra", 2025, 168, "us", "Un ex revolucionario, tras años apartado de la lucha, se ve obligado a volver a la acción para enfrentar a viejos enemigos en un ambiente cargado de tensión política, racismo y violencia militar... Adaptación modernizada de la novela Vineland, de Thomas Pynchon (1990), sobre los movimientos radicales de los años sesenta.");
        moviesConnector.modifyDurationByFilmId(135, 9);
        moviesConnector.setNewYearByFilmId(2026, 9);
        moviesConnector.wipeFilm(12);
        moviesConnector.closeConnection();
        MoviesREST server = new MoviesREST();
        server.runServer();
    }
}