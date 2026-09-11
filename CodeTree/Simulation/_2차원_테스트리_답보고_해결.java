package CodeTree_new;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.StringTokenizer;

public class _2차원_테스트리_답보고_해결 {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static final int N = 10;

    static int[][] board = new int[N][N];
    static boolean[][] vis = new boolean[N][N];

    static int K;
    static int answer = 0;

    static int[][][] block = {{{0, 0}}, {{0, 0}, {0, 1}}, {{0, 0}, {1, 0}}};

    static class Pair {
        int x;
        int y;

        public Pair(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    static class Block {
        ArrayList<Pair> ls = new ArrayList<>();
    }

    public static void main(String[] args) throws IOException {
        input();


        System.out.println(answer);

        int y = 0;

        for (int i = 6; i < N; i++) {
            for (int k = 0; k < 4; k++) {
                if (board[k][i] == 1) {
                    y++;
                }
            }
        }

        int b = 0;
        for (int i = 6; i < N; i++) {
            for (int k = 0; k < 4; k++) {
                if (board[i][k] == 1) {
                    b++;
                }
            }
        }


        System.out.println(y + b);

    }

    // 지금 drop을 아래, 오른쪽이동 둘 다 구현을 한 다음에

    // 한줄이 된 칸 지우기 = 4면 한줄이 완성이라는 뜻이니까 지우고
    // 지운다고 다 다려가는게 아니라 윗줄이 그냥 한칸 아래로 이동함
    //


    static void drop(int type, int x, int y) {
        downDrop(type, x, y);
        rightDrop(type, x, y);
    }

    private static void rightDrop(int type, int x, int y) {
        ArrayDeque<Block> q = new ArrayDeque<>();
        int[][] tmp = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                tmp[i][k] = board[i][k];
            }
        }

        // downDrop이 시작 영역에 남긴 이번 블록은 고정 블록이 아니다.
        for (int[] cell : block[type]) {
            tmp[x + cell[0]][y + cell[1]] = 0;
        }

        for (int[] nxt : block[type]) {
            board[x + nxt[0]][y + nxt[1]] = 1;
        }

        int[] nxt = {0, 1};
        Block b = new Block();
        for (int i = 0; i < 4; i++) {
            for (int k = 0; k < 4; k++) {
                if (board[i][k] == 1) {
                    b.ls.add(new Pair(i, k));
                }
            }
        }

        q.add(b);

        while (!q.isEmpty()) {
            Block cur = q.removeFirst();

            boolean check = true;
            ArrayList<Pair> collect = new ArrayList<>();

            for (Pair p : cur.ls) {
                int nx = p.x + nxt[0];
                int ny = p.y + nxt[1];

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) {
                    check = false;
                    continue;
                }
                if (tmp[nx][ny] == 1) {
                    check = false;
                    continue;
                }

                collect.add(new Pair(nx, ny));
            }

            if (check) {
                Block b1 = new Block();
                b1.ls.addAll(collect);
                q.add(b1);
            } else {
                for (Pair p : cur.ls) {
                    board[p.x][p.y] = 1;
                }
            }
        }

        // 한줄 만들어지면 터트리기 and 내리기
        rightCheck();

