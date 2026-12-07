/*******************************************************************************
 * Copyright (c) 2026
 * Modelling for Continuous Software Engineering (MCSE) group,
 *     Institute of Information Security and Dependability (KASTEL),
 *     Karlsruhe Institute of Technology (KIT).
 * 
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 * 
 * Contributors:
 *   Martin Armbruster (MCSE)
 *      - Initial implementation
 ******************************************************************************/

package tools.mdsd.jamopp.test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;

import org.knowm.xchart.VectorGraphicsEncoder;
import org.knowm.xchart.VectorGraphicsEncoder.VectorGraphicsFormat;
import org.knowm.xchart.XYChartBuilder;
import org.knowm.xchart.XYSeries.XYSeriesRenderStyle;

import tools.mdsd.jamopp.test.performance.PerformanceData;

/**
 * A utility for creating and saving charts, using the xchart library.
 */
public final class ChartUtility {
    public final static String DEFAULT_X_AXIS_TITLE = "# Measurement";
    private final static String UNIT_MILLISECONDS = "ms";
    private final static String UNIT_SECONDS = "s";
    private final static String UNIT_MINUTES = "min";
    private final static String UNIT_HOURS = "h";
    private final static double MILLISECONDS_OF_ONE_SECOND = 1000;
    private final static double SECONDS_OF_ONE_MINUTE = 60;
    private final static double MINUTES_OF_ONE_HOUR = 60;
    private final static double MILLISECONDS_OF_ONE_MINUTE = MILLISECONDS_OF_ONE_SECOND * SECONDS_OF_ONE_MINUTE;
    private final static double MILLISECONDS_OF_ONE_HOUR = MILLISECONDS_OF_ONE_MINUTE * MINUTES_OF_ONE_HOUR;

    private ChartUtility() {}

    /**
     * Builds and saves charts for performance data. These charts include one for the parsing, resolution, recovery, and overall time.
     * 
     * @param dataName name, which identifies the set of charts.
     * @param data the data container for the charts.
     * @param outputDirectory path to directory, in which the charts will be stored.
     * @throws IOException if a chart cannot be stored.
     */
    public static void buildAndSaveChartsForPerformanceData(String dataName, PerformanceData data, Path outputDirectory) throws IOException {
        double[] parsingTimes = new double[data.getPoints().size()];
        double[] resolutionTimes = new double[parsingTimes.length];
        double[] recoveryTimes = new double[resolutionTimes.length];
        double[] overallTimes = new double[recoveryTimes.length];

        int index = 0;
        for (var dataPoint : data.getPoints()) {
            parsingTimes[index] = dataPoint.getParseTime();
            resolutionTimes[index] = dataPoint.getResolutionTime();
            recoveryTimes[index] = dataPoint.getRecoverTime();
            overallTimes[index] = dataPoint.getParseTime() + dataPoint.getResolutionTime() + dataPoint.getRecoverTime();
            index++;
        }

        buildAndSaveChart(parsingTimes, dataName + " - Parsing",
            DEFAULT_X_AXIS_TITLE, "Parsing Time (" + adjustTimeMillisecondsUnit(parsingTimes) + ")", outputDirectory.resolve(dataName + "-parsing.pdf"));
        buildAndSaveChart(resolutionTimes, dataName + " - Resolution",
            DEFAULT_X_AXIS_TITLE, "Resolution Time (" + adjustTimeMillisecondsUnit(resolutionTimes) + ")", outputDirectory.resolve(dataName + "-resolution.pdf"));
        buildAndSaveChart(recoveryTimes, dataName + " - Recovery",
            DEFAULT_X_AXIS_TITLE, "Recovery Time (" + adjustTimeMillisecondsUnit(recoveryTimes) + ")", outputDirectory.resolve(dataName + "-recovery.pdf"));
        buildAndSaveChart(overallTimes, dataName + " - Sum of Parsing, Resolution, and Recovery",
            DEFAULT_X_AXIS_TITLE, "Overall Time (" + adjustTimeMillisecondsUnit(overallTimes) + ")", outputDirectory.resolve(dataName + "-overall.pdf"));
    }

