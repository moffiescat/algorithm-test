package algorithm;

import java.io.*;

public class IO {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer in = new StreamTokenizer(br);
        PrintWriter out = new PrintWriter(new OutputStreamWriter(System.out));
        while(in.nextToken() != StreamTokenizer.TT_EOF){//读取至文件的末尾
            int n = (int)in.nval;//取值
            in.nextToken();//下一个
        }
        out.flush();//批量输出
        out.close();
    }
}
