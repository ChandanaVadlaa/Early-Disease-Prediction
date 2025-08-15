
package com.example.edps.ml;

public class LogisticRegression {
    private double[] w;
    private double b;
    private final double lr;
    private final int epochs;

    public LogisticRegression(int nFeatures, double lr, int epochs) {
        this.w = new double[nFeatures];
        this.b = 0.0;
        this.lr = lr;
        this.epochs = epochs;
    }

    private static double sigmoid(double z) {
        if (z >= 0) {
            double ez = Math.exp(-z);
            return 1.0 / (1.0 + ez);
        } else {
            double ez = Math.exp(z);
            return ez / (1.0 + ez);
        }
    }

    public void fit(double[][] X, int[] y) {
        int n = X.length;
        int m = X[0].length;
        for (int epoch = 0; epoch < epochs; epoch++) {
            double[] gradW = new double[m];
            double gradB = 0.0;
            for (int i = 0; i < n; i++) {
                double z = b;
                for (int j = 0; j < m; j++) z += w[j] * X[i][j];
                double p = sigmoid(z);
                double error = p - y[i];
                for (int j = 0; j < m; j++) gradW[j] += error * X[i][j];
                gradB += error;
            }
            for (int j = 0; j < m; j++) w[j] -= lr * (gradW[j] / n);
            b -= lr * (gradB / n);
        }
    }

    public double predictProba(double[] x) {
        double z = b;
        for (int j = 0; j < w.length; j++) z += w[j] * x[j];
        return sigmoid(z);
    }
}
