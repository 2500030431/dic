package src.tokenizer;

import java.util.Arrays;
import java.util.List;

public class SimpleTokenizer implements Tokenizer {

    @Override
    public List<String> tokenize(String text) {
        return Arrays.asList(
                text.toLowerCase().split("[^a-zA-Z]+")
        );
    }
}


