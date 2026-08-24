package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class TreeEradication {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static final int WALL = Integer.MAX_VALUE;

    static int N, M, K, C;
    static int[][] board;

    static int answer = 0;

    static class Pair {
        int x;
        int y;
        int cnt;

        public Pair(int x, int y, int cnt) {
            this.x = x;
            this.y = y;
            this.cnt = cnt;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "x=" + x +
                    ", y=" + y +
                    ", cnt=" + cnt +
                    '}';
        }
    }

    // 벽 -> -1 인데 이거를 야예 큰 수로 박어 버리는 걸로 대체하고

    // 제초제 뿌린 땅은 음수에서 부터 올라오는 식으로 처리 하는 걸로

    /*
     * 00 01 02
     * 10 11 12
     * 20 21 22
     * */
    static int[][] P = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
    static int[][] P2 = {{-1, 1}, {1, 1}, {1, -1}, {-1, -1}};

    static void treeDiv() {
        int[][] tmp = new int[N][N];
        int[][] tmp2 = new int[N][N];


        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                if (board[i][k] <= 0 || board[i][k] == WALL) continue;

                int empty = 0;
                int tree = 0;

                for (int[] nxt : P) {
                    int nx = i + nxt[0];
                    int ny = k + nxt[1];

                    if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                    if (board[nx][ny] > 0 && board[nx][ny] != WALL) {
                        tree++;
                    } else if (board[nx][ny] == 0) {
                        empty++;
                    }
                }

                tmp2[i][k] = tree;

//                System.out.println(i + " " + k + " " + empty);
                tmp2[i][k] = tree;

                if (empty == 0) continue;
                for (int[] nxt : P) {
                    int nx = i + nxt[0];
                    int ny = k + nxt[1];

                    if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                    if (board[nx][ny] != 0) continue;

                    tmp[nx][ny] += ((board[i][k] + tmp2[i][k]) / empty);

                }
            }
        }

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                board[i][k] += (tmp2[i][k] + tmp[i][k]);
            }
        }

//        for (int i = 0; i < N; i++) {
//            for (int k = 0; k < N; k++) {
//                System.out.print(board[i][k] + " ");
//            }
//            System.out.println();
//        }
    }

    static void jecho() {
        int[][] cnt = new int[N][N];


        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                if (board[i][k] <= 0 || board[i][k] == WALL) continue;

                // 대각선 4방향 k 만큼 이동

                // 제귀?


                int result = board[i][k];

                for (int[] nxt : P2) {
                    for (int j = 1; j <= K; j++) {
                        int nx = i + (nxt[0] * j);
                        int ny = k + (nxt[1] * j);

                        if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;

                        if (board[nx][ny] == WALL || board[nx][ny] <= 0) break;
                        result += Math.max(board[nx][ny], 0);
                    }
                }

                cnt[i][k] = result;
            }
        }

        ArrayList<Pair> ls = new ArrayList<>();

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                if (cnt[i][k] <= 0) continue;
                ls.add(new Pair(i, k, cnt[i][k]));
            }
        }

        ls.sort((o1, o2) -> {
            if (o1.cnt == o2.cnt) {
                if (o1.x == o2.x) {
                    return o1.y - o2.y;
                }
                return o1.x - o2.x;
            }
            return o2.cnt - o1.cnt;
        });

        if (ls.isEmpty()) return;
        Pair cur = ls.get(0);

//        System.out.println("----------be--------");
//        for (int i = 0; i < N; i++) {
//            for (int k = 0; k < N; k++) {
//                System.out.print(board[i][k] == WALL ? "W " : board[i][k] + " ");
//            }
//            System.out.println();
//        }

        answer += cur.cnt;

//        System.out.println("cur " + cur);
        board[cur.x][cur.y] = -C - 1;

        for (int[] nxt : P2) {
            for (int j = 1; j <= K; j++) {
                int nx = cur.x + (nxt[0] * j);
                int ny = cur.y + (nxt[1] * j);

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                if (board[nx][ny] == WALL) break;
                if (board[nx][ny] == WALL) break;

                int before = board[nx][ny];

                board[nx][ny] = -C - 1;

                if (before <= 0) break;
            }
        }


//        System.out.println("--------af ----------");
//        for (int i = 0; i < N; i++) {
//            for (int k = 0; k < N; k++) {
//                System.out.print(board[i][k] == WALL ? "W " : board[i][k] + " ");
//            }
//            System.out.println();
//        }

    }

    static void removeJecho() {
        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                if (board[i][k] < 0) {
                    board[i][k]++;
                }
            }
        }
    }


    public static void main(String[] args) throws IOException {
        input();

        for (int T = 0; T < M; T++) {
            treeDiv();

            jecho();

            removeJecho();
        }

        System.out.println(answer);
    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        board = new int[N][N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 0; k < N; k++) {
                board[i][k] = Integer.parseInt(st.nextToken());

                if (board[i][k] == -1) {
                    board[i][k] = WALL;
                }
            }
        }


    }
}
