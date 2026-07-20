public class HealthRecord {
    private double height;
    private static int counter = 0;      // count number of objects
    private static double averageHeight; // track average height

    private static final int MIN_PERMITTED_HEIGHT = 30;
    private static final int MAX_PERMITTED_HEIGHT = 275;
    private static final int DEFAULT_HEIGHT = 165;

    private static double tallestHeight = MIN_PERMITTED_HEIGHT;
    private static double shortestHeight = MAX_PERMITTED_HEIGHT;

    public HealthRecord(double height) {
        this.setHeight(height);
    }

    public double getHeight() {
        return this.height;
    }

    public void setHeight(double height) {
        //Validate and set height
        //Consider validation
        boolean isValid = (height > MIN_PERMITTED_HEIGHT && height < MAX_PERMITTED_HEIGHT);
        if (isValid) {
            this.height = height;
        } else {
            this.height = DEFAULT_HEIGHT;
        }

        if (isValid) {
            ++counter;

            //Update tallest and shortest
            if (counter == 1) {
                tallestHeight = this.height;
                shortestHeight = this.height;
            } else {
                if (this.height > tallestHeight) {
                    tallestHeight = this.height;
                }
                if (this.height < shortestHeight) {
                    shortestHeight = this.height;
                }
            }
        }

        //Update the average
        if (counter == 1) {
            averageHeight = this.height;
        } else {
            averageHeight = (averageHeight * (counter - 1) + this.height) / counter;
        }
    }

    public static double getTallestHeight() {
        return tallestHeight;
    }

    public static double getShortestHeight() {
        return shortestHeight;
    }

    public static double getAverageHeight() {
        return averageHeight;
    }

    public String getDetails() {
        return "Height (cm): " + getHeight();
    }

    public static String getClassDetails() {
        return "Tallest: " + getTallestHeight() +
                ", Shortest: " + getShortestHeight() +
                ", Average: " + getAverageHeight();
    }
}
