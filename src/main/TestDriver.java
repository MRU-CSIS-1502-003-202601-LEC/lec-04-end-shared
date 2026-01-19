package main;

public class TestDriver {

    public static void main(String[] args) {
        MetricTapeMeasure tapey = new MetricTapeMeasure(4);
        tapey.extend(2);
        int currMeasurement = tapey.getCurrLength();
        System.out.println("Tapey says the measurement is " + currMeasurement + "mm");

        MetricTapeMeasure tapeyJr = new MetricTapeMeasure();
        tapeyJr.extend(111);

        int x; // Don't need this, Pratt! 😅
    }
}