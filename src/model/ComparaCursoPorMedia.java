package model;

import java.util.Comparator;

public class ComparaCursoPorMedia implements Comparator<Curso> {

    public int compare(Curso a, Curso b) {
        double mediaA = a.calcularMedia();
        double mediaB = b.calcularMedia();

        if (mediaA > mediaB) return -1;
        if (mediaA < mediaB) return 1;

        return a.compareTo(b);
    }
}
