package org.apdex;

public class Apdex {
    public float caclApdex(Integer satisfatorios, Integer toleraveis, Integer total) {
        return (satisfatorios + (toleraveis / 2f)) / total;
    }

    public String checkApdex(Float apdexCalc) {
        if (apdexCalc >= 0.94 && apdexCalc <= 1) {
            return "Excelente";
        } else if (apdexCalc >= 0.85 && apdexCalc <= 0.93) {
            return "Bom";
        } else if (apdexCalc >= 0.70 && apdexCalc <= 0.84) {
            return "Razoavel";
        } else if (apdexCalc >= 0.50 && apdexCalc <= 0.69) {
            return "Ruim";
        } else {
            return "Inaceitavel";
        }
    }
}
