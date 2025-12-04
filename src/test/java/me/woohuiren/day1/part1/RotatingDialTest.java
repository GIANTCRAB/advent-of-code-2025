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

final class RotatingDialTest {
    @Test
    void shouldRotateDialRightWithTenSteps() {
        final var result = RotatingDial.turn(0, RotatingDialDirection.RIGHT, 10);
        assertEquals(10, result);
    }

    @Test
    void shouldRotateDialRightWithFiftySteps() {
        final var result = RotatingDial.turn(0, RotatingDialDirection.RIGHT, 50);
        assertEquals(50, result);
    }

    @Test
    void shouldRotateDialRightWithTwentyCurrentPositionAndFiftySteps() {
        final var result = RotatingDial.turn(20, RotatingDialDirection.RIGHT, 50);
        assertEquals(70, result);
    }

    @Test
    void shouldRotateDialLeftWithTenSteps() {
        final var result = RotatingDial.turn(0, RotatingDialDirection.LEFT, 10);
        assertEquals(90, result);
    }

    @Test
    void shouldRotateDialLeftWithFiftySteps() {
        final var result = RotatingDial.turn(0, RotatingDialDirection.LEFT, 50);
        assertEquals(50, result);
    }

    @Test
    void shouldRotateDialLeftWithTwentyCurrentPositionAndFiftySteps() {
        final var result = RotatingDial.turn(20, RotatingDialDirection.LEFT, 50);
        assertEquals(70, result);
    }

    @Test
    void shouldRotateDialToZeroLeftWithHundredSteps() {
        final var result = RotatingDial.turn(0, RotatingDialDirection.LEFT, 100);
        assertEquals(0, result);
    }

    @Test
    void shouldRotateDialToZeroLeftWithThousandSteps() {
        final var result = RotatingDial.turn(0, RotatingDialDirection.LEFT, 100);
        assertEquals(0, result);
    }
}
