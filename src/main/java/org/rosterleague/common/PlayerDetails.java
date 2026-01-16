/*
 * Copyright (c), Eclipse Foundation, Inc. and its licensors.
 *
 * All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Distribution License v1.0, which is available at
 * https://www.eclipse.org/org/documents/edl-v10.php
 *
 * SPDX-License-Identifier: BSD-3-Clause
 */
package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;
import java.util.Set;

public class PlayerDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = -5352446961599198526L;

    private final String id;
    private final String name;
    private final String position;
    private final double salary;
    private Set<String> countries;

    public PlayerDetails(String id, String name, String position,
            double salary, Set<String> countries) {

        this.id = id;
        this.name = name;
        this.position = position;
        this.salary = salary;
        this.countries = countries;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public Set<String> getCountries() {
        return countries;
    }

    public void setCountries(Set<String> countries) {
        this.countries = countries;
    }

    @Override
    public String toString() {
        String mainString = id + " " + name + " " + position + " " + salary + " Countries: " ;
        String countriesString = String.join(", ", countries);
        return mainString + countriesString;
    }

}
