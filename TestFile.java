import java.io.IOException;
import java.util.Iterator;
import java.util.List;

public class TestFile {
   public static void main(String[] args) {
      try {
         int idSec = 1;
         Usuario u = new Usuario();
         /*
          * String name = ClinicaApp.leerTexto("Digite el nombre del usuario");
          * String lastname = ClinicaApp.leerTexto("Digite el apellido del usuario");
          * u.setId(idSec++);
          * u.setName(name);
          * u.setLastname(lastname);
          * u.crearUsuario(u);
          */
       /*   List<Usuario> usuarios = u.leerUsuarios();
         Iterator<Usuario> it = usuarios.iterator();

         while (it.hasNext()) {
            System.out.println(it.next());
         }*/
        u.actualizarUsuario(2, "Manuel", "Contreras");

      } catch (IllegalArgumentException e) {
         System.out.println(e.getMessage());
      } catch (IOException e) {
         System.out.println(e.getMessage() );
      }

   }
}
