package utilities;

import java.io.FileReader;
import java.util.List;

import com.opencsv.CSVReader;

public class CSVUtils {

    public static Object[][] getCSVData()
            throws Exception {

        CSVReader reader =
                new CSVReader(
                        new FileReader(
                                "src/test/resources/testdata.csv"));

        List<String[]> records =
                reader.readAll();

        Object[][] data =
                new Object[records.size()-1][2];

        for(int i=1;i<records.size();i++) {

            data[i-1][0] = records.get(i)[0];
            data[i-1][1] = records.get(i)[1];
        }

        return data;
    }
}
