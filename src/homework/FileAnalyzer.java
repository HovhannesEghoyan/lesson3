package homework;

import java.io.*;

public class FileAnalyzer {


    // Կարդալ ֆայլը և վերադարձնել դրա
    // ամբողջ պարունակությունը որպես String։
    public String readFile(String path) throws IOException {
        String all = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader("C:\\Users\\User\\IdeaProjects\\Java\\src\\homework\\sample.txt"))) {
            int c;
            while ((c = bufferedReader.read()) != -1) {
                all = all + (char) c;
            }
        }
        return all.toString();
    }

    // Հաշվել ֆայլում բոլոր բառերի քանակը։
    public int countWords(String path) throws IOException {
        int count = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                String[] split = line.split(" ");
                count += split.length;
            }
            return count;
        }
    }

    // Հաշվել ֆայլում բոլոր սիմվոլների քանակը՝
    // ներառյալ բացատները և տողադարձերը։
    public int countCharacters(String path) throws IOException {
        String s = readFile(path);
        return s.length();
    }

    // Հաշվել ֆայլում տողերի քանակը։
    public int countLines(String path) throws IOException {
        int lines = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            while (bufferedReader.readLine() != null) {
                lines++;
            }
        }
        return lines;
    }

    // Հաշվել տրված բառի հանդիպումների քանակը։
    // Մեծատառերն ու փոքրատառերը տարբերություն չպետք է ունենան։
    public int countWordOccurrences(String path, String word) throws IOException {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String s = readFile(path);
            String[] words = s.split(" ");
            int count = 0;
            for (int i = 0; i < words.length; i++) {
                if (word.equalsIgnoreCase(words[i])) {
                    count++;
                }
            }
            return count;

        }


    }

    // Գտնել և վերադարձնել ֆայլի ամենաերկար բառը։
    // Եթե ֆայլը դատարկ է, վերադարձնել դատարկ String։
    public String findLongestWord(String path) throws IOException {
        String longestWord = "";
        String line;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            while ((line = bufferedReader.readLine()) != null) {
                String[] split = line.split(" ");

                for (int i = 0; i < split.length; i++) {
                    if (split[i].length() > longestWord.length()) {
                        longestWord = split[i];
                    }
                }
            }
            return longestWord;
        }
    }

    // Հաշվել ֆայլում տրված սիմվոլի հանդիպումների քանակը։
    public int countCharacter(String path, char c) throws IOException {
        int simvol = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int ch;
            while ((ch = bufferedReader.read()) != -1) {
                if ((char) ch == c) {
                    simvol++;
                }
            }
        }
        return simvol;
    }

    // Գտնել ֆայլում ամենաերկար տողը և վերադարձնել այն։
    public String findLongestLine(String path) throws IOException {
        String longestLine = "";
        String line;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            while ((line = bufferedReader.readLine()) != null) {
                if (line.length() > longestLine.length()) {
                    longestLine = line;
                }
            }
        }
        return longestLine;
    }

    public int countSentences(String path) throws IOException {
        int count = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int ch;
            while ((ch = bufferedReader.read()) != -1) {
                char cast = (char) ch;
                if (cast == '.' || cast == '!' || cast == '?') {
                    count++;
                }
            }
        }
        return count;
    }

//    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
//        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(outputPath))) {
//            bufferedWriter.write("FIle analysis  report");
//            bufferedWriter.write(countWords(path));
//            bufferedWriter.write(countCharacters(path));
//            bufferedWriter.write(countLines(path));
//            bufferedWriter.write(countWordOccurrences(path,"a"));
//            bufferedWriter.write(countSentences(path));
//            bufferedWriter.write(findLongestWord(path));
//            bufferedWriter.write(findLongestLine(path));
//
//            bufferedWriter.newLine();
//        }
//    }
    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            writer.write("File Analysis Report");
            writer.newLine();
            writer.newLine();
            writer.write("Total words: " + countWords(path));
            writer.newLine();
            writer.write("Total characters: " + countCharacters(path));
            writer.newLine();
            writer.write("Total lines: " + countLines(path));
            writer.newLine();
            writer.write("Longest word: " + findLongestWord(path));
            writer.newLine();
            writer.write("Longest line: " + findLongestLine(path));
        }
    }
}

