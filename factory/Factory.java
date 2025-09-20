 public class Factory {
     public Shape getshape(String st)
     {
         if(st==null)
         {
             return null;
         }
         else if(st.equalsIgnoreCase("Rect"))
         {
             return new Rect();
         }
          else if(st.equalsIgnoreCase("Circle"))
         {
             return new Circle();
         }
         return null;
     }
 }