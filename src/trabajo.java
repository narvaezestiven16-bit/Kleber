import java.util.Scanner;

        public static void main (String[] args) {
            // TODO Auto-generated method stub

            int n;
            double suma =0.0;
            var contIntentosError = 0;
          Scanner input = new Scanner(System.in);

            var cont = 0;
            var genNum = 2;
            boolean esPrimo;

            var primero= 0;
            var segundo = 1;
            int fibo;

            var signo = -1;
            var contTermMismoSigno = 0;
            var cuandoCambiarSigno = 1;

            do {
                System.out.print("Ingrese n: ");
                n= input.nextInt();
                if(n <= 0) {
                    System.out.println("Error n no puede ser menor o igual a 0");
                    contIntentosError ++;

                }
            } while(n <= 0 && contIntentosError < 3);
            if(contIntentosError != 3) {
                while (cont < n) {
                    esPrimo =true;
                    for (var pDiv = 2; pDiv< genNum; pDiv++) {
                        if(genNum % pDiv ==0) {
                            esPrimo = false;
                        }
                    }
                    if (esPrimo) {
                        cont = cont + 1;
                        if (cont == 1) {
                            System.out.printf("Primo: %d, Natural: %d,Signo: %d%n",
                                    genNum,
                                    cont,
                                    signo);
                        }else {

                            if (cont ==2) {
                                fibo = segundo;
                            } else {
                                fibo = primero + segundo;
                                primero = segundo;
                                segundo = fibo;
                            }
                            boolean tieneRaiz = (cont == 2 ||cont == 4 ||cont==5 ||(cont>=9 && cont<=13));
                            if (tieneRaiz){
                                double terminoMatematico = 0.0;
                                terminoMatematico = Math.sqrt((genNum * 1.0)/fibo);

                            }

                            System.out.printf("Primo: %d, Natural: %d, fibo: %d,Signo: %d%n",
                                    genNum,
                                    cont,
                                    fibo,
                                    signo);
                            contTermMismoSigno = contTermMismoSigno + 1;
                            if (contTermMismoSigno== cuandoCambiarSigno) {
                                signo = signo *-1;
                                contTermMismoSigno = 0;
                                cuandoCambiarSigno = cuandoCambiarSigno + 1;
                            }
                        }

                    }
                    genNum = genNum + 1;

                }
                System.out.printf("S = %f%n" ,suma);
            }else{
                System.out.println("Nro Intentos alcanzados. Adios");
            }
}
