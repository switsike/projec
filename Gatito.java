import java.util.Scanner;
public class Gatito {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean continuar=true;
		char[][] tablero=new char[3][3];

        for(int i=0; i<tablero.length; i++)
            for(int j=0; j<tablero.length; j++) {
                tablero[i][j]=' ';
            }

			System.out.println("-------------");
			for(int i=0; i<3; i++) {
				System.out.print("| ");
				for(int j=0; j<3; j++) {
					System.out.print(tablero[i][j]+" | ");
				}
				System.out.println("\n-------------");
            }
        do{
		System.out.println("Jugador 1 ingrese un numero de fila(1-3):");//Se ingresa el la ficha en la posicion
		int fila=sc.nextInt()-1;
		System.out.println("Jugador 1 ingrese un numero de columna(1-3):");
		int columna=sc.nextInt()-1;
        char jugador='X';
        while(tablero[fila][columna]=='X' || tablero[fila][columna]=='O') {
            System.out.println("Espacio ocupado, intente de nuevo.");
            System.out.println("");
            System.out.println("Jugador 1 ingrese denuevo un numero de fila(1-3):");//Se ingresa el la ficha en la posicion
		    fila=sc.nextInt()-1;
		    System.out.println("Jugador 1 ingrese denuevo un numero de columna(1-3):");
		    columna=sc.nextInt()-1;
        }
        tablero[fila][columna]=jugador;
		for(int i=0; i<tablero.length; i++) {
			for(int j=0; j<tablero.length; j++) {
					System.out.println("-------------");
					for(i=0; i<3; i++) {
						System.out.print("| ");
						for(j=0; j<3; j++) {
							System.out.print(tablero[i][j]+" | ");
						}
						System.out.println("\n-------------");
					}

			}
		}
		System.out.println("Ficha colocada en el espacio: ("+(fila+1)+","+(columna+1)+")");
        if(tablero[0][0]=='X' && tablero[0][1]=='X' && tablero[0][2]=='X' || tablero[1][0]=='X' && tablero[1][1]=='X' && tablero[1][2]=='X' || tablero[2][0]=='X' && tablero[2][1]=='X' && tablero[2][2]=='X' || tablero[0][0]=='X' && tablero[1][0]=='X' && tablero[2][0]=='X' ||tablero[0][1]=='X' && tablero[1][1]=='X' && tablero[2][1]=='X' ||tablero[0][2]=='X' && tablero[1][2]=='X' && tablero[2][2]=='X' || tablero[0][0]=='X' && tablero[1][1]=='X' && tablero[2][2]=='X' ||tablero[0][2]=='X' && tablero[1][1]=='X' && tablero[2][0]=='X') {
            System.out.println("El jugador 1 gano!");
            continuar=false;
        }
        else
        {
            for(int i=0;i<tablero.length;i++) {
                for(int j=0;j<tablero.length;j++) {
                    if(tablero[i][j]==' ') {
            
                    }else {
                        if(i==2 && j==2) {
                            System.out.println("Empate!");
                            continuar=false;
                        }
                    }
                }
            }
        }
        if(continuar)
        {
        System.out.println("Jugador 2 ingrese un numero de fila(1-3):");//Se ingresa el la ficha en la posicion
		fila=sc.nextInt()-1;
		System.out.println("Jugador 2 ingrese un numero de columna(1-3):");
		columna=sc.nextInt()-1;
        while(tablero[fila][columna]=='X' || tablero[fila][columna]=='O') {
            System.out.println("Espacio ocupado, intente de nuevo.");
            System.out.println("");
            System.out.println("Jugador 2 ingrese denuevo un numero de fila(1-3):");//Se ingresa el la ficha en la posicion
		    fila=sc.nextInt()-1;
		    System.out.println("Jugador 2 ingrese denuevo un numero de columna(1-3):");
		    columna=sc.nextInt()-1;
        }
        jugador='O';
        tablero[fila][columna]=jugador;
		for(int i=0; i<tablero.length; i++) {
			for(int j=0; j<tablero.length; j++) {
					System.out.println("-------------");
					for(i=0; i<3; i++) {
						System.out.print("| ");
						for(j=0; j<3; j++) {
							System.out.print(tablero[i][j]+" | ");
						}
						System.out.println("\n-------------");
					}

			}
		}
		System.out.println("Ficha colocada en el espacio: ("+(fila+1)+","+(columna+1)+")");
        if(tablero[0][0]=='O' && tablero[0][1]=='O' && tablero[0][2]=='O' || tablero[1][0]=='O' && tablero[1][1]=='O' && tablero[1][2]=='O' || tablero[2][0]=='O' && tablero[2][1]=='O' && tablero[2][2]=='O' || tablero[0][0]=='O' && tablero[1][0]=='O' && tablero[2][0]=='O' ||tablero[0][1]=='O' && tablero[1][1]=='O' && tablero[2][1]=='O' ||tablero[0][2]=='O' && tablero[1][2]=='O' && tablero[2][2]=='O' || tablero[0][0]=='O' && tablero[1][1]=='O' && tablero[2][2]=='O' ||tablero[0][2]=='O' && tablero[1][1]=='O' && tablero[2][0]=='O') {
            System.out.println("El jugador 2 gano!");
            continuar=false;
        }
    }

    } while(continuar);
	}
}
