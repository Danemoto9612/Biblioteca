package modulo2.biblioteca.servicio;

import java.util.Scanner;

import modulo2.biblioteca.modelo.EstadoItem;
import modulo2.biblioteca.modelo.ItemBiblioteca;
import modulo2.biblioteca.modelo.Usuario;
import modulo2.biblioteca.modelo.Libro;
import modulo2.biblioteca.modelo.Revista;

public class Biblioteca {
   private Scanner sc = new Scanner(System.in);
   private String opcion;
   private String titulo;
   private int annio;
   private String autor;
   private String isbn;
   private int numeroEdicion;
   private String nombre;
   private String email;
   private boolean bandera = true;
   private ItemBiblioteca[] items = new ItemBiblioteca[20];
   private int lenItems = 0;
   private Usuario[] usuarios = new Usuario[20];
   private int lenUsuarios = 0;
   private int idUsuario;
   private int idItem;
   Usuario u;
   ItemBiblioteca i;

   public void menuPrincipal() {
      while (bandera) {
         System.out.println("----------------------------------------------");
         System.out.println("B I B L I O T E C A  G E N E R A L");
         System.out.println("----------------------------------------------");
         System.out.println(
               "1. Agregar libro\n2. Agregar revista\n3. Registrar usuario\n4. Prestar material\n5. Devolver material\n6. Listar material disponible\n7. Salir");
         System.out.println("----------------------------------------------");
         System.out.print("Ingresa opción: ");
         opcion = sc.nextLine();
         switch (opcion) {
            case "1" -> {
               agregarItem("1");
               break;
            }
            case "2" -> {
               agregarItem("2");
               break;
            }
            case "3" -> {
               registrarUsuario();
               break;
            }
            case "4" -> {
               System.out.println("----------------------------------------------");
               System.out.print("Ingrese id del usuario: ");
               idUsuario = sc.nextInt();
               System.out.println("----------------------------------------------");
               System.out.print("Ingrese id del item: ");
               idItem = sc.nextInt();
               sc.nextLine();
               prestarItem(idItem, idUsuario);
               break;
            }
            case "5" -> {
               System.out.println("----------------------------------------------");
               System.out.print("Ingrese id del usuario: ");
               idUsuario = sc.nextInt();
               System.out.println("----------------------------------------------");
               System.out.print("Ingrese id del item: ");
               idItem = sc.nextInt();
               sc.nextLine();
               devolverItem(idItem, idUsuario);
               break;
            }
            case "6" -> {
               listarDisponibles();
               break;
            }
            case "7" -> {
               System.out.println("----------------------------------------------");
               System.out.println("H A S T A  P R O N T O");
               System.out.println("----------------------------------------------");
               bandera = false;
               break;
            }
            default -> {
               System.out.println("----------------------------------------------");
               System.out.println("O P C I Ó N  I N V Á L I D A");
               break;
            }
         }
      }
      sc.close();
   }

   public void agregarItem(String opcion) {
      if (opcion.equals("1")) {
         if (lenItems < 20) {
            System.out.println("----------------------------------------------");
            System.out.println("A G R E G A R  L I B R O");
            System.out.println("----------------------------------------------");
            System.out.print("Ingrese título: ");
            titulo = sc.nextLine();
            System.out.print("Ingrese annio: ");
            annio = sc.nextInt();
            sc.nextLine();
            System.out.print("Ingrese autor: ");
            autor = sc.nextLine();
            System.out.print("Ingrese ISBN: ");
            isbn = sc.nextLine();
            Libro nuevoLibro = new Libro(titulo, annio, autor, isbn);
            items[lenItems] = nuevoLibro;
            lenItems++;
            System.out.println("----------------------------------------------");
            System.out.println("Libro guardado con éxito");
         } else {
            System.out.println("----------------------------------------------");
            System.out.println("Base de datos llena");
         }
      } else if (opcion.equals("2")) {
         if (lenItems < 20) {
            System.out.println("----------------------------------------------");
            System.out.println("A G R E G A R  R E V I S T A");
            System.out.println("----------------------------------------------");
            System.out.print("Ingrese título: ");
            titulo = sc.nextLine();
            System.out.print("Ingrese annio: ");
            annio = sc.nextInt();
            System.out.print("Ingrese numero de edición: ");
            numeroEdicion = sc.nextInt();
            sc.nextLine();
            Revista nuevaRevista = new Revista(titulo, annio, numeroEdicion);
            items[lenItems] = nuevaRevista;
            lenItems++;
            System.out.println("----------------------------------------------");
            System.out.println("Revista guardada con éxito");
         } else {
            System.out.println("----------------------------------------------");
            System.out.println("Base de datos llena");
         }
      }
   }

