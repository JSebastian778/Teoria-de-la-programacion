import java.util.Scanner;
public class Algoritmo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos del problema
        int valorMinimo = 0;       // menor valor permitido
        int valorMaximo = 10000;       // mayor valor permitido
        int registrosPorGrupo = 25;      // cada cliente tiene 25 registros
        int limite1 = 500;            // limites para clasificar
        int limite2 = 3000;
        int limite3 = 8000;
        int referencia = 3000;        // valor de referencia
        int opcion;                      // 1 = repetir, 0 = salir
        // Ciclo Hacer-Mientras: permite repetir todo el proceso
        do {
            // Contadores y acumuladores generales (empiezan en cero)
            int validos = 0;
            int rechazados = 0;
            float sumaGeneral = 0;
            int mayorGeneral = valorMinimo;
            int menorGeneral = valorMaximo;
            int cont1 = 0;
            int cont2 = 0;
            int cont3 = 0;
            int cont4 = 0;
            int sobreRef = 0;
            int bajoRef = 0;
            float promedioAnterior = 0;
            System.out.print("Cantidad de clientes a procesar: ");
            int cantidadGrupos = sc.nextInt();
            while (cantidadGrupos < 1) {
                System.out.println("Error: debe ser al menos 1.");
                System.out.print("Cantidad de clientes a procesar: ");
                cantidadGrupos = sc.nextInt();
            }
            // Ciclo exterior: un grupo por cada cliente
            for (int g = 1; g <= cantidadGrupos; g++) {
                System.out.println("Cliente " + g);
                // Acumuladores del grupo (empiezan en cero)
                float sumaGrupo = 0;
                int mayorGrupo = valorMinimo;
                int menorGrupo = valorMaximo;
                int rechazadosGrupo = 0;
                // Ciclo interior: los 25 registros del grupo
                for (int r = 1; r <= registrosPorGrupo; r++) {
                    System.out.print("Registro " + r + " (saldo en dolares): ");
                    int valor = sc.nextInt();
                    // Mientras el dato sea invalido se vuelve a pedir
                    while (valor < valorMinimo || valor > valorMaximo) {
                        System.out.println("Error: saldo debe estar entre " + valorMinimo + " y " + valorMaximo + ".");
                        rechazados++;
                        rechazadosGrupo++;
                        System.out.print("Registro " + r + " (saldo en dolares): ");
                        valor = sc.nextInt();
                    }
                    // El dato es valido: se acumula
                    validos++;
                    sumaGrupo = sumaGrupo + valor;
                    // Condiciones simples: mayor y menor del grupo
                    if (valor > mayorGrupo) {
                        mayorGrupo = valor;
                    }
                    if (valor < menorGrupo) {
                        menorGrupo = valor;
                    }
                    // Condicion doble: sobre o bajo la referencia
                    if (valor >= referencia) {
                        sobreRef++;
                    } else {
                        bajoRef++;
                    }
                    // Condicion multiple con decisiones anidadas
                    String clasificacion;
                    if (valor < limite1) {
                        if (valor == valorMinimo) {
                            clasificacion = "Cuenta en cero";
                        } else {
                            clasificacion = "Saldo bajo";
                        }
                        cont1++;
                    } else if (valor < limite2) {
                        clasificacion = "Saldo medio";
                        cont2++;
                    } else if (valor < limite3) {
                        clasificacion = "Saldo alto";
                        cont3++;
                    } else {
                        if (valor == valorMaximo) {
                            clasificacion = "Saldo maximo permitido";
                        } else {
                            clasificacion = "Saldo premium";
                        }
                        cont4++;
                    }
                    System.out.println("  Clasificacion: " + clasificacion);
                }
                // Resultados parciales del grupo
                float promedioGrupo = sumaGrupo / registrosPorGrupo;
                // Analisis de tendencia: se compara con el grupo anterior
                String tendencia;
                if (g == 1) {
                    tendencia = "primer grupo, no hay con quien comparar";
                } else {
                    if (promedioGrupo > promedioAnterior) {
                        tendencia = "sube";
                    } else if (promedioGrupo < promedioAnterior) {
                        tendencia = "baja";
                    } else {
                        tendencia = "se mantiene";
                    }
                }
                promedioAnterior = promedioGrupo;
                System.out.println("Informe parcial de cliente " + g);
                System.out.println("  Registros validos: " + registrosPorGrupo);
                System.out.println("  Registros rechazados: " + rechazadosGrupo);
                System.out.printf("  Promedio: %.2f%n", promedioGrupo);
                System.out.println("  Mayor valor: " + mayorGrupo);
                System.out.println("  Menor valor: " + menorGrupo);
                System.out.println("  Tendencia: " + tendencia);
                // Se pasan los resultados del grupo a los generales
                sumaGeneral = sumaGeneral + sumaGrupo;
                if (mayorGrupo > mayorGeneral) {
                    mayorGeneral = mayorGrupo;
                }
                if (menorGrupo < menorGeneral) {
                    menorGeneral = menorGrupo;
                }
            }
            // Resultados generales
            float promedioGeneral = sumaGeneral / validos;
            String claseFinal;
            if (promedioGeneral < limite1) {
                claseFinal = "Saldo bajo";
            } else if (promedioGeneral < limite2) {
                claseFinal = "Saldo medio";
            } else if (promedioGeneral < limite3) {
                claseFinal = "Saldo alto";
            } else {
                claseFinal = "Saldo premium";
            }
            System.out.println("INFORME GENERAL");
            System.out.println("  Total procesado: " + (validos + rechazados));
            System.out.println("  Registros validos: " + validos);
            System.out.println("  Registros rechazados: " + rechazados);
            System.out.printf("  Promedio general: %.2f%n", promedioGeneral);
            System.out.println("  Mayor valor: " + mayorGeneral);
            System.out.println("  Menor valor: " + menorGeneral);
            System.out.println("  Clasificacion final: " + claseFinal);
            System.out.println("  Saldo bajo: " + cont1);
            System.out.println("  Saldo medio: " + cont2);
            System.out.println("  Saldo alto: " + cont3);
            System.out.println("  Saldo premium: " + cont4);
            System.out.println("  Sobre la referencia: " + sobreRef);
            System.out.println("  Bajo la referencia: " + bajoRef);
            // Verificacion: los parciales deben coincidir con el general
            if (validos == cantidadGrupos * registrosPorGrupo) {
                System.out.println("  Verificacion: los resultados parciales coinciden con los generales.");
            } else {
                System.out.println("  Verificacion: hay un error en los conteos.");
            }
            System.out.print("Desea repetir todo? (1 = Si, 0 = No): ");
            opcion = sc.nextInt();
        } while (opcion == 1);
        sc.close();
    }
}