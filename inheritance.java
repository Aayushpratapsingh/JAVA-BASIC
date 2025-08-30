// parent class (car) 2 method 
// 2 chid class (BMW, TOYOTA)
// BMW and TOYOTA have 2 method each USING JAVA
class Car {

   void StartEngine() {
      // method
      System.out.println("Engine started ");
   }

   void StopEngine() {
      System.out.println("Engine off !!");
   }

}

class BMW extends Car {
   void isEngineStarts() {
      super.StartEngine();
      super.StopEngine();

   }
}

class Toyata extends Car {
   void isEngineStarts() {
      super.StartEngine();
      super.StopEngine();

   }
}

public class inheritance {
   public static void main(String[] args) {
      // object
      BMW bmw = new BMW();
      bmw.isEngineStarts();
      Toyata toyata = new Toyata();
      toyata.isEngineStarts();

   }
}
