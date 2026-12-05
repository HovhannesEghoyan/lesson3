package homework;

import java.io.IOException;

public class FileAnalyzerMain {
    private static final String FILE_PATH = "C:\\Users\\User\\IdeaProjects\\Java\\src\\homework\\sample.txt";
private static final String FILE2_PATH="C:\\Users\\User\\IdeaProjects\\Java\\src\\homework\\newsample.txt";
    public static void main(String[] args)  throws IOException  {
        FileAnalyzer analyzer = new FileAnalyzer();
        System.out.println(analyzer.readFile(FILE_PATH));
        System.out.println("Total words "+analyzer.countWords(FILE_PATH));
        System.out.println("Characters "+ analyzer.countCharacters(FILE_PATH));
        System.out.println("Lines "+analyzer.countLines(FILE_PATH));
        System.out.println(analyzer.countWordOccurrences(FILE_PATH,"java"));
        System.out.println(analyzer.findLongestWord(FILE_PATH));
        System.out.println(analyzer.countCharacter(FILE_PATH,'a'));
        System.out.println(analyzer.findLongestLine(FILE_PATH));
        System.out.println(analyzer.countSentences(FILE_PATH));
      analyzer.writeAnalysisToFile(FILE_PATH,FILE2_PATH);
    }
}
