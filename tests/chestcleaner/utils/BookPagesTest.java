package chestcleaner.utils;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookPagesTest {

    @Test
    void wordsLongerThanALineCountAsSeveralLines() {
        // 40 characters count as four lines, so only three such words fit on a 14-line page.
        String word = "x".repeat(40);

        List<String> pages = StringUtils.separateIntoPages(String.join("\n", word, word, word, word));

        assertEquals(List.of((word + "\n").repeat(3), word + "\n"), pages);
    }
}
