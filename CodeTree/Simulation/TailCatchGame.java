package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class TailCatchGame {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, M, K;
    static int[][] board;

    static int[][] P = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    static List<Pair>[] route;

    static int[] head;

    static int answer = 0;

    static int roundIdx = 0;

    static class Round {
        int sx;
        int sy;
        int dir;

        public Round(int sx, int sy, int dir) {
            this.sx = sx;
            this.sy = sy;
            this.dir = dir;
        }

        @Override
        public String toString() {
            return "Round{" +
                    "sx=" + sx +
                    ", sy=" + sy +
                    ", dir=" + dir +
                    '}';
        }
    }

    static ArrayList<Round> rls = new ArrayList<>();

    static class Pair {
        int x;
        int y;
        int v;

        int hCnt = 0;
        int hCntR = 0;

        public Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Pair(int x, int y, int v) {
            this.x = x;
            this.y = y;
            this.v = v;
        }

        public void sethCnt(int hCnt) {
            this.hCnt = hCnt;
        }

        public void sethCntR(int hCntR) {
            this.hCntR = hCntR;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "x=" + x +
                    ", y=" + y +
                    ", v=" + v +
                    ", hCnt=" + hCnt +
                    ", hCntR=" + hCntR +
                    '}';
        }
    }

    public static void main(String[] args) throws IOException {

        input();
        init();

        for (int T = 0; T < K; T++) {
            // 머리를 따라 이동
            moveHead();

            boardSetUp();
            // 공 던지기

            throwBall();
        }

        System.out.println(answer);
    }

    static boolean calcPoint(int x, int y) {
//        System.out.println("find " + x + " " + y);
        for (int idx = 0; idx < M; idx++) {
            for (Pair value : route[idx]) {
                if (value.x == x && value.y == y) {
                    // 위치 찾았고
                    // 이제 헤드에서 부터 거리
//                    System.out.println("find value " + value);
//                    System.out.println(Arrays.toString(head));
                    if (head[idx] == 1) {
                        answer += (value.hCnt * value.hCnt);
                    } else {
                        answer += (value.hCntR * value.hCntR);
                    }


                    // 헤드 변경
                    if (head[idx] == 1) {
                        head[idx] = 3;
                    } else {
                        head[idx] = 1;
                    }

                    return true;
                }
            }
        }

        return true;
    }

    /*
     * 00 01 02
     * 10 11 12
     * 20 21 22
     * */
    static int[][] P2 = {{0, 1}, {-1, 0}, {0, -1}, {1, 0}};

    static void init(){
        for (int i = 0; i < N; i++) {
            rls.add(new Round(i, 0, 0));
        }

        for (int i = 0; i < N; i++) {
            rls.add(new Round(N - 1, i, 1));
        }

        for (int i = N - 1; i >= 0; i--) {
            rls.add(new Round(i, N - 1, 2));
        }

        for (int i = N - 1; i >= 0; i--) {
            rls.add(new Round(0, i, 3));
        }

//        System.out.println("rls" + rls.size());

    }

    static void throwBall() {

        ArrayDeque<Pair> q = new ArrayDeque<>();
//
//        for(Round value: rls){
//            System.out.println(value);
//        }

        if (roundIdx >= rls.size()) {
            roundIdx = 0;
        }

        q.add(new Pair(rls.get(roundIdx).sx, rls.get(roundIdx).sy));

        if (board[rls.get(roundIdx).sx][rls.get(roundIdx).sy] == 1
                || board[rls.get(roundIdx).sx][rls.get(roundIdx).sy] == 2
                || board[rls.get(roundIdx).sx][rls.get(roundIdx).sy] == 3) {
            calcPoint(rls.get(roundIdx).sx, rls.get(roundIdx).sy);
//            System.out.println("asdsadasdasd");
            roundIdx++;
            return;
        }

//        System.out.println("st");
//
//        for(int i =0; i < N; i++){
//            for(int k =0; k < N; k++){
//                System.out.print(board[i][k] + " ");
//            }
//            System.out.println();
//        }

        while (!q.isEmpty()) {
            Pair cur = q.removeFirst();

//            System.out.println(cur.x + " " + cur.y);

            int nx = cur.x + P2[rls.get(roundIdx).dir][0];
            int ny = cur.y + P2[rls.get(roundIdx).dir][1];

//            System.out.println(nx + " " + ny);

            if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;

            if (board[nx][ny] == 1 || board[nx][ny] == 2 || board[nx][ny] == 3) {
//                System.out.println("2123123123");
                calcPoint(nx, ny);
                roundIdx++;
                return;
            }

            q.add(new Pair(nx, ny));

        }
//        System.out.println("end");

        roundIdx++;

    }

    static void boardSetUp() {

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                board[i][k] = 0;
            }
        }

        for (int i = 0; i < M; i++) {
            for (Pair nxt : route[i]) {
                board[nxt.x][nxt.y] = nxt.v;
                ;
            }
        }
    }

    static class Tmp{
        int hCnt;
        int hCntR;
        int v;

        public Tmp(int hCnt, int hCntR, int v) {
            this.hCnt = hCnt;
            this.hCntR = hCntR;
            this.v = v;
        }
    }

    static void moveHead() {
        for (int i = 0; i < M; i++) {
            if (head[i] == 1) {
                // 정방향
                ArrayDeque<Tmp> tmp = new ArrayDeque<>();
                for (int k = 0; k < route[i].size(); k++) {
//                    tmp.add(route[i].get(k).v);
                    tmp.add(new Tmp(route[i].get(k).hCnt, route[i].get(k).hCntR, route[i].get(k).v));
                }
                tmp.add(tmp.removeFirst());

                for (int k = 0; k < route[i].size(); k++) {
//                    route[i].get(k).v = tmp.removeFirst();

                    Tmp cur = tmp.removeFirst();
                    route[i].get(k).v = cur.v;
                    route[i].get(k).hCnt = cur.hCnt;
                    route[i].get(k).hCntR = cur.hCntR;

                }

            } else {
                // 역방향
                ArrayDeque<Tmp> tmp = new ArrayDeque<>();
                for (int k = 0; k < route[i].size(); k++) {
//                    tmp.add(route[i].get(k).v);
                    tmp.add(new Tmp(route[i].get(k).hCnt, route[i].get(k).hCntR, route[i].get(k).v));
                }
                tmp.addFirst(tmp.removeLast());

                for (int k = 0; k < route[i].size(); k++) {
                    Tmp cur = tmp.removeFirst();
                    route[i].get(k).v = cur.v;
                    route[i].get(k).hCnt = cur.hCnt;
                    route[i].get(k).hCntR = cur.hCntR;
                }
            }
        }
//        System.out.println("af move");
//        for (int i = 0; i < M; i++) {
//            for (Pair nxt : route[i]) {
//                System.out.print(nxt + "->");
//            }
//            System.out.println();
//        }
    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        board = new int[N][N];
        route = new List[M];
        head = new int[M];

        for (int i = 0; i < M; i++) {
            route[i] = new ArrayList<>();
            head[i] = 1;
        }

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 0; k < N; k++) {
                board[i][k] = Integer.parseInt(st.nextToken());
            }
        }

        findRoute();

    }

    static void findRoute() {
        ArrayDeque<Pair> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[N][N];
        int idx = 0;

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                if (board[i][k] == 1 && !vis[i][k]) {
                    q.add(new Pair(i, k, board[i][k]));
                    vis[i][k] = true;
                    ArrayList<Pair> ls = new ArrayList<>();

                    while (!q.isEmpty()) {
                        Pair cur = q.removeFirst();
                        ls.add(cur);

                        for (int[] nxt : P) {
                            int nx = cur.x + nxt[0];
                            int ny = cur.y + nxt[1];

                            if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                            if (vis[nx][ny] || board[nx][ny] == 0) continue;

                            if (board[nx][ny] - board[cur.x][cur.y] == 1) {
                                q.add(new Pair(nx, ny, board[nx][ny]));
                                vis[nx][ny] = true;
                                continue;
                            }
                        }

                        if (q.isEmpty()) {
                            for (int[] nxt : P) {
                                int nx = cur.x + nxt[0];
                                int ny = cur.y + nxt[1];

                                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                                if (vis[nx][ny] || board[nx][ny] == 0) continue;


                                q.add(new Pair(nx, ny, board[nx][ny]));
                                vis[nx][ny] = true;
                            }
                        }
                    }

                    route[idx].addAll(ls);
                    idx++;
                }
            }
        }

        for (int i = 0; i < M; i++) {
            int cnt = 1;
            for (Pair nxt : route[i]) {
                if (nxt.v != 4) {
                    cnt++;
                }
            }

            int idx2 = 1;
            for (Pair nxt : route[i]) {
                if (nxt.v != 4) {
                    nxt.sethCnt(idx2);
                    nxt.sethCntR(cnt - idx2);
                    idx2++;
                }
            }
        }
    }
}

/*

7 2 1
2 1 0 0 0 0 0
3 4 0 0 2 1 4
0 0 0 0 2 0 4
0 0 0 0 3 0 4
0 0 4 4 4 0 4
0 0 4 0 0 0 4
0 0 4 4 4 4 4


 */