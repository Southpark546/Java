class Main {

	public static void main(String[] args) {
    	(new Main()).init();
	}

  //1: printing a string
  void print(String s){
    System.out.println(s);
  }

  //2: Fahrenheit to Celsius temperature conversion
    // Converts Fahrenheit to Celsius
    double FtoC(double f) {
        return (f - 32) * 5.0 / 9.0;
    
    double f = Input.readDouble();
    System.out.println("Temperature in Celsius: " + FtoC);
    }
  //3: Sphere volume
    double sphereVolume(double r) {
        return (4.0 / 3.0) * Math.PI * Math.pow(r, 3);

    }
  
  //4: Cone volume


  //5: Distance between two coordinate points



  
  void init(){
    //1
    System.out.println("Enter your name ");
    String name = Input.readString();
    print("Welcome "+name);

    //2
    System.out.println("Enter temperature in Fahrenheit:");
    double fahrenheit = Input.readDouble();
    double celsius = FtoC(fahrenheit);
    System.out.println("Temperature in Celsius: " + celsius);
    //3
       
    System.out.println("Enter the radius of the sphere:");
      double r = Input.readDouble();  
      double sphereVolume = sphereVolume(r);  
    System.out.println("Volume of the sphere: " + sphereVolume);
    //4

    //5
      
    
  }
 
}