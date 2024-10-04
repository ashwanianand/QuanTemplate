/*
 * MultiLabel
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/17/24.
 */

package com.energygamessolver.games.graphs;


import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@ToString
public class MultiLabel<T extends Comparable<T>> {
    private final ArrayList<T> labels;

    public MultiLabel() {
        labels = new ArrayList<>();
    }

    public MultiLabel(T label) {
        labels = new ArrayList<>();
        labels.add(label);
    }

    public MultiLabel(ArrayList<T> labels) {
        this.labels = labels;
    }

    public void addLabel(T label) {
        labels.add(label);
    }

    public List<T> getLabels() {
        return labels;
    }

    public T getLabel(int index) {
        if (index < 0 || index >= labels.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        } else {
            return labels.get(index);
        }
    }

    public void setLabel(int index, T label) {
        if (index < 0 || index >= labels.size()) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        } else {
            labels.set(index, label);
        }
    }

    public int getDimension() {
        return labels.size();
    }

    public Label<T> toLabel() {
        if (labels.size() == 1) {
            return new Label<>(labels.get(0));
        } else {
            throw new IllegalStateException("Cannot convert to Label because dimension is greater than 1");
        }
    }
}
