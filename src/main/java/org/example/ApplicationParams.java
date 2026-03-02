package org.example;

public class ApplicationParams {
    final String output_path;
    final String output_prefix;
    final String wrong_key;

    final boolean append_mode;

    final Main.StatModes stats_mode;

    private boolean ints_first_written = false;
    private boolean floats_first_written = false;
    private boolean strings_first_written = false;

    final int error_code_or_input;

    ApplicationParams(String o_path, String o_pref, String wrong, boolean append, Main.StatModes mode, int error) {
        output_path = o_path;
        output_prefix = o_pref;
        wrong_key = wrong;
        append_mode = append;
        stats_mode = mode;
        error_code_or_input = error;
    }

    boolean AreIntsWritten() {
        return ints_first_written;
    }

    void IntsWritten() {
        ints_first_written = true;
    }

    boolean AreFloatsWritten() {
        return floats_first_written;
    }

    void FloatsWritten() {
        floats_first_written = true;
    }

    boolean AreStringWritten() {
        return strings_first_written;
    }

    void StringWritten() {
        strings_first_written = true;
    }
}