        // 위의 작업 끝나도 특정 영역에 있을 시 그대로 내림
        removeRightArea();
    }

    private static void removeRightArea() {
        boolean check = false;

        int line = 0;
        for (int i = 4; i < 6; i++) {
            for (int k = 0; k < 4; k++) {
                if (board[k][i] == 1) {
                    check = true;
                    if (line == 0) line = i;
                    break;
                }
            }
        }

        if (!check) return;
        int[][] tmp = new int[4][4];

        if (line == 4) {
            for (int i = 4; i < 8; i++) {
                for (int k = 0; k < 4; k++) {
                    tmp[k][i - 4] = board[k][i];
                }
            }

//            for (int i = 0; i < 4; i++) {
//                for (int k = 0; k < 4; k++) {
//                    System.out.print(tmp[i][k] + " ");
//                }
//                System.out.println();
//            }

        } else {
            for (int i = 5; i < 9; i++) {
                for (int k = 0; k < 4; k++) {
                    tmp[k][i - 5] = board[k][i];
                }
            }
        }

        for (int i = 6; i < N; i++) {
            for (int k = 0; k < 4; k++) {
                board[k][i] = 0;
            }
        }

        for (int i = 6; i < N; i++) {
            for (int k = 0; k < 4; k++) {
                board[k][i] = tmp[k][i - 6];
            }
        }


//        for (int i = 0; i < 4; i++) {
//            for (int k = 0; k < 4; k++) {
//                System.out.print(tmp[i][k] + " ");
//            }
//            System.out.println();
//        }

    }

    private static void rightCheck() {
        // 4, N-1 0 N-1
        //

        // 점수는 진한 파란색 영역(6~9열)에서만 계산한다.
        for (int i = N - 1; i >= 6; i--) {
            int line = 0;
            for (int k = 0; k < 4; k++) {
//                System.out.println(k + " @@@@@ " + i);
                line += board[k][i];
            }

            if (line == 4) {
                // 한줄 채워짐
                answer++;
//                System.out.println("right max ");
                for (int k = 0; k < 4; k++) {
                    board[k][i] = 0;
                }

                // 윗라인 전체 이동

                int[][] tmp = new int[N][N];

                for (int j = N - 1; j >= i + 1; j--) {
                    for (int k = 0; k < 4; k++) {
                        tmp[k][j] = board[k][j];
                    }
                }

                for (int j = i - 1; j >= 4; j--) {
                    for (int k = 0; k < 4; k++) {
                        tmp[k][j + 1] = board[k][j];
                    }
                }

                for (int j = N - 1; j >= 4; j--) {
                    for (int k = 0; k < 4; k++) {
                        board[k][j] = tmp[k][j];
                    }
                }

                // 당겨진 열이 같은 위치에 들어왔으므로 다시 검사한다.
                i++;
            }
        }
    }

    private static void downDrop(int type, int x, int y) {
        ArrayDeque<Block> q = new ArrayDeque<>();
        int[][] tmp = new int[N][N];

        for (int i = 0; i < N; i++) {
            for (int k = 0; k < N; k++) {
                tmp[i][k] = board[i][k];
            }
        }

        for (int[] nxt : block[type]) {
            board[x + nxt[0]][y + nxt[1]] = 1;
        }

        int[] nxt = {1, 0};
        Block b = new Block();
        for (int i = 0; i < 4; i++) {
            for (int k = 0; k < 4; k++) {
                if (board[i][k] == 1) {
                    b.ls.add(new Pair(i, k));
                }
            }
        }

        q.add(b);

        while (!q.isEmpty()) {
            Block cur = q.removeFirst();

            boolean check = true;
            ArrayList<Pair> collect = new ArrayList<>();

            for (Pair p : cur.ls) {
                int nx = p.x + nxt[0];
                int ny = p.y + nxt[1];

                if (nx < 0 || nx >= N || ny < 0 || ny >= N) {
                    check = false;
                    continue;
                }
                if (tmp[nx][ny] == 1) {
                    check = false;
                    continue;
                }

                collect.add(new Pair(nx, ny));
            }

            if (check) {
                Block b1 = new Block();
                b1.ls.addAll(collect);
                q.add(b1);
            } else {
                for (Pair p : cur.ls) {
                    board[p.x][p.y] = 1;
                }
            }
        }


        // 한줄 만들어지면 터트리기 and 내리기
        downCheck();

        // 위의 작업 끝나도 특정 영역에 있을 시 그대로 내림
        removeDownArea();

    }

    private static void removeDownArea() {

        boolean check = false;
        int line = 0;
        for (int i = 4; i < 6; i++) {
            for (int k = 0; k < 4; k++) {
                if (board[i][k] == 1) {
                    if (line == 0) line = i;
                    check = true;
                }
            }
        }

        if (!check) return;

        int[][] tmp = new int[4][4];


        if (line == 4) {
            for (int i = 4; i < 8; i++) {
                for (int k = 0; k < 4; k++) {
                    tmp[i - 4][k] = board[i][k];
                }
            }

//            for (int i = 0; i < 4; i++) {
//                for (int k = 0; k < 4; k++) {
//                    System.out.print(tmp[i][k] + " ");
//                }
//                System.out.println();
//            }

        } else {
            for (int i = 5; i < 9; i++) {
                for (int k = 0; k < 4; k++) {
                    tmp[i - 5][k] = board[i][k];
                }
            }
        }


        for (int i = 6; i < N; i++) {
            for (int k = 0; k < 4; k++) {
                board[i][k] = 0;
            }
        }

        for (int i = 6; i < N; i++) {
            for (int k = 0; k < 4; k++) {
                board[i][k] = tmp[i - 6][k];
            }
        }


//        for (int i = 4; i < 6; i++) {
//            for (int k = 0; k < 4; k++) {
//                board[i][k] = 0;
//            }
//        }


//        for (int i = 0; i < 4; i++) {
//            for (int k = 0; k < 4; k++) {
//                System.out.print(tmp[i][k] + " ");
//            }
//            System.out.println();
//        }

    }

    private static void downCheck() {

        // 점수는 진한 초록색 영역(6~9행)에서만 계산한다.
        for (int i = N - 1; i >= 6; i--) {
            int line = 0;
            for (int k = 0; k < 4; k++) {
                line += board[i][k];
            }

            if (line == 4) {
                // 한줄 채워짐
                answer++;
                for (int k = 0; k < 4; k++) {
                    board[i][k] = 0;
                }

                // 윗라인 전체 이동

                int[][] tmp = new int[N][N];
                // 90 91 92 93 줄이 지워지면
                // 80 81 82 83 라인 당기면서
                for (int j = N - 1; j >= i + 1; j--) {
                    for (int k = 0; k < 4; k++) {
                        tmp[j][k] = board[j][k];
                    }
                }

                for (int j = i - 1; j >= 4; j--) {
                    for (int k = 0; k < 4; k++) {
                        tmp[j + 1][k] = board[j][k];
                    }
                }

                for (int j = N - 1; j >= 4; j--) {
                    for (int k = 0; k < 4; k++) {
                        board[j][k] = tmp[j][k];
                    }
                }

                // 당겨진 행이 같은 위치에 들어왔으므로 다시 검사한다.
                i++;


//                System.out.println("tmp");
//                for (int j = 0; j < N; j++) {
//                    for (int k = 0; k < N; k++) {
//                        System.out.print(tmp[j][k] + " ");
//                    }
//                    System.out.println();
//                }
//                System.out.println("-------");
            }
        }


    }

    private static void clean() {
        for (int i = 0; i < 4; i++) {
            for (int k = 0; k < 4; k++) {
                board[i][k] = 0;
            }
        }

        for (int i = 4; i < 6; i++) {
            for (int k = 0; k < 4; k++) {
                board[i][k] = 0;
            }
        }

        for (int i = 4; i < 6; i++) {
            for (int k = 0; k < 4; k++) {
                board[k][i] = 0;
            }
        }
    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());

        K = Integer.parseInt(st.nextToken());


        for (int i = 4; i < N; i++) {
            for (int k = 4; k < N; k++) {
                board[i][k] = 2; // 2는 벽 1은 블록
                vis[i][k] = true;
            }
        }

        for (int i = 0; i < K; i++) {
            st = new StringTokenizer(br.readLine());

            int type = Integer.parseInt(st.nextToken()) - 1;
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());


//            downDrop(type, x, y);
//            rightDrop(type, x, y);
            drop(type, x, y);

            clean();
        }
    }
}
