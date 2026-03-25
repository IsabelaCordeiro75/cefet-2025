class Produto {
    private String nome;
    private int id;
    private double preço;
    public Produto(String nome, int id, double preço){
        this.nome=nome;
        this.id=id;
        this.preço=preço;
    }
    public String getNome(){
        return nome;
    }
    public int getId(){
        return id;
    }
    public double getPreço(){
        return preço;
    }
}

class ProdutoView{
    public void mostrar(String nome, int id, double preço){
        System.out.println("O produto "+nome+" tem o id "+id+" com o preço "+preço);
    }
}

class ProdutoController{
    private Produto model;
    private ProdutoView view;
    public ProdutoController(Produto model, ProdutoView view){
        this.model=model;
        this.view=view;
    }
    public void atualizarView(){
        view.mostrar(model.getNome(), model.getId(), model.getPreço());
    }
}

class ProdutoDAO{
    public void salvar(Produto produto){
        System.out.printf("Salvando "+produto.getNome(), produto.getId(), produto.getPreço()+" no banco...");
    }
}