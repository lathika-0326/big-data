import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class MatrixMapper extends Mapper<Object, Text, Text, Text> {

    private int m = 2; // rows in A
    private int n = 2; // cols in A / rows in B
    private int p = 2; // cols in B

    public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
        String[] parts = value.toString().split(",");
        String matrixName = parts[0];
        int row = Integer.parseInt(parts[1]);
        int col = Integer.parseInt(parts[2]);
        double val = Double.parseDouble(parts[3]);

        if (matrixName.equals("A")) {
            for (int j = 0; j < p; j++) {
                context.write(new Text(row + "," + j), new Text("A," + col + "," + val));
            }
        } else if (matrixName.equals("B")) {
            for (int i = 0; i < m; i++) {
                context.write(new Text(i + "," + col), new Text("B," + row + "," + val));
            }
        }
    }
}
