public class MovieTickets implements IMovieTickets{
    @Override
    public int TotalMovieSales(int[][] movieTicketSales) {
        int Total = 0;
        String[] movies = {"Napoleon", "Oppenheimer"};

        for (int i = 0; i < movieTicketSales.length; i++) {
            Total = movieTicketSales[i][0] + movieTicketSales[i][1] + movieTicketSales[i][2];

            System.out.println("Total movie ticket sales for " + movies[i] + ":" + Total);
        }
        return Total;
    }
    @Override
    public String TopMovie(String[] movie, int [][] totalSales) {
        int total;
        int highest = 0;
        String highestMovie = "";
        for (int i = 0; i < movie.length; i++) {
            for (int x = 0; x < totalSales.length; x++) {
                total = totalSales[i][0] + totalSales[i][1] + totalSales[i][2];
                if (total > highest) {
                    highest = total;
                    highestMovie = movie[i];
                }
            }
        }
        System.out.println("Top performing movie: " + highestMovie);

        return highestMovie;
    }
}
