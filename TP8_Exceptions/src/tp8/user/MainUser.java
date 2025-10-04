package tp8.user;

import tp8.util.LoggerUtil;

public class MainUser {
    public static void main(String[] args) {
        User[] users = {
            new User("Fatima", 25),   // valide
            new User("", 30),         // nom vide → invalide
            new User("Omar", 15)      // âge < 18 → invalide
        };

        for (User u : users) {
            try {
                u.validate();
                System.out.println("Utilisateur validé : " + u);
            } 
            catch (InvalidUserException e) {
                System.err.println("Validation échouée : " + e.getMessage());
                LoggerUtil.logError("Erreur de validation", e);
            }
        }
    }
}
