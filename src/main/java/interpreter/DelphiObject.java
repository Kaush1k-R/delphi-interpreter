package interpreter;

import java.util.*;

/**
 * Runtime representation of a Delphi class instance.
 * Stores field values for the object's entire class hierarchy (own + inherited fields).
 */
public class DelphiObject {

    private final ClassDefinition classDef;
    private final Map<String, Object> fields = new HashMap<>();

    public DelphiObject(ClassDefinition classDef, Map<String, ClassDefinition> classRegistry) {
        this.classDef = classDef;
        // Walk up the inheritance chain and initialize ALL fields (parent first)
        List<ClassDefinition> chain = new ArrayList<>();
        ClassDefinition cur = classDef;
        while (cur != null) {
            chain.add(cur);
            cur = cur.hasParent() ? classRegistry.get(cur.getParentClassName().toLowerCase()) : null;
        }
        // Initialize from root down so child fields can override
        for (int i = chain.size() - 1; i >= 0; i--) {
            for (String fieldName : chain.get(i).getFieldNames()) {
                fields.put(fieldName.toLowerCase(), defaultValue(chain.get(i).getFieldType(fieldName)));
            }
        }
    }

    private Object defaultValue(String type) {
        if (type == null) return null;
        switch (type.toLowerCase()) {
            case "integer": return 0;
            case "boolean": return false;
            case "string":  return "";
            default:        return null;
        }
    }

    public Object getField(String name) {
        String key = name.toLowerCase();
        if (!fields.containsKey(key))
            throw new RuntimeException("Field '" + name + "' does not exist on '" + classDef.getName() + "'");
        return fields.get(key);
    }

    public void setField(String name, Object value) {
        String key = name.toLowerCase();
        if (!fields.containsKey(key))
            throw new RuntimeException("Field '" + name + "' does not exist on '" + classDef.getName() + "'");
        fields.put(key, value);
    }

    public boolean hasField(String name) {
        return fields.containsKey(name.toLowerCase());
    }

    public ClassDefinition getClassDef() { return classDef; }

    @Override
    public String toString() { return "[Object of " + classDef.getName() + "]"; }
}
