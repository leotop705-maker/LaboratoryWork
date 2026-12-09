package Six;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ExternalMergeSort {

    private static final int CHUNK_SIZE = 100_000;

    public static void sort(File inputFile, File outputFile) throws IOException {
        File[] currentFiles = splitAndSortChunks(inputFile);

        if (currentFiles.length == 0) {
            try (FileWriter writer = new FileWriter(outputFile)) {
            }
            return;
        }

        int pass = 0;
        while (currentFiles.length > 1) {
            int nextCount = (currentFiles.length + 1) / 2;
            File[] nextFiles = new File[nextCount];
            int nextIndex = 0;

            for (int i = 0; i < currentFiles.length; i += 2) {
                if (i + 1 < currentFiles.length) {
                    File mergedFile = File.createTempFile("merge_pass" + pass + "_" + nextIndex + "_", ".txt");
                    mergedFile.deleteOnExit();

                    mergeTwoFiles(currentFiles[i], currentFiles[i + 1], mergedFile);

                    currentFiles[i].delete();
                    currentFiles[i + 1].delete();

                    nextFiles[nextIndex++] = mergedFile;
                } else {
                    nextFiles[nextIndex++] = currentFiles[i];
                }
            }

            currentFiles = nextFiles;
            pass++;
        }

        if (outputFile.exists()) {
            outputFile.delete();
        }
        if (!currentFiles[0].renameTo(outputFile)) {
            copyFile(currentFiles[0], outputFile);
            currentFiles[0].delete();
        }
    }

    private static void mergeTwoFiles(File file1, File file2, File destFile) throws IOException {
        try (FileReader reader1 = new FileReader(file1);
             FileReader reader2 = new FileReader(file2);
             FileWriter writer = new FileWriter(destFile)) {

            int val1 = readNextInt(reader1);
            int val2 = readNextInt(reader2);

            // Пока оба файла не закончились (ни одно значение не равно -1)
            while (val1 != -1 && val2 != -1) {
                if (val1 <= val2) {
                    writer.write(Integer.toString(val1));
                    writer.write(' ');
                    val1 = readNextInt(reader1);
                } else {
                    writer.write(Integer.toString(val2));
                    writer.write(' ');
                    val2 = readNextInt(reader2);
                }
            }

            // Дописываем остаток первого файла
            while (val1 != -1) {
                writer.write(Integer.toString(val1));
                writer.write(' ');
                val1 = readNextInt(reader1);
            }

            // Дописываем остаток второго файла
            while (val2 != -1) {
                writer.write(Integer.toString(val2));
                writer.write(' ');
                val2 = readNextInt(reader2);
            }
        }
    }

    private static File[] splitAndSortChunks(File inputFile) throws IOException {
        File[] tempFiles = new File[16];
        int fileCount = 0;
        int[] buffer = new int[CHUNK_SIZE];

        try (FileReader reader = new FileReader(inputFile)) {
            while (true) {
                int count = 0;
                int val;
                while (count < CHUNK_SIZE && (val = readNextInt(reader)) != -1) {
                    buffer[count++] = val;
                }

                if (count == 0) {
                    break;
                }

                quickSort(buffer, 0, count - 1);

                if (fileCount == tempFiles.length) {
                    File[] newTempFiles = new File[tempFiles.length * 2];
                    System.arraycopy(tempFiles, 0, newTempFiles, 0, tempFiles.length);
                    tempFiles = newTempFiles;
                }

                File tempFile = File.createTempFile("chunk_" + fileCount + "_", ".txt");
                tempFile.deleteOnExit();

                try (FileWriter writer = new FileWriter(tempFile)) {
                    for (int i = 0; i < count; i++) {
                        writer.write(Integer.toString(buffer[i]));
                        writer.write(' ');
                    }
                }

                tempFiles[fileCount++] = tempFile;
            }
        }

        File[] exactTempFiles = new File[fileCount];
        System.arraycopy(tempFiles, 0, exactTempFiles, 0, fileCount);
        return exactTempFiles;
    }


    private static int readNextInt(FileReader reader) throws IOException {
        int c = reader.read();
        while (c != -1 && c <= ' ') {
            c = reader.read();
        }
        if (c == -1) {
            return -1;
        }

        int value = 0;
        while (c >= '0' && c <= '9') {
            value = value * 10 + (c - '0');
            c = reader.read();
        }
        return value;
    }

    private static void copyFile(File source, File dest) throws IOException {
        try (FileReader reader = new FileReader(source);
             FileWriter writer = new FileWriter(dest)) {
            char[] buf = new char[8192];
            int n;
            while ((n = reader.read(buf)) != -1) {
                writer.write(buf, 0, n);
            }
        }
    }

    private static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }
}