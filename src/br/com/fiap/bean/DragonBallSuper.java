package br.com.fiap.bean;

public class DragonBallSuper {
    private String nome;
    private Integer KI;
    private Integer Tecnicas;
    private Integer Velocidade;
    private Integer Transformacoes;
    public DragonBallSuper() {
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public Integer getKI() {
        return KI;
    }
    public void setKI(Integer KI) {
        this.KI = KI;
    }
    public Integer getTecnicas() {
        return Tecnicas;
    }
    public void setTecnicas(Integer tecnicas) {
        Tecnicas = tecnicas;
    }
    public Integer getVelocidade() {
        return Velocidade;
    }
    public void setVelocidade(Integer velocidade) {
        Velocidade = velocidade;
    }
    public Integer getTransformacoes() {
        return Transformacoes;
    }
    public void setTransformacoes(Integer transformacoes) {
        Transformacoes = transformacoes;
    }
}
