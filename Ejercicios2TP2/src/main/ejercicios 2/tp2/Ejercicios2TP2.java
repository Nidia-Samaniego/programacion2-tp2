 
 //Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license


package com.mycompany.ejercicios2tp2;
//import java.util.Scanner;

/**
 *
 * @author Martin
 */
//public class Ejercicios2TP2 {

    //public static void main(String[] args) {
       
          //ejercicio 1
          
          
          //Scanner scanner = new Scanner(System.in);
          
           //System.out.print("Ingrese un año: ");
           //int anio = scanner.nextInt();
           
           //boolean esBisiesto;
           
           //if((anio % 4 == 0 && anio % 100 != 0)||(anio % 400 == 0 )){
        
               //esBisiesto = true;
             //}else {
               //esBisiesto = false;
             //}
           
           //if(esBisiesto) {
             //System.out.print("El año " + anio + " es bisiesto");  
           //} else {
             //System.out.print("el año " + anio + " no es bisiesto");
           //}
           
          //System.out.println(esBisiesto);
          
          
          //ejercicio 2
          
          //Scanner input = new Scanner (System.in);
          
          //int num1, num2, num3;
          
          //System.out.println("Hola, Ingresa el primer numero: ");
          //num1 = Integer.parseInt(input.nextLine());
          
          //System.out.println("Por favor ingresa el segundo numero: ");
          //num2 = Integer.parseInt(input.nextLine());
          
          //System.out.println("Por favor ingresa el tercer numero");
          //num3 = Integer.parseInt(input.nextLine());
          
           //int mayor = num1;

        //if (num2 > mayor) {
            //mayor = num2;
        //}
        //if (num3 > mayor) {
            //mayor = num3;
        //}

        //System.out.println("El mayor es: " + mayor);

         //ejercicio 3
         
         //Scanner input = new Scanner (System.in);
          
         //int edad;
          
         //System.out.println("Hola, Ingresa tu edad: ");
         //edad = Integer.parseInt(input.nextLine());
         
         
        //if( edad < 12 ){
           //System.out.println("Eres un Niño");
         //} else if (edad >= 12 && edad <= 17){
          // System.out.println("Eres Adolecente");
         //} else if (edad >= 18 && edad <= 59){
         //  System.out.println("Eres Adulto");
          //} else if (edad >= 60) {
            //System.out.println("Eres un Adulto mayor.");
           //} else {
            //System.out.println("Edad inválida.");
        //}
        
        
        //ejercicio 4
        
        //Scanner scanner = new Scanner(System.in);
        
        //char categoria;
        //double descuentoPorcentaje;
        //int precio;
        
        //System.out.print("Ingrese el precio del producto: ");
        //precio = Integer.parseInt(scanner.nextLine());
        
        //System.out.print("Ingrese la categoría (A, B o C): ");
        //categoria = scanner.nextLine().charAt(0);
       

        //switch(categoria) {
            //case 'A':
               // descuentoPorcentaje = 10;
              //  break;
            //case 'B':
               // descuentoPorcentaje = 15;
               // break;
            //case 'C':
               // descuentoPorcentaje = 20;
               // break;
           // default:
              // System.out.println("Categoría inválida.");
              //  return;
       // }
        
        //double descuento = precio * (descuentoPorcentaje / 100);
       // double precioFinal = precio - descuento;
        
      //  System.out.println("descuento aplicado:" + descuentoPorcentaje);
      //  System.out.println("precio fial: " + precioFinal);
        
        
       // ejercicio 5
        
        //Scanner scanner = new Scanner(System.in);
        //int sumaPares = 0;
        //int numero;

        //do {
           // System.out.print("Ingrese un número (0 para terminar): ");
           //numero = scanner.nextInt();

           // if (numero != 0 && numero % 2 == 0) {
           //     sumaPares += numero;
           // }
        //} while (numero != 0);

        //System.out.println("La suma de los números pares es: " + sumaPares);
        
        //ejercicio 6
        
        //Scanner scanner = new Scanner(System.in);

        //int positivos = 0;
       // int negativos = 0;
       // int ceros = 0;

        //for (int i = 1; i <= 10; i++) {
            //System.out.print("Ingrese el número " + i + ": ");
           // int numero = scanner.nextInt();

           // if (numero > 0) {
               // positivos++;
           // } else if (numero < 0) {
               // negativos++;
           // } else {
              //  ceros++;
           // }
       // }

      //  System.out.println("Resultados:");
      //  System.out.println("Positivos: " + positivos);
       // System.out.println("Negativos: " + negativos);
       // System.out.println("Ceros: " + ceros);

        //ejercicio 7
        
        //Scanner scanner = new Scanner(System.in);
        //int nota;

       // do {
          //  System.out.print("Ingrese una nota (0-10): ");
          //  nota = scanner.nextInt();

          //  if (nota < 0 || nota > 10) {
              //  System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
          //  }
       // } while (nota < 0 || nota > 10);

       // System.out.println("Nota guardada correctamente");

        
         //ejercicio 8
         
    //public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
       
        //double impuestoDecimal = impuesto / 100;
       // double descuentoDecimal = descuento / 100;

     //   double precioFinal = precioBase + (precioBase * impuestoDecimal) - (precioBase * descuentoDecimal);
       // return precioFinal;
   // }

   // public static void main(String[] args) {
       // Scanner scanner = new Scanner(System.in);

       // System.out.print("Ingrese el precio base del producto: ");
       // double precioBase = scanner.nextDouble();

       // System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
       // double impuesto = scanner.nextDouble();

        //System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
      //  double descuento = scanner.nextDouble();

      //  double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);

      //  System.out.println("El precio final del producto es: " + precioFinal);

        
    //ejercicio 9
    

    //public static double calcularCostoEnvio(double peso, String zona) {
        //double costoPorKg;

        //if (zona.equalsIgnoreCase("Nacional")) {
            //costoPorKg = 5.0;
        //} else if (zona.equalsIgnoreCase("Internacional")) {
           // costoPorKg = 10.0;
        //} else {
          //  System.out.println("Zona de envío inválida. Se asumirá Nacional.");
          //  costoPorKg = 5.0;
       // }

       // return peso * costoPorKg;
   // }

    //public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
    //    return precioProducto + costoEnvio;
   // }

   // public static void main(String[] args) {
        //Scanner scanner = new Scanner(System.in);

        //System.out.print("Ingrese el precio del producto: ");
        //double precioProducto = scanner.nextDouble();

       // System.out.print("Ingrese el peso del paquete en kg: ");
       // double peso = scanner.nextDouble();

      //  scanner.nextLine(); // Consumir salto de línea pendiente

       // System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
       // String zona = scanner.nextLine();

       // double costoEnvio = calcularCostoEnvio(peso, zona);
       // double total = calcularTotalCompra(precioProducto, costoEnvio);

       // System.out.println("El costo de envío es: " + costoEnvio);
      //  System.out.println("El total a pagar es: " + total);
    
    //ejercicio 10
    
    //public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        //int nuevoStock = stockActual - cantidadVendida + cantidadRecibida;
       // return nuevoStock;
    
    
    //public static void main(String[] args) {
       // Scanner scanner = new Scanner(System.in);

        //System.out.print("Ingrese el stock actual del producto: ");
        //int stockActual = scanner.nextInt();

       // System.out.print("Ingrese la cantidad vendida: ");
        //int cantidadVendida = scanner.nextInt();

       // System.out.print("Ingrese la cantidad recibida: ");
       //int cantidadRecibida = scanner.nextInt();

        //int nuevoStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);

        //System.out.println("El nuevo stock del producto es: " + nuevoStock);

     //ejercicio 11

