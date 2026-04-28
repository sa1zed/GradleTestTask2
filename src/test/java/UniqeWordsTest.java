import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.example.UniqueWords;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UniqeWordsTest {

    @Test
    void testFinderWords(){
        List<String> comments = Arrays.asList(
                "Java streams are powerful",
                "Streams make data processing easier",
                "Java makes backend development powerful"
        );

        List<String> answer = Arrays.asList(
                "backend", "development", "easier",
                "makes", "powerful", "processing", "streams"
        );

        List<String> result =UniqueWords.FinderWords(comments);
        assertEquals(answer,result);
    }

}
