public class Main {
    public static void main(String[] args) {
        MoviesDataProvider provider = new MoviesDataProvider();
        for (String lineOfMyArray : provider.getTwoColumns()) {
            System.out.println(lineOfMyArray);
        }
        System.out.println("=================================================");
        for (String arrayfrom1990 : provider.getColumnUsingWhere()) {
            System.out.println(arrayfrom1990);
        }
        System.out.println("=================================================");
        for (String arrayfromUSA : provider.getResultsIssue6()) {
            System.out.println(arrayfromUSA);
        }
    }
}