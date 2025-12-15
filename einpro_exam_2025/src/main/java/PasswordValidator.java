public class PasswordValidator {

    public static boolean validate(String password) {
        //2PT
        if (password == null) {
            throw new IllegalArgumentException("Password ist null");
        }
        //2PT
        if (password.length() < 8) {
            throw new SecurityException("Password hat nicht die erforderliche Länge");
        }


        boolean hasUppercase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;


        //2P=T
        for (char c : password.toCharArray()) {
            //2PT
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            }
            //2PT
            else if (Character.isDigit(c)) {
                hasDigit = true;
            }
            //2PT
            else if ("!?#$".indexOf(c) >= 0) {
                hasSpecial = true;
            }
        }
        //2PT
        if (!hasUppercase || !hasDigit || !hasSpecial) {
            throw new SecurityException("Password hat nicht die erforderlichen Zeichen");
        }

        return true;
    }
}
