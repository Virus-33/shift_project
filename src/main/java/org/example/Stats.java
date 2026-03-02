package org.example;

public class Stats {

    public long ints = 0;
    public long floats = 0;
    public long strings = 0;

    public double num_min = Long.MAX_VALUE;
    public double num_max = Long.MIN_VALUE;
    public double num_sum = 0;

    public int shortest = Integer.MAX_VALUE;
    public int longest = Integer.MIN_VALUE;

    public Stats() {

    }

    void stat_gathering(Main.StatModes stats_mode, String value, Main.Types type) {
        switch (type) {
            case Main.Types.Integer -> {
                long true_value = Long.decode(value);
                ints++;
                if (stats_mode == Main.StatModes.Full) {
                    num_sum += true_value;
                    if (true_value > num_max) num_max = true_value;
                    if (true_value < num_min) num_min = true_value;
                }
            }
            case Main.Types.Float -> {
                double true_value = Double.parseDouble(value);
                floats++;
                if (stats_mode == Main.StatModes.Full) {
                    num_sum += true_value;
                    if (true_value > num_max) num_max = true_value;
                    if (true_value < num_min) num_min = true_value;
                }
            }
            case Main.Types.String -> {
                strings++;
                if (stats_mode == Main.StatModes.Full) {
                    int len = value.length();
                    if (len > longest) longest = len;
                    if (len < shortest) shortest = len;
                }
            }
        }
    }
}