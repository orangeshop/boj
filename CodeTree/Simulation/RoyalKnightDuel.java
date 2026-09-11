package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class RoyalKnightDuel {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    // 벽으로 둘러 쌓아야 깔끔

    static int L, N, Q;
    static int[][] board;
    static int[][] kBoard;

    /*
     * 00 01 02
     * 10 11 12
     * 20 21 22
     * */
    static int[][] P = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    static class Knight {
        int life;
        int damage = 0;
        int idx;

        int r;
        int c;
        int h;
        int w;

        public Knight(int r, int c, int h, int w, int life, int idx) {
            this.life = life;
            this.r = r;
            this.c = c;
            this.h = h;
            this.w = w;
            this.idx = idx;
        }

        void setting() {
            for (int i = r; i < r + h; i++) {
                for (int k = c; k < c + w; k++) {
                    kBoard[i][k] = idx;
                }
            }
        }

        @Override
        public String toString() {
            return "Knight{" +
                    "life=" + life +
                    ", damage=" + damage +
                    ", idx=" + idx +
                    ", r=" + r +
                    ", c=" + c +
                    ", h=" + h +
                    ", w=" + w +
                    '}';
        }
    }

    static class Pair {
        int x;
        int y;
        int idx;

        public Pair(int x, int y, int idx) {
            this.x = x;
            this.y = y;
            this.idx = idx;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "x=" + x +
                    ", y=" + y +
                    ", idx=" + idx +
                    '}';
        }
    }

    static ArrayList<Knight> kls = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        input();


        boolean[] check = new boolean[N + 1];
        int answer = 0;

//        for(Knight knight: kls){
//            System.out.println(knight);
//        }

        for (int i = 0; i < L + 2; i++) {
            for (int k = 0; k < L + 2; k++) {
                if(kBoard[i][k] != 0 && !check[kBoard[i][k]]){
                    for(Knight knight: kls){
                        if(knight.idx == kBoard[i][k]){
                            answer += knight.damage;
                            check[kBoard[i][k]] = true;
                            break;
                        }
                    }
                }
            }
        }

        System.out.println(answer);
    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        L = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        Q = Integer.parseInt(st.nextToken());

        board = new int[L + 2][L + 2];
        kBoard = new int[L + 2][L + 2];

        for (int i = 0; i < L + 2; i++) {
            for (int k = 0; k < L + 2; k++) {
                board[i][k] = 2;
            }
        }

        for (int i = 1; i < L + 1; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 1; k < L + 1; k++) {
                board[i][k] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());
            int h = Integer.parseInt(st.nextToken());
            int w = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            kls.add(new Knight(r, c, h, w, k, i + 1));
        }

        for (Knight k : kls) {
            k.setting();
        }

//        for (int i = 0; i < L + 2; i++) {
//            for (int k = 0; k < L + 2; k++) {
//                System.out.print(kBoard[i][k] + " ");
//            }
//            System.out.println();
//        }


        for (int i = 0; i < Q; i++) {
            st = new StringTokenizer(br.readLine());
            int idx = Integer.parseInt(st.nextToken());
            int dir = Integer.parseInt(st.nextToken());

            solve(idx, dir);
        }
    }

    private static void solve(int idx, int dir) {
        // 타깃된 슷자를 q에 넣음
        // 그 다음에

        // 이동

        // 이동 시 나랑 다른 숫자가 나오면 넣음

        // 반복

        // 근데 이동하다가 벽 발견하면 뒤로 롤백

        ArrayDeque<Pair> q = new ArrayDeque<>();
        ArrayList<Pair> ls = new ArrayList<>();

        for (int i = 0; i < L + 2; i++) {
            for (int k = 0; k < L + 2; k++) {
                if (kBoard[i][k] == idx) {
                    q.add(new Pair(i, k, idx));
                }
            }
        }


        while (!q.isEmpty()) {
            Pair cur = q.removeFirst();


            int nx = cur.x + P[dir][0];
            int ny = cur.y + P[dir][1];

//            System.out.println(nx + " " + ny + " " + cur.idx);

            if (nx < 0 || nx >= L + 2 || ny < 0 || ny >= L + 2) continue;
            if (board[nx][ny] == 2) {
//                System.out.println(nx + " " + ny);
//                System.out.println("이동 불가");
                return;
            }
            ls.add(new Pair(nx, ny, cur.idx));

            if (kBoard[nx][ny] != 0 && kBoard[nx][ny] != cur.idx) {
                for (int i = 0; i < L + 2; i++) {
                    for (int k = 0; k < L + 2; k++) {
                        if (kBoard[i][k] == kBoard[nx][ny]) {
                            q.add(new Pair(i, k, kBoard[i][k]));
                        }
                    }
                }
            }
        }

        for (Pair p : ls) {
            for (int i = 0; i < L + 2; i++) {
                for (int k = 0; k < L + 2; k++) {
                    if (p.idx == kBoard[i][k]) {
                        kBoard[i][k] = 0;
                    }
                }
            }
        }

        Set<Integer> set = new HashSet<>();
        for (Pair p : ls) {
            kBoard[p.x][p.y] = p.idx;
            if(idx != p.idx) {
                set.add(p.idx);
            }
        }


        for (int i = 0; i < L + 2; i++) {
            for (int k = 0; k < L + 2; k++) {
                if (board[i][k] == 1 && kBoard[i][k] != 0 && set.contains(kBoard[i][k])) {
                    for (Knight knight : kls) {
                        if (knight.idx == kBoard[i][k]) {
                            if (knight.life > 0) {
                                knight.life--;
                                knight.damage++;
                            }
                        }
                    }
                }
            }
        }

        for (Knight knight : kls) {
            if (knight.life <= 0) {
                for (int i = 0; i < L + 2; i++) {
                    for (int k = 0; k < L + 2; k++) {
                        if (knight.idx == kBoard[i][k]) {
                            kBoard[i][k] = 0;
                        }
                    }
                }
            }
        }

//        for (int i = 0; i < L + 2; i++) {
//            for (int k = 0; k < L + 2; k++) {
//                System.out.print(kBoard[i][k] + " ");
//            }
//            System.out.println();
//        }
    }


}

/*
 * 문제가 귀찮네
 *
 *
 *
 *
 * */
