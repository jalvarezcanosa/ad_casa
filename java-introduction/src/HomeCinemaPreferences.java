import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class HomeCinemaPreferences {
    private String username;
    private boolean darkModePreferred;

    public String getUsername() {
        return username;
    }

    public boolean isDarkModePreferred() {
        return darkModePreferred;
    }

    private void parseLine(String line) {
        if (line == null) {
            return;
        }
        String[] separatedString = line.split("=");
        String firstHalf = separatedString[0];
        String secondHalf = separatedString[1];

        if (firstHalf.equals("username")) {
            this.username = secondHalf;
        }

        if (firstHalf.equals("prefersDarkMode")) {
            this.darkModePreferred = Boolean.parseBoolean(secondHalf);
        }

    }

    public HomeCinemaPreferences() {
        String file ="assets/cinemaPrefs.txt";

        try {
            FileReader reader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(reader);
            String newLine = null;
            do {
                newLine = bufferedReader.readLine();
                System.out.println(newLine);
                parseLine(newLine);
            } while (newLine != null);
            reader.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
