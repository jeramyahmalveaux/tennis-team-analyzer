package com.tennisteam.model;

import com.tennisteam.model.Match;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDate;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MatchTest {

    public static Stream<Arguments> argGenerator() {
        return Stream.of(
                Arguments.of("Falcons","Bills","Ryan","Allen","35-24","24-35")
        );
    }

    @Test
    void testGetTeams() {
        LocalDate date = LocalDate.of(2025,12,25);
        Match test1 = new Match(
                date,
                "LSU", "Alabama",
                "Nuss", "Simpson",
                "24-10", "10-24"
        );

    }

    // Basic Testing

    @Test
    void matchTest() {
        LocalDate date = LocalDate.of(2025,12,25);
        Match test1 = new Match(
                date,
                "Falcons", "Bills",
                "Robinson", "Cook",
                "24-10", "10-24"
        );

        assertEquals(date, test1.getDate());
        assertEquals("Falcons", test1.getTeamA());
        assertEquals("Bills", test1.getTeamB());
        assertEquals("Robinson", test1.getPlayerA());
        assertEquals("Cook", test1.getPlayerB());
        assertEquals("24-10", test1.getScoreA());
        assertEquals("10-24", test1.getScoreB());
    }

    // Parameterized Testing

    @MethodSource("argGenerator")
    @ParameterizedTest
    public void genericTest(String A, String B, String playA, String playB, String scoreA, String scoreB) {
        LocalDate date = LocalDate.of(2025,12,25);
        Match paraMatch = new Match(
                date, A, B, playA, playB, scoreA, scoreB
        );
        assertEquals(date, paraMatch.getDate());
        assertEquals(A, paraMatch.getTeamA());
        assertEquals(B, paraMatch.getTeamB());
        assertEquals(playA, paraMatch.getPlayerA());
        assertEquals(playB, paraMatch.getPlayerB());
        assertEquals(scoreA, paraMatch.getScoreA());
        assertEquals(scoreB, paraMatch.getScoreB());

    }

    // Mutation Testing

    @Test
    public void basicMutTest() {
        LocalDate date = LocalDate.of(2025,12,25);
        Match mutTest = new Match(
                date,"LSU","SC","Thomas","Harbor","24-6","6-24"
        );
        assertEquals(date, mutTest.getDate());

    }

}
