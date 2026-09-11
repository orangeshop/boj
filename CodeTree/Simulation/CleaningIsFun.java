package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class CleaningIsFun {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static ArrayList<Integer> ls = new ArrayList<>();
    static int N, answer;

    static int[][] board;

    /*
     * 00 01 02
     * 10 11 12
     * 20 21 22
     * */
    static int[][] P = {{0, -1}, {1, 0}, {0, 1}, {-1, 0}};

    static void init() {
        for (int i = 1; i <= N; i++) {
            ls.add(i);
            ls.add(i);
        }
        ls.add(N);
    }

    static class Pair {
        int x;
        int y;

        public Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "x=" + x +
                    ", y=" + y +
                    '}';
        }
    }

    public static void main(String[] args) throws IOException {
        input();
        init();

        solve();

        System.out.println(answer);
    }

    private static void solve() {
        move();


//        for (int i = 0; i < N; i++) {
//            for (int k = 0; k < N; k++) {
//                System.out.print(board[i][k] + " ");
//            }
//            System.out.println();
//        }
    }

    static void move() {
        ArrayDeque<Pair> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[N][N];

        q.add(new Pair(N / 2, N / 2));
        vis[N / 2][N / 2] = true;

        int dir = 0;
        int idx = 0;
        int cnt = 0;

        int count = 0;

        while (!q.isEmpty()) {
            Pair cur = q.removeFirst();
//            if (count == 3) break;
//            count++;

//            System.out.println(cur);

            if (cnt == ls.get(idx)) {
                cnt = 0;
                dir++;
                idx++;
                if (dir >= 4) {
                    dir = 0;
                }
            }
            int nx = cur.x + P[dir][0];
            int ny = cur.y + P[dir][1];

            if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
            if (vis[nx][ny]) continue;

            clean(nx, ny, dir);
            q.add(new Pair(nx, ny));
            vis[nx][ny] = true;
            cnt++;
        }
    }

    static void clean(int x, int y, int dir) {
        /*
         * 00 01 02 03 04
         * 10 11 12 13 14
         * 20 21 22 23 24
         * 30 31 32 33 34
         * 40 41 42 43 44
         * */
        int[][][] cArr = {
                // 왼쪽
                {{-2, 0, 2},
                {-1, -1, 10}, {-1, 0, 7}, {-1, 1, 1},
                {0, -2, 5},
                {1, -1, 10}, {1, 0, 7}, {1, 1, 1},
                {2, 0, 2},
                // a
                {0, -1, 0}},



                // 아래
                {
                    {0,-2,2},
                    {1,-1,10},{0,-1,7},{-1,-1,1},
                    {2,0,5},
                    {1,1,10},{0,1,7},{-1,1,1},
                    {0,2,2},
                    // a
                    {1,0,0}
                },

                // 오른쪽
                {
                    {-2, 0, 2},
                    {-1, -1, 1}, {-1, 0, 7}, {-1, 1, 10},
                    {0, 2, 5},
                    {1, -1, 1}, {1, 0, 7}, {1, 1, 10},
                    {2, 0, 2},
                    // a
                    {0, 1, 0}
                },

                // 위쪽
                {
                        {0,-2,2},
                        {1,-1,1},{0,-1,7},{-1,-1,10},
                        {-2,0,5},
                        {1,1,1},{0,1,7},{-1,1,10},
                        {0,2,2},
                        // a
                        {-1,0,0}
                }
        };



        ArrayDeque<Pair> q = new ArrayDeque<>();
        q.add(new Pair(x, y));

        int sum = 0;

        int out = 0;

        for (int[] nxt : cArr[dir]) {
            int nx = x + nxt[0];
            int ny = y + nxt[1];

            if (nx < 0 || nx >= N || ny < 0 || ny >= N) {
                out += (int) (board[x][y] * (nxt[2] * 0.01));
                continue;
            }

            int r = (int) (board[x][y] * (nxt[2] * 0.01));

//            System.out.println(nx + " " + ny + " " + r);
            board[nx][ny] += r;
            sum += r;
        }

        int nx = x + cArr[dir][9][0];
        int ny = y + cArr[dir][9][1];


        if ((nx >= 0 && nx < N) && (ny >= 0 && ny < N)) {
            System.out.println(sum);
            board[nx][ny] += (board[x][y] - sum - out);
        } else {
            out += (board[x][y] - sum - out);
        }
        board[x][y] = 0;
        answer += out;
    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());

        board = new int[N][N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 0; k < N; k++) {
                board[i][k] = Integer.parseInt(st.nextToken());
            }
        }
    }
}
