   package carritocompra.models;

   import jakarta.persistence.*;

   //aca quedo la anotacion entity para ser reconocido por mi BD
   @Entity
   @Table(name = "productos")//Esta anotacion hace referencia a mi tabla en base de datos
   public class Producto {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long id;
      private String nombre;
      private double precio;
      private String imagen;

      // constructor vacio me lo pedia una clase
      public Producto() {}

      public Producto(Long id, String nombre, double precio, String imagen) {
         this.id = id;
         this.nombre = nombre;
         this.precio = precio;
         this.imagen = imagen;
      }

      //recurri a utilizar getters manuales porque lombok me tiraba error
      public Long getId() { return id; }
      public void setId(Long id) { this.id = id; }

      public String getNombre() { return nombre; }
      public void setNombre(String nombre) { this.nombre = nombre; }

      public double getPrecio() { return precio; }  // ← GETTER EXPLÍCITO
      public void setPrecio(double precio) { this.precio = precio; }

      public String getImagen() { return imagen; }
      public void setImagen(String imagen) { this.imagen = imagen; }
   }