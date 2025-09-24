package r5a08.tp1;

public class UserGreating {
    public String formatGreeting(String nom) throws UserGreatingFailureException{
        if (nom == null || nom.isEmpty()) {
            throw new UserGreatingFailureException();
        }

        // Vérifier si la chaîne dépasse 10 caractères
        if (nom.length() > 10) {
            throw new UserGreatingFailureException();
        }

        // Vérifier si la chaîne contient des espaces ou des caractères spéciaux
        // Le regex "^[a-zA-Z0-9]+$" permet de n'autoriser que les lettres (majuscule et minuscule) et les chiffres
        if (!nom.matches("^[a-zA-Z0-9]+$")) {
            throw new UserGreatingFailureException();
        }
        return "Bonjour "+nom ;
    }
}
