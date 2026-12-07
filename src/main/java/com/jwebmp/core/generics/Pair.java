/*
 * Copyright (C) 2017 GedMarc
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>.
 */
package com.jwebmp.core.generics;

import com.jwebmp.core.base.html.interfaces.*;

import java.util.*;

/**
 * Denotes a pair of anything. Left side master right side is slave
 *
 * @param <L>
 * 		Left Side Type
 * @param <R>
 * 		Right Side Type
 *
 * @author MMagon
 */
public class Pair<L, R> implements NamedPair<L, R>, Comparable<Pair>, Comparator<Pair> {

    private static boolean leftOnly = true;
    /**
     * The left side
     */
    protected L left;
    /**
     * The right side
     */
    protected R right;

    public Pair() {}

    /**
     * Constructs a new pair
     *
     * @param left
     * @param right
     */
    public Pair(L left, R right) {
        this.left = left;
        this.right = right;
    }

    /**
     * Returns the current value of the static left-only flag shared by all pairs.
     *
     * @return {@code true} when the flag is enabled, its initial value
     */
    public static boolean isLeftOnly() {
        return leftOnly;
    }

    /**
     * Updates the static left-only flag shared by all pairs.
     *
     * @param leftOnly {@code true} to enable the flag or {@code false} to clear it
     */
    public static void setLeftOnly(boolean leftOnly) {
        Pair.leftOnly = leftOnly;
    }

    @Override
    public int compare(Pair o1, Pair o2) {
        return o1.left.toString().compareTo(o2.left.toString());
    }

    @Override
    public int compareTo(Pair o) {
        if (o == null) {
            return -1;
        }
        return left.toString().compareTo(o.left.toString());
    }

    @Override
    public int hashCode() {
        return left.hashCode() ^ right.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (!(o instanceof Pair)) {
            return false;
        }
        Pair pairo = (Pair) o;
        return left.equals(pairo.getLeft()) && right.equals(pairo.getRight());
    }

    /**
     * Returns the first stored value.
     *
     * @return the left value, or {@code null} if unset
     */
    @Override
    public L getLeft() {
        return left;
    }

    /**
     * Replaces the first stored value by reference.
     *
     * @param left the new left value, or {@code null} to clear it
     */
    public void setLeft(L left) {
        this.left = left;
    }

    /**
     * Returns the second stored value.
     *
     * @return the right value, or {@code null} if unset
     */
    @Override
    public R getRight() {
        return right;
    }

    /**
     * Replaces the second stored value by reference.
     *
     * @param right the new right value, or {@code null} to clear it
     */
    public void setRight(R right) {
        this.right = right;
    }
}
