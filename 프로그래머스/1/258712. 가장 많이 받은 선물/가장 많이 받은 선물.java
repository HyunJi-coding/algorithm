
class Solution {
    public int solution(String[] friends, String[] gifts) {
        int n = friends.length;

        int[][] gift = new int[n][n];
        int[] give = new int[n];
        int[] receive = new int[n];

        for (String g : gifts) {
            String[] arr = g.split(" ");

            int from = 0;
            int to = 0;

            for (int i = 0; i < n; i++) {
                if (friends[i].equals(arr[0])) from = i;
                if (friends[i].equals(arr[1])) to = i;
            }

            gift[from][to]++;
            give[from]++;
            receive[to]++;
        }

        int[] score = new int[n];

        for (int i = 0; i < n; i++) {
            score[i] = give[i] - receive[i];
        }

        int answer = 0;


        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 0; j < n; j++) {
                if (i == j) continue;

                if (gift[i][j] > gift[j][i]) {
                    count++;
                } else if (gift[i][j] == gift[j][i]) {
                    if (score[i] > score[j]) {
                        count++;
                    }
                }
            }

            answer = Math.max(answer, count);
        }

        return answer;
    }
}
