import java.util.Scanner;

// Interface defining the access control contract
interface AccessControl {
    String getRole();
    int getAccessLevel();
    boolean canAccess(int requiredLevel);
}

// Developer role with access level 1
class Developer implements AccessControl {
    @Override
    public String getRole() {
        return "Developer";
    }

    @Override
    public int getAccessLevel() {
        return 1;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return getAccessLevel() >= requiredLevel;
    }
}

// Manager role with access level 2
class Manager implements AccessControl {
    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public int getAccessLevel() {
        return 2;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return getAccessLevel() >= requiredLevel;
    }
}

// Administrator role with access level 3
class Administrator implements AccessControl {
    @Override
    public String getRole() {
        return "Administrator";
    }

    @Override
    public int getAccessLevel() {
        return 3;
    }

    @Override
    public boolean canAccess(int requiredLevel) {
        return getAccessLevel() >= requiredLevel;
    }
}

public class Q7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int roleType = scanner.nextInt();
        int requiredLevel = scanner.nextInt();

        // Interface reference used for runtime polymorphism
        AccessControl accessControl;

        if (roleType == 1) {
            accessControl = new Developer();
        } else if (roleType == 2) {
            accessControl = new Manager();
        } else if (roleType == 3) {
            accessControl = new Administrator();
        } else {
            System.out.println("Invalid role type.");
            scanner.close();
            return;
        }

        System.out.println("Role: " + accessControl.getRole());
        System.out.println("Access Level: " + accessControl.getAccessLevel());
        System.out.println("Can Access: " + accessControl.canAccess(requiredLevel));

        scanner.close();
    }
}
