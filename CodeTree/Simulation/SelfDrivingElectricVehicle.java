package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;


public class SelfDrivingElectricVehicle {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static Map<String, Pair> map = new HashMap<>();
    static int[][] board;
    static int[][] P = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    static int N, M, C;
    static Taxi taxi;

    static class Taxi {
        int x;
        int y;
        int fuel;

        public Taxi(int x, int y, int fuel) {
            this.x = x;
            this.y = y;
            this.fuel = fuel;
        }
    }

    static class Pair {
        int x;
        int y;
        int dis;

        public Pair(int x, int y, int dis) {
            this.x = x;
            this.y = y;
            this.dis = dis;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "x=" + x +
                    ", y=" + y +
                    ", dis=" + dis +
                    '}';
        }
    }

    public static void main(String[] args) throws IOException {
        input();

        while (!map.isEmpty()) {
            findCustomer();
            if (taxi.fuel == -1) break;
        }

        System.out.println(taxi.fuel);
    }

    private static void findCustomer() {
        ArrayDeque<Pair> q = new ArrayDeque<>();
        q.add(new Pair(taxi.x, taxi.y, 0));

        boolean[][] vis = new boolean[N][N];
        vis[taxi.x][taxi.y] = true;

        int[][] cnt = new int[N][N];

        ArrayList<Pair> ls = new ArrayList<>();

        while (!q.isEmpty()) {
            Pair cur = q.removeFirst();
            if (map.containsKey(cur.x + ":" + cur.y)) {
                ls.add(new Pair(cur.x, cur.y, cnt[cur.x][cur.y]));
            }

            for (int[] nxt : P) {
                int nx = cur.x + nxt[0];
                int ny = cur.y + nxt[1];

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                if (vis[nx][ny] || board[nx][ny] == -1) continue;

                q.add(new Pair(nx, ny, 0));
                vis[nx][ny] = true;
                cnt[nx][ny] = cnt[cur.x][cur.y] + 1;
            }
        }

        ls.sort((o1, o2) -> {
            if (o1.dis == o2.dis) {
                if (o1.x == o2.x) {
                    return o1.y - o2.y;
                }
                return o1.x - o2.x;
            }
            return o1.dis - o2.dis;
        });

        if (ls.isEmpty()) {
            taxi.fuel = -1;
            return;
        }


        if (map.containsKey(ls.get(0).x + ":" + ls.get(0).y)) {
//            System.out.println(map.get(ls.get(0).x + ":" + ls.get(0).y));
//
//            System.out.println(taxi.fuel);


            // taxi 연료 안으로 이동이 가능한지
            //

            Pair nxt = map.get(ls.get(0).x + ":" + ls.get(0).y);

            if (taxi.fuel >= cnt[ls.get(0).x][ls.get(0).y]) {
//                System.out.println("inner");
                taxi.fuel -= cnt[ls.get(0).x][ls.get(0).y];

//                System.out.println(taxi.fuel);
//                System.out.println("nxt dix"+nxt.dis);
                if (taxi.fuel >= nxt.dis) {
                    taxi.fuel -= (nxt.dis);
                    taxi.fuel += (nxt.dis * 2);
                } else {
                    taxi.fuel = -1;
                }
                board[ls.get(0).x][ls.get(0).y] = 0;

                taxi.x = nxt.x;
                taxi.y = nxt.y;

            } else {
                // 도달 불가
                taxi.fuel = -1;
            }
            map.remove(ls.get(0).x + ":" + ls.get(0).y);

        }


//        for (int i = 0; i < N; i++) {
//            for (int k = 0; k < N; k++) {
//                System.out.print(cnt[i][k] + " ");
//            }
//            System.out.println();
//        }


    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());

        board = new int[N][N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 0; k < N; k++) {
                board[i][k] = Integer.parseInt(st.nextToken());
                if (board[i][k] == 1) board[i][k] = -1;
            }
        }


        st = new StringTokenizer(br.readLine());
        taxi = new Taxi(Integer.parseInt(st.nextToken()) - 1, Integer.parseInt(st.nextToken()) - 1, C);

        for (int i = 0; i < M; i++) {

            st = new StringTokenizer(br.readLine());

            int x1 = Integer.parseInt(st.nextToken()) - 1;
            int y1 = Integer.parseInt(st.nextToken()) - 1;

            int x2 = Integer.parseInt(st.nextToken()) - 1;
            int y2 = Integer.parseInt(st.nextToken()) - 1;

            bfs(x1, y1, x2, y2);

            board[x1][y1] = i + 1;
        }

    }

    private static void bfs(int x1, int y1, int x2, int y2) {
        ArrayDeque<Pair> q = new ArrayDeque<>();

        boolean[][] vis = new boolean[N][N];

        q.add(new Pair(x1, y1, 0));
        vis[x1][y1] = true;

        while (!q.isEmpty()) {
            Pair cur = q.removeFirst();

            if (cur.x == x2 && cur.y == y2) {
                map.put(x1 + ":" + y1, new Pair(x2, y2, cur.dis));
                return;
            }

            for (int[] nxt : P) {
                int nx = cur.x + nxt[0];
                int ny = cur.y + nxt[1];

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                if (vis[nx][ny] || board[nx][ny] == -1) continue;

                q.add(new Pair(nx, ny, cur.dis + 1));
                vis[nx][ny] = true;
            }
        }
    }
}
