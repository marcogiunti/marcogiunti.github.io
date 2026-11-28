import java.util.*;

public class Armazem {

  private ArrayList<Produto> store;

  public Armazem() {
    store = new ArrayList<Produto>();
  }

  public void addProduto(Produto p) {
    store.add(p);
  }

  public void remProduto(Produto p) {
    store.remove(p);
  }

  public void desconto(double d) {
    for (Produto p : store) p.reduzirPreco(d);
  }

  public void printStore() {
    if (store.isEmpty()) System.out.println(
      " Armazem vazio "
    ); else for (Produto p : store) System.out.println(
      " Produto: " + p.getNome() + ";  preco: " + p.getPreco()
    );
  }
}
