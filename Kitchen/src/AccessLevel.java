
public enum AccessLevel {
    ADMIN(10),
    USER(1);
    
    private int PermissionLevel ;
    AccessLevel(int PermissionLevel){
        this.PermissionLevel = PermissionLevel;
    }
}
