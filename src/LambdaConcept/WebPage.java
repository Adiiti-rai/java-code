package LambdaConcept;
@FunctionalInterface
public interface WebPage {
    void m1();
}
@FunctionalInterface
interface Page2 extends WebPage{
    void m1();
}