package una.project1.services;

import una.project1.model.User;
import una.project1.utils.DBManager;
import static una.project1.utils.Hash.*;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class UserService {

    private static String table = "usuarios";

    private static final List<String> censured = List.of("senha");

    private static List<String> filltable = List.of("nome", "sobrenome", "email", "senha", "cargo", "id_equipe");

    //Methods
    public static List<String> getFilltable(){return filltable;}

    private static List<String> getValues(User data, String... callbacks)  {
        List<String> rs = new ArrayList<>();
        String callback = callbacks.length == 0 ? "value" : "field";
        try{
            for(Field f : data.getClass().getDeclaredFields()){
                f.setAccessible(true);
                String fieldName = f.getName();
                Object fieldValue = f.get(data);

                if(fieldValue != null && filltable.contains(f.getName())){
                    fieldValue = censured.contains(fieldName) ? HashSHA(fieldValue.toString()) : fieldValue.toString();
                    String prefix = callback == "value" ? "'%s'" : "%s";
                    String value = (String) (callback == "value" ? fieldValue : fieldName);
                    rs.add(prefix.formatted(value));
                }
            }
        }catch (Exception e){
            System.out.println("\n Error %s".formatted(e.getMessage()));
        }
        return rs;
    }

    //CRUD
    public static boolean create(User data){
        try{

            String placeholders = String.join(",",filltable);
            String values = String.join(",", getValues(data));

            String SQL = "INSERT INTO %s(%s) VALUES (%s)".formatted(
                    table, placeholders, values
            );

            Connection conn = DBManager.getConnect();
            PreparedStatement ps = conn.prepareStatement(SQL);

            return ps.executeUpdate() > 0;

        }catch (Exception e){
            System.out.println("\n[UserService Error]: %s".formatted(e.getMessage()));
        }

        return false;
    }

    public static boolean update(User data, Object id){
        try{
            List<?> Values = getValues(data);
            List<?> Fields = getValues(data, "fields");

            String placeholders =
                    IntStream.range(0, Fields.size())
                    .mapToObj(i -> Fields.get(i) + "= " + Values.get(i) )
                    .collect(Collectors.joining(", "));

            String SQL = "UPDATE %s set %s WHERE id=?".formatted(
                    table, placeholders
            );

            Connection conn = DBManager.getConnect();
            PreparedStatement ps = conn.prepareStatement(SQL);
            ps.setObject(1, id);

            return ps.executeUpdate() > 0;

        }catch (Exception e){
            System.out.println("\n[UserService Error]: %s".formatted(e.getMessage()));
        }

        return false;
    }

    public static User read(Object value, String... keys){
        User data = null;
        String key = keys.length == 0 ? "id" : keys[0];
        String placeholders = String.join(",", filltable);

        String SQL = "SELECT * FROM %s WHERE %s=?".formatted(
              table, key
        );

        try{
            Connection conn = DBManager.getConnect();
            PreparedStatement ps = conn.prepareStatement(SQL);
            ps.setObject(1, value);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                data = new User(
                        rs.getString("nome"),
                        rs.getString("sobrenome"),
                        rs.getString("email"),
                        rs.getString("senha"),
                        rs.getInt("cargo"),
                        rs.getInt("id_equipe"),
                        rs.getInt("id")
                );
            }

        } catch (Exception e) {
            System.out.println("\n[UserService Error]: %s".formatted(e.getMessage()));
        }

        return data;
    }

    public static void delete(Object value, String... keys){

        String key = keys.length == 0 ? "id" : keys[0];
        String SQL = "DELETE FROM %s WHERE %s = ?".formatted(
                table, key
        );

        try{

            Connection conn = DBManager.getConnect();
            PreparedStatement ps = conn.prepareStatement(SQL);
            ps.setObject(1, value);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