    /**
     * Builds and saves a chart for the given data. In addition, it creates a second chart for the differences
     * between all two consecutive points in the given data.
     * 
     * @param data the given data.
     * @param title title of the chart.
     * @param xAxisTitle title of the x axis.
     * @param yAxisTitle title of the y axis.
     * @param chartFile path for storing the chart file.
     * @throws IOException if the chart cannot be saved.
     */
    public static void buildAndSaveChartWithDiff(double[] data, String title, String xAxisTitle, String yAxisTitle, Path chartFile) throws IOException {
        double[] diffData = new double[data.length <= 1 ? 0 : data.length - 1];
        for (var index = 0; index < diffData.length; index++) {
            diffData[index] = data[index + 1] - data[index];
        }

        buildAndSaveChart(data, title, xAxisTitle, yAxisTitle, chartFile);
        buildAndSaveChart(diffData, title + " (Diff)", xAxisTitle, yAxisTitle, chartFile.resolveSibling(chartFile.getFileName().toString() + "-diff.pdf"));
    }

    /**
     * Builds and saves a chart for given data.
     * 
     * @param data the given data.
     * @param title title of the chart.
     * @param xAxisTitle title of the x axis.
     * @param yAxisTitle title of the y axis.
     * @param chartFile path for the storing the chart file.
     * @throws IOException if the chart cannot be saved.
     */
    public static void buildAndSaveChart(double[] data, String title, String xAxisTitle, String yAxisTitle, Path chartFile) throws IOException {
        buildAndSaveChart(null, data, title, xAxisTitle, yAxisTitle, chartFile);
    }

    /**
     * Builds and saves a chart for the given data.
     * 
     * @param xData data of the x axis.
     * @param yData data of the y axis.
     * @param title title of the chart.
     * @param xAxisTitle title of the x axis.
     * @param yAxisTitle title of the y axis.
     * @param chartFile path for storing the chart file.
     * @throws IOException if the chart cannot be saved.
     */
    public static void buildAndSaveChart(double[] xData, double[] yData, String title, String xAxisTitle, String yAxisTitle, Path chartFile) throws IOException {
        var chart = new XYChartBuilder().title(title).xAxisTitle(xAxisTitle).yAxisTitle(yAxisTitle).build();
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeriesRenderStyle.Line).setLegendVisible(false);

        if (xData == null) {
            chart.addSeries(yAxisTitle, yData);
        } else {
            chart.addSeries(yAxisTitle, xData, yData);
        }

        VectorGraphicsEncoder.saveVectorGraphic(chart, chartFile.toAbsolutePath().toString(), VectorGraphicsFormat.PDF);
    }

    /**
     * Adjusts timing data in milliseconds in-place to a bigger unit (seconds, minutes, or hours)
     * if the minimum value in the data is greater than a value of 1 in a unit and the difference
     * between the minimum and maximum value in the data is in a resonable range for a unit.
     * 
     * @param data the data to adjust.
     * @return the chosen time unit.
     */
    public static String adjustTimeMillisecondsUnit(double[] data) {
        var min = Arrays.stream(data).min().getAsDouble();
        var minMaxDiff = Arrays.stream(data).max().getAsDouble() - min;
        double unitAdjustingFactor = 0.0;
        String unitName = UNIT_MILLISECONDS;

        if (min > MILLISECONDS_OF_ONE_SECOND && minMaxDiff < MILLISECONDS_OF_ONE_MINUTE / 2) {
            unitAdjustingFactor = MILLISECONDS_OF_ONE_SECOND;
            unitName = UNIT_SECONDS;
        } else if (min > MILLISECONDS_OF_ONE_MINUTE && minMaxDiff < MILLISECONDS_OF_ONE_HOUR / 2) {
            unitAdjustingFactor = MILLISECONDS_OF_ONE_MINUTE;
            unitName = UNIT_MINUTES;
        } else if (minMaxDiff >= MILLISECONDS_OF_ONE_HOUR / 2) {
            unitAdjustingFactor = MILLISECONDS_OF_ONE_HOUR;
            unitName = UNIT_HOURS;
        } else {
            return unitName;
        }

        for (int index = 0; index < data.length; index++) {
            data[index] = data[index] / unitAdjustingFactor;
        }
        return unitName;
    }
}
