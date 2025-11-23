import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // пользователь задает массив
        System.out.println("Введите размер вашего массива:");
        int size;
        try {
            size = scanner.nextInt();
            if (size <= 0) {
                System.out.println("Неккоректный ввод");
                scanner.close();
                return;
            }
        } catch (Exception e) {
            System.out.println("Неккоректный ввод");
            scanner.close();
            return;
        }
        int[] arr = new int[size];
        System.out.println("Последовательно введите элементы вашего массива:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

        // строится сам массив (дерево Фенвика)
        FenwickTree fenwickTree = new FenwickTree();
        fenwickTree.build(arr);

        while(true) {
            System.out.println("Введите '1', чтобы обновить элемент в массиве");
            System.out.println("Введите '2', чтобы получить префиксную сумму (от 0 до index)");
            System.out.println("Введите '3', чтобы получить сумму на отрезке (от left до right)");
            System.out.println("Введите '4', чтобы закрыть программу");

            int choice = scanner.nextInt();

            switch(choice) {
                // происходит обновление элемента в массиве
                case 1: 
                    System.out.println("Введите индекс элемента (который нужно изменить) и delta (на сколько нужно изменить):");
                    try {
                        int index = scanner.nextInt();
                        int delta = scanner.nextInt();
                        fenwickTree.update(index, delta);;
                    } catch (Exception e) {
                        System.out.println("Неккоректный ввод");
                    }
                    break;

                // выводится префиксная сумма (от 0 до index включительно)
                case 2: 
                    System.out.println("Введите индекс элемента (до которого нужна префиксная сумма):");
                    try {  
                        int index_prefix = scanner.nextInt();
                        System.out.println(fenwickTree.prefixSum(index_prefix));
                    } catch (Exception e) {
                        System.out.println("Неккоректный ввод");
                    }
                    break;

                // выводится сумма на отрезке (от left до right)
                case 3: 
                    System.out.println("Введите индексы левого (начиная с которого нужна сумма) и правого (до которого нужна сумма) элементов");
                    try {
                        int left = scanner.nextInt();
                        int right = scanner.nextInt();
                        System.out.println(fenwickTree.rangeSum(left, right));
                    } catch (Exception e) {
                        System.out.println("Неккоректный ввод");
                    }
                    break;

                // выход из программы
                case 4:
                    scanner.close();
                    return;
                
                // проверка на корректный ввод
                default:
                    System.out.println("Неверный ввод");
            }
        }
    }
}