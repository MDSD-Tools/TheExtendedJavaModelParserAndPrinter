package tools.mdsd.jamopp.test;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMIResource;

import tools.mdsd.jamopp.model.java.containers.CompilationUnit;
import tools.mdsd.jamopp.model.java.containers.JavaRoot;
import tools.mdsd.jamopp.model.java.containers.Package;

/**
 * A utility class for storing models as XMI / JSON / Java files.
 */
public class OutputUtility {
	public final static String SUPPORTED_FILE_EXTENSION_JAVA = "java";
	public final static String SUPPORTED_FILE_EXTENSION_XMI = "xmi";
	public final static String SUPPORTED_FILE_EXTENSION_JSON = "json";

	/**
	 * Result of storing models on disk.
	 * 
	 * @param targetSet resulting ResourceSet, which contains the stored model Resources.
	 * @param sourceTargetMapping a mapping of the original Resources to the stored model Resources.
	 */
	public record TransferResult(ResourceSet targetSet, Map<Resource, Resource> sourceTargetMapping) {};
	
	/**
	 * Stores all Resources in a ResourceSet on disk.
	 * 
	 * @param sourceSet the ResourceSet, whose Resources are stored on disk.
	 * @param outputFolder directory, in which the models will be stored.
	 * @param fileExtension extension of the format, in which the models will be stored.
	 * @param includeAllResources if true, all available Resources are stored. If false, only models originating from Java files are stored.
	 * @return the resulting Resources and a mapping to the original Resources.
	 * @throws IOException if the models cannot be stored.
	 */
	public static TransferResult transferToOutput(ResourceSet sourceSet, String outputFolder, String fileExtension, boolean includeAllResources) throws IOException {
		return transferToOutput(new ArrayList<>(sourceSet.getResources()), outputFolder, fileExtension, includeAllResources);
	}
	
	/**
	 * Stores a list of Resources on disk.
	 * 
	 * @param sources the list of Resources to store.
	 * @param outputFolder directory, in which the models will be stored.
	 * @param fileExtension extension of the format, in which the models will be stored.
	 * @param includeAllResources if true, all available Resources are stored. If false, only models originating from Java files are stored.
	 * @return the resulting Resources and a mapping to the original Resources.
	 * @throws IOException if the models cannot be stored.
	 */
	public static TransferResult transferToOutput(List<Resource> sources, String outputFolder, String fileExtension, boolean includeAllResources) throws IOException {
		int emptyFileName = 0;
		
		ResourceSet targetSet = new ResourceSetImpl();
		HashMap<Resource, Resource> srcTrgMap = new HashMap<>();
		
		// Each source Resource is mapped to a target Resource.
		// The target Resource's URI is an absolute file URI with the prefix pointing to the outputFolder.
		// The path within the outputDirectory is determined by the source Resource, incorporating the package
		// path and file name (CompilationUnit: first classifier name, Package: package-info, Module: module-info).
		// The file extension is given by the parameter fileExtension. It also determines the type of the target Resource.
		for (Resource javaResource : sources) {
			if (javaResource.getContents().isEmpty()) {
				continue;
			}
			if (!includeAllResources && !javaResource.getURI().isFile()) {
				continue;
			}
			
			JavaRoot root = (JavaRoot) javaResource.getContents().get(0);
			String outputFileName = "ERROR";
			if (root instanceof CompilationUnit cu) {
				outputFileName = cu.getNamespacesAsString().replace(".", File.separator) + File.separator;
				if (cu.getClassifiers().size() > 0) {
					outputFileName += cu.getClassifiers().get(0).getName();
				} else {
					outputFileName += emptyFileName++;
				}
			} else if (root instanceof Package) {
				outputFileName = root.getNamespacesAsString()
						.replace(".", File.separator) + File.separator + "package-info";
				if (outputFileName.startsWith(File.separator)) {
					outputFileName = outputFileName.substring(1);
				}
			} else if (root instanceof tools.mdsd.jamopp.model.java.containers.Module) {
				outputFileName = root.getNamespacesAsString()
						.replace(".", File.separator) + File.separator + "module-info";
			} else {
				continue;
			}
			
			File outputFile = new File(outputFolder + File.separator + outputFileName);
			URI fileURI = URI.createFileURI(outputFile.getAbsolutePath()).appendFileExtension(fileExtension);	
			
			Resource targetResource = targetSet.createResource(fileURI);
			if (targetResource instanceof XMIResource xmiResource) {
				xmiResource.setEncoding(StandardCharsets.UTF_8.toString());
			}
			targetResource.getContents().addAll(javaResource.getContents());
			srcTrgMap.put(javaResource, targetResource);
		}
		
		for (Resource targetResource : new ArrayList<>(targetSet.getResources())) {
			targetResource.save(targetSet.getLoadOptions());
		}
		
		return new TransferResult(targetSet, srcTrgMap);
	}
}
