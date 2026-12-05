/*******************************************************************************
 * Copyright (c) 2023-2026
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

package tools.mdsd.jamopp.test.performance.stepwise;

/**
 * Data structure for a changed model file in a single step of the step-wise performance test.
 */
public class EvaluationStepFileChange {
	private String path;
	private long newSize;

	/**
	 * @return Path of the file.
	 */
	public String getPath() {
		return path;
	}
	
	public void setPath(String path) {
		this.path = path;
	}
	
	/**
	 * @return new size of the file.
	 */
	public long getNewSize() {
		return newSize;
	}
	
	public void setNewSize(long newSize) {
		this.newSize = newSize;
	}
}
