
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static int N, M;

    static class TrieNode {
        TrieNode[] child = new TrieNode[26];
        boolean end;
    }

    static class Trie {
        TrieNode root = new TrieNode();

        void insert(String word) {
            TrieNode cur = root;

            for (char ch : word.toCharArray()) {
                int idx = ch - 'a';
                if (cur.child[idx] == null) {
                    cur.child[idx] = new TrieNode();
                }
                cur = cur.child[idx];
            }
            cur.end = true;
        }

        boolean startWith(String word) {

            TrieNode cur = root;

            for (char ch : word.toCharArray()) {
                int idx = ch - 'a';
                cur = cur.child[idx];

                if (cur == null) return false;
            }

            return true;
        }

    }

    public static void main(String[] args) throws IOException {
        input();
    }

    private static void input() throws IOException {
        st = new StringTokenizer(br.readLine());

        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        Trie trie = new Trie();

        for (int i = 0; i < N; i++) {
            String str = br.readLine();

            trie.insert(str);
        }

        int answer = 0;

        for (int i = 0; i < M; i++) {
            String str = br.readLine();

            if(trie.startWith(str)){
                answer++;
            }
        }

        System.out.println(answer);

    }
}
