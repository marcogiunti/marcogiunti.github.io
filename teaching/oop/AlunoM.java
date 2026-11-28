/** Ficheiro: AlunoM.java */
public class AlunoM {

  private String code;
  protected int[] nota;

  public AlunoM(String code, int[] uc) {
    this.code = code;
    this.nota = new int[uc.length];
    for (int i = 0; i < this.nota.length; i++) this.nota[i] = uc[i];
    this.printConf("Init: ");
    this.checkValidity();
  }

  public void setNota(int nota, int ucSelect) {
    if (ucSelect < this.nota.length) this.nota[ucSelect] = nota;
    this.printConf("Set nota: ");
    this.checkValidity();
  }

  public void minMax(int[] minMax) {
    minMax[0] = this.nota[0];
    minMax[1] = this.nota[0];
    for (int i = 0; i < this.nota.length; i++) {
      if ((this.nota[i] < minMax[0]) && (this.nota[i] != 0)) minMax[0] =
        this.nota[i];
      if (this.nota[i] > minMax[1]) minMax[1] = this.nota[i];
    }
  }

  public float media() {
    return average(null);
  }

  public float average(int[] a) {
    int sum = 0, valid = 0;
    int[] dest;

    if (a == null) {
      dest = this.nota;
    } else {
      dest = new int[this.nota.length + a.length];
      System.out.println(a[0]);
      catArray(this.nota, a, dest);
    }

    for (int i = 0; i < dest.length; i++) if (dest[i] != 0) {
      sum += dest[i];
      valid++;
    }
    return (float) sum / valid;
  }

  protected int checkValidity() {
    int invalid = 0, nonZero = 0;
    for (int i = 0; i < this.nota.length; i++) if (
      (this.nota[i] != 0) && (this.nota[i] < 10) || (this.nota[i] > 20)
    ) {
      this.nota[i] = 0;
      invalid++;
    } else {
      if (this.nota[i] != 0) nonZero++;
    }
    System.out.println("Validity check: " + invalid + " notas invalidas");
    if (invalid != 0) {
      this.printConf("New configuration: ");
    }
    return nonZero;
  }

  protected void printNotas(String s) {
    this.printConf(s);
  }

  protected void printConf(String s) {
    System.out.print(s + " Aluno " + this.code + ": Notas: ");
    for (int i = 0; i < this.nota.length; i++) System.out.print(
      "UC" + i + ": " + this.nota[i] + " "
    );
    System.out.println();
  }

  private void catArray(int[] a, int[] b, int[] dest) {
    if (a == null) {
      dest = b;
      return;
    }
    if (b == null) {
      dest = a;
      return;
    }
    int i;
    for (i = 0; i < a.length; i++) dest[i] = a[i];
    for (int j = i; (j - i) < b.length; j++) {
      dest[j] = b[j - i];
    }
  }

  /** DEBUG ONLY*/
  private static void printArray(int a[], int i) {
    if (i >= a.length) return;
    if (i == 0) System.out.print("[");
    System.out.print(" " + a[i]);
    printArray(a, i + 1);
    if (i == a.length - 1) System.out.println(" ]");
  }
}
