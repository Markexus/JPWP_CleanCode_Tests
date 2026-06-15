// Zadanie 1
// Zrefaktoryzuj kod tak, aby LoginService nie odpowiadał za wszystko naraz.
// Wydziel osobne klasy, np. EmailValidator, UserRepository,
// PasswordVerifier, SessionService oraz LoginLogger.

public class LoginService {
    public boolean login(String email, String password) {
        if (email == null || !email.contains("@")) {
            System.out.println("Niepoprawny email");
            return false;
        }

        Database db = new Database("jdbc:mysql://localhost/app");
        User user = db.findUserByEmail(email);

        if (user == null) {
            System.out.println("Nie znaleziono użytkownika");
            return false;
        }

        if (!PasswordUtils.verify(password, user.getPasswordHash())) {
            System.out.println("Błędne hasło");
            return false;
        }

        SessionManager.createSession(user);

        System.out.println("Użytkownik zalogowany: " + user.getEmail());

        return true;
    }
}