package una.project1.model;

import una.project1.services.UserService;

import javax.swing.plaf.synth.SynthTextAreaUI;
import java.lang.reflect.Field;

public class User {

    private Object id;
    private String nome;
    private String sobrenome;
    private String email;
    private String senha;

//    private Equipe equipe;

    private int cargo = 1;
    private Object id_equipe;

    public User(){}

    public User(String nome, String sobrenome, String email, String senha, int cargo, int id_equipe, Object... id){
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.email = email;
        this.senha = senha;
        this.cargo = cargo;
        this.id_equipe = id_equipe;

        this.id = id.length > 0 ? id[0] : null;
    }

    public String cargo(){
        enum Cargos {
            Colaborador,
            Gerente,
            Administrador
        }

        return Cargos.values()[this.cargo].toString();
    }

    public void set(String column, Object value){
        if(UserService.getFilltable().contains(column)){
            try {
                Field f = this.getClass().getDeclaredField(column);
                f.setAccessible(true);
                f.set(this, value);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public Object get(String column){
        try{
            Field f = this.getClass().getDeclaredField(column);
            return f.get(this);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void list(){
        try{
            for(Field f : this.getClass().getDeclaredFields()){
                System.out.println("%s = %s".formatted(f.getName(), f.get(this)));
            }
        }catch (Exception e){}
    }

}
