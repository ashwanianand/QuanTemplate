/*
 * Label
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/17/24.
 */

package com.energygamessolver.games.graphs;

import lombok.ToString;

@ToString
public class Label<T extends Comparable<T>> extends MultiLabel<T> {

    public Label(T label) {
        super();
        addLabel(label);
    }

    public T getLabel() {
        return getLabel(0);
    }

    public void setLabel(T label) {
        setLabel(0, label);
    }

    @Override
    public T getLabel(int index) {
        if (index != 0) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        } else {
            return super.getLabel(index);
        }
    }

    @Override
    public void setLabel(int index, T label) {
        if (index != 0) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        } else {
            super.setLabel(index, label);
        }
    }
}
