import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class MatrixReducer extends Reducer<Text, Text, Text, Text> {

    public void reduce(Text key, Iterable<Text> values, Context context)
            throws IOException, InterruptedException {

        Map<Integer, Double> aMap = new HashMap<>();
        Map<Integer, Double> bMap = new HashMap<>();

        for (Text val : values) {
            String[] parts = val.toString().split(",");
            String matrixName = parts[0];
            int k = Integer.parseInt(parts[1]);
            double v = Double.parseDouble(parts[2]);

            if (matrixName.equals("A")) {
                aMap.put(k, v);
            } else if (matrixName.equals("B")) {
                bMap.put(k, v);
            }
        }

        double sum = 0.0;
        for (int k : aMap.keySet()) {
            if (bMap.containsKey(k)) {
                sum += aMap.get(k) * bMap.get(k);
            }
        }

        context.write(key, new Text(Double.toString(sum)));
    }
}
