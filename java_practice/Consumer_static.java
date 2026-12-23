package java_practice;
import java.util.function.Consumer;
public class Consumer_static {
static void display(String name) {
	System.out.println(name);
}
public static void main(String[] args) {
	Consumer<String> c=Consumer_static::display;
	c.accept("java");
}
}
