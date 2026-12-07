import java.util.Scanner;
public class Algoritmo14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Datos del problema
        int valorMinimo = 1;       // menor valor permitido
        int valorMaximo = 500;       // mayor valor permitido
        int registrosPorGrupo = 25;      // cada conductor tiene 25 registros
        int registrosFinales = 5;        // ultimos registros del grupo que se revisan como especiales
        int limite1 = 50;            // limites para clasificar
        int limite2 = 200;
        int limite3 = 400;
        int referencia = 200;        // valor de referencia
        // Resultados de la ultima ejecucion (se guardan para poder consultarlos)
        int hayResultados = 0;           // 0 = todavia no hay, 1 = ya hay
        int cantidadGrupos = 0;
        int validos = 0;
        int rechazados = 0;
        float sumaGeneral = 0;
        int mayorGeneral = 0;
        int menorGeneral = 0;
        int cont1 = 0;
        int cont2 = 0;
        int cont3 = 0;
        int cont4 = 0;
        int sobreRef = 0;
        int bajoRef = 0;
        int extremosInferiores = 0;
        int extremosSuperiores = 0;
        int especiales = 0;
        int grupoMayor = 0;
        float promedioMayor = 0;
        int grupoMenor = 0;
        float promedioMenor = 0;
        float promedioGeneral = 0;
        float porcValidos = 0;
        float porcRechazados = 0;
        float porc1 = 0;
        float porc2 = 0;
        float porc3 = 0;
        float porc4 = 0;
        String claseFinal = "";
        int opcion;                      // opcion del menu
        // Ciclo Hacer-Mientras: el menu se muestra al menos una vez
        do {
            System.out.println("===== MENU =====");
            System.out.println("1. Procesar datos (nueva ejecucion)");
            System.out.println("2. Consultar resultados");
            System.out.println("3. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();
            if (opcion == 1) {
                // Nueva ejecucion: todos los acumuladores vuelven a cero
                validos = 0;
                rechazados = 0;
                sumaGeneral = 0;
                mayorGeneral = valorMinimo;
                menorGeneral = valorMaximo;
                cont1 = 0;
                cont2 = 0;
                cont3 = 0;
                cont4 = 0;
                sobreRef = 0;
                bajoRef = 0;
                extremosInferiores = 0;
                extremosSuperiores = 0;
                especiales = 0;
                float promedioAnterior = 0;
                System.out.print("Cantidad de conductores a procesar: ");
                cantidadGrupos = sc.nextInt();
                while (cantidadGrupos < 1) {
                    System.out.println("Error: debe ser al menos 1.");
                    System.out.print("Cantidad de conductores a procesar: ");
                    cantidadGrupos = sc.nextInt();
                }

                // Ciclo exterior: un grupo por cada conductor
                for (int g = 1; g <= cantidadGrupos; g++) {
                    System.out.println("Conductor " + g);
                    // Acumuladores del grupo (independientes de los generales)
                    float sumaGrupo = 0;
                    int mayorGrupo = valorMinimo;
                    int menorGrupo = valorMaximo;
                    int rechazadosGrupo = 0;
                    // Ciclo interior: los 25 registros del grupo
                    for (int r = 1; r <= registrosPorGrupo; r++) {
                        System.out.print("Registro " + r + " (distancia recorrida en kilometros): ");
                        int valor = sc.nextInt();
                        // Mientras el dato sea invalido se vuelve a pedir
                        // (los datos ya procesados no se pierden)
                        while (valor < valorMinimo || valor > valorMaximo) {
                            System.out.println("Error: distancia recorrida debe estar entre " + valorMinimo + " y " + valorMaximo + ".");
                            rechazados++;
                            rechazadosGrupo++;
                            System.out.print("Registro " + r + " (distancia recorrida en kilometros): ");
                            valor = sc.nextInt();
                        }
                        // El dato es valido: se acumula
                        validos++;
                        sumaGrupo = sumaGrupo + valor;

                        // Condiciones simples: valores extremos del grupo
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
                                clasificacion = "Recorrido minimo";
                                extremosInferiores++;
                            } else {
                                clasificacion = "Recorrido corto";
                            }
                            cont1++;
                        } else if (valor < limite2) {
                            clasificacion = "Recorrido medio";
                            cont2++;
                        } else if (valor < limite3) {
                            clasificacion = "Recorrido largo";
                            cont3++;
                        } else {
                            if (valor == valorMaximo) {
                                clasificacion = "Recorrido maximo";
                                extremosSuperiores++;
                            } else {
                                clasificacion = "Recorrido muy largo";
                            }
                            // Registro especial: categoria alta entre los ultimos registros del grupo
                            if (r > registrosPorGrupo - registrosFinales) {
                                especiales++;
                                clasificacion = clasificacion + " (especial)";
                            }
                            cont4++;
                        }
                        System.out.println("  Clasificacion: " + clasificacion);
                    }
                    // Informe parcial del grupo
                    float promedioGrupo = sumaGrupo / registrosPorGrupo;
                    String claseGrupo;
                    if (promedioGrupo < limite1) {
                        claseGrupo = "Recorrido corto";
                    } else if (promedioGrupo < limite2) {
                        claseGrupo = "Recorrido medio";
                    } else if (promedioGrupo < limite3) {
                        claseGrupo = "Recorrido largo";
                    } else {
                        if (rechazadosGrupo == 0) {
                            claseGrupo = "Recorrido muy largo sin errores de captura";
                        } else {
                            claseGrupo = "Recorrido muy largo con errores de captura";
                        }
                    }
                    // Analisis de tendencia y comparacion entre grupos
                    String tendencia;
                    if (g == 1) {
                        tendencia = "primer grupo, no hay con quien comparar";
                        grupoMayor = 1;
                        promedioMayor = promedioGrupo;
                        grupoMenor = 1;
                        promedioMenor = promedioGrupo;
                    } else {
                        if (promedioGrupo > promedioAnterior) {
                            tendencia = "sube";
                        } else if (promedioGrupo < promedioAnterior) {
                            tendencia = "baja";
                        } else {
                            tendencia = "se mantiene";
                        }
                        if (promedioGrupo > promedioMayor) {
                            grupoMayor = g;
                            promedioMayor = promedioGrupo;
                        }
                        if (promedioGrupo < promedioMenor) {
                            grupoMenor = g;
                            promedioMenor = promedioGrupo;
                        }
                    }
                    promedioAnterior = promedioGrupo;
                    System.out.println("Informe parcial de conductor " + g);
                    System.out.println("  Registros validos: " + registrosPorGrupo);
                    System.out.println("  Registros rechazados: " + rechazadosGrupo);
                    System.out.printf("  Promedio: %.2f%n", promedioGrupo);
                    System.out.println("  Mayor valor: " + mayorGrupo);
                    System.out.println("  Menor valor: " + menorGrupo);
                    System.out.println("  Clasificacion del grupo: " + claseGrupo);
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
                // Resultados generales (se evita dividir entre cero)
                if (validos > 0) {
                    promedioGeneral = sumaGeneral / validos;
                    porc1 = cont1 * 100.0f / validos;
                    porc2 = cont2 * 100.0f / validos;
                    porc3 = cont3 * 100.0f / validos;
                    porc4 = cont4 * 100.0f / validos;
                }
                if (validos + rechazados > 0) {
                    porcValidos = validos * 100.0f / (validos + rechazados);
                    porcRechazados = rechazados * 100.0f / (validos + rechazados);
                }
                if (promedioGeneral < limite1) {
                    claseFinal = "Recorrido corto";
                } else if (promedioGeneral < limite2) {
                    claseFinal = "Recorrido medio";
                } else if (promedioGeneral < limite3) {
                    claseFinal = "Recorrido largo";
                } else {
                    claseFinal = "Recorrido muy largo";
                }
                hayResultados = 1;
            }
            // Opcion 2 sin datos guardados
            if (opcion == 2 && hayResultados == 0) {
                System.out.println("Aun no hay resultados. Elija primero la opcion 1.");
            }
            // Informe general: al terminar de procesar o al consultar los resultados
            if ((opcion == 1 || opcion == 2) && hayResultados == 1) {
                System.out.println("INFORME GENERAL");
                System.out.println("  Total procesado: " + (validos + rechazados));
                System.out.println("  Registros validos: " + validos);
                System.out.println("  Registros rechazados: " + rechazados);
                System.out.printf("  Porcentaje de validos: %.2f%%%n", porcValidos);
                System.out.printf("  Porcentaje de rechazados: %.2f%%%n", porcRechazados);
                System.out.printf("  Promedio general: %.2f%n", promedioGeneral);
                System.out.println("  Mayor valor: " + mayorGeneral);
                System.out.println("  Menor valor: " + menorGeneral);
                System.out.println("  Clasificacion final: " + claseFinal);
                System.out.printf("  Recorrido corto: %d (%.2f%%)%n", cont1, porc1);
                System.out.printf("  Recorrido medio: %d (%.2f%%)%n", cont2, porc2);
                System.out.printf("  Recorrido largo: %d (%.2f%%)%n", cont3, porc3);
                System.out.printf("  Recorrido muy largo: %d (%.2f%%)%n", cont4, porc4);
                System.out.println("  Sobre la referencia: " + sobreRef);
                System.out.println("  Bajo la referencia: " + bajoRef);
                System.out.println("  Valores en el limite inferior: " + extremosInferiores);
                System.out.println("  Valores en el limite superior: " + extremosSuperiores);
                System.out.println("  Registros especiales: " + especiales);
                System.out.printf("  Mayor promedio: conductor %d (%.2f)%n", grupoMayor, promedioMayor);
                System.out.printf("  Menor promedio: conductor %d (%.2f)%n", grupoMenor, promedioMenor);
                System.out.printf("  Diferencia entre grupos: %.2f%n", promedioMayor - promedioMenor);
                if (validos == cantidadGrupos * registrosPorGrupo) {
                    System.out.println("  Verificacion: los resultados parciales coinciden con los generales.");
                } else {
                    System.out.println("  Verificacion: hay un error en los conteos.");
                }
            }
            if (opcion == 3) {
                System.out.println("Programa finalizado.");
            }
            if (opcion < 1 || opcion > 3) {
                System.out.println("Opcion invalida. Elija 1, 2 o 3.");
            }
        } while (opcion != 3);
        sc.close();
    }
}