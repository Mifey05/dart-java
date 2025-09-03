import 'morph.dart';

class Cheese extends morph{
  Cheese(){
        this.what = "It's cheese. what else to know?";
        this.edible = "Likely so";
        print(whatWasThat());
  }
}
void main(){
  Cheese uhh = Cheese();
  print("This? ${uhh.what}");
  print("Can you eat that? ${uhh.edible}");
  print("wuh what? ${uhh.whatWasThat()}");
}