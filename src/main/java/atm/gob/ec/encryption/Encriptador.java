package atm.gob.ec.encryption;

public class Encriptador 
{
  public Encriptador()
  {
  }

  public static String encriptar(String ps_palabra)
  {
    return Twofish.encriptar(ps_palabra);
  }

  public static String decriptar(String ps_palabra)
  {
    return Twofish.decriptar(ps_palabra);
  }

  public static void main(String[] args) {
      
      String ls_string0, ls_string1;
      
      try {
          ls_string0 = "EFLORES";
          
          ls_string1 = encriptar(ls_string0);
          System.out.println("resultado 0 :" +ls_string1);

      } catch (Exception ex) {
          ex.printStackTrace();
      }
  }

}




