
package com.example.edps.ml;

public class StandardScaler {
    private double[] mean;
    private double[] std;
    public void fit(double[][] X) {
        int n = X.length, m = X[0].length;
        mean = new double[m]; std = new double[m];
        for (int j = 0; j < m; j++) {
            double s = 0.0;
            for (int i = 0; i < n; i++) s += X[i][j];
            mean[j] = s / n;
            double v = 0.0;
            for (int i = 0; i < n; i++) {
                double d = X[i][j] - mean[j];
                v += d * d;
            }
            std[j] = Math.sqrt(v / Math.max(1, n - 1));
            if (std[j] == 0.0) std[j] = 1.0;
        }
    }
    public double[][] transform(double[][] X) {
        int n = X.length, m = X[0].length;
        double[][] Z = new double[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                Z[i][j] = (X[i][j] - mean[j]) / std[j];
        return Z;
    }
    public double[] transform(double[] x) {
        double[] z = new double[x.length];
        for (int j = 0; j < x.length; j++)
            z[j] = (x[j] - mean[j]) / std[j];
        return z;
    }
}
