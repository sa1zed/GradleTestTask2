package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UniqueWords {
        public static List<String> FinderWords(List<String> comments){
            return comments.stream()
                    .flatMap(word-> Arrays.stream(word.trim().split("\\s+")))
                    .map(String::toLowerCase)
                    .distinct()
                    .filter(word->word.length()>=5)
                    .sorted()
                    .collect(Collectors.toList());
        }

    public static void main(String[] args) {
        List<String> comments = new ArrayList<>();
        comments.add("Java streams are powerful");
        comments.add("Streams make data processing easier");
        comments.add("Java makes backend development powerful");

        List<String> result = FinderWords(comments);
        System.out.println(result);
    }
}
