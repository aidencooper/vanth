package net.aidencooper.vanth.media.library.parser;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class LibraryParserTests {
    List<String> VALID_FILENAMES = List.of(
        // Movies
        "Ant-Man (2015) {tmdb-102899}",
        "Ant-Man and the Wasp (2018) {tmdb-363088}",
        "Ant-Man and the Wasp Quantumania (2023) {tmdb-640146}",
        "Avengers Age of Ultron (2015) {tmdb-99861}",
        "Avengers Endgame (2019) {tmdb-299534}",
        "Avengers Infinity War (2018) {tmdb-299536}",
        "Black Panther (2018) {tmdb-284054}",
        "Black Panther Wakanda Forever (2022) {tmdb-505642}",
        "Black Widow (2021) {tmdb-497698}",
        "Captain America Brave New World (2025) {tmdb-822119}",
        "Captain America Civil War (2016) {tmdb-271110}",
        "Captain America The First Avenger (2011) {tmdb-1771}",
        "Captain America The Winter Soldier (2014) {tmdb-100402}",
        "Captain Marvel (2019) {tmdb-299537}",
        "Deadpool and Wolverine (2024) {tmdb-533535}",
        "Doctor Strange (2016) {tmdb-284052}",
        "Doctor Strange in the Multiverse of Madness (2022) {tmdb-453395}",
        "Dune (2021) {tmdb-438631}",
        "Dune Part Two (2024) {tmdb-693134}",
        "Eternals (2021) {tmdb-524434}",
        "Guardians of the Galaxy (2014) {tmdb-118340}",
        "Guardians of the Galaxy Vol. 2 (2017) {tmdb-283995}",
        "Guardians of the Galaxy Vol. 3 (2023) {tmdb-447365}",
        "Iron Man (2008) {tmdb-1726}",
        "Iron Man 2 (2010) {tmdb-10138}",
        "Iron Man 3 (2013) {tmdb-68721}",
        "Shang-Chi and the Legend of the Ten Rings (2021) {tmdb-566525}",
        "Spider-Man (2002) {tmdb-557}",
        "Spider-Man 2 (2004) {tmdb-558}",
        "Spider-Man 3 (2007) {tmdb-559}",
        "Spider-Man Brand New Day (2026) {tmdb-969681}",
        "Spider-Man Far From Home (2019) {tmdb-429617}",
        "Spider-Man Homecoming (2017) {tmdb-315635}",
        "Spider-Man No Way Home (2021) {tmdb-634649}",
        "The Amazing Spider-Man (2012) {tmdb-1930}",
        "The Amazing Spider-Man 2 (2014) {tmdb-102382}",
        "The Avengers (2012) {tmdb-24428}",
        "The Fantastic 4 First Steps (2025) {tmdb-617126}",
        "The Guardians of the Galaxy Holiday Special (2022) {tmdb-774752}",
        "The Incredible Hulk (2008) {tmdb-1724}",
        "The Marvels (2023) {tmdb-609681}",
        "The Punisher One Last Kill (2026) {tmdb-1439930}",
        "Thor (2011) {tmdb-10195}",
        "Thor Love and Thunder (2022) {tmdb-616037}",
        "Thor Ragnarok (2017) {tmdb-284053}",
        "Thor The Dark World (2013) {tmdb-76338}",
        "Thunderbolts (2025) {tmdb-986056}",
        "Werewolf by Night (2022) {tmdb-894205}",

        // Shows
        "Agatha All Along (2024) {tvdb-412429}",
        "Chowder (2007) {tvdb-81500}",
        "Daredevil Born Again (2025) {tvdb-422712}",
        "Dune Prophecy (2024) {tvdb-367118}",
        "Echo (2024) {tvdb-412431}",
        "Eyes of Wakanda (2025) {tvdb-443358}",
        "Hawkeye (2021) {tvdb-367146}",
        "I Am Groot (2022) {tvdb-393201}",
        "Ironheart (2025) {tvdb-393204}",
        "Loki (2021) {tvdb-362472}",
        "Marvel Zombies (2025) {tvdb-412428}",
        "Marvel's Daredevil (2015) {tvdb-281662}",
        "Marvel's Iron Fist (2017) {tvdb-317953}",
        "Marvel's Jessica Jones (2015) {tvdb-284190}",
        "Marvel's Luke Cage (2016) {tvdb-304219}",
        "Marvel's The Defenders (2017) {tvdb-326490}",
        "Marvel's The Punisher (2017) {tvdb-331980}",
        "Moon Knight (2022) {tvdb-368611}",
        "Ms. Marvel (2022) {tvdb-368612}",
        "Secret Invasion (2023) {tvdb-393203}",
        "She-Hulk Attorney at Law (2022) {tvdb-368613}",
        "The Falcon and The Winter Soldier (2021) {tvdb-362496}",
        "VisionQuest (2026) {tvdb-426606}",
        "WandaVision (2021) {tvdb-362392}",
        "What If… (2021) {tvdb-367147}",
        "Wonder Man (2026) {tvdb-428629}"
    );

    @Test 
    void parseTest() {
        IO.println("VALID FILENAMES");
        this.VALID_FILENAMES.forEach(filename -> {
            LibraryParser.parse(filename);
        });
    }
}
