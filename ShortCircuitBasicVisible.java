public class ShortCircuitBasicVisible {

    // 呼ばれたことをログに出力するメソッド
    static boolean check(String name, boolean value) {
        System.out.println("  " + name + " が評価された");
        return value;
    }

    public static void main(String[] args) {

        System.out.println("--- && : 左がfalseのとき ---");
        boolean r1 = check("左", false) && check("右", true);
        System.out.println("結果: " + r1);

        System.out.println();

        System.out.println("--- && : 左がtrueのとき ---");
        boolean r2 = check("左", true) && check("右", true);
        System.out.println("結果: " + r2);

        System.out.println();

        System.out.println("--- || : 左がtrueのとき ---");
        boolean r3 = check("左", true) || check("右", false);
        System.out.println("結果: " + r3);

        System.out.println();

        System.out.println("--- || : 左がfalseのとき ---");
        boolean r4 = check("左", false) || check("右", true);
        System.out.println("結果: " + r4);
    }
}
