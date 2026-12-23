package java_practice;
import java.util.function.Consumer;
public class Consumer_fi {
	public static void main(String[] args) {
		Consumer<String>s1=name->System.out.println("Student :"+name);
		Consumer<Integer>s2=marks->System.out.println("Marks :"+marks);
		s1.accept("vijay");
		s2.accept(90);
	}
}
