package com.example.app12.chart;

public class ChartOption {
    private String label;
    private int lineColor;
    private int fillColor;

    public ChartOption(String label, int lineColor, int fillColor) {
        this.label = label;
        this.lineColor = lineColor;
        this.fillColor = fillColor;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getLineColor() {
        return lineColor;
    }

    public void setLineColor(int lineColor) {
        this.lineColor = lineColor;
    }

    public int getFillColor() {
        return fillColor;
    }

    public void setFillColor(int fillColor) {
        this.fillColor = fillColor;
    }
}
