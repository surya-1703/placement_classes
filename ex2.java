import java.util.*;

public class ex2{
    public static void rankPlayers(String[] players, int[] scores) {
        Integer[] index = new Integer[players.length];

        for (int i = 0; i < index.length; i++) {
            index[i] = i;
        }

        Arrays.sort(index, (a, b) -> {
            if (scores[a] != scores[b]) {
                return Integer.compare(scores[b], scores[a]);
            }

            return players[a].compareToIgnoreCase(players[b]);
        });

        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < index.length; i++) {
            sortedPlayers[i] = players[index[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {
        String[] players = {"Surya", "Arun", "Bala"};
        int[] scores = {90, 95, 90};

        rankPlayers(players, scores);

        System.out.println(Arrays.toString(players));
        System.out.println(Arrays.toString(scores));
    }
}