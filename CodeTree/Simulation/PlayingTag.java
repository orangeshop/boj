package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

public class PlayingTag {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, M, H, K;
    static int[][] board;

    static int answer = 0;

    static Tagger tagger;

    /*
     * 술래
     *
     * 달팽이 처럼 이동
     * 끝에 도달 시 되돌아옴
     * 방향 전환 바로
     *
     * 찾기 가능
     *
     * 나무에 있는 도망자는 못 찾음
     *
     *
     *
     * */

    /*
     * 도망자
     *
     * 도망자가 먼저 움직임
     * 동망자는 술래와의 거리 3 이하만 움직임 (멘해튼)
     *
     * 격자 벗어남 -> 술래 있으면 안움직임, 해당 칸에 술래가 있지 않으면 이동
     *
     * 격자 벗어나는 경우는 방향 만대로 틀어주고 술래 없으면 이동
     *
     * */

    /*
     * 도망자는 리스트로 관리를 하고
     *
     * 술래는 객체로
     *
     * 나무는 보드에
     *
     * 도망자 이동까지는 보드에 넣을 필요 없음
     *
     * 다만 이제 술래의 탐색에서는 2차원 보드에 넣어줘야함
     *
     *
     *
     * */

    static class Tagger {
        int x;
        int y;

        // 이동
        // 달팽이 모양으로


        public Tagger(int x, int y) {
            this.x = x;
            this.y = y;
        }

        /*
         * 00 01 02
         * 10 11 12
         * 20 21 22
         * */
        int[][] P = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        int[][] R = {{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

        int dir = 0;
        int cnt = 0;
        int idx = 0;

        boolean reverse = false;

        List<Integer> moveCnt = new ArrayList<>();
        List<Integer> moveCntR = new ArrayList<>();

        {
            for (int i = 1; i < N; i++) {
                moveCnt.add(i);
                moveCnt.add(i);
            }
            moveCnt.add(N - 1);

            moveCntR.add(N - 1);
            for (int i = N - 1; i >= 1; i--) {
                moveCntR.add(i);
                moveCntR.add(i);
            }
        }

        void move() {
            if (!this.reverse) {
                // 정방향

                this.x = this.x + P[dir][0];
                this.y = this.y + P[dir][1];

                if (this.x == 0 && this.y == 0) {
                    this.dir = 0;
                    this.cnt = 0;
                    this.reverse = true;
                    this.idx = 0;
                    return;
                }

                cnt++;
//                System.out.println(Arrays.toString(moveCnt.toArray()));
                if (cnt == moveCnt.get(idx)) {
                    idx++;
                    cnt = 0;
                    dir++;
                    if (dir >= 4) {
                        dir = 0;
                    }
                }


            } else {
                // 역방향
                this.x = this.x + R[dir][0];
                this.y = this.y + R[dir][1];

                if (this.x == N / 2 && this.y == N / 2) {
                    this.dir = 0;
                    this.cnt = 0;
                    this.reverse = false;
                    this.idx = 0;
                    return;
                }

                cnt++;
                if (cnt == moveCntR.get(idx)) {
                    idx++;
                    cnt = 0;
                    dir++;
                    if (dir >= 4) {
                        dir = 0;
                    }
                }
            }
        }

        void find(int t) {
            int cnt = 0;
            for (int i = 0; i < 3; i++) {

                int nx;
                int ny;

                if (!tagger.reverse) {
                    nx = this.x + (P[dir][0] * (i));
                    ny = this.y + (P[dir][1] * (i));
                } else {
                    nx = this.x + (R[dir][0] * (i));
                    ny = this.y + (R[dir][1] * (i));
                }

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) continue;

//                System.out.println(nx + " " + ny);

                for (Fugitive v : fls) {
                    if (!v.status) continue;
                    if (nx == v.x && ny == v.y) {
                        if (board[nx][ny] == 1) continue;
                        cnt++;
                        v.status = false;
                    }
                }
            }
//            System.out.println("result " + t + " " + cnt);
            answer += t * cnt;
        }
    }

    static class Fugitive {
        int x;
        int y;

        int dir; // 0,1 좌우, 2,3 상하

        boolean status = true;

        // 00 01 02
        // 10 11 12
        // 20 21 22
        int[][] P = {{0, -1}, {0, 1}, {1, 0}, {-1, 0}};

        public Fugitive(int x, int y, int dir) {
            this.x = x;
            this.y = y;
            this.dir = dir;
        }

        void move() {
            // 이동 가능 체크
            // 술래와 3칸 이내만 가능

            if (check()) return;
            // 바라보는 방향으로 이동
            // 술래가 있으면 이동 안함

            // 격자를 벗어나지 않는 경우
            if (this.x + P[this.dir][0] >= 0 && this.x + P[this.dir][0] < N
                    && this.y + P[this.dir][1] >= 0 && this.y + P[this.dir][1] < N) {
                // 술래가 있으면 움직이지 않음

                int nx = this.x + P[this.dir][0];
                int ny = this.y + P[this.dir][1];

                if (nx == tagger.x && ny == tagger.y) return;

                // 술래가 있지 않으면 이동, 나무가 있어도 이동 가능

                this.x = nx;
                this.y = ny;

            } else {
                // 격자를 벗어나는 경우

                swap(); // 방향 바꾸기

                // 바뀐 방향으로 이동할 때 술래가 없으면 이동 가능

                int nx = this.x + P[this.dir][0];
                int ny = this.y + P[this.dir][1];

                if (nx == tagger.x && ny == tagger.y) return;

                this.x = nx;
                this.y = ny;
            }
        }

        void swap() {
            if (this.dir == 0) {
                this.dir = 1;
            } else if (this.dir == 1) {
                this.dir = 0;
            } else if (this.dir == 2) {
                this.dir = 3;
            } else if (this.dir == 3) {
                this.dir = 2;
            }
        }

        boolean check() {
            if (calc() <= 3) return false;
            return true;
        }

        int calc() {
            return Math.abs(this.x - tagger.x) + Math.abs(this.y - tagger.y);
        }

        @Override
        public String toString() {
            return "Fugitive{" +
                    "x=" + x +
                    ", y=" + y +
                    ", dir=" + dir +
                    ", status=" + status +
                    ", P=" + Arrays.toString(P) +
                    '}';
        }
    }

    static List<Fugitive> fls = new ArrayList<>();


    public static void main(String[] args) throws IOException {
        input();


        tagger = new Tagger(N / 2, N / 2);

        for (int i = 0; i < K; i++) {
            for (Fugitive v : fls) {
                v.move();
            }

//            System.out.println();
//            for (Fugitive v : fls) {
//                System.out.println(v);
//            }

            tagger.move();

//            System.out.println("술래 " + tagger.x + " " + tagger.y + " " + tagger.dir);

            tagger.find(i + 1);
        }

        System.out.println(answer);
    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        H = Integer.parseInt(st.nextToken());
        K = Integer.parseInt(st.nextToken());

        board = new int[N][N];

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;

            int dir = Integer.parseInt(st.nextToken());

            fls.add(new Fugitive(x, y, dir));
        }


        for (int i = 0; i < H; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken()) - 1;
            int y = Integer.parseInt(st.nextToken()) - 1;

            board[x][y] = 1;
        }
    }
}
