package interpreter;

import java.util.HashMap;
import java.util.Map;

/**
 * A lexical scope that stores variable bindings.
 * Supports nested scopes via a parent reference (like a linked list of frames).
 */
public class Environment {

    private final Map<String, Object> vars = new HashMap<>();
    private final Environment parent;

    public Environment() {
        this.parent = null;
    }

    public Environment(Environment parent) {
        this.parent = parent;
    }

    /** Define a new variable in the current scope. */
    public void define(String name, Object value) {
        vars.put(name.toLowerCase(), value);
    }

    /** Get the value of a variable, searching parent scopes. */
    public Object get(String name) {
        String key = name.toLowerCase();
        if (vars.containsKey(key)) {
            return vars.get(key);
        }
        if (parent != null) {
            return parent.get(name);
        }
        throw new RuntimeException("Undefined variable: '" + name + "'");
    }

    /** Set the value of an existing variable, searching parent scopes. */
    public void set(String name, Object value) {
        String key = name.toLowerCase();
        if (vars.containsKey(key)) {
            vars.put(key, value);
            return;
        }
        if (parent != null) {
            parent.set(name, value);
            return;
        }
        throw new RuntimeException("Cannot assign to undefined variable: '" + name + "'");
    }

    /** Check if a variable is defined anywhere in the scope chain. */
    public boolean isDefined(String name) {
        String key = name.toLowerCase();
        if (vars.containsKey(key)) return true;
        if (parent != null) return parent.isDefined(name);
        return false;
    }

    /** Force-define in current scope even if already defined (for re-assignment). */
    public void forceDefine(String name, Object value) {
        vars.put(name.toLowerCase(), value);
    }

    public Environment getParent() { return parent; }
}
