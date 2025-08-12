// import javax.swing.*;
// import java.awt.*;
// import javax.swing.border.Border;
// import javax.swing.border.LineBorder;
// public class S{
//     final static int N=9;
//     static JLabel[][] jlabel=new JLabel[N][N];
//     static int board[][] = {
//         {5, 3, 0, 0, 7, 0, 0, 0, 0},
//         {6, 0, 0, 1, 9, 5, 0, 0, 0},
//         {0, 9, 8, 0, 0, 0, 0, 6, 0},
//         {8, 0, 0, 0, 6, 0, 0, 0, 3},
//         {4, 0, 0, 8, 0, 3, 0, 0, 1},
//         {7, 0, 0, 0, 2, 0, 0, 0, 6},
//         {0, 6, 0, 0, 0, 0, 2, 8, 0},
//         {0, 0, 0, 4, 1, 9, 0, 0, 5},
//         {0, 0, 0, 0, 8, 0, 0, 7, 9}
//     };
//     public void  mat(){ 
include java.util.*;

public static void main(){
    int mat[][] ={(1,2,3),(1,4,5),(1,4,5)};
    for (int i=0;i<4;i++){
        for (int j=0;j<4;j++){
            System.out.println(mat[i][j]);
        }
    }
}
