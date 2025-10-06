package Interface;

public class main {
    public static void main(String[] args) {
        intList list1 = new intArrayList();
        intList list2 = new intVector();

        for (int i = 0; i < 20; i++) {
            list1.add(i);
            list2.add(i);
        }

        System.out.println(list1.get(15));
        System.out.println(list2.get(15));
    }
}
