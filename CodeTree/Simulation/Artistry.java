package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class Artistry {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    // 쪼개서 돌리는 걸로 해서 나중에 조립하는 형식으로 하면 될 듯?

    static int N;
    static int[][] board;

    static int answer = 0;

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

    static class Value {
        int num;
        int cnt;
        int group;
        int[] bound;

        public Value(int num, int cnt, int group) {
            this.num = num;
            this.cnt = cnt;
            this.group = group;
        }


        @Override
        public String toString() {
            return "Value{" +
                    "num=" + num +
                    ", cnt=" + cnt +
                    ", group=" + group +
                    ", bound=" + Arrays.toString(bound) +
                    '}';
        }
    }

    public static void main(String[] args) throws IOException {
        input();

        for(int T =0; T < 4; T++) {
            makeGroup();

            cycle();

//            System.out.println(answer);
        }

        System.out.println(answer);

    }

    static void cycle() {
        int[][] tmp = new int[N][N];

        // 가운데 십자가
        int[][] cross = new int[N][N];

        for (int i = 0; i < N; i++) {
            cross[N / 2][i] = board[N / 2][i];
        }

        for (int i = 0; i < N; i++) {
            cross[i][N / 2] = board[i][N / 2];
        }

        int[][] tmpCross = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                tmpCross[i][k] = cross[k][N - 1 - i];
            }
        }

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
//                System.out.print(tmpCross[i][k] + " ");

                tmp[i][k] = tmpCross[i][k];

            }
//            System.out.println();
        }

        // 양 모서리
        // 0,0

//        System.out.println("0, 0");
        int[][] tmp1 = new int[N / 2][N / 2];
        int[][] tmp1_1 = new int[N / 2][N / 2];

        for (int i = 0; i < N / 2; i++) {
            for (int k = 0; k < N / 2; k++) {
                tmp1[i][k] = board[i][k];
            }
        }

        for (int i = 0; i < N / 2; i++) {
            for (int k = 0; k < N / 2; k++) {
                tmp1_1[i][k] = tmp1[(N / 2) - 1 - k][i];
//                System.out.print(tmp1_1[i][k]);
            }
//            System.out.println();
        }

        for (int i = 0; i < N / 2; i++) {
            for (int k = 0; k < N / 2; k++) {
                tmp[i][k] = tmp1_1[i][k];
            }
        }


        // N/2,N
//        System.out.println("0, N/2");
        int[][] tmp2 = new int[N / 2][N / 2];
        int[][] tmp2_1 = new int[N / 2][N / 2];

        for (int i = 0; i < N / 2; i++) {
            for (int k = (N / 2) + 1; k < N; k++) {
                tmp2[i][Math.abs(((N / 2) + 1) - k)] = board[i][k];
            }
        }

        for (int i = 0; i < N / 2; i++) {
            for (int k = 0; k < N / 2; k++) {
                tmp2_1[i][k] = tmp2[(N / 2) - 1 - k][i];
//                System.out.print(tmp2_1[i][k]);
            }
//            System.out.println();
        }

        for (int i = 0; i < N / 2; i++) {
            for (int k = (N / 2) + 1; k < N; k++) {
                tmp[i][k] = tmp2_1[i][Math.abs(((N / 2) + 1) - k)];
            }
        }


//        System.out.println("N/2, 0");
        int[][] tmp3 = new int[N / 2][N / 2];
        int[][] tmp3_1 = new int[N / 2][N / 2];

        for (int i = (N / 2) + 1; i < N; i++) {
            for (int k = 0; k < N / 2; k++) {
                tmp3[Math.abs(((N / 2) + 1) - i)][k] = board[i][k];
            }
        }

        for (int i = 0; i < N / 2; i++) {
            for (int k = 0; k < N / 2; k++) {
                tmp3_1[i][k] = tmp3[(N / 2) - 1 - k][i];
//                System.out.print(tmp3_1[i][k]);
            }
//            System.out.println();
        }

        for (int i = (N / 2) + 1; i < N; i++) {
            for (int k = 0; k < N / 2; k++) {
                tmp[i][k] = tmp3_1[Math.abs(((N / 2) + 1) - i)][k];
            }
        }


