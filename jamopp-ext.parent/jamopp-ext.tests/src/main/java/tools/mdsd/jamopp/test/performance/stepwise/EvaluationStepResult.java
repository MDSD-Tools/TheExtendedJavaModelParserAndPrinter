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

import java.util.ArrayList;
import java.util.List;

/**
 * Data structure for the results of a single step in a step-wise performance test.
 */
public class EvaluationStepResult {
	private int step;
	private long timeResolution;
	private long timeModelSaving;
	private long totalProxies;
	private List<EvaluationStepFileChange> changedFiles = new ArrayList<>();

	/**
	 * @return Number of this step.
	 */
	public int getStep() {
		return step;
	}
	
	public void setStep(int step) {
		this.step = step;
	}
	
	/**
	 * @return time in milliseconds for the resolution in this step.
	 */
	public long getTimeResolution() {
		return timeResolution;
	}
	
	public void setTimeResolution(long totalDuration) {
		this.timeResolution = totalDuration;
	}

	/**
	 * @return time in milliseconds for saving the models on disk.
	 */
	public long getTimeModelSaving() {
		return timeModelSaving;
	}

	public void setTimeModelSaving(long timeModelSaving) {
		this.timeModelSaving = timeModelSaving;
	}
	
	/**
	 * @return number of all proxy elements after this resolution step.
	 */
	public long getTotalProxies() {
		return totalProxies;
	}
	
	public void setTotalProxies(long totalProxies) {
		this.totalProxies = totalProxies;
	}
	
	/**
	 * @return list of files that have changes in this step.
	 */
	public List<EvaluationStepFileChange> getChangedFiles() {
		return changedFiles;
	}
	
	public void addChangedFiles(EvaluationStepFileChange changedFile) {
		this.changedFiles.add(changedFile);
	}
}
