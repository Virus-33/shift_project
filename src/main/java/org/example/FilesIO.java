package org.example;

import java.io.*;

public class FilesIO {

    static void write_file(File file, String value, boolean appending) {

        try (FileWriter fr = new FileWriter(file, appending)) {
            fr.write(value.concat("\n"));
            fr.flush();
        } catch (IOException e) {
            UserMessage.raise_error(e.getMessage());
        }
    }

    static void file_processing(String file, ApplicationParams params) {

        File ints = new File(params.output_path+ params.output_prefix+"integers.txt");
        File floats = new File(params.output_path+ params.output_prefix+"floats.txt");
        File strings = new File(params.output_path+ params.output_prefix+"strings.txt");

        try(BufferedReader fr = new BufferedReader(new FileReader(file))) {
            String line = fr.readLine().stripTrailing();
            while (line != null) {

                line = line.replace("\n", "");

                Main.Types type = Main.define(line);
                switch (type) {
                    case Main.Types.Integer:
                        write_file(ints, line, params.append_mode || params.AreIntsWritten());
                        if (!params.AreIntsWritten()) params.IntsWritten();
                        break;
                    case Main.Types.Float:
                        write_file(floats, line, params.append_mode || params.AreFloatsWritten());
                        if (!params.AreIntsWritten()) params.FloatsWritten();
                        break;
                    case Main.Types.String:
                        write_file(strings, line, params.append_mode || params.AreStringWritten());
                        if (!params.AreStringWritten()) params.StringWritten();
                        break;
                }
                line = fr.readLine();
            }
        } catch (IOException e) {
            UserMessage.raise_error(e.getMessage());
        }

    }

    static void file_processing(String file, ApplicationParams params, Stats stat) {
        File ints = new File(params.output_path+ params.output_prefix+"integers.txt");
        File floats = new File(params.output_path+ params.output_prefix+"floats.txt");
        File strings = new File(params.output_path+ params.output_prefix+"strings.txt");

        try(BufferedReader fr = new BufferedReader(new FileReader(file))) {
            String line = fr.readLine();
            while (line != null) {

                line = line.replace("\n", "");
                Main.Types type = Main.define(line);

                switch (type) {
                    case Main.Types.Integer:
                        write_file(ints, line, params.append_mode || params.AreIntsWritten());
                        stat.stat_gathering(params.stats_mode, line, Main.Types.Integer);
                        if (!params.AreIntsWritten()) params.IntsWritten();
                        break;
                    case Main.Types.Float:
                        write_file(floats, line, params.append_mode || params.AreFloatsWritten());
                        stat.stat_gathering(params.stats_mode, line, Main.Types.Float);
                        if (!params.AreIntsWritten()) params.FloatsWritten();
                        break;
                    case Main.Types.String:
                        write_file(strings, line, params.append_mode || params.AreStringWritten());
                        stat.stat_gathering(params.stats_mode, line, Main.Types.String);
                        if (!params.AreStringWritten()) params.StringWritten();
                        break;
                }
                line = fr.readLine();
            }
        } catch (IOException e) {
            UserMessage.raise_error(e.getMessage());
        }
    }
}
