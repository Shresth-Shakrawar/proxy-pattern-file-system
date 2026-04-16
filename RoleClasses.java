import java.util.EnumSet;
import java.util.Set;

class Admin extends User {
    public Admin(String name) { super(name); }
    @Override
    public Set<Permission> getPermissions() { return EnumSet.allOf(Permission.class); }
}

class Editor extends User {
    public Editor(String name) { super(name); }
    @Override
    public Set<Permission> getPermissions() { 
        return EnumSet.of(Permission.READ, Permission.WRITE, Permission.LIST); 
    }
}

class Viewer extends User {
    public Viewer(String name) { super(name); }
    @Override
    public Set<Permission> getPermissions() { 
        return EnumSet.of(Permission.READ, Permission.LIST); 
    }
}