import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;

public class BinaryConversion {
    
    //Rellena los espacios necesarios para poner el caracter '|' al principio y al final, ademas de dejar un espacio entre estos y el texto
    public static String lineas(String texto,String lineas){
        StringBuilder sb = new StringBuilder();
        int i;
        sb.append("| ").append(texto);
        for(i=0; i<lineas.length()-4/*Espacio y linea vertical*/-texto.length()/*Caracteres ocupados por el texto*/;i++){
            sb.append(" ");
        }
        sb.append(" |");
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opc, i, j;
        long charAscii, temp;
        opc = 0;
        do {
            try {
                System.out.println("+-----------+");
                System.out.println("| 1.HEX-DEC |");
                System.out.println("| 2.DEC-HEX |");
                System.out.println("| 3.Salir   |" );
                System.out.println("+-----------+");
                System.out.print("      ");
                opc = scan.nextInt();
                scan.nextLine();
                if (opc == 1) {
                    String hex;
                    
                    System.out.print("Introduzca numero HEX : ");
                    hex = scan.nextLine();
                    hex = hex.toUpperCase();
                    StringBuilder sb = new StringBuilder();
                    ArrayList <Long> hexConverted = new ArrayList();
                    //Convertir cada caracter a su valor decimal
                    //sb para crear cadena con espacios suficientes para alinearse con su valor numerico
                    for(i=0;i<hex.length();i++){
                        charAscii = (long)hex.charAt(i);
                        if(47 < charAscii && charAscii < 58){
                            hexConverted.add(charAscii-48);
                            sb.append("|").append(hex.charAt(i)).append("|");
                        }else{
                            if (64 < charAscii && charAscii < 71){
                                hexConverted.add(charAscii-55);
                                sb.append("|").append(hex.charAt(i)).append(" |");
                            }else{
                                throw new InputMismatchException();
                            }
                        }
                    }
                    //Construir lineas
                    StringBuilder lineas = new StringBuilder();
                    System.out.print("\n");
                    lineas.append("+");
                    for(i=0;i<=hexConverted.size();i++){
                        temp=14+((long)Math.floor(Math.log10(i)));
                        for(j=0;j<temp;j++){
                            lineas.append("-");
                        }
                    }lineas.append("+");
                    
                    System.out.println(lineas.toString());
                    System.out.println(lineas(" ",lineas.toString()));
                    System.out.println(lineas("Valor",lineas.toString()));
                    
                    System.out.println(lineas(sb.toString(),lineas.toString()));
                    sb = new StringBuilder();
                    for(long a:hexConverted){
                        sb.append("|").append(a).append("|");
                    }
                    System.out.println(lineas(sb.toString(),lineas.toString()));
                    
                    //Se imprime la operacion a realizar y se realiza despues para guardar el resultado en el mismo HexConverted
                    System.out.println(lineas(" ",lineas.toString()));
                    System.out.println(lineas("Operaciones",lineas.toString()));
                    
                    j=0;
                    sb.setLength(0);
                    for(i=hexConverted.size()-1;i>0;i--){
                        sb.append("(").append(hexConverted.get(i)).append(" * 16^").append(j).append(") + ");
                        hexConverted.set(i, (long)(hexConverted.get(i)*Math.pow(16, j)));
                        j+=1;
                    }sb.append("(").append(hexConverted.get(0)).append(" * 16^").append(j).append(")");
                    hexConverted.set(0, (long)(hexConverted.get(0)*Math.pow(16, j)));
                    System.out.println(lineas(sb.toString(),lineas.toString()));
                    
                    //Resultado de potencia y multiplicacion
                    sb.setLength(0);
                    sb.append("= ");
                    for(i=hexConverted.size()-1;i>0;i--){
                        sb.append("(").append(hexConverted.get(i)).append(") + ");
                    }sb.append("(").append(hexConverted.get(i)).append(")");
                    System.out.println(lineas(sb.toString(),lineas.toString()));
                    
                    //Resultado de suma
                    sb.setLength(0);
                    long suma = 0;
                    for(i=hexConverted.size()-1;i>=0;i--){
                        suma+=hexConverted.get(i);
                    } sb.append("= ").append(suma);
                    System.out.println(lineas(sb.toString(),lineas.toString()));
                    //Resultado de conversion
                    System.out.println(lineas(" ",lineas.toString()));
                    System.out.println(lineas("Resultado",lineas.toString()));
                    
                    sb.setLength(0);
                    sb.append(hex).append(" = ").append(suma).append("");
                    System.out.println(lineas(sb.toString(),lineas.toString()));
                    
                    
                    System.out.println(lineas(" ",lineas.toString()));
                    System.out.println(lineas.toString());
                    System.out.print("\n");
                  
                } else {
                    if (opc == 2) {
                        int dec;
                        
                        System.out.print("Introduzca numero DEC : ");
                        dec = scan.nextInt();
                        //Convertir cada caracter a su valor decimal
                        //sb para crear cadena con espacios suficientes para alinearse con su valor numerico
                        //Construir lineas
                        StringBuilder lineas = new StringBuilder();
                        System.out.print("\n");
                        lineas.append("+");
                        
                        //Calcular tamaño de linea dependiendo de el numero de digitos de dec + el resto de los caracteres para cualquier operacion
                        temp = ((int) Math.floor(Math.log10(dec)));
                        temp = (temp*2)+15+(temp-1);
                        if (temp < 11) {
                            temp = 11;
                        }
                        for (j = 0; j < temp; j++) {
                            lineas.append("-");
                        }lineas.append("+");
                        
                        System.out.println(lineas.toString());
                        System.out.println(lineas(" ", lineas.toString()));
                        System.out.println(lineas("Valor", lineas.toString()));
                        System.out.println(lineas(Integer.toString(dec), lineas.toString()));
                        
                        //Operaciones para encontrar el numero HEX
                        System.out.println(lineas(" ", lineas.toString()));
                        System.out.println(lineas("Operaciones", lineas.toString()));
                        
                        ArrayList <Long> decConverted = new ArrayList();
                        StringBuilder sb = new StringBuilder();
                        long cos = dec, res;
                        do {
                            sb.setLength(0);
                            sb.append(cos).append("/16 = ");
                            res = cos % 16;
                            decConverted.add(res);
                            cos = cos / 16;
                            sb.append(cos).append(" r = ").append(res);
                            System.out.println(lineas(sb.toString(), lineas.toString()));
                        } while (cos != 0);

                        //Resultado de conversion
                        System.out.println(lineas(" ", lineas.toString()));
                        System.out.println(lineas("Resultado", lineas.toString()));
                        
                        StringBuilder resultado = new StringBuilder();
                        sb.setLength(0);
                        for (i = decConverted.size()-1; i >= 0 ; i--) {
                            charAscii = decConverted.get(i);
                            if (charAscii<10) {
                                resultado.append(charAscii);
                            } else {
                                resultado.append((char) (charAscii + 55));
                            }
                        }
                        sb.append(dec).append("=").append(resultado.toString());
                        
                        System.out.println(lineas(sb.toString(), lineas.toString()));
                        System.out.println(lineas(" ", lineas.toString()));
                        System.out.println(lineas.toString());
                        System.out.print("\n");
                    }
                }
            } catch (InputMismatchException e) {
                scan.nextLine();
                System.out.println("Entrada Invalida");
            }

        } while (opc != 3);
        scan.close();
        System.out.println("Adios");

    }

}
