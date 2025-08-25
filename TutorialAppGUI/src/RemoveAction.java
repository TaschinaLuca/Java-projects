public class RemoveAction extends Action{
    private Services serv;
    private Tutorial T;

    public RemoveAction(Services serv, Tutorial T){
        this.serv = serv;
        this.T = T;
    }

    @Override
    public void Undo(){
        this.serv.add(T, false);
    }

    @Override
    public void Redo(){
        this.serv.remove(T.getLink(), false);
    }
}