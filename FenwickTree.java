
public class FenwickTree {
    private int[] tree;
    private int n;
    
    // построение по массиву
    public void build(int[] arr) {
        n = arr.length;
        tree = new int[n + 1]; // будет удобнее хранить массив в 1-индексации (индексы начинаются с 1), чтобы отрезки были корректными
        for (int i = 0; i < n; i++) {
            update(i, arr[i]);
        }
    }

    // обнволение элемента
    public void update(int index, int delta) {
        if (index < 0 || index >= n) {
            System.out.println("Неккоректный ввод");
            return;
        }
        index += 1;
        while (index <= n) {
            tree[index] += delta;
            index += index & (-index); // находит первый ненулевой бит и прибавляет его (поднимается по дереву)
        }
    }

    // сумма от 0 до index
    public int prefixSum(int index) {
        if (index < 0 || index >= n) {
            System.out.println("Неккоректный ввод");
            return 0;
        }
        int sum = 0;
        index += 1;
        while (index > 0) {
            sum += tree[index];
            index -= index & (-index); // вычитает первый ненулевой бит (спускается по дереву)
        }
        return sum;
    }

    // сумма на отрезке (от left до right, т.к. это отрезок, оба конца включены)
    public int rangeSum(int left, int right) {
        if (left < 0 || right < 0 || left >= n || right >= n || left > right) {
            System.out.println("Неккоректный ввод");
            return 0;
        }
        if (left == 0) {
            return prefixSum(right);
        }
        else {
            return prefixSum(right) - prefixSum(left - 1);
        }
    }
}
