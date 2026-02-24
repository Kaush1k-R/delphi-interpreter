package interpreter;

import java.util.*;
import interpreter.DelphiParser;

/**
 * Metadata for a Delphi class: fields, methods, constructors, destructors.
 * Also tracks parent class (inheritance) and implemented interfaces.
 */
public class ClassDefinition {

    public enum Visibility { PUBLIC, PROTECTED, PRIVATE }

    public static class FieldInfo {
        public final String type;
        public final Visibility visibility;
        public FieldInfo(String type, Visibility visibility) {
            this.type = type; this.visibility = visibility;
        }
    }

    public static class MethodInfo {
        public final DelphiParser.MethodImplementationContext ctx;
        public final Visibility visibility;
        public final boolean isFunction;
        public final String returnType;
        public MethodInfo(DelphiParser.MethodImplementationContext ctx,
                          Visibility vis, boolean isFunc, String ret) {
            this.ctx = ctx; this.visibility = vis;
            this.isFunction = isFunc; this.returnType = ret;
        }
    }

    private final String name;
    private String parentClassName = null;
    private final List<String> implementedInterfaces = new ArrayList<>();
    private final Map<String, FieldInfo>  fields  = new LinkedHashMap<>();
    private final Map<String, MethodInfo> methods = new LinkedHashMap<>();
    private DelphiParser.MethodBodyContext constructorBody;
    private DelphiParser.FormalParameterListContext constructorParams;
    private DelphiParser.MethodBodyContext destructorBody;

    public ClassDefinition(String name) { this.name = name; }

    public String getName() { return name; }

    // ---- Inheritance ----
    public void setParentClassName(String p) { this.parentClassName = p; }
    public String getParentClassName()        { return parentClassName; }
    public boolean hasParent()                { return parentClassName != null; }

    // ---- Interfaces ----
    public void addImplementedInterface(String iface) { implementedInterfaces.add(iface); }
    public List<String> getImplementedInterfaces()    { return Collections.unmodifiableList(implementedInterfaces); }

    // ---- Fields ----
    public void addField(String name, String type, Visibility vis) {
        fields.put(name.toLowerCase(), new FieldInfo(type, vis));
    }
    public Set<String> getFieldNames()         { return fields.keySet(); }
    public String getFieldType(String name)    { FieldInfo fi = fields.get(name.toLowerCase()); return fi != null ? fi.type : null; }
    public Visibility getFieldVisibility(String name) { FieldInfo fi = fields.get(name.toLowerCase()); return fi != null ? fi.visibility : null; }
    public boolean hasField(String name)       { return fields.containsKey(name.toLowerCase()); }

    // ---- Methods ----
    public void addMethod(String name, DelphiParser.MethodImplementationContext ctx,
                          Visibility vis, boolean isFunc, String retType) {
        methods.put(name.toLowerCase(), new MethodInfo(ctx, vis, isFunc, retType));
    }
    public MethodInfo getOwnMethod(String name)  { return methods.get(name.toLowerCase()); }
    public boolean hasOwnMethod(String name)     { return methods.containsKey(name.toLowerCase()); }

    // ---- Constructor ----
    public void setConstructorWithParams(DelphiParser.MethodBodyContext body,
                                         DelphiParser.FormalParameterListContext params) {
        this.constructorBody = body; this.constructorParams = params;
    }
    public void setConstructor(String name, DelphiParser.MethodBodyContext body) { this.constructorBody = body; }
    public DelphiParser.MethodBodyContext getConstructorBody()                    { return constructorBody; }
    public DelphiParser.FormalParameterListContext getConstructorParams(String n) { return constructorParams; }

    // ---- Destructor ----
    public void setDestructor(String name, DelphiParser.MethodBodyContext body) { this.destructorBody = body; }
    public DelphiParser.MethodBodyContext getDestructorBody()                   { return destructorBody; }
}
