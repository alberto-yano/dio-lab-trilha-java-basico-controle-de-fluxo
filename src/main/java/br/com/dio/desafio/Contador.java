package br.com.dio.desafio;

import java.util.Scanner;

public class Contador {

  static void main() {

    try( Scanner terminal = new Scanner( System.in ) ) {
      int parametroUm   = getInteger( "Digite o primeiro parâmetro: ", terminal );
      int parametroDois = getInteger( "Digite o segundo parâmetro: ", terminal );

      //chamando o método contendo a lógica de contagem
      contar( parametroUm, parametroDois );

    }
    catch( ParametrosInvalidosException exception ) {
      //imprimir a mensagem: O segundo parâmetro deve ser maior que o primeiro
      System.err.println( exception.getMessage() );
    }

  }

  static int getInteger( String titulo, Scanner input ) {
    do {
      System.out.print( titulo );
      try {
        return Integer.parseInt( input.nextLine() );
      }
      catch( NumberFormatException _ ) {
        System.out.println( "Valor inválido. Tente novamente." );
      }
    } while( true );
  }

  static void contar( int parametroUm, int parametroDois ) throws ParametrosInvalidosException {
    //validar se parametroUm é MAIOR que parametroDois e lançar a exceção
    if( parametroUm >= parametroDois ) {
      throw new ParametrosInvalidosException( "O segundo parâmetro deve ser maior que o primeiro" );
    }

    int contagem = parametroDois - parametroUm;
    //realizar o for para imprimir os números com base na variável contagem
    for( int i = 0; i < contagem; i++ ) {
      System.out.printf( "Imprimindo o número %d\n", i + 1 );
    }
  }

}
