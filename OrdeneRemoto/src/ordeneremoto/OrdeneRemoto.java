/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ordeneremoto;

/**
 *
 * @author Carlos Augusto Neto
 */


public class OrdeneRemoto {
    
    //METODO DE INSERTIONSORT
     public static void insertionSort( int array[]) {
     int n = array.length;
     for ( int j = 1; j < n; j++) {
     int key = array[j];
     int i = j- 1;
     while ( (i > - 1) && ( array [i] > key ) ) {
     array [i+ 1] = array [i];
     i--;
     }
     array[i+ 1] = key;
     }
  }
     //METODO DA PESQUISA BINARIA OUBINARY SEARCH
    public static void binarySearch( int arr[], int first, int last, int key){
        int mid = (first + last)/ 2;
        while ( first <= last ){
        if ( arr[mid] < key ){
        first = mid + 1;
        } else if ( arr[mid] == key ){
        System.out.println( "O Indice do número é: " + mid);
        break;
        } else{
        last = mid - 1;
        }
        mid = (first + last)/ 2;
        }
        if ( first > last ){
        System.out.println( "Elemento não Existe!" );
        }
   }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int [] arr1 = { 9 , 14, 3, 2, 43 , 11, 58, 22};
        System.out.println( "Insert Sort" );
        for( int i:arr1){
        System.out.print(i+ " " );
        }
        System.out.println();
        insertionSort(arr1); //sorting array using insertion sort
                System.out.println( "Ordenação do Insertion Sort" );
        for( int i:arr1){
        System.out.print(i+ " " );
        }
        
        int key = 19 ;
        int last=arr1.length- 1;
        binarySearch(arr1, 0,last,key);


        
    }
    
}
