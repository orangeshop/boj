

import java.util.*;
import java.io.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    
    static int N;
    static List<Integer>[] adj;
    static List<Integer>[] friend;

    public static void main(String[] args) throws Exception {
        input();

        solve();

    }

    static void solve(){

        int[] team = new int[N + 1];
        Arrays.fill(team, -1); // -1 미배정, 0 청팀, 1 백팀
        ArrayDeque<Integer> q = new ArrayDeque<>();

        for (int start = 1; start <= N; start++) {
            if (team[start] != -1) continue;

            team[start] = 0;
            q.addLast(start);

            while (!q.isEmpty()) {
                int cur = q.removeFirst();

                for (int next : adj[cur]) {
                    if (team[next] != -1) continue;

                    team[next] = 1 - team[cur]; // 싫어하는 사람은 반대 팀
                    q.addLast(next);
                }
            }
        }

        List<Integer> blue = new ArrayList<>();
        List<Integer> white = new ArrayList<>();

        for (int i = 1; i <= N; i++) {
            if (team[i] == 0) blue.add(i);
            else white.add(i);
        }

        System.out.println(blue.size());
        for (int person : blue) System.out.print(person + " ");
        System.out.println();

        System.out.println(white.size());
        for (int person : white) System.out.print(person + " ");
        System.out.println();
    }

    static void input() throws Exception{
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());

        adj = new List[N+1];
        friend = new List[N+1];    

        for(int i =0; i <= N; i++){
            adj[i] = new ArrayList<>();
            friend[i] = new ArrayList<>();
        }

        for(int i =1; i <= N; i++){
            st = new StringTokenizer(br.readLine());

            int k = Integer.parseInt(st.nextToken());

            for(int j = 0; j < k; j++){
                adj[i].add(Integer.parseInt(st.nextToken()));
            }
        }

        for(int i = 1; i <= N; i++){
            boolean[] vis = new boolean[N+1];

            for(Integer v: adj[i]){
                vis[v] = true;
            }

            for(int k = 1; k <= N; k++){
                if(vis[k]) continue;
                friend[i].add(k);
            }
        }
    }
}

/*
 * ex) 1번을 기준으로 그래프 탐색 
 * 예를 들어 2번 방문 시 방문 불가능한 vis 전부 true 처리 후 
 *
 * 그리고 진입 시점에 체크 한번 해줘야함 
 * nxt 가 방문 불가능한 부분이 이미 true면 접근 불가능함
 *
 * 의 했을 때의 그룹이랑 
 * 나머지가 모두 그룹이 된다면 해당 조합이 가능하다고 판단이 된다면 가능한 조합
 * 
 * 
 *
 * 했을 떄 약간 백트느낌으로 접근을 해야하는게 아닌가? 결국 1이 있는 모는 조합을 고려하고 
 *
 * 나머지를 고려해야 조합이 맞춰지는거 아닌가?
 *
 * 그러면 이게 재귀가 최대 99 인데 재귀로는 접근이 무조건 불가능하다는 것이고 
 *
 *
 * */
