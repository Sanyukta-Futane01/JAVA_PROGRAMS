// Interface
interface Filterable {
    void apply_filter(String filter_type);
    void reset_filter();
}

// Class 1: ImageProcessor
class ImageProcessor implements Filterable {

    public void apply_filter(String filter_type) {
        System.out.println("Applying " + filter_type + " filter to image...");
    }

    public void reset_filter() {
        System.out.println("Image filters reset.");
    }
}

// Class 2: DataAnalyzer
class DataAnalyzer implements Filterable {

    public void apply_filter(String filter_type) {
        System.out.println("Applying " + filter_type + " filter to dataset...");
    }

    public void reset_filter() {
        System.out.println("Data filters reset.");
    }
}

// Main class
public class FilterDemo {
    public static void main(String[] args) {

        // Image processing
        ImageProcessor img = new ImageProcessor();
        img.apply_filter("Blur");
        img.reset_filter();

        System.out.println();

        // Data analysis
        DataAnalyzer data = new DataAnalyzer();
        data.apply_filter("Noise Reduction");
        data.reset_filter();
    }
}