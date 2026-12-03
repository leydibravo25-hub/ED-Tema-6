package com.leydisystems.metodosbusqueda.classes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SearchAlgorithms {

    public static class SearchResult {
        public int index;
        public int comparisons;
        public List<String> steps;
        public int[] values;

        public SearchResult(int index, int comparisons,
                            List<String> steps, int[] values) {
            this.index = index;
            this.comparisons = comparisons;
            this.steps = steps;
            this.values = values;
        }
    }

    // SEQUENTIAL SEARCH
    public static SearchResult sequentialSearch(int[] data, int target) {
        int[] values = data.clone();
        List<String> steps = new ArrayList<>();
        int comparisons = 0;
        int index = -1;

        for (int i = 0; i < values.length; i++) {
            comparisons++;

            steps.add("Comparando " + values[i] +
                    " con " + target + " en la posición " + i);

            if (values[i] == target) {
                index = i;
                steps.add("¡Número encontrado!");
                break;
            }
        }

        if (index == -1) {
            steps.add("El número no se encontró.");
        }

        return new SearchResult(index, comparisons, steps, values);
    }

    // BINARY SEARCH
    public static SearchResult binarySearch(int[] data, int target) {
        int[] values = data.clone();
        Arrays.sort(values);

        List<String> steps = new ArrayList<>();
        int comparisons = 0;
        int left = 0;
        int right = values.length - 1;
        int index = -1;

        steps.add("Lista ordenada: " + Arrays.toString(values));

        while (left <= right) {
            int middle = left + (right - left) / 2;
            comparisons++;

            steps.add("Límite izquierdo: " + left +
                    " | Centro: " + middle +
                    " | Límite derecho: " + right);

            steps.add("Comparando " + values[middle] +
                    " con " + target);

            if (values[middle] == target) {
                index = middle;
                steps.add("¡Número encontrado en la posición " + middle + "!");
                break;
            } else if (values[middle] < target) {
                steps.add("Buscando en la mitad derecha.");
                left = middle + 1;
            } else {
                steps.add("Buscando en la mitad izquierda.");
                right = middle - 1;
            }
        }

        if (index == -1) {
            steps.add("El número no se encontró.");
        }

        return new SearchResult(index, comparisons, steps, values);
    }

    // JUMP SEARCH
    public static SearchResult jumpSearch(int[] data, int target) {
        int[] values = data.clone();
        Arrays.sort(values);

        List<String> steps = new ArrayList<>();
        int comparisons = 0;
        int n = values.length;
        int index = -1;

        if (n == 0) {
            steps.add("La lista está vacía.");
            return new SearchResult(-1, 0, steps, values);
        }

        int jump = Math.max(1, (int) Math.sqrt(n));
        int start = 0;
        int end = jump;

        steps.add("Lista ordenada: " + Arrays.toString(values));
        steps.add("Tamaño del salto: " + jump);

        while (start < n) {
            int blockEnd = Math.min(end, n) - 1;
            comparisons++;

            steps.add("Revisando posición " + blockEnd +
                    ": " + values[blockEnd]);

            if (values[blockEnd] >= target) {
                break;
            }

            start = end;
            end += jump;

            if (start >= n) {
                break;
            }
        }

        if (start < n) {
            int limit = Math.min(end, n);

            for (int i = start; i < limit; i++) {
                comparisons++;

                steps.add("Comparando " + values[i] +
                        " con " + target +
                        " en la posición " + i);

                if (values[i] == target) {
                    index = i;
                    steps.add("¡Número encontrado!");
                    break;
                }

                if (values[i] > target) {
                    break;
                }
            }
        }

        if (index == -1) {
            steps.add("El número no se encontró.");
        }

        return new SearchResult(index, comparisons, steps, values);
    }

    // INTERPOLATION SEARCH
    public static SearchResult interpolationSearch(int[] data, int target) {
        int[] values = data.clone();
        Arrays.sort(values);

        List<String> steps = new ArrayList<>();
        int comparisons = 0;
        int low = 0;
        int high = values.length - 1;
        int index = -1;

        steps.add("Lista ordenada: " + Arrays.toString(values));

        while (low <= high &&
                target >= values[low] &&
                target <= values[high]) {

            if (values[low] == values[high]) {
                comparisons++;

                steps.add("Todos los valores del intervalo son iguales.");

                if (values[low] == target) {
                    index = low;
                }
                break;
            }

            int position = low + (int) (
                    ((double) (target - values[low]) *
                            (high - low)) /
                            (values[high] - values[low])
            );

            comparisons++;

            steps.add("Posición calculada: " + position);
            steps.add("Comparando " + values[position] +
                    " con " + target);

            if (values[position] == target) {
                index = position;
                steps.add("¡Número encontrado!");
                break;
            }

            if (values[position] < target) {
                low = position + 1;
                steps.add("Buscando a la derecha.");
            } else {
                high = position - 1;
                steps.add("Buscando a la izquierda.");
            }
        }

        if (index == -1) {
            steps.add("El número no se encontró.");
        }

        return new SearchResult(index, comparisons, steps, values);
    }

    // EXPONENTIAL SEARCH
    public static SearchResult exponentialSearch(int[] data, int target) {
        int[] values = data.clone();
        Arrays.sort(values);

        List<String> steps = new ArrayList<>();
        int comparisons = 0;
        int n = values.length;
        int index = -1;

        steps.add("Lista ordenada: " + Arrays.toString(values));

        if (n == 0) {
            steps.add("La lista está vacía.");
            return new SearchResult(-1, 0, steps, values);
        }

        comparisons++;

        if (values[0] == target) {
            index = 0;
            steps.add("¡Número encontrado en la primera posición!");
            return new SearchResult(index, comparisons, steps, values);
        }

        int bound = 1;

        while (bound < n) {
            comparisons++;

            steps.add("Revisando posición " + bound +
                    ": " + values[bound]);

            if (values[bound] >= target) {
                break;
            }

            bound *= 2;
        }

        int left = bound / 2;
        int right = Math.min(bound, n - 1);

        steps.add("Intervalo encontrado: " + left + " a " + right);
        steps.add("Aplicando búsqueda binaria dentro del intervalo.");

        while (left <= right) {
            int middle = left + (right - left) / 2;
            comparisons++;

            steps.add("Comparando posición " + middle +
                    ": " + values[middle]);

            if (values[middle] == target) {
                index = middle;
                steps.add("¡Número encontrado!");
                break;
            } else if (values[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        if (index == -1) {
            steps.add("El número no se encontró.");
        }

        return new SearchResult(index, comparisons, steps, values);
    }
}
