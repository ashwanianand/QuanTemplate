/*
 * MultiLabel
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/16/24.
 */

package com.energygamessolver.games;

import java.util.ArrayList;

public class MultiLabel {
    private final ArrayList<Integer> labels;


    public MultiLabel() {
        labels = new ArrayList<>();
    }

    public MultiLabel(ArrayList<Integer> labels) {
        this.labels = new ArrayList<>(labels);
    }

    public void addLabel(Integer label){
        labels.add(label);
    }

    public void changeLabel(Integer index, Integer label){
        try {
            labels.set(index, label);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Index out of bounds");
        }
    }

    public Integer getLabel(Integer index){
        try {
            return labels.get(index);
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }

    public Integer size(){
        return labels.size();
    }

    @Override
    public String toString() {
        // return string with : between every element of the arraylist
        StringBuilder sb = new StringBuilder();
        for (Integer label : labels) {
            sb.append(label).append(":");
        }
        return sb.toString();
    }
}