//import java.util.Scanner;

//public class Ejercicios2TP2 {

    
    //static final double DESCUENTO_ESPECIAL = 0.10;

    
    //public static void calcularDescuentoEspecial(double precio) {
        //double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        //double precioFinal = precio - descuentoAplicado;

        //System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        //System.out.println("El precio final con descuento es: " + precioFinal);
    //}

    //public static void main(String[] args) {
       // Scanner scanner = new Scanner(System.in);

        //System.out.print("Ingrese el precio del producto: ");
        //double precio = scanner.nextDouble();

        //calcularDescuentoEspecial(precio);

        //scanner.close();
    //}
//}


//ejercicio 12

//public class Ejercicios2TP2 {

   // public static void main(String[] args) {
      
       // double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

       
        //System.out.println("Precios originales:");
       // for (double precio : precios) {
            //System.out.println("Precio: $" + precio);
       // }

       
        //precios[2] = 129.99;

      
       // System.out.println("Precios modificados:");
       // for (double precio : precios) {
           // System.out.println("Precio: $" + precio);
       // }
  //  }
//}

//ejercicio 13

public class Ejercicios2TP2 {

    public static void main(String[] args) {
       
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

      
        System.out.println("Precios originales:");
        imprimirPreciosRecursivo(precios, 0);

     
        precios[2] = 129.99;

     
        System.out.println("Precios modificados:");
        imprimirPreciosRecursivo(precios, 0);
    }

    public static void imprimirPreciosRecursivo(double[] precios, int indice) {
    
        if (indice == precios.length) {
            return;
        }


        System.out.println("Precio: $" + precios[indice]);


        imprimirPreciosRecursivo(precios, indice + 1);
    }
}
    
  

         
           
         
    

