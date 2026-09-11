package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.StringTokenizer;

public class WinnerTakesAllMonopoly {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, M, K;

    static Ground[][] board;

    static ArrayList<Person> pls = new ArrayList<>();

    static int[][] P = {{0, 0}, {-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    static class Person {
        int idx;
        int dir;
        int x;
        int y;
        boolean state = true;
        // 1 up, 2 down, 3 left, 4 right
        int[][] dirs = new int[5][4];

        public Person(int idx, int dir, int x, int y) {
            this.idx = idx;
            this.dir = dir;
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "Person{" +
                    "idx=" + idx +
                    ", dir=" + dir +
                    ", x=" + x +
                    ", y=" + y +
                    ", state =" + state +
                    ", dirs=" + Arrays.deepToString(dirs) +
                    '}';
        }
    }

    static class Ground {
        int idx;
        int turn;

        public Ground(int idx, int turn) {
            this.idx = idx;
            this.turn = turn;
        }
    }

    public static void main(String[] args) throws IOException {
        input();

        for(int T = 1; T <= 1000; T++){

//            for(Person p: pls){
//                System.out.println(p);
//            }
//            System.out.println("------");

            move();

            boolean check = false;
            for(int i = 1; i < pls.size(); i++){
                if(pls.get(i).state) check = true;
            }
            if(check == false){
                System.out.println(T);
                return;
            }

        }

        System.out.println(-1);
    }

    private static void solve() {
        // 이동
        // 플레이어는 4방향으로 이동

        // 아무도 독점 계약을 안맺은 칸으로 이동

        // 그런 칸이 없는 경우 내 계약 칸으로 이동

        // 이 떄 이동 가능한 칸이 여러개 가능성
        // 갈 수 있는 칸 들에서 우선권 대로 이동


    }

    static void move() {
        // 이동 후 승자만 남고 땅 계약을 해야함

        for (Person p : pls) {
            if (!p.state) continue;


            boolean check = false;
            for (int nxt : p.dirs[p.dir]) {
                int nx = p.x + P[nxt][0];
                int ny = p.y + P[nxt][1];


                if(nx < 0 || nx >= N || ny < 0 || ny >= N) {

                    continue;
                }
                if (board[nx][ny].idx != 0) {

                    continue;
                }

                // 나오는 방향으로 이동
                // dir 갱신
                p.x = nx;
                p.y = ny;
                p.dir = nxt;
                check = true;
                break;
            }

            // 다만 갈 수 있는 방향이 없으면 내 독점 계약 땅으로 이동
            if (!check) {
//                System.out.println("get my " + p.idx);
                for (int nxt : p.dirs[p.dir]) {
                    int nx = p.x + P[nxt][0];
                    int ny = p.y + P[nxt][1];

                    if(nx < 0 || nx >= N || ny < 0 || ny >= N) {
                        continue;
                    }
                    if (board[nx][ny].idx != p.idx) {
                        continue;
                    }

                    // 나오는 방향으로 이동
                    p.x = nx;
                    p.y = ny;
                    p.dir = nxt;
                    break;
                }
            }
        }


        // 나랑 같은 영역에 있는 사람 삭제
        //

        for (int i = 0; i < pls.size() - 1; i++) {
            if (!pls.get(i).state) continue;
            for (int k = i + 1; k < pls.size(); k++) {
                if (!pls.get(k).state) continue;
                if (pls.get(i).x == pls.get(k).x && pls.get(i).y == pls.get(k).y) {
                    pls.get(k).state = false;
                }
            }
        }

        // 땅 갱신

        for(int i =0; i < N; i++){
            for(int k =0; k < N; k++){
                board[i][k].turn--;

                if(board[i][k].turn == 0){
                    board[i][k].idx = 0;
                }
            }
        }

        for(Person p : pls){
            if(!p.state) continue;

            board[p.x][p.y].idx = p.idx;
            board[p.x][p.y].turn = K;
        }

    }


    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        board = new Ground[N][N];


        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 0; k < N; k++) {
                board[i][k] = new Ground(Integer.parseInt(st.nextToken()), K);
                if (board[i][k].idx != 0) {
                    pls.add(new Person(board[i][k].idx, -1, i, k));
                }
            }
        }

        pls.sort((o1, o2) -> {
            return o1.idx - o2.idx;
        });

        // dir
        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < M; i++) {
            pls.get(i).dir = Integer.parseInt(st.nextToken());
        }

        for (int i = 0; i < M; i++) {
            for (int dir = 1; dir <= 4; dir++) {
                st = new StringTokenizer(br.readLine());

                for (int k = 0; k < 4; k++) {
                    pls.get(i).dirs[dir][k] = Integer.parseInt(st.nextToken());
                }
            }
        }
    }
}
