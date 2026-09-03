package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class TheMazeRunner {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, M, K;
    static int[][] board;

    static Pair gexit;
    static ArrayList<Person> pls = new ArrayList<>();
    static int answer = 0;

    static class Person {
        int idx; // 음수로
        int x;
        int y;
        boolean exit = false;

        @Override
        public String toString() {
            return "Person{" +
                    "exit=" + exit +
                    ", x=" + x +
                    ", y=" + y +
                    ", idx=" + idx +
                    '}';
        }

        public Person(int idx, int x, int y) {
            this.idx = idx;
            this.x = x;
            this.y = y;
        }

        int[][] P = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        public void move() {
            for (int[] nxt : P) {
                int nx = this.x + nxt[0];
                int ny = this.y + nxt[1];

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                if (board[nx][ny] > 0) continue;

                if (this.calc(nx, ny, gexit.x, gexit.y) < this.calc(this.x, this.y, gexit.x, gexit.y)) {
                    this.x = nx;
                    this.y = ny;
                    answer++;
                    break;
                }
            }
        }

        public int calc(int x1, int y1, int x2, int y2) {
            return Math.abs(x1 - x2) + Math.abs(y1 - y2);
        }
    }

    static class Pair {
        int x;
        int y;

        public Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static class Square {
        int size;
        int r;
        int c;

        public Square(int size, int r, int c) {
            this.size = size;
            this.r = r;
            this.c = c;
        }

        @Override
        public String toString() {
            return "Square{" +
                    "size=" + size +
                    ", r=" + r +
                    ", c=" + c +
                    '}';
        }
    }

    static void findSquare() {

        ArrayList<Square> sls = new ArrayList<>();
//
//        for (Person p : pls) {
//            if (p.exit) continue;
//            board[p.x][p.y] = p.idx;
//        }

        ArrayList<Integer>[][] pBoard = new ArrayList[N][N];

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                pBoard[i][k] = new ArrayList<>();
            }
        }

        for (Person p : pls) {
            if (p.exit) continue;
            pBoard[p.x][p.y].add(p.idx);
        }


        board[gexit.x][gexit.y] = Integer.MAX_VALUE;

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                for (int j = 0; j < N; j++) {
                    int nx = i + j;
                    int ny = k + j;

                    if (nx >= N || ny >= N) continue;

                    // 사람 및 출구 포함 된건지
//                    System.out.println("nx  + " + nx + " ny " + ny);
                    boolean check = false;
                    for (Person p : pls) {
                        if (p.exit) continue;
                        if ((i <= p.x && p.x <= nx) && (k <= p.y && p.y <= ny)) check = true;
                    }
//                    System.out.println("find p " + check);
                    if (check && ((i <= gexit.x && gexit.x <= nx) && (k <= gexit.y && gexit.y <= ny))) {
//                        System.out.println("find " + i + " " + k + " " + j);
                        sls.add(new Square(j + 1, i, k));
                    }
                }
            }
        }

        sls.sort((o1, o2) -> {
            if (o1.size == o2.size) {
                if (o1.r == o2.r) {
                    return o1.c - o2.c;
                }
                return o1.r - o2.r;
            }
            return o1.size - o2.size;
        });

        if (sls.isEmpty()) return;