   public void registrarUsuario() {
      if (lenUsuarios < 20) {
         System.out.println("----------------------------------------------");
         System.out.println("R E G I S T R A R  U S U A R I O  N U E V O");
         System.out.println("----------------------------------------------");
         System.out.print("Ingrese nombre: ");
         nombre = sc.nextLine();
         System.out.print("Ingrese email: ");
         email = sc.nextLine();
         Usuario nuevoUsuario = new Usuario(nombre, email);
         usuarios[lenUsuarios] = nuevoUsuario;
         lenUsuarios++;
         System.out.println("----------------------------------------------");
         System.out.println("Usuario registrado con éxito");
      } else {
         System.out.println("----------------------------------------------");
         System.out.println("Base de datos llena");
      }
   }

   public void prestarItem(int idItem, int idUsuario) {
      for (int j = 0; j < lenUsuarios; j++) {
         if (usuarios[j].getId() == idUsuario) {
            u = usuarios[j];
         }
      }
      for (int j = 0; j < lenItems; j++) {
         if (items[j].getId() == idItem) {
            i = items[j];
         }
      }
      if (i != null && u != null && i.getEstado() == EstadoItem.DISPONIBLE && u.getLenPrestados() < 3) {
         System.out.println("----------------------------------------------");
         System.out.println("Préstamo realizado con éxito");
         i.prestar(u);
         System.out.println("----------------------------------------------");
         System.out.println("Material prestado");
         System.out.println("----------------------------------------------");
         System.out.println(i);
      } else {
         System.out.println("----------------------------------------------");
         System.out.println("Préstamo fallido");
      }
   }

   public void devolverItem(int idItem, int diasRetraso) {
      for (int j = 0; j < lenUsuarios; j++) {
         if (usuarios[j].getId() == idUsuario) {
            u = usuarios[j];
         }
      }
      for (int j = 0; j < lenItems; j++) {
         if (items[j].getId() == idItem) {
            i = items[j];
         }
      }
      if (i != null && u != null) {
         System.out.println("----------------------------------------------");
         System.out.println("Devolución realizada con éxito");
         i.devolver(u);
         System.out.println("----------------------------------------------");
         System.out.println("Material devuelto");
         System.out.println("----------------------------------------------");
         System.out.println(i);
      } else {
         System.out.println("----------------------------------------------");
         System.out.println("Devolución fallida");
      }
   }

   public void listarDisponibles() {
      String borde = "+-------+------------------------------+----------------------+--------+----------+";

      System.out.println("----------------------------------------------");
      System.out.println("M A T E R I A L   D I S P O N I B L E");
      System.out.println("----------------------------------------------");

      if (lenItems > 0) {
         boolean hayDisponibles = false;

         System.out.println(borde);
         System.out.printf("| %-5s | %-28s | %-20s | %-6s | %-8s |\n",
               "ID", "TÍTULO", "AUTOR", "AÑO", "TIPO");
         System.out.println(borde);

         for (int i = 0; i < lenItems; i++) {
            if (items[i].getEstado() == EstadoItem.DISPONIBLE) {
               System.out.println(items[i]); // Llama automáticamente a tu toString() formateado
               hayDisponibles = true;
            }
         }

         if (!hayDisponibles) {
            System.out.printf("| %-77s |\n", "No hay material disponible en este momento.");
         }
         System.out.println(borde);
      } else {
         System.out.println("Base de datos sin material registrado");
      }
   }
}
