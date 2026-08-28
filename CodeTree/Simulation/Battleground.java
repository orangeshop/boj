package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Battleground {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int[] score;

    static List<Integer>[][] board;

    static int N, M, K;
    /*
     * 00 01 02
     * 10 11 12
     * 20 21 22
     * */
    static int[][] P = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};


    static class Human {
        int idx;
        int x;
        int y;
        int dir;
        int humanPw;
        List<Integer> gunList = new ArrayList<>();

        @Override
        public String toString() {
            return "Human{" +
                    "idx=" + idx +
                    ", x=" + x +
                    ", y=" + y +
                    ", dir=" + dir +
                    ", humanPw=" + humanPw +
                    ", gunList=" + gunList +
                    '}';
        }

        public Human(int idx, int x, int y, int dir, int humanPw) {
            this.idx = idx;
            this.x = x;
            this.y = y;
            this.dir = dir;
            this.humanPw = humanPw;
        }

        void move() {
            int nx = this.x + P[this.dir][0];
            int ny = this.y + P[this.dir][1];

            if (nx < 0 || nx >= N || ny < 0 || ny >= N) {
                // 격자를 벗어난 경우
                // 방향 반대 -> 한칸 이동

                swap();

                this.x = this.x + P[this.dir][0];
                this.y = this.y + P[this.dir][1];
            } else {
                // 격자

                // 방향 그대로 한칸 이동
                this.x = nx;
                this.y = ny;
            }


            afMove();
            // 사람 체크

            // 해당 칸에 총이 있는 경우
            // 내가 가진 총하고 비교
        }

        void swap() {
            if (this.dir == 0) {
                this.dir = 2;
            } else if (this.dir == 2) {
                this.dir = 0;
            } else if (this.dir == 1) {
                this.dir = 3;
            } else if (this.dir == 3) {
                this.dir = 1;
            }
        }

        void afMove() {
            boolean check = false;
            for (Human h : hls) {
                if (h.idx == this.idx) continue;

                if (h.x == this.x && h.y == this.y) {
                    // 사람이 있다는 의미
                    fight(h);
                    check = true;
                }
            }


            if (!check) {
//                System.out.println("hi");
                getGun(this);
            }
        }

        void fight(Human enemy) {
            int me = this.humanPw + (this.gunList.isEmpty() ? 0 : this.gunList.get(0));
            int en = enemy.humanPw + (enemy.gunList.isEmpty() ? 0 : enemy.gunList.get(0));

            boolean win = true;
//            System.out.println(this.humanPw + " : " + (this.gunList.isEmpty() ? 0 : this.gunList.get(0)));
//            System.out.println(enemy.humanPw + " : " + (enemy.gunList.isEmpty() ? 0 : enemy.gunList.get(0)));
//
//            System.out.println("fight " + me + " " + en);

            if (me > en) {
                score[this.idx] += me - en;
                win = true;
            } else if (me < en) {
                score[enemy.idx] += en - me;
                win = false;
            } else {
//                System.out.println("gun eq");
                if (this.humanPw > enemy.humanPw) {
                    score[this.idx] += me - en;
                    win = true;
                } else if (this.humanPw < enemy.humanPw) {
                    score[enemy.idx] += en - me;
                    win = false;
                }
            }

            fightResult(win, enemy);
        }

        void fightResult(boolean result, Human enemy) {
            if (result) {
                // enemy 짐

                board[this.x][this.y].addAll(enemy.gunList);
                enemy.gunList.clear();

                loseMove(enemy);

                // 내가 이김
                getGun(this);

            } else {
                // 내가 짐
                board[this.x][this.y].addAll(this.gunList);
                this.gunList.clear();

                loseMove(this);

                // enemy 이김
                getGun(enemy);

            }
        }

        void loseMove(Human h) {

            for (int i = 0; i < 4; i++) {
                int nx = h.x + P[h.dir][0];
                int ny = h.y + P[h.dir][1];
//                System.out.println("nx " + nx + " ny " + ny);

                boolean check = false;
                for (Human v : hls) {
                    if (v.idx == h.idx) continue;

                    if (v.x == nx && v.y == ny) {
                        // 사람이 있다는 의미
                        check = true;
                    }
                }

                if ((nx < 0 || nx >= N || ny < 0 || ny >= N) || check) {
                    // 격자를 벗어난 경우
                    //
                    // 해당 칸에 사람이 있는 경우
                    h.dir++;
                    if (h.dir >= 4) {
                        h.dir = 0;
                    }

                    continue;
                }

                // 방향 그대로 한칸 이동
                h.x = nx;
                h.y = ny;
                break;
            }

//            System.out.println(this.x + " " + this.y);

            getGun(h);
        }

        void getGun(Human h) {
            board[h.x][h.y].addAll(h.gunList);
            h.gunList.clear();

            board[h.x][h.y].sort((o1, o2) -> {
                return o2 - o1;
            });

            if (!board[h.x][h.y].isEmpty()) {

                h.gunList.add(board[h.x][h.y].get(0));
                board[h.x][h.y].remove(0);
            }
        }

    }


    static ArrayList<Human> hls = new ArrayList<>();


    public static void main(String[] args) throws IOException {
        input();

        for (int T = 0; T < K; T++) {

            for (Human h : hls) {
                h.move();
            }
        }

        for (int i = 0; i < score.length; i++) {
            System.out.print(score[i] + " ");
        }

//        System.out.println(Arrays.toString(score));


    }

    static void input() throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        board = new List[N][N];

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                board[i][k] = new ArrayList<>();
            }
        }

        score = new int[M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int k = 0; k < N; k++) {
                board[i][k].add(Integer.parseInt(st.nextToken()));
            }
        }

//        for (int i = 0; i < N; i++) {
//            for (int k = 0; k < N; k++) {
//                System.out.println(board[i][k].size());
//            }
//        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;
            int d = Integer.parseInt(st.nextToken());
            int s = Integer.parseInt(st.nextToken());

            hls.add(new Human(i, x, y, d, s));
        }

    }
}
