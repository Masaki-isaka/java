public class ShortCircuitBasic {

    public static void main(String[] args) {

        // ===== Step 1: 通常の評価（比較） =====
        int a = 5;
        int b = 10;

        // 両辺とも評価される
        boolean result = (a > 3) && (b > 3);
        System.out.println(result); // true

        // ===== Step 2: && の短絡評価 =====
        // 左辺が false なら、右辺は評価されない
        boolean r1 = (a > 100) && (b > 3);
        System.out.println(r1); // false ← 右辺(b > 3)は評価されていない

        // ===== Step 3: || の短絡評価 =====
        // 左辺が true なら、右辺は評価されない
        boolean r2 = (a > 3) || (b > 100);
        System.out.println(r2); // true ← 右辺(b > 100)は評価されていない
    }
}
