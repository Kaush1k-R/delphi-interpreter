package interpreter;

import java.util.*;

/**
 * Represents a Delphi interface declaration.
 * Stores the method signatures that any implementing class must provide.
 */
public class InterfaceDefinition {

    public static class MethodSignature {
        public final String name;
        public final boolean isFunction;
        public final String returnType;
        public MethodSignature(String name, boolean isFunction, String returnType) {
            this.name = name; this.isFunction = isFunction; this.returnType = returnType;
        }
    }

    private final String name;
    private final Map<String, MethodSignature> methods = new LinkedHashMap<>();

    public InterfaceDefinition(String name) { this.name = name; }

    public String getName() { return name; }

    public void addMethod(String methodName, boolean isFunction, String returnType) {
        methods.put(methodName.toLowerCase(), new MethodSignature(methodName, isFunction, returnType));
    }

    public Set<String> getMethodNames() { return methods.keySet(); }

    public MethodSignature getMethod(String name) { return methods.get(name.toLowerCase()); }

    /**
     * Validates that a class provides implementations for all methods in this interface.
     * Walks up the class hierarchy to check inherited methods too.
     */
    public void validate(ClassDefinition cd, Map<String, ClassDefinition> classRegistry) {
        for (String methodName : methods.keySet()) {
            if (!classImplementsMethod(cd, methodName, classRegistry)) {
                throw new RuntimeException(
                    "Class '" + cd.getName() + "' implements interface '" + name +
                    "' but is missing method '" + methodName + "'");
            }
        }
    }

    private boolean classImplementsMethod(ClassDefinition cd, String methodName,
                                           Map<String, ClassDefinition> classRegistry) {
        ClassDefinition current = cd;
        while (current != null) {
            if (current.hasOwnMethod(methodName)) return true;
            String parentName = current.getParentClassName();
            current = parentName != null ? classRegistry.get(parentName.toLowerCase()) : null;
        }
        return false;
    }
}
