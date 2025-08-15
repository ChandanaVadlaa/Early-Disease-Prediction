
package com.example.edps.service;

import com.example.edps.dto.DiabetesRequest;
import com.example.edps.dto.HeartRequest;
import com.example.edps.entity.Prediction;
import com.example.edps.ml.LogisticRegression;
import com.example.edps.ml.StandardScaler;
import com.example.edps.util.CSVUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import com.example.edps.repo.PredictionRepository;

import java.io.InputStream;
import java.util.List;

@Service
public class ModelService {

    private LogisticRegression diabetesModel;
    private StandardScaler diabetesScaler;

    private LogisticRegression heartModel;
    private StandardScaler heartScaler;

    private final PredictionRepository predictionRepository;
    private final ObjectMapper mapper = new ObjectMapper();

    public ModelService(PredictionRepository predictionRepository) {
        this.predictionRepository = predictionRepository;
    }

    @PostConstruct
    public void init() throws Exception {
        // Diabetes
        try (InputStream in = new ClassPathResource("datasets/diabetes_small.csv").getInputStream()) {
            List<String[]> rows = CSVUtils.readCSV(in, true);
            double[][] X = new double[rows.size()][8];
            int[] y = new int[rows.size()];
            for (int i = 0; i < rows.size(); i++) {
                String[] r = rows.get(i);
                X[i][0] = Double.parseDouble(r[0]);
                X[i][1] = Double.parseDouble(r[1]);
                X[i][2] = Double.parseDouble(r[2]);
                X[i][3] = Double.parseDouble(r[3]);
                X[i][4] = Double.parseDouble(r[4]);
                X[i][5] = Double.parseDouble(r[5]);
                X[i][6] = Double.parseDouble(r[6]);
                X[i][7] = Double.parseDouble(r[7]);
                y[i] = Integer.parseInt(r[8]);
            }
            diabetesScaler = new StandardScaler();
            diabetesScaler.fit(X);
            double[][] Xz = diabetesScaler.transform(X);
            diabetesModel = new LogisticRegression(8, 0.1, 2000);
            diabetesModel.fit(Xz, y);
        }

        // Heart
        try (InputStream in = new ClassPathResource("datasets/heart_small.csv").getInputStream()) {
            List<String[]> rows = CSVUtils.readCSV(in, true);
            double[][] X = new double[rows.size()][13];
            int[] y = new int[rows.size()];
            for (int i = 0; i < rows.size(); i++) {
                String[] r = rows.get(i);
                for (int j = 0; j < 13; j++) X[i][j] = Double.parseDouble(r[j]);
                y[i] = Integer.parseInt(r[13]);
            }
            heartScaler = new StandardScaler();
            heartScaler.fit(X);
            double[][] Xz = heartScaler.transform(X);
            heartModel = new LogisticRegression(13, 0.1, 2000);
            heartModel.fit(Xz, y);
        }
    }

    public Prediction savePrediction(Long patientId, String diseaseType, double prob, Object input) {
        Prediction p = new Prediction();
        p.setPatientId(patientId);
        p.setDiseaseType(diseaseType);
        p.setRiskScore(prob);
        p.setResult(prob >= 0.5 ? "HIGH_RISK" : "LOW_RISK");
        try {
            p.setInputJson(mapper.writeValueAsString(input));
        } catch (Exception e) {
            p.setInputJson("{}");
        }
        return predictionRepository.save(p);
    }

    public double predictDiabetes(DiabetesRequest req) {
        double[] x = new double[]{
                req.pregnancies, req.glucose, req.bloodPressure, req.skinThickness,
                req.insulin, req.bmi, req.diabetesPedigreeFunction, req.age
        };
        double[] z = diabetesScaler.transform(x);
        return diabetesModel.predictProba(z);
    }

    public double predictHeart(HeartRequest req) {
        double[] x = new double[]{
                req.age, req.sex, req.cp, req.trestbps, req.chol, req.fbs,
                req.restecg, req.thalach, req.exang, req.oldpeak, req.slope, req.ca, req.thal
        };
        double[] z = heartScaler.transform(x);
        return heartModel.predictProba(z);
    }
}