//        for (Square ss : sls) {
//            System.out.println(ss);
//        }
//        System.out.println();

        Square s = sls.get(0);

        int[][] tmp = new int[s.size][s.size];
        ArrayList<Integer>[][] ptmp = new ArrayList[s.size][s.size];

        for(int i =0; i< s.size; i++){
            for(int k =0; k < s.size; k++){
                ptmp[i][k] = new ArrayList<>();
            }
        }

        int tx = 0;
        int ty = 0;
        for (int i = s.r; i < s.r + s.size; i++) {
            for (int k = s.c; k < s.c + s.size; k++) {
                tmp[tx][ty] = board[i][k];
                ptmp[tx][ty].addAll(pBoard[i][k]);
//                System.out.println(i + " " + k);
                ty++;
            }
            tx++;
            ty = 0;
        }

        int[][] tmpBoard = new int[N][N];
        ArrayList<Integer>[][] ptmpBoard = new ArrayList[N][N];

        for (int i = 0; i < s.size; i++) {
            for (int k = 0; k < s.size; k++) {
                tmpBoard[i][k] = tmp[s.size - 1 - k][i];
                ptmpBoard[i][k] = ptmp[s.size - 1 - k][i];
            }
        }


        // 회전 완료 후
        // 회전 된 사람 및 출구 재조장
        // 벽 -1
        // board에 넣기

        for (int i = 0; i < s.size; i++) {
            for (int k = 0; k < s.size; k++) {
                if (tmpBoard[i][k] == Integer.MAX_VALUE) {
//                    System.out.println("find ex " + i + " " + k);
                    tmpBoard[i][k] = 0;
                    gexit.x = i + s.r;
                    gexit.y = k + s.c;
                    continue;
                }

                if (ptmpBoard[i][k].size() > 0) {
                    for (Person p : pls) {
                        if (p.exit) continue;
                        if (ptmpBoard[i][k].contains(p.idx)) {
                            p.x = i + s.r;
                            p.y = k + s.c;
                        }
                    }

//                    tmpBoard[i][k] = 0;
                    continue;
                }

                if (tmpBoard[i][k] > 0) {
//                    tmpBoard[i][k]--;
                    tmpBoard[i][k] = Math.max(0, tmpBoard[i][k] - 1);
                }
            }
        }

        tx = s.r;
        ty = s.c;
        for (int i = 0; i < s.size; i++) {
            for (int k = 0; k < s.size; k++) {
                board[tx][ty] = tmpBoard[i][k];
                ty++;
            }
            ty = s.c;
            tx++;
        }

//        for (int i = 0; i < N; i++) {
//            for (int k = 0; k < N; k++) {
//                if (board[i][k] < 0) board[i][k] = 0;
//                System.out.print(board[i][k] + " ");
//            }
//            System.out.println();
//        }


    }

    public static void main(String[] args) throws IOException {
        input();

        for (int T = 0; T < K; T++) {
//            System.out.println(T);
            for (Person p : pls) {
                if (p.exit) continue;
//                System.out.println(p);
                p.move();
//                System.out.println(p);

                // 출구 및 사람 위치 같을 떄 처리
                if (p.x == gexit.x && p.y == gexit.y) {
                    p.exit = true;
                }
            }

            boolean check = true;
            for (Person p : pls) {
                if (!p.exit) check = false;
            }
            if (check) break;

            findSquare();
//            System.out.println("exit " + exit.x + " " + exit.y);
//            System.out.println("-------");
        }

        System.out.println(answer);
        System.out.println((gexit.x + 1) + " " + (gexit.y + 1));

    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        board = new int[N][N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 0; k < N; k++) {
                board[i][k] = Integer.parseInt(st.nextToken());
            }
        }

        int idx = -1;
        for (int i = 0; i < M; i++) {
            // 참가자
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;

            pls.add(new Person(idx, x, y));
            idx--;
        }

        st = new StringTokenizer(br.readLine());

        // 출구
        gexit = new Pair(Integer.parseInt(st.nextToken()) - 1, Integer.parseInt(st.nextToken()) - 1);

    }
}

/*
 * 4방향 상하 좌우
 * 비교 -> 벽 있으면 안함
 * 벽 없는 곳 거리가 가까워짐 멘헤튼
 *
 * 회전 영역 찾기
 * 2차원 완탐해서 찾기를 해도 괜찮을 듯
 * 정사각형이라서 충분 할 듯
 *
 * 총 3 for
 *
 * 회전 시계 방향
 *
 * 해당 영역 뽑아내고
 *
 * 붙여넣기 식으로 처리하는게 깔끔할 듯
 *
 * */
