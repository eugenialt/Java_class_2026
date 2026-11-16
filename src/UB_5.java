String createPassword(){
    while (true){
        String nichtBestaetigtesPasswort = IO.readln("? Passwort eingeben (STOP für Abbruch):");
        if (nichtBestaetigtesPasswort.equals("STOP")){
            return "";
        }else if (nichtBestaetigtesPasswort.equals("")){
            continue;
        }

        String bestaetigtesPasswort = IO.readln("? Passwort wiederholen:");
        if (nichtBestaetigtesPasswort.equals(bestaetigtesPasswort)){
            IO.println("Ident!");
            return nichtBestaetigtesPasswort;
        } else{
            IO.println(nichtBestaetigtesPasswort + " != " + bestaetigtesPasswort );
            IO.println("Neuer Versuch");
        }
    }
}

boolean minLength(String pwd, int min) {
    return pwd.length() >= min;
}

boolean containsDigit(String pwd){
    for(int i = 0; pwd.length() > i; i++){
        if (Character.isDigit(pwd.charAt(i))){
            return true;
        }
    }
    return false;
}

boolean minDigits(String pwd, int amount) {
    int count  = 0;
    for(int i = 0; i < pwd.length(); i++ ){
        if (Character.isDigit(pwd.charAt(i))){
            count +=1;
        }
    }
    return count >= amount;
}

boolean minUppercaseLetters(String pwd, int amount) {
    int count = 0;
    for(int i = 0; i< pwd.length(); i++){
        char aktuellesSymbol = pwd.charAt(i);
        if (aktuellesSymbol >= 'A' && aktuellesSymbol <= 'Z') {
            count += 1;
        }
    }
    return count>= amount;
}

int calculateCharacterSum(String pwd){
    int sum = 0;
    for(int i = 0; i < pwd.length(); i++){
        sum += pwd.charAt(i);
    }
    return sum;
}

boolean minSpecial(String pwd, int amount){
    String spezialString = "!?#%&'()*+,-./@";
    int sum = 0;
    for(int i = 0; i < pwd.length(); i++){
        if(spezialString.indexOf(pwd.charAt(i)) != -1){
            sum += 1;
        }
    }
    return sum >= amount;
}

int calculatePasswordScore(String pwd) {
    if (!minLength(pwd, 10) || !containsDigit(pwd)) {
        return 0;
    }
    int score = 0;
    if (minDigits(pwd, 3)) {
        score += 2;
    }
    if (minUppercaseLetters(pwd, 2)) {
        score += 1;
    }
    if (calculateCharacterSum(pwd) >= 600) {
        score += 1;
    }
    if (minSpecial(pwd, 2)) {
        score += 3;
    }
    return score;
}

void main() {
    String password = createPassword();
    if (password.equals("")) {
        IO.println("Eingabe abgebrochen!");
    } else {
        if (!minLength(password, 10)){
            IO.println("Zu kurz!");
        }
        if (!containsDigit(password)){
            IO.println("Ziffer in Passwort fehlt!");
        }
        int score = calculatePasswordScore(password);

        if (score == 0){
            IO.println("Sehr schwaches Passwort!");
        } else if (score >0 && score<= 2){
            IO.println("Schwaches Passwort!");
        } else if (score > 2 && score <= 4){
            IO.println("Mittelstarkes Passwort!");
        } else if (score == 5){
            IO.println("Starkes Passwort!");
        }else if (score >= 6){
            IO.println("Sehr starkes Passwort!");
        }
        IO.println("Passwortbewertung: " + score);
    }
}




/*В Java нет строкового метода .isdigit() (как, например, в Python), но есть статический метод Character.isDigit(), который проверяет один символ
* Что возвращает:• true — если символ является цифрой.
• false — во всех остальных случаях (буквы, пробелы, знаки препинания и т.д.).*/