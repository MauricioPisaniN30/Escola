package model;
import Sexo;

public class Aluno {
    
}
public class Aluno {
private int id;
private String nome;
private String matricula;
private Sexo sexo;	
private int idade;

public Aluno(int id,String nome,String matricula,Sexo sexo,int idade){
this.nome=nome;
this.matricula=matricula;
this.sexo=sexo;
this.idade=idade;
this.id=id;
}
public int getId() {
    return id;
}
public int getIdade() {
    return idade;
}
public String getNome() {
    return nome;
}
public String getMatricula() {
    return matricula;
}
public Sexo getSexo() {
    return sexo;
}
public void setNome(String nome) {
    this.nome = nome;
}
public void setSexo(Sexo sexo) {
    this.sexo = sexo;
}
public void setIdade(int idade) {
    this.idade = idade;
}
public void setMatricula(String matricula) {
    this.matricula = matricula;
}
@Override
public String toString() {
    // TODO Auto-generated method stub
    return super.toString();
}
}