//        System.out.println("N/2, n/2");
        int[][] tmp4 = new int[N / 2][N / 2];
        int[][] tmp4_1 = new int[N / 2][N / 2];

        for (int i = (N / 2) + 1; i < N; i++) {
            for (int k = (N / 2) + 1; k < N; k++) {
                tmp4[Math.abs(((N / 2) + 1) - i)][Math.abs(((N / 2) + 1) - k)] = board[i][k];
            }
        }

        for (int i = 0; i < N / 2; i++) {
            for (int k = 0; k < N / 2; k++) {
                tmp4_1[i][k] = tmp4[(N / 2) - 1 - k][i];
//                System.out.print(tmp4_1[i][k]);
            }
//            System.out.println();
        }

        for (int i = (N / 2) + 1; i < N; i++) {
            for (int k = (N / 2) + 1; k < N; k++) {
                tmp[i][k] = tmp4_1[Math.abs(((N / 2) + 1) - i)][Math.abs(((N / 2) + 1) - k)];
            }
        }

        for(int i =0; i < N; i++){
            for(int k =0; k < N; k++){
//                System.out.print(tmp[i][k] + " ");
                board[i][k] = tmp[i][k];
            }
//            System.out.println();
        }
    }

    static void makeGroup() {
        ArrayDeque<Pair> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[N][N];

        Value[][] tmp = new Value[N][N];


        int[][] P = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int groupIdx = 0;

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                if (vis[i][k]) continue;

                q.add(new Pair(i, k));
                vis[i][k] = true;

                int cnt = 1;
                ArrayList<Pair> route = new ArrayList<>();
                route.add(new Pair(i, k));

                while (!q.isEmpty()) {
                    Pair cur = q.removeFirst();
                    for (int[] nxt : P) {
                        int nx = cur.x + nxt[0];
                        int ny = cur.y + nxt[1];

                        if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                        if (vis[nx][ny]) continue;
                        if (board[i][k] != board[nx][ny]) continue;

                        q.add(new Pair(nx, ny));
                        vis[nx][ny] = true;

                        route.add(new Pair(nx, ny));
                        cnt++;
                    }
                }


                for (Pair v : route) {
                    tmp[v.x][v.y] = new Value(board[v.x][v.y], cnt, groupIdx);
                }
                groupIdx++;
            }
        }

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                tmp[i][k].bound = new int[groupIdx + 1];
            }
        }

        boolean[][] vis2 = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                if (vis2[i][k]) continue;

                ArrayList<Pair> route = new ArrayList<>();
                q.add(new Pair(i, k));
                vis2[i][k] = true;

                while (!q.isEmpty()) {
                    Pair cur = q.removeFirst();

                    for (int[] nxt : P) {
                        int nx = cur.x + nxt[0];
                        int ny = cur.y + nxt[1];

                        if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;

                        if (tmp[i][k].group != tmp[nx][ny].group) {
                            tmp[i][k].bound[tmp[nx][ny].group]++;
                        }
                        if (vis2[nx][ny]) continue;
                        if (tmp[i][k].group != tmp[nx][ny].group) continue;

                        q.add(new Pair(nx, ny));
                        vis2[nx][ny] = true;

                        route.add(new Pair(nx, ny));
                    }
                }

                for (Pair v : route) {
                    tmp[v.x][v.y].bound = tmp[i][k].bound.clone();
                }
            }
        }

        boolean[][] vis3 = new boolean[N][N];
        Set<String> set = new HashSet<>();

        int result = 0;

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                if (vis3[i][k]) continue;

                q.add(new Pair(i, k));
                vis3[i][k] = true;

                while (!q.isEmpty()) {
                    Pair cur = q.removeFirst();

                    for (int[] nxt : P) {
                        int nx = cur.x + nxt[0];
                        int ny = cur.y + nxt[1];

                        if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                        if (vis3[nx][ny]) continue;
                        String s1 = tmp[i][k].group + ":" + tmp[nx][ny].group;
                        String s2 = tmp[nx][ny].group + ":" + tmp[i][k].group;

                        if (set.contains(s1) || set.contains(s2)) continue;
                        set.add(s1);
                        set.add(s2);

                        if (tmp[i][k].group != tmp[nx][ny].group) {
//                            System.out.println(tmp[i][k] + " " + tmp[nx][ny]);
                            result += calc(tmp[i][k], tmp[nx][ny], tmp[i][k].bound[tmp[nx][ny].group]);

//                            System.out.println(result);

                            continue;
                        }


                        q.add(new Pair(nx, ny));
                        vis3[nx][ny] = true;
                    }
                }
            }
        }
//        System.out.println("result "+result);
        answer += result;
    }

    static int calc(Value a, Value b, int round) {
        // a 그굽의 칸 수, b 그룹의 칸 수, a의 값, b의 값, ab 경계
        return (a.cnt + b.cnt) * a.num * b.num * round;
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
