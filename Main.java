
class Permissions {

    static int grant(int current, int flag) {
        return current | flag;
    }
    static int revoke(int current, int flag) {
        return current & ~flag;
    }

    static boolean has(int current, int flag) {
        return (current & flag) != 0;
    }

    static int toggle(int current, int flag) {
        return current ^ flag;
    }

    static String describe(int current) {
        String result = "";

        if (has(current, 1))
            result += "ENTER|";

        if (has(current, 2))
            result += "LOCK|";

        if (has(current, 4))
            result += "GUEST|";

        if (has(current, 8))
            result += "FREEZE|";

        if (result.equals(""))
            return "NONE";

        return result.substring(0, result.length() - 1);
    }
}

public class Main {
    public static void main(String[] args) {

        int permission = 0;

        permission = Permissions.grant(permission, 1);
        permission = Permissions.grant(permission, 4);
        System.out.println("After Grant: " +
                Permissions.describe(permission));

        permission = Permissions.toggle(permission, 2);
        System.out.println("After Toggle: " +
                Permissions.describe(permission));

        permission = Permissions.revoke(permission, 1);
        System.out.println("After Revoke: " +
                Permissions.describe(permission));
    }
}
