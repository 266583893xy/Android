package com.example.app12.chart;

import android.graphics.Color;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.AxisBase;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

import java.util.ArrayList;
import java.util.List;

public class LineChartRender {
    private final LineChart lineChart; // 在构造中由外部传入
    private LineData lineData = new LineData();
    private List<BaseLineData> currentData;

    public LineChartRender(LineChart lineChart) {
        this.lineChart = lineChart;
        // 在构造器中就完成初始化
        init();
    }

    // todo 完成坐标系配置
    private void init() {
        lineChart.setBackgroundColor(Color.WHITE);
        lineChart.setDescription(null);
        // 配置x坐标轴
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        // 他这个库默认的x坐标是float，我们在做坐标数据的是，x坐标值其实是一个下标，对应我们的传入的数据
        xAxis.setValueFormatter(new ValueFormatter() {
            @Override
            public String getAxisLabel(float x, AxisBase axis) {
                int pos = (int) x;
                return currentData.get(pos).getTimestamp();
            }
        });
        xAxis.setAxisLineWidth(2);
        xAxis.setAxisMinimum(0);
        xAxis.setDrawAxisLine(true);
        xAxis.setDrawGridLines(true);
        xAxis.setEnabled(true);
        // 配置y坐标轴 先配置左边 再配置右边
        YAxis axisLeft = lineChart.getAxisLeft();
        axisLeft.setAxisLineWidth(2);
        axisLeft.setAxisMinimum(0);
        axisLeft.setDrawAxisLine(true);
        axisLeft.setDrawGridLines(true);
        axisLeft.setEnabled(true);
        axisLeft.setAxisMaximum(2);
        YAxis axisRight = lineChart.getAxisRight();
        axisRight.setEnabled(false);
    }

    // todo 我们现在希望拥有这个方法，调用一次绘制一条折线
    public void addLine(List<BaseLineData> data, ChartOption chartOption) {

        LineDataSet lineDataSet = convert(data, chartOption);
        lineDataSet.setColor(chartOption.getLineColor());
        lineDataSet.setFillColor(chartOption.getFillColor());
        lineDataSet.setDrawFilled(true);
        // 这个地方注意以下
        this.currentData = data;
        // 添加到lineData里面去
        lineData.addDataSet(lineDataSet);
    }

    public void clear() {
        if (lineChart.getLineData()!=null && lineChart.getLineData().getDataSets().size() > 0) {
            lineChart.getLineData().clearValues();
        }
    }

    public void render() {
        lineChart.setData(lineData);
        lineChart.notifyDataSetChanged();
        lineChart.invalidate();
    }

    private LineDataSet convert(List<BaseLineData> data, ChartOption chartOption) {
        List<Entry> entryList = new ArrayList<>();
        for (int i=0; i< data.size(); i++) {
            // x坐标为下标i
            // y坐标为BaseLineData 里面的value
            entryList.add(new Entry(i, Float.parseFloat(data.get(i).getValue())));
        }
        LineDataSet lineDataSet = new LineDataSet(entryList, chartOption.getLabel());
        return lineDataSet;
    }
}
