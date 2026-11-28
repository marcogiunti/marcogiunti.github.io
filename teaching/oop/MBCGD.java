/*MBCGD.java*/
public final class MBCGD extends MBMiddle {

  private int deposit;
  private BankAccount[] services = new BankAccount[5];

  protected MBCGD() {
    for (int i = 0; i < 5; i++) {
      services[i] = new BankAccount();
    }
    deposit = 1000;
    max = 200;
  }

  private void Menu(BankAccount account) {
    while (true) {
      System.out.println("Saldo: " + account.getBalance());
    }
  }

  private int payService(BankAccount account) {
    double payed = 100f;
    int service = 5;
    if (account.getBalance() >= payed) {
      account.withdraw(payed);
      this.services[service].deposit(payed);
    }
    return (int) payed;
  }

  private void printConf() {
    System.out.println("Deposit: " + this.deposit);
  }

  public void LoadMoney(int amount) {
    System.out.println("Deposito de " + amount);
    deposit += amount;
    super.printConf();
  }
}
