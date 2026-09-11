package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class RudolphRebellion {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, M, P, C, D;
    static Rudolph rudolph;
    static int[][] P1 = {{-1, -1}, {-1, 0}, {-1, 1}, {0, 1}, {1, 1}, {1, 0}, {1, -1}, {0, -1}};

    static ArrayList<Santa> sls = new ArrayList<>();


    static class Rudolph {
        int x;
        int y;

        // 8 방향
        /*
         * 00 01 02
         * 10 11 12
         * 20 21 22
         * */

        @Override
        public String toString() {
            return "Rudolph{" +
                    "x=" + x +
                    ", y=" + y +
                    '}';
        }

        void move() {
            // 가장 가까운 산타를 향해 돌진
            ArrayList<RPair> ls = new ArrayList<>();

            //8발향

//            for (int dir = 0; dir < 8; dir++) {
//                int nx = this.x + P1[dir][0];
//                int ny = this.y + P1[dir][1];
//
//                if (nx < 1 || nx > N || ny < 1 || ny > N) continue;
//
//                for (Santa santa : sls) {
//                    if (!santa.state) continue;
//                    ls.add(new RPair(calc(nx, ny, santa.x, santa.y), santa.x, santa.y, dir, nx, ny));
//                }
//            }

            for (Santa santa : sls) {
                if (!santa.state) continue;
                ls.add(new RPair(calc(this.x, this.y, santa.x, santa.y), santa.x, santa.y, -1, this.x, this.y));
            }

            for (RPair r : ls) {
                System.out.println(r);
            }

            ls.sort((o1, o2) -> {
                if (o1.dis == o2.dis) {
                    if (o1.x == o2.x) {
                        return o2.y - o1.y;
                    }
                    return o2.x - o1.x;
                }
                return o1.dis - o2.dis;
            });

            if (ls.isEmpty()) return;
            // 가장 가까운 산타에게 이동해야함
            RPair target = ls.get(0);
            ArrayList<RPair> ls2 = new ArrayList<>();

            for (int dir = 0; dir < 8; dir++) {
                int nx = this.x + P1[dir][0];
                int ny = this.y + P1[dir][1];

                if (nx < 1 || nx > N || ny < 1 || ny > N) continue;

                ls2.add(new RPair(calc(target.x, target.y, nx, ny), this.x, this.y, dir, nx, ny));
            }

            ls2.sort((o1, o2) -> {
                return o1.dis - o2.dis;
            });

            this.x = ls2.get(0).mx;
            this.y = ls2.get(0).my;

            attack(ls2.get(0).dir);
        }

        void attack(int dir) {
            // 루폴프 어택

            for (Santa santa : sls) {
                if (!santa.state) continue;
//                if (santa.stun > 0) continue;

                if (santa.x == this.x && santa.y == this.y) {
                    // 같은 위치면

                    santa.point += C;
                    santa.x += (P1[dir][0]) * C;
                    santa.y += (P1[dir][1]) * C;

                    santa.stun = 2;

                    // 영역 넘어가면 죽음
                    if (santa.x < 1 || santa.x > N || santa.y < 1 || santa.y > N) {
                        santa.state = false;
                    }

                    knockback(santa.x, santa.y, dir, santa.idx);
                }
            }
        }

        void knockback(int x, int y, int dir, int idx) {
            for (Santa santa : sls) {
                if (santa.idx == idx) continue;
                if (!santa.state) continue;
                if (santa.x == x && santa.y == y) {
//                    System.out.println("넉백 넉백 " + santa.idx);
                    // 밀려남
                    // 이동 후
                    int nx = santa.x + P1[dir][0];
                    int ny = santa.y + P1[dir][1];

                    if (nx < 1 ||nx> N || ny < 1 || ny > N) {
                        santa.state = false;
                        return;
                    }

                    santa.x = nx;
                    santa.y = ny;
//                    System.out.println(santa.x + " " + santa.y);
                    knockback(nx, ny, dir, santa.idx);
                }
            }
        }

        class RPair {
            int dis;
            int x;
            int y;
            int dir;

            int mx;
            int my;

            @Override
            public String toString() {
                return "RPair{" +
                        "dis=" + dis +
                        ", x=" + x +
                        ", y=" + y +
                        ", dir=" + dir +
                        '}';
            }

            public RPair(int dis, int x, int y, int dir, int mx, int my) {
                this.dis = dis;
                this.x = x;
                this.y = y;
                this.dir = dir;
                this.mx = mx;
                this.my = my;
            }
        }

        public Rudolph(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    /*
     * 00 01 02
     * 10 11 12
     * 20 21 22
     * */
    static int[][] P2 = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    static class Santa {
        int idx;
        int x;
        int y;
        int stun = 0;
        boolean state = true;
        int point = 0;

        @Override
        public String toString() {
            return "Santa{" +
                    "idx=" + idx +
                    ", x=" + x +
                    ", y=" + y +
                    ", stun=" + stun +
                    ", state=" + state +
                    ", point=" + point +
                    '}';
        }

        public Santa(int idx, int x, int y) {
            this.idx = idx;
            this.x = x;
            this.y = y;
        }

        void move() {
            if (!state) return;
            if (stun > 0) return;

            ArrayList<SPair> ls = new ArrayList<>();

            int nowDis = calc(this.x, this.y, rudolph.x, rudolph.y);

            for (int dir = 0; dir < 4; dir++) {
                int nx = x + P2[dir][0];
                int ny = y + P2[dir][1];

                if (nx < 1 || nx > N || ny < 1 || ny > N) continue;

                boolean check = false;
                for (Santa santa : sls) {
                    if (santa.idx == this.idx) continue;
                    if (!santa.state) continue;
                    if (santa.x == nx && santa.y == ny) {
                        check = true;
                    }
                }

                if (check) continue;

                int dis = calc(nx, ny, rudolph.x, rudolph.y);
                if (nowDis <= dis) continue;
                ls.add(new SPair(dis, nx, ny, dir));
            }

            ls.sort((o1, o2) -> {
                if (o1.dis == o2.dis) {
                    return o1.dir - o2.dir;
                }
                return o1.dis - o2.dis;
            });

//            System.out.println(ls.size() + "  ssize");
            if (ls.isEmpty()) return;
//            System.out.println("move on");
            // 가장 가까운 산타에게 이동해야함
            this.x = ls.get(0).x;
            this.y = ls.get(0).y;


            attack(ls.get(0).dir);
        }

        void attack(int dir) {
            //
            int tmpDir = swap(dir);
            if (this.x == rudolph.x && this.y == rudolph.y) {
                this.point += D;

                this.x += (P2[tmpDir][0]) * D;
                this.y += (P2[tmpDir][1]) * D;

                this.stun = 2;

                if (this.x < 1 || this.x > N || this.y < 1 || this.y > N) {
                    this.state = false;
                }
            }

            // 밀려남
            if (this.state) {
//                System.out.println("@@@@ " + this.idx);
                knockback(this.x, this.y, tmpDir, this.idx);
            }
        }

        void knockback(int x, int y, int dir, int idx) {
            for (Santa santa : sls) {
                if (santa.idx == idx) continue;
                if (!santa.state) continue;
                if (santa.x == x && santa.y == y) {
//                    System.out.println("넉백 넉백 " + santa.idx);
                    // 밀려남
                    // 이동 후
                    int nx = santa.x + P2[dir][0];
                    int ny = santa.y + P2[dir][1];

                    if (nx < 1 ||nx> N || ny < 1 || ny > N) {
                        santa.state = false;
                        return;
                    }

                    santa.x = nx;
                    santa.y = ny;
//                    System.out.println(santa.x + " " + santa.y);
                    knockback(nx, ny, dir, santa.idx);
                }
            }
        }

        int swap(int dir) {
            if (dir == 0) {
                return 2;
            } else if (dir == 1) {
                return 3;
            } else if (dir == 2) {
                return 0;
            }
            return 1;

        }

        class SPair {
            int dis;
            int x;
            int y;
            int dir;

            public SPair(int dis, int x, int y, int dir) {
                this.dis = dis;
                this.x = x;
                this.y = y;
                this.dir = dir;
            }
        }
    }

    static void downStun() {
        for (Santa santa : sls) {
            if (!santa.state) continue;
            santa.stun = Math.max(0, santa.stun - 1);
        }
    }

    static void pointUp() {
        for (Santa santa : sls) {
            if (!santa.state) continue;
            santa.point++;
        }
    }

    // 충돌
    // 루돌프
    // 산타
    // 각각의 버전을 만들어야 함


    static int calc(int x1, int y1, int x2, int y2) {
        return ((x1 - x2) * (x1 - x2)) + ((y1 - y2) * (y1 - y2));
    }

    public static void main(String[] args) throws IOException {
        input();

        for (int T = 0; T < M; T++) {
            // 모든 산타가 탈락하면 종료
            boolean check = false;
            for (Santa santa : sls) {
                if (santa.state) check = true;
            }

            if (!check) break;


            rudolph.move();
//            System.out.println("rudo " + rudolph);

            for (Santa santa : sls) {
                santa.move();
            }

            downStun();

            pointUp();

//            for (Santa santa : sls) {
//                System.out.println("santa " + santa);
//            }


        }

        for (Santa santa : sls) {
//            System.out.println(santa.point);
            System.out.print(santa.point + " ");
        }

    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        P = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        D = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int r = Integer.parseInt(st.nextToken());
        int c = Integer.parseInt(st.nextToken());

        rudolph = new Rudolph(r, c);
        for (int i = 0; i < P; i++) {
            st = new StringTokenizer(br.readLine());
            int idx = Integer.parseInt(st.nextToken());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            sls.add(new Santa(idx, x, y));
        }

        sls.sort((o1, o2) -> o1.idx - o2.idx);

    }
}
