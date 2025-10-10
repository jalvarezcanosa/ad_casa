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
        moviesConnector.closeConnection();
    }
}