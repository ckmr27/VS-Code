public class main7 {
    public static void main(String[] args){
        double a[][]={
            {1,1,1,4},
        {-1,-1,0,0}
    };
    int m=1;
    int n=3;
    int row=0;
    int col=0;
    while (true) { 
        for(int j=0;j<n;j++){
            if(a[m][j]==1){
                col=j;
                break;
            }
        }
        if(col==-1){
            break;
        }
        double min=9999;
        for(int i=0;i<m;i++){
            if(a[i][col]>0){
                double r=a[i][n]/a[i][col];
                if(r<min){
                    min=r;
                    row=i;
                }
            }
        }
    }
    double pivot=a[row][col];
    for(int j=0;j<n;j++){
        a[row][j]/=pivot;
    }
    for(int i=0;i<=m;i++){
        if(i!=row){
            double factor=a[i][col];
            for(int j=0;j<=n;j++){
                a[i][j]-=factor*a[row][j];
            }
        }
    }
    System.out.println("Maximum value of Z="+a[m][n]);
    }
}
