public class Inner2 {
  public static void main(String[] args) {
    MyOuter mo;
    MyOuter.MyInner momi;
    mo = new MyOuter(1, 2);
    momi = mo.new MyInner(102);
    momi.publicDisplay();
  }
}