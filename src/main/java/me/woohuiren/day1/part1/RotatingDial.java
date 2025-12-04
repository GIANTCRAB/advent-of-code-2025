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

final class RotatingDial {
    private static final int MAX_POSITION = 100; // 0 to 99

    static int turn(int currentPosition, RotatingDialDirection direction, int steps) {
        final var newPosition = ((currentPosition + (direction == RotatingDialDirection.LEFT ? -steps : steps)) % MAX_POSITION);
        if (newPosition < 0) {
            return MAX_POSITION + newPosition;
        }
        return newPosition;
    }
}