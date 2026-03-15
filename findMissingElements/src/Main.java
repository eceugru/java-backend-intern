import java.util.ArrayList;
import java.util.Random;


public class Main {
    public static int findMissingElements(ArrayList<Integer> originalList, ArrayList<Integer> copyList) {
        int originalListSum = 0;
        int copyListSum = 0;

        for (int i = 0; i < originalList.size(); i++) {
            originalListSum += originalList.get(i);
        }
        for (int i = 0; i < copyList.size(); i++) {
            copyListSum += copyList.get(i);
        }

        int missingElements = originalListSum - copyListSum;

        return missingElements;

    }
    public static void main(String[] args) {

        Random rand = new Random();

        // 1. List
        ArrayList<Integer> list = new ArrayList<>();

        while (list.size() < 100) {
            int number = rand.nextInt(101);
            list.add(number);
        }

        // 2. List
        ArrayList<Integer> copyList =  new ArrayList<>(list);



        // create a random index
        int randomIndex = rand.nextInt(100);
        System.out.println("Random Index: " + randomIndex);

        int randomValue = copyList.remove(randomIndex);
        System.out.println("Random Value: " + randomValue);

        int missingElements = findMissingElements(list, copyList);
        System.out.println("Missing Elements : " + missingElements);

        System.out.println("Original List: " + list);
        System.out.println("Copy List : " + copyList);

        System.out.println("Original List Size: " + list.size());
        System.out.println("Copy List Size: " + copyList.size());


    }

}