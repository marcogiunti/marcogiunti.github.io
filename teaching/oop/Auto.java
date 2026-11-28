/*Auto.java*/
import java.util.*;

public abstract class Auto {

  private String codigo;/** Codigo do veiculo           */
  protected int combustivel;/** 0 = gasolina, 1 = gasoleo   */
  protected static int cont;/** numero autos instanciadas   */

  /** Muda uma ou mais caracteristicas   
        Se preferido @param pode ser de tipo ArrayList */
  protected abstract void mudaConf(int[] a);

  /** Imprime no stdout todas as caracteristicas de um Auto  */
  protected abstract void imprConf();

  /** Imprime no stdout o numero de autos instanciadas*/
  public static void imprCont() {
    System.out.println("Autos: " + cont);
  }
}
