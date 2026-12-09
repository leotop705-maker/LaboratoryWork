package Six;

import java.io.File;

public class main6 {
    public static void main(String[] args) {
        File inputFile = new File("C:/Users/44JustBlade44/IdeaProjects/LaboratoryWork/src/Six/input.txt");
        File outputFile = new File("C:/Users/44JustBlade44/IdeaProjects/LaboratoryWork/src/Six/Output.txt");
        try {
            ExternalMergeSort.sort(inputFile, outputFile);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}



