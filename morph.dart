import 'template.dart';

class morph extends template {
  String what = "An organism?";
  String edible = "probably?";
  @override
  bool isValid(){
    return true;
  }
  String whatWasThat(){
    return "It made a strange noise";
  }
  String _huh = "Classified";
  String get gethuh{
    return _huh;
  }
  void set sethuh(String value){
    _huh = value;
  }
}