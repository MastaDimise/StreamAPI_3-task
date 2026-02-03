import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        //нельзя изменить размер
        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        //РЕАЛИЗАЦИЯ БЕЗ СТРИМОВ

        ArrayList<Integer> copyIntList = new ArrayList<Integer>();
        copyIntList.addAll(intList);
        //System.out.println(copyIntList.toString());
        //удаляем все элементы меньше 0
        copyIntList.removeIf(x -> x < 1);
        //System.out.println(copyIntList.toString());
        // удаляем все элементы нечетные элементы
        copyIntList.removeIf(x -> x % 2 != 0);
        //System.out.println(copyIntList.toString());
        //сортировка в порядке возрастания
        copyIntList.sort((x,y) -> x.compareTo(y));
        System.out.println(copyIntList.toString());


        //РЕАЛИЗАЦИЯ С СТРИМАМИ
        intList.stream()
                .filter(x -> x > 0)
                .filter(x -> x % 2 == 0)
                .sorted(Comparator.naturalOrder())
                .forEach(x -> System.out.print(x + " "));
    }

}