package org.example;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        LocalTime hora = LocalTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm:ss");


            Scanner sc= new Scanner(System.in);

            System.out.println("____________________");
            System.out.println("Bienvenido App Pagos");
            System.out.println("--------------------");
            System.out.println("1-Pagar con Efectivo");
            System.out.println("2-Pagar con Tarjeta" );
            System.out.println("3-Pagar con Transferencia Bancaria>");
            System.out.println("Elija una opción: ");

            double cantidad=0;
            int opcion=sc.nextInt();


                switch (opcion){

                    case 1->{

                        //Pago en efectivo
                        System.out.println("-----------------------------");
                        System.out.println("HA ELEGIDO PAGAR CON EFECTIVO");
                        System.out.println("-----------------------------");

                        System.out.println("Introduzca el importe a cobrar ");
                        double facturaTotal= sc.nextDouble();

                        System.out.println("Ingrese el Importe entregado: ");
                        double importeEntregado= sc.nextDouble();

                         cantidad= importeEntregado - facturaTotal;

                        System.out.printf("Devolucion: %.2f €%n", cantidad);
                        System.out.println("-----------------------------");
                        int  billetes100 = (int) (cantidad / 100);
                        cantidad = cantidad% 100;

                        int billetes50 = (int) (cantidad / 50);
                        cantidad = cantidad % 50;

                        int billetes20 = (int) (cantidad / 20);
                        cantidad = cantidad % 20;

                        int billetes10 = (int) (cantidad / 10);
                        cantidad = cantidad % 10;

                        int billetes5 = (int) (cantidad / 5);
                        cantidad = cantidad % 5;

                        int monedas2 = (int) (cantidad / 2);
                        cantidad = cantidad % 2;

                        int monedas1 = (int) (cantidad / 1);
                        cantidad = cantidad % 1;

                        int monedas50c= (int) (cantidad / 0.50);
                        cantidad = cantidad % 0.5;

                        int monedas20c= (int) (cantidad / 0.20);
                        cantidad = cantidad % 0.2;

                        int monedas10c= (int) (cantidad / 0.10);
                        cantidad=cantidad % 0.1;

                        int monedas5c= (int) (cantidad / 0.05);
                        cantidad=cantidad % 0.05;

                        int monedas2c= (int) (cantidad / 0.02);
                        cantidad=cantidad % 0.02;

                        int monedas1c= (int) (cantidad / 0.01);
                        cantidad=cantidad % 0.01;

                        System.out.println("Billetes de 100€: " + billetes100);
                        System.out.println("Billetes de 50€: " + billetes50);
                        System.out.println("Billetes de 20€: " + billetes20);
                        System.out.println("Billetes de 10€: " + billetes10);
                        System.out.println("Billetes de 5€: " + billetes5);
                        System.out.println("Monedas de 2€: " + monedas2);
                        System.out.println("Monedas de 1€: " + monedas1);
                        System.out.println("Monedas de 0,50€: " + monedas50c);
                        System.out.println("Monedas de 0,20€: " + monedas20c);
                        System.out.println("Monedas de 0,10€: " + monedas10c);
                        System.out.println("Monedas de 0,05€: " + monedas5c);
                        System.out.println("Monedas de 0,02€: " + monedas2c);
                        System.out.println("Monedas de 0,01€: " + monedas1c);

                        System.out.println( "¡¡Gracias por su Visita!!");
                        System.out.println("Operacion realizada a las " + hora.format(formato));



                    }

                    case 2 -> {

                        sc.nextLine();// limpia el buffer

                        //Pago con tarjeta
                        System.out.println("-----------------------------");
                        System.out.println("HA ELEGIDO PAGAR CON TARJETA ");
                        System.out.println("-----------------------------");
                        System.out.println("Introduzca su número de  tarjeta");
                        //Elimina los espacios vacios
                        String numTarjeta = sc.nextLine().trim();

                        //Elimina las "/" y "-" de numTarjeta
                        numTarjeta = numTarjeta.replace("/", "");
                        numTarjeta = numTarjeta.replace("-", "");
                        numTarjeta = numTarjeta.replace(" ", "");


                        System.out.println(numTarjeta);


                        System.out.println("Número de  tarjeta introducida es: " + numTarjeta);

                        //Comprobación número de dígitos de la tarjeta.
                        if (numTarjeta.length() == 16) {
                            System.out.println("***Tarjeta Verificada***");
                        } else {
                            System.out.println("***No es correcto el numero de dígitos***");
                        }

                        //Comprueba el primer dígito de la tarjeta
                        char primerValor = numTarjeta.charAt(0);

                        if (primerValor == '3') {
                            System.out.println("Tarjeta American Express");
                        } else if (primerValor == '4') {
                            System.out.println("Tarjeta es Visa");
                        } else if (primerValor == '5') {
                            System.out.println("Tarjeta Visa");
                        } else {
                            System.out.println("Tarjeta no identificada; Error");
                        }


                        //Selecciona las posiciones pares de  numero de la tarjeta.
                        int suma = 0;
                        for (int i = 0; i < numTarjeta.length(); i++) {

                            int digito = Character.getNumericValue(numTarjeta.charAt(i));

                            /*Mutliplica todos los digitos de la tarjeta *2, en el caso de ser mayor que 9, le resta 9
                             al numero*/
                            if (i % 2 == 0) {

                                digito = digito * 2;

                                if (digito >= 10) {
                                    digito = digito - 9;
                                }
                            }

                            suma += digito;
                        }

                        System.out.println("Suma total: " + suma);

                        if (suma % 10 == 0 && suma <= 150) {
                            System.out.println("Número de tarjeta válido");
                            System.out.println("Operacion realizada a las " + hora.format(formato));

                        } else {
                            System.out.println("Número de tarjeta no válido");
                        }
                    }

                    case 3 -> {
                        sc.nextLine();// Limpia el buffer
                        System.out.println("---------------------------------");
                        System.out.println("HA ELEGIDO TRANSFERENCIA BANCARIA");
                        System.out.println("---------------------------------");
                        System.out.println("Introduzca la cantidad a cobrar");
                        cantidad =sc.nextDouble();

                        sc.nextLine();// Limpia el buffer

                        System.out.println("---------------------------------");
                        System.out.println("Introduzca su número de  cuenta");
                        String numeroCuenta=sc.nextLine().trim();

                        String cuentaSinEspacios=numeroCuenta.replace(" ","");

                        if(cuentaSinEspacios.length()==20){
                            System.out.println("Número de cuenta es correcto");
                        }else {
                            System.out.println("Error!! El número de dígitos");
                        }

                        String primerosDiezDigitos=cuentaSinEspacios.substring(0,8);

                        String cerosInicio="00"+ primerosDiezDigitos;


                        //Obtener el primer  dígito de control

                        //posición *0,*1,*2,*3,*4,*5,*6,*7,*8
                        //números  *1,*2,*4,*8,*5,*10,*9,*7,*3,*6

                        String pos0=cerosInicio.substring(0,1);
                        int valor0=Integer.parseInt(pos0)*1;

                        String pos1=cerosInicio.substring(1,2);
                        int valor1=Integer.parseInt(pos1)*2;

                        String pos2=cerosInicio.substring(2,3);
                        int valor2=Integer.parseInt(pos2)*4;

                        String pos3=cerosInicio.substring(3,4);
                        int valor3=Integer.parseInt(pos3)*8;

                        String pos4=cerosInicio.substring(4,5);
                        int valor4=Integer.parseInt(pos4)*5;

                        String pos5=cerosInicio.substring(5,6);
                        int valor5=Integer.parseInt(pos5)*10;

                        String pos6=cerosInicio.substring(6,7);
                        int valor6=Integer.parseInt(pos6)*9;

                        String pos7=cerosInicio.substring(7,8);
                        int valor7=Integer.parseInt(pos7)*7;


                        String pos8=cerosInicio.substring(8,9);
                        int valor8=Integer.parseInt(pos8)*3;

                        String pos9=cerosInicio.substring(9,10);
                        int valor9=Integer.parseInt(pos9)*6;

                        int resultadoTotal1=valor1+valor2+valor3+valor4+valor5+valor6+valor7+valor8+valor9;

                        int obtenerDigitoControl = (resultadoTotal1 % 11);
                        int restaDigitoControl = 11 - obtenerDigitoControl;

                        if (restaDigitoControl == 10) {
                            restaDigitoControl = 1;
                        } else if (restaDigitoControl == 11) {
                            restaDigitoControl = 0;
                        }

                        //Obtener el segundo  dígito de control

                        //posición *0,*1,*2,*3,*4,*5,*6,*7,*8,*9,*0
                        //números  *1,*2,*4,*8,*5,*10,*9,*7,*3,*6

                        String pos12=cuentaSinEspacios.substring(10,11);
                        int valor12=Integer.parseInt(pos12)*1;

                        String pos13=cuentaSinEspacios.substring(11,12);
                        int valor13=Integer.parseInt(pos13)*2;

                        String pos14=cuentaSinEspacios.substring(12,13);
                        int valor14=Integer.parseInt(pos14)*4;

                        String pos15=cuentaSinEspacios.substring(13,14);
                        int valor15=Integer.parseInt(pos15)*8;

                        String pos16=cuentaSinEspacios.substring(14,15);
                        int valor16=Integer.parseInt(pos16)*5;

                        String pos17=cuentaSinEspacios.substring(15,16);
                        int valor17=Integer.parseInt(pos17)*10;

                        String pos18=cuentaSinEspacios.substring(16,17);
                        int valor18=Integer.parseInt(pos18)*9;

                        String pos19=cuentaSinEspacios.substring(17,18);
                        int valor19=Integer.parseInt(pos19)*7;

                        String pos20=cuentaSinEspacios.substring(18,19);
                        int valor20=Integer.parseInt(pos20)*3;

                        String pos21=cuentaSinEspacios.substring(19,20);
                        int valor21=Integer.parseInt(pos21)*6;

                        int resultadoTotal2=valor12+valor13+valor14+valor15+valor16+valor17+valor18+valor19+valor20+valor21;


                        int obtenerDigito2Control= (resultadoTotal2 %11);
                        int restaDigito2Control= 11 - obtenerDigito2Control;

                        if (restaDigito2Control == 10) {
                            restaDigitoControl = 1;
                        } else if (restaDigito2Control == 11) {
                            restaDigito2Control = 0;
                        }

                        //Compara que el dígito de control sea correcto
                        if (restaDigitoControl == restaDigito2Control){
                            System.out.println("Dígito de Control es válido");
                            System.out.println("La transferencia de "+ cantidad + "€ " + " se ha realizado con éxito");
                            System.out.println("Se le ha cobrado: " + cantidad);
                            System.out.println("Operacion realizada a las " + hora.format(formato));

                        }else {
                            System.out.println("==============================");
                            System.out.println("Dígito de control no es válido");
                            System.out.println("Vuelva a intentarlo más tarde");
                        }

                        //restaDigitoControl
                        //restaDigito2Control
                        //cuentaSinEspacios

                    }
            }
    }
}


/*

1234567806

1   2   3   4   5   6   7   8   9   0
10  11  12  13  14  15  16  17  18  19

12345678 06 1234567890

1	2	4	8	5	10	9	7	3	6

12345678061234567890

                   //Selecciona las posiciones pares de  numero de la tarjeta.
                          for(int i =0; i < numTarjeta.length();i++ ) {

                                int digito = numTarjeta.charAt(i) - '0';

                                if (i % 2 == 0) {

                                    int resultado = digito * 2;

                                    if (resultado > 9) {
                                        resultado = resultado - 9;
                                    }
                                    System.out.print(resultado);
                                }

                            }
* */