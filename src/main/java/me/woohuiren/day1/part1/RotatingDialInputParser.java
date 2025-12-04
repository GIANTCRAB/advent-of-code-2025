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

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.List;

final class RotatingDialInputParser {
    static List<RotatingDialInstruction> parseFile(String fileName) {
        final var filePath = Paths.get(fileName);
        final List<RotatingDialInstruction> instructions = new LinkedList<>();

        try {
            List<String> lines = Files.readAllLines(filePath);
            for (final var line : lines) {
                instructions.add(parseInstruction(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return List.copyOf(instructions);
    }

    static RotatingDialInstruction parseInstruction(String instruction) {
        final char directionCharacter = instruction.charAt(0);
        final var steps = Integer.parseInt(instruction.substring(1));
        return new RotatingDialInstruction(directionCharacter == 'L' ? RotatingDialDirection.LEFT : RotatingDialDirection.RIGHT, steps);
    }
}
