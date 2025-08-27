package org.apdex;

// Thiago Henry Dias
// 554522

public class Apdex {
    public float calculaApdex(Integer satisfatorios, Integer toleraveis, Integer total) {
        return (satisfatorios + (toleraveis / 2f)) / total;
    }

    public String avaliaApdex(Float apdexCalc) {
        if (apdexCalc >= 0.94f && apdexCalc <= 1f) {
            return "Excelente";
        } else if (apdexCalc >= 0.85f && apdexCalc <= 0.93f) {
            return "Bom";
        } else if (apdexCalc >= 0.70f && apdexCalc <= 0.84f) {
            return "Razoável";
        } else if (apdexCalc >= 0.50f && apdexCalc <= 0.69f) {
            return "Ruim";
        } else {
            return "Inaceitável";
        }
    }
}