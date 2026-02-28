package DSA;

public class Reverse_binary {
    static void convert(int n, StringBuilder st){

        while(n > 0){
            int bit = n % 2;
            n = n/2;
            st.append(bit);
        }
    }
    public static void main(String[] args) {
        int n = 11;
        StringBuilder st = new StringBuilder();
        convert(n,st);

        String binary = st.toString();

        int ans = Integer.parseInt(binary,2);
        System.out.println(ans);

    }
}
