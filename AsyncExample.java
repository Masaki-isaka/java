import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class AsyncExample {

    public static void main(String[] args) throws Exception {
        // 1. 基本的な非同期実行
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            sleep(1000);
            return "データ取得完了";
        });

        // 2. チェーン処理 (thenApply: 結果を変換)
        CompletableFuture<String> chained = future
                .thenApply(result -> result + " → 加工済み")
                .thenApply(String::toUpperCase);

        // 3. 副作用のある処理 (thenAccept: 結果を消費)
        chained.thenAccept(result -> System.out.println("結果: " + result));

        // 4. 複数の非同期処理を並列実行
        CompletableFuture<String> userFuture = fetchUser();
        CompletableFuture<String> orderFuture = fetchOrder();

        // 両方の完了を待って結合
        CompletableFuture<String> combined = userFuture.thenCombine(orderFuture,
                (user, order) -> user + " の注文: " + order);

        System.out.println(combined.get());

        // 5. どれか1つが完了したら処理
        CompletableFuture<String> fastest = CompletableFuture.anyOf(
                fetchFromServerA(),
                fetchFromServerB()
        ).thenApply(result -> (String) result);

        System.out.println("最速レスポンス: " + fastest.get());

        // 6. 例外ハンドリング
        CompletableFuture<String> withErrorHandling = CompletableFuture
                .supplyAsync(() -> {
                    if (Math.random() > 0.5) throw new RuntimeException("エラー発生");
                    return "成功";
                })
                .exceptionally(ex -> "フォールバック: " + ex.getMessage());

        System.out.println(withErrorHandling.get());

        // 7. 全タスクの完了待ち
        CompletableFuture<Void> allDone = CompletableFuture.allOf(
                fetchUser(), fetchOrder(), fetchFromServerA());
        allDone.join();
        System.out.println("全タスク完了");
    }

    static CompletableFuture<String> fetchUser() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(500);
            return "ユーザーA";
        });
    }

    static CompletableFuture<String> fetchOrder() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(800);
            return "注文#1234";
        });
    }

    static CompletableFuture<String> fetchFromServerA() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(300);
            return "サーバーAの応答";
        });
    }

    static CompletableFuture<String> fetchFromServerB() {
        return CompletableFuture.supplyAsync(() -> {
            sleep(600);
            return "サーバーBの応答";
        });
    }

    static void sleep(long millis) {
        try {
            TimeUnit.MILLISECONDS.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
