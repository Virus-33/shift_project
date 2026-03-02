package org.example;

import java.io.*;

public class Main {

    public static void main(String[] args) {

        ApplicationParams params = read_options(args);

        if (check_errors(params)) {
            System.exit(0);
        }

        Stats stat = new Stats();

        if (params.stats_mode == StatModes.None) {
            for (int i = params.error_code_or_input; i < args.length; i++) {
                FilesIO.file_processing(args[i], params);
            }
        }
        else {
            for (int i = params.error_code_or_input; i < args.length; i++) {
                FilesIO.file_processing(args[i], params, stat);
            }
        }

        switch (params.stats_mode) {
            case StatModes.None -> UserMessage.completion(params.output_path);
            case StatModes.Short -> UserMessage.short_stats(stat, params.output_path);
            case StatModes.Full -> UserMessage.full_stats(stat, params.output_path);
        }

    }

    static ApplicationParams read_options(String[] opts) {

        String output_path = "";
        String output_prefix = "";

        boolean append_mode = false;

        StatModes stats_mode = StatModes.None;

        String wrong_key = "";

        int error_or_input_start = -1;

        for (int i = 0; i < opts.length; i++) {
            String temp = opts[i];

            switch (temp) {
                case "-a":
                    append_mode = true;
                    break;
                case "-s":
                    if (stats_mode != StatModes.Full) stats_mode = StatModes.Short;
                    break;
                case "-f":
                    stats_mode = StatModes.Full;
                    break;
                case "-o":
                    if (i+1 < opts.length && !opts[i+1].startsWith("-")) {
                        i++;
                        output_path = opts[i];
                        if (!output_path.endsWith("/")) {
                            output_path += "/";
                        }
                        break;
                    }
                    else {
                        error_or_input_start = -2;
                        break;
                    }
                case "-p":
                    if (i+1 < opts.length) {
                        i++;
                        output_prefix = opts[i];
                        break;
                    }
                    else {
                        error_or_input_start = -3;
                        break;
                    }
                default:
                    if (opts[i].startsWith("-")) {
                        wrong_key = opts[i];
                        error_or_input_start = -4;
                        break;
                    }
                    error_or_input_start = i;
                    i = opts.length;
                    break;
            }
        }

        return new ApplicationParams(output_path, output_prefix, wrong_key, append_mode, stats_mode, error_or_input_start);
    }

    static boolean check_errors(ApplicationParams params) {
        if (params.error_code_or_input < 0) {

            switch (params.error_code_or_input){
                case -1:
                    UserMessage.NoInput();
                    break;
                case -2:
                    UserMessage.MissingPath();
                    break;
                case -3:
                    UserMessage.MissingPrefix();
                    break;
                case -4:
                    UserMessage.InvalidKey(params.wrong_key);
                    break;
            }

            return true;
        }

        return false;
    }

    static Types define(String value) {
        String digits = "-?\\d+";
        String floats = "-?\\d+\\.\\d+([eE]?-?\\d*)?";

        if (value.matches(digits)) {
            return Types.Integer;
        } else if (value.matches(floats)) {
            return Types.Float;
        }
        else {
            return Types.String;
        }
    }

    public enum Types {
        Integer,
        Float,
        String
    }

    public enum StatModes {
        None,
        Short,
        Full
    }

}