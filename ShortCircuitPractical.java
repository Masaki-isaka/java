public class ShortCircuitPractical {

    public static void main(String[] args) {
        nullCheckDemo();
        System.out.println();
        boundsCheckDemo();
    }

    // ===== 実用例1: NullPointerException の防止 =====

    static void nullCheckDemo() {
        System.out.println("=== 実用例1: null チェック ===");

        String text = null;

        // 悪い例: text が null のため NullPointerException が発生する
        // if (text.length() > 0) { ... }

        // 良い例: null チェックを左辺に置く
        // text が null なら右辺(text.length())は評価されない
        if (text != null && text.length() > 0) {
            System.out.println("テキスト: " + text);
        } else {
            System.out.println("text=null → NullPointerException が発生しなかった");
        }

        System.out.println();

        String text2 = "Hello";
        if (text2 != null && text2.length() > 0) {
            System.out.println("テキスト: " + text2);
        }
    }

    // ===== 実用例2: 配列の境界チェック =====

    static void boundsCheckDemo() {
        System.out.println("=== 実用例2: 配列の境界チェック ===");

        int[] numbers = {10, 20, 30};

        // 悪い例: index が範囲外なら ArrayIndexOutOfBoundsException が発生する
        // if (numbers[5] > 15) { ... }

        // 良い例: インデックスのチェックを左辺に置く
        // index が範囲外なら右辺(numbers[index])は評価されない
        int index = 5;
        if (index < numbers.length && numbers[index] > 15) {
            System.out.println("値: " + numbers[index]);
        } else {
            System.out.println("index=" + index + " → ArrayIndexOutOfBoundsException が発生しなかった");
        }

        System.out.println();

        index = 1;
        if (index < numbers.length && numbers[index] > 15) {
            System.out.println("index=" + index + " の値 " + numbers[index] + " は15より大きい");
        }
    }
}
