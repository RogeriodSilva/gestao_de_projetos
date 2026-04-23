package una.project1.utils;

import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;

public class oldValidate {

    protected Map<String, String> response;

    //

    public void required(String input, Object value){
        if(value.toString().length() == 0){
            System.out.println("%s campo obrigatório".formatted(input));
//            this.response.put(input, "%s campo obrigatório.".formatted(input));
        }
    }

    public void unique(String input, Object value, String tableName){
        try{
            String SQL = "SELECT COUNT(id) as total FROM %s WHERE %s = '%s'".formatted(
                    tableName, input, value
            );
            Connection conn = DBManager.getConnect();

            PreparedStatement ps = conn.prepareStatement(SQL);
            ResultSet rs = ps.executeQuery();

            if(rs.next() && rs.getInt("total") > 0){
                System.out.println("%s já cadastrado.".formatted(input));
//                this.response.put(input, "%s já cadastrado.".formatted(input));
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

    }

    public void email(String input, Object value){
        if(!((String) value).contains("@")){
            System.out.println("email inválido.");
//            this.response.put(input, "email inválido.");
        }
    }

    //

    public static Map<String, String> validate(Map<String, String>validates, Map<String, Object>values){

        oldValidate val = new oldValidate();

        validates.forEach((input, rules) -> {
            for(String rule : rules.split("\\|")){

                Object value = values.get(input);
                Object other = (rule.equals("confirm")) ? values.get("%s_confirm".formatted(input)) : null;

                if(rule.contains(":")){
                    String[] temp = rule.split(":");
                    rule = temp[0];
                    other = temp[1];
                }

                try{
                    for(Method validator : val.getClass().getMethods()){
                        if(validator.getName().equals(rule)){
                            validator.setAccessible(true);

                            if(validator.getParameterCount() == 3){
                                validator.invoke(val, input, value, other);
                                continue;
                            }
                            validator.invoke(val, input, value);
                        }
                    }

                } catch (Exception e) {
                    throw new RuntimeException();
                }

            }
        });

        return val.response;
    }

}
