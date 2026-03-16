import java.util.ArrayList;

public class SWSystem {

    private String name;
    private String category;
    private String version;
    private ArrayList<QualityDimension> dimensions;

    public SWSystem(String name, String category, String version) {
        this.name = name;
        this.category = category;
        this.version = version;
        this.dimensions = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addDimension(QualityDimension dimension) {
        dimensions.add(dimension);
    }

    public ArrayList<QualityDimension> getDimensions() {
        return dimensions;
    }

    public double calculateOverallScore() {
        double total = 0;
        double weightSum = 0;

        for (QualityDimension d : dimensions) {
            total += d.calculateDimensionScore() * d.getWeight();
            weightSum += d.getWeight();
        }

        if (weightSum == 0) return 0;

        return total / weightSum;
    }

    public String getOverallQualityLabel() {
        double score = calculateOverallScore();

        if (score >= 4.5) {
            return "Excellent Quality";
        } else if (score >= 3.5) {
            return "Good Quality";
        } else if (score >= 2.5) {
            return "Needs Improvement";
        } else {
            return "Poor Quality";
        }
    }

    public QualityDimension findWeakestDimension() {
        QualityDimension weakest = dimensions.get(0);

        for (QualityDimension d : dimensions) {
            if (d.calculateDimensionScore() < weakest.calculateDimensionScore()) {
                weakest = d;
            }
        }

        return weakest;
    }

    public void printReport() {
        System.out.println("Software Quality Report");
        System.out.println("System: " + name + " " + version + " (" + category + ")");
        System.out.println();

        for (QualityDimension d : dimensions) {
            System.out.println(d.getName() + " [" + d.getIsoCode() + "]");

            for (Criterion c : d.getCriteria()) {
                System.out.println(c.getName() + " : " +
                        c.getMeasuredValue() + " " +
                        c.getUnit() + " -> Score: " +
                        c.calculateScore());
            }

            System.out.println("Dimension Score: " + d.calculateDimensionScore());
            System.out.println("Label: " + d.getQualityLabel());
            System.out.println();
        }

        System.out.printf("Overall Score: %.1f%n", calculateOverallScore());
        System.out.println("Overall Label: " + getOverallQualityLabel());

        QualityDimension weakest = findWeakestDimension();
        System.out.println("Weakest Dimension: " + weakest.getName());
        System.out.println("Gap: " + weakest.getQualityGap());
    }
}