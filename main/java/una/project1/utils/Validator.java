package una.project1.utils;

import java.util.Map;

public class Validator {

    private Map<String, String> errorMessage;

    //

    private void required(String input, String value){}

    //

    public static Map<String, String> validate(Map<String, String> validates, Map<String, Object> values){

        Validator val = new Validator();

        validates.forEach((input, rules) ->{
            for(String rule : rules.split("\\|")){

                Object value = values.get(input);
                Object other = (rule.equals("confirm")) ? values.get("%s_confirm".formatted(input)) : null;

            }
        });



        return  val.errorMessage;

    }

}
