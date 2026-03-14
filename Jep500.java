import java.lang.reflect.Field;

public class Jep500 {
  public static void main(String[] args) throws Exception {
    C c = new C();
    System.out.println(c.x);

    Field f = C.class.getDeclaredField("x");
    f.setAccessible(true);
    f.set(c, 200);
    System.out.println(c.x);
  }
}

class C {
    final int x;
    C() { x = 100; }
}
