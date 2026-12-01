public class HelloWorldTest {
    public static void main(String[] args) {
        String result = HelloWorld.greet();
        if (!"Hello, World!".equals(result)) {
            System.err.println("TEST FALLIDO: se obtuvo " + result);
            System.exit(1);
        }
        System.out.println("TEST OK: greet() devuelve el mensaje esperado");
    }
}