package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class CodetreeBread {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, M;
    static int[][] board;
    static boolean[][] vis;
    static int idx = 0;
    /*
     * 00 01 02
     * 10 11 12
     * 20 21 22
     * */
    static int[][] P = {{-1, 0}, {0, -1}, {0, 1}, {1, 0}};

    static int[][] P2 = {{1, 0}, {0, 1}, {0, -1}, {-1, 0}};

    static class Pair {
        int x;
        int y;

        ArrayList<Pair> route = new ArrayList<>();

        public Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public Pair(int x, int y, ArrayList<Pair> route) {
            this.x = x;
            this.y = y;
            this.route = route;
        }

        @Override
        public String toString() {
            return "Pair{" +
                    "x=" + x +
                    ", y=" + y +
                    ", route=" + route +
                    '}';
        }
    }

    static class Camp {
        int x;
        int y;
        int cnt;

        public Camp(int x, int y, int cnt) {
            this.x = x;
            this.y = y;
            this.cnt = cnt;
        }
    }

    static ArrayList<Person> pls = new ArrayList<>();

    static class Person {
        int idx;
        int curX;
        int curY;
        int tx;
        int ty;
        boolean state = false;

        ArrayList<Pair> route = new ArrayList<>();


        public Person(int idx, int curX, int curY, int tx, int ty) {
            this.idx = idx;
            this.curX = curX;
            this.curY = curY;
            this.tx = tx;
            this.ty = ty;
        }

        public Person(int idx, int curX, int curY, int tx, int ty, boolean state, ArrayList<Pair> route) {
            this.idx = idx;
            this.curX = curX;
            this.curY = curY;
            this.tx = tx;
            this.ty = ty;
            this.state = state;
            this.route = route;
        }

        @Override
        public String toString() {
            return "Person{" +
                    "state=" + state +
                    ", tx=" + tx +
                    ", ty=" + ty +
                    ", curX=" + curX +
                    ", cutY=" + curY +
                    '}';
        }
    }

    static void move(Person p) {
        ArrayDeque<Pair> s = new ArrayDeque<>();

        s.add(new Pair(p.curX, p.curY));
        boolean[][] visTmp = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                visTmp[i][k] = vis[i][k];
            }
        }

        visTmp[p.curX][p.curY] = true;

        while (!s.isEmpty()) {
            Pair cur = s.removeFirst();
            cur.route.add(new Pair(cur.x, cur.y));

            if (cur.x == p.tx && cur.y == p.ty) {
//                System.out.println("도착 " + p.idx);
//                System.out.println(Arrays.toString(cur.route.toArray()));
                p.curX = cur.route.get(1).x;
                p.curY = cur.route.get(1).y;
                break;
            }


            for (int[] nxt : P) {
                int nx = cur.x + nxt[0];
                int ny = cur.y + nxt[1];

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                if (visTmp[nx][ny]) continue;


                s.add(new Pair(nx, ny, new ArrayList<>(cur.route)));
                visTmp[nx][ny] = true;
            }
        }
    }

    static void findBaseCamp(int x, int y) {
        ArrayDeque<Pair> s = new ArrayDeque<>();

        s.add(new Pair(x, y));
        boolean[][] visTmp = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                visTmp[i][k] = vis[i][k];
            }
        }

        visTmp[x][y] = true;

        ArrayList<Camp> cls = new ArrayList<>();

        while (!s.isEmpty()) {
            Pair cur = s.removeFirst();
            cur.route.add(new Pair(cur.x, cur.y));

            if (board[cur.x][cur.y] == 1 && !vis[cur.x][cur.y]) {
//                System.out.println(Arrays.toString(cur.route.toArray()));
//                pls.add(new Person(idx, cur.route.get(cur.route.size() - 1).x, cur.route.get(cur.route.size() - 1).y, x, y));
//                vis[cur.route.get(cur.route.size() - 1).x][cur.route.get(cur.route.size() - 1).y] = true;
//                idx++;
//                break;
                cls.add(new Camp(cur.route.get(cur.route.size() - 1).x, cur.route.get(cur.route.size() - 1).y, cur.route.size()));
            }


            for (int[] nxt : P) {
                int nx = cur.x + nxt[0];
                int ny = cur.y + nxt[1];

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;
                if (visTmp[nx][ny]) continue;


                s.add(new Pair(nx, ny, new ArrayList<>(cur.route)));
                visTmp[nx][ny] = true;
            }
        }


        cls.sort((o1, o2) -> {
            if (o1.cnt == o2.cnt) {
                if (o1.x == o2.x) {
                    return o1.y - o2.y;
                }
                return o1.x - o2.x;
            }
            return o1.cnt - o2.cnt;
        });

        pls.add(new Person(idx, cls.get(0).x, cls.get(0).y, x, y));
        vis[cls.get(0).x][cls.get(0).y] = true;
        idx++;
    }

    static boolean check() {
        if (pls.size() != M) return false;
        for (Person p : pls) {
            if (!p.state) return false;
        }
        return true;
    }

    static ArrayDeque<Pair> gq = new ArrayDeque<>();

    public static void main(String[] args) throws IOException {
        input();

        int Time = 0;
        while (true) {
            if (check()) break; // Person 모두 도착 했는지

            for (Person person : pls) {
                if (person.state) continue;
                move(person);
            }

            for (Person person : pls) {
                if (person.state) continue;
                if (person.curX == person.tx && person.curY == person.ty) {
                    person.state = true;
                    vis[person.tx][person.ty] = true;
                }
            }


            if (Time < M) {
                if (!gq.isEmpty()) {
                    Pair p = gq.removeFirst();
                    findBaseCamp(p.x, p.y);
                }
            }

            Time++;
        }

//        for (Person p : pls) {
//            System.out.println(p);
//        }

        System.out.println(Time);
    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        board = new int[N][N];
        vis = new boolean[N][N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 0; k < N; k++) {
                board[i][k] = Integer.parseInt(st.nextToken());
            }
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;
//            System.out.println(x + " " + y);
            gq.add(new Pair(x, y));
        }
    }
}
/*
 * 그냥 매 초 마다 투입 될 수 있으면 베이스 캠프에 사람 투입
 *
 * 투입 위치는 편의점하고 가까운 곳으로
 *
 * 지금 드는 생각이
 *
 * 편의점 위치가 처음부터 막혀 있는 것이 아님
 *
 * 그렇기에 매번 사람의 위치에서 탐색을 해서 편의점 위치를 찾아야 함
 *
 * 상,좌,우,하 순으로 움직여야함
 *
 * 매 턴마다 dfs (stack 형식)으로 최단거리 탐색이 좋을 듯 함
 * 처음부터 경로를 확정했다가 편의점 있으면 문제가 발생하기 때문에
 *
 * 또한 동일 칸에 사람이 여러면 있을 수 있음
 *
 * 오브젝트 형식으로 관리
 *
 *
 *
 * */
