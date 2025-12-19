package observableClass;

public class ObservableConcreteImpl implements ObservableInterface {
    int count;
    Observe observe;
    public ObservableConcreteImpl(int count, Observe observe){
      this.count=count;
      this.observe=observe;
    }
    public void increaseCount(){
      count++;
      observe.notify(count);
    }
    public void decreaseCount(){
      count--;
      observe.notify(count);
    }
}
