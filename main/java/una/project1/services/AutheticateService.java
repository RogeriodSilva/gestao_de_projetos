package una.project1.services;

import una.project1.model.User;

import static una.project1.utils.Hash.*;

public class AutheticateService {

    private static User auth;

    public static boolean auth(String email, String senha){
        User data = UserService.read(email, "email");

        if(data != null && data.get("senha").equals(HashSHA(senha))){
            AutheticateService.auth = data;
            return true;
        }

        return false;
    }

    public static User user(){
        return AutheticateService.auth;
    }

}
