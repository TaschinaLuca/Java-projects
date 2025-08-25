public class AddAction extends Action {
   private Services serv;
   private Tutorial T;

   public AddAction(Services var1, Tutorial var2) {
      this.serv = var1;
      this.T = var2;
   }

   @Override
   public void Undo() {
      this.serv.remove(this.T.getLink(), false);
   }

   @Override
   public void Redo() {
      this.serv.add(this.T, false);
   }
}
