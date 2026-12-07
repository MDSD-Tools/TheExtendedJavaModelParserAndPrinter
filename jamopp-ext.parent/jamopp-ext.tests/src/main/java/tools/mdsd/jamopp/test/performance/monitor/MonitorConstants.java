/*******************************************************************************
 * Copyright (c) 2026
 * Modelling for Continuous Software Engineering (MCSE) group,
 *     Institute of Information Security and Dependability (KASTEL),
 *     Karlsruhe Institute of Technology (KIT).
 * 
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 * 
 * Contributors:
 *   Martin Armbruster (MCSE)
 *      - Initial implementation
 ******************************************************************************/

package tools.mdsd.jamopp.test.performance.monitor;

/**
 * Constants for the memory monitoring.
 */
public final class MonitorConstants {
    /**
     * Prefix for a line, in which the time stamp for a publish of measurements is stored.
     */
    public static final String PUBLISHED_TIME_LINE_PREFIX = "=Pub: ";
    /**
     * Key for meters that measure a part of the used JVM memory.
     */
    public static final String JVM_METER_USED_MEMORY = "jvm.memory.used";
    /**
     * Key for the {@link JVM_METER_USED_MEMORY}'s area tag, which stores which part of the JVM memory is measured.
     */
    public static final String JVM_METER_TAG_KEY_AREA = "area";
    /**
     * Possible value for the {@link JVM_METER_TAG_KEY_AREA}, which signals that the heap memory was measured.
     */
    public static final String JVM_METER_TAG_VALUE_HEAP = "heap";

    private MonitorConstants() {}
}
