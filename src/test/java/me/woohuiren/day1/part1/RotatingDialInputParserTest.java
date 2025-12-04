/*
 * Copyright (C) 2025 Huiren Woo
 *
 * This program is free software: you can redistribute it and/or modify it under the terms of the GNU Affero General Public License as published by the Free Software Foundation, either version 3 of the License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License along with this program. If not, see <https://www.gnu.org/licenses/>.
 */

package me.woohuiren.day1.part1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

final class RotatingDialInputParserTest {
    @Test
    void shouldParseTurnLeftFiftyStepsInstruction() {
        final var result = RotatingDialInputParser.parseInstruction("L50");
        final var expected = new RotatingDialInstruction(RotatingDialDirection.LEFT, 50);
        assertEquals(expected, result);
    }

    @Test
    void shouldParseTurnLeftFiveHundredStepsInstruction() {
        final var result = RotatingDialInputParser.parseInstruction("L500");
        final var expected = new RotatingDialInstruction(RotatingDialDirection.LEFT, 500);
        assertEquals(expected, result);
    }

    @Test
    void shouldParseTurnRightFiftyStepsInstruction() {
        final var result = RotatingDialInputParser.parseInstruction("R50");
        final var expected = new RotatingDialInstruction(RotatingDialDirection.RIGHT, 50);
        assertEquals(expected, result);
    }

    @Test
    void shouldParseTurnRightFiveHundredStepsInstruction() {
        final var result = RotatingDialInputParser.parseInstruction("R500");
        final var expected = new RotatingDialInstruction(RotatingDialDirection.RIGHT, 500);
        assertEquals(expected, result);
    }
}
