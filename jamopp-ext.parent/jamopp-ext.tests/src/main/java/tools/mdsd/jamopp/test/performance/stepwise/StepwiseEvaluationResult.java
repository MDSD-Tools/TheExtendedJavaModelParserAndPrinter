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
 * Data structure for the results of a step-wise performance test.
 */
public class StepwiseEvaluationResult {
	private String name;
	private List<EvaluationStepResult> steps = new ArrayList<>();
	private long parsingTime;

	/**
	 * @return name, which identifies the executed performance test.
	 */
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	/**
	 * @return list of results for each single step.
	 */
	public List<EvaluationStepResult> getSteps() {
		return steps;
	}
	
	public void addStep(EvaluationStepResult step) {
		this.steps.add(step);
	}

	/**
	 * @return time in milliseconds for parsing the Java code into a model, on which the performance test executes.
	 */
	public long getParsingTime() {
		return parsingTime;
	}

	public void setParsingTime(long parsingTime) {
		this.parsingTime = parsingTime;
	}
}
