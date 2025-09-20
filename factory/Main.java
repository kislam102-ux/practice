interface Shape{
    void draw();
}





class Main {
    public static void main(String[] args) {
        Factory fact=new Factory();
       Shape s1= fact.getshape("Rect");
         Shape s2= fact.getshape("Circle");
       s1.draw();
       s2.draw();
    }
}