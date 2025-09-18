import java.io.*;

public class HomeCinemaPreferences {
    private String username;
    private boolean darkModePreferred;

    public String getUsername() {
        return username;
    }

    public boolean isDarkModePreferred() {
        return darkModePreferred;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setDarkModePreferred(boolean darkModePreferred) {
        this.darkModePreferred = darkModePreferred;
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

    public void save() {
        String file ="assets\\cinemaPrefs.txt";
        try {
            FileWriter fileWriter = new FileWriter(file);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write("username=");
            bufferedWriter.write(this.username);
            bufferedWriter.newLine();

            if (this.darkModePreferred) {
                bufferedWriter.write("prefersDarkMode=true");
            } else {
                bufferedWriter.write("prefersDarkMode=false");
            }
            bufferedWriter.newLine();
            bufferedWriter.flush();
            fileWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
