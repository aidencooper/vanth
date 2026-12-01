package net.aidencooper.vanth.media.library.parser;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import lombok.extern.slf4j.Slf4j;

@Slf4j 
public class LibraryParser {
    private static final Pattern YEAR_PATTERN = Pattern.compile("[\\[({]((?:19|20)\\d{2})[\\])}]");
    private static final Pattern PROVIDER_PATTERN = Pattern.compile("[\\[({](tmdb|tvdb|imdb)(?:id)?[-=](tt\\d+|\\d+)[\\])}]", Pattern.CASE_INSENSITIVE);

    public static void parse(String name) {
        Optional<String> title = LibraryParser.parseTitle(name);
        Optional<String> year = LibraryParser.parseYear(name);
        Map<Provider, String> providers = LibraryParser.parseProviders(name);

        IO.println(title.get() + " || " + year.get() + " || " + providers.toString());
    }

    private static Optional<String> parseTitle(String text) {
        Optional<String> title = Optional.empty();
        
        List<Integer> indexes = List.of(
            text.indexOf(" ["),
            text.indexOf(" ("),
            text.indexOf(" {")
        );

        int index = -1;
        for(int i = 0; i < indexes.size(); i++) {
            if(index == -1 || indexes.get(i) < index) index = indexes.get(i);
        }

        String parsed = text;
        if(index <= 0) return Optional.empty();

        parsed = text.substring(0, index);
        if(parsed.isBlank()) return Optional.empty();

        title = Optional.of(parsed);
        return title;
    }

    // 1 group count
    private static Optional<String> parseYear(String text) {
        Optional<String> year = Optional.empty();
        Matcher yearMatcher = YEAR_PATTERN.matcher(text);

        if(!yearMatcher.find()) return year;

        year = Optional.of(yearMatcher.group(1));
        return year;
    }

    // 2 group count
    private static Map<Provider, String> parseProviders(String text) {
        Map<Provider, String> providers = new EnumMap<>(Provider.class);
        Matcher providerMatcher = PROVIDER_PATTERN.matcher(text);

        while(providerMatcher.find()) {
            String providerString = providerMatcher.group(1);
            String id = providerMatcher.group(2);
            
            for(Provider provider : Provider.values()) {
                if(providerString.toLowerCase().contains(provider.toString().toLowerCase())) {
                    providers.put(provider, id);
                    break;
                }
            }
        }

        return providers;
    }
}
