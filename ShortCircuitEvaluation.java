public class ShortCircuitEvaluation {

    public static void main(String[] args) {
        basicDemo();
        System.out.println();

        nullSafeDemo();
        System.out.println();

        boundsCheckDemo();
        System.out.println();

        nonShortCircuitDemo();
        System.out.println();

        sideEffectPitfall();
    }

    // ===== 1. 基本的な短絡評価 =====

    static boolean sideEffect(String label, boolean value) {
        System.out.println("  評価: " + label + " => " + value);
        return value;
    }

    static void basicDemo() {
        System.out.println("=== 1. && (AND) の短絡評価 ===");

        // false && X → Xは評価されない
        System.out.println("false && true:");
        boolean result1 = sideEffect("左=false", false) && sideEffect("右=true", true);
        System.out.println("結果: " + result1 + "  ← 右辺はスキップされた");

        System.out.println();

        System.out.println("=== 2. || (OR) の短絡評価 ===");

        // true || X → Xは評価されない
        System.out.println("true || false:");
        boolean result2 = sideEffect("左=true", true) || sideEffect("右=false", false);
        System.out.println("結果: " + result2 + "  ← 右辺はスキップされた");
    }

    // ===== 3. 実用例: NullPointerException の防止 =====

    static void nullSafeDemo() {
        System.out.println("=== 3. null安全チェック ===");

        String text = null;

        // 短絡評価でnullチェックを先に行う
        if (text != null && text.length() > 0) {
            System.out.println("テキスト: " + text);
        } else {
            System.out.println("textはnullまたは空 → NPEが発生しなかった");
        }

        String text2 = "Hello";
        if (text2 != null && text2.length() > 0) {
            System.out.println("テキスト: " + text2);
        }
    }

    // ===== 4. 実用例: 配列の境界チェック =====

    static void boundsCheckDemo() {
        System.out.println("=== 4. 配列の境界チェック ===");

        int[] numbers = {10, 20, 30};

        // 範囲外インデックス
        int index = 5;
        if (index < numbers.length && numbers[index] > 15) {
            System.out.println("値: " + numbers[index]);
        } else {
            System.out.println("index=" + index + " は範囲外 → ArrayIndexOutOfBoundsExceptionが発生しなかった");
        }

        // 範囲内インデックス
        index = 1;
        if (index < numbers.length && numbers[index] > 15) {
            System.out.println("index=" + index + " の値 " + numbers[index] + " は15より大きい");
        }
    }

    // ===== 5. & と && の違い（非短絡 vs 短絡） =====

    static void nonShortCircuitDemo() {
        System.out.println("=== 5. & (非短絡) vs && (短絡) の違い ===");

        System.out.println("& の場合（両辺を必ず評価）:");
        boolean r1 = sideEffect("左=false", false) & sideEffect("右=true", true);
        System.out.println("結果: " + r1);

        System.out.println();

        System.out.println("&& の場合（左がfalseなら右はスキップ）:");
        boolean r2 = sideEffect("左=false", false) && sideEffect("右=true", true);
        System.out.println("結果: " + r2);
    }

    // ===== 6. 落とし穴: 副作用のある式 =====

    static int counter = 0;

    static boolean increment() {
        counter++;
        System.out.println("  increment() 実行 → counter=" + counter);
        return true;
    }

    static void sideEffectPitfall() {
        System.out.println("=== 6. 副作用のある式の落とし穴 ===");

        counter = 0;

        System.out.println("false && increment() → increment()は呼ばれない:");
        if (false && increment()) {
            System.out.println("実行された");
        }
        System.out.println("counter=" + counter);  // → 0

        System.out.println();

        System.out.println("false & increment() → increment()は必ず呼ばれる:");
        if (false & increment()) {
            System.out.println("実行された");
        }
        System.out.println("counter=" + counter);  // → 1
    }

}
