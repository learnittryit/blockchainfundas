import com.blockchain.hash.SHA256Healper;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Research {
    public static void main(String[] args) {
        String ZERO="0".repeat(64);
        System.out.println(ZERO);

        //Printing Hashes after appending zero if value is only 1 character
        IntStream.range(1,10).boxed().map(val-> SHA256Healper.generateHash(val.toString())).forEach(System.out::println);
    }
}
