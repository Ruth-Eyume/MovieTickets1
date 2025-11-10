//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        String [] movies = {"Napoleon", "Oppenheimer"};
        int [][] totalSales= {
                {3000, 1500, 1700},
                {3500, 1200, 1600}
        };

        System.out.println("MOVIE TICKET SALES REPORT - 2024");

        System.out.printf("%21s%10s%10s\n", "Jan", "Feb", "Mar");
        System.out.println("***********************************************");

        for (int i = 0; i<movies.length; i++){
            System.out.printf("%-10s\t%10s%10s%10s\n", movies[i], totalSales[i][0], totalSales[i][1], totalSales[i][2]);

        }
        System.out.println();
        MovieTickets movieTickets = new MovieTickets();
        movieTickets.TotalMovieSales(totalSales);
        System.out.println();
        movieTickets.TopMovie(movies,totalSales);
    }
}