package streams;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    static void main() {

        List<Integer> listOfNumbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        //Loop
        for (int i = 0; i < listOfNumbers.size(); i++) {
            if (listOfNumbers.get(i) % 2 == 0) {
                System.out.println(listOfNumbers.get(i));
            }
        }

        //Stream
        listOfNumbers.stream()
                .filter((element) -> element % 2 == 0)
                .map(element -> element * 2)
                .sorted((e1, e2) -> {
                    if (e1 == e2) {
                        return 0;
                    }
                    if (e1 > e2) {
                        return -1;
                    }

                    //if (e1 < e2) {
                        return 1;
                    //}
                    //e1 == e2 ? 0 : e1 > e2 ? -1 : 1
                })
//                .collect(Collectors.toList());
                .forEach((element -> System.out.println(element)));
//                .toList()
//                .reduce((e1, e2) -> e1 + e2)


        //System.out.println(resultList);
    }
}
