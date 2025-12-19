import observableClass.ObservableConcreteImpl;
import observableClass.Observe;

public class MainClass {
    public static void main(String[] args) {
    
        ObservableConcreteImpl A=new ObservableConcreteImpl(5,new Observe());
        A.increaseCount();
    }
}
