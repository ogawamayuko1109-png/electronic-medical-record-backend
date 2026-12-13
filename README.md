# Electronic Medical Record (Backend)

看護記録・観察セット管理・バイタル/観察データ連携を扱う電子カルテWebアプリのバックエンドAPIです。

## 使用技術
- Java / Spring Boot (3.x)
- MySQL
- Gradle

## 主な機能・構成
- バイタル記録・観察記録の登録／取得／一括処理（`vital` / `record`）
- 記録セット・表示設定の管理（`setting`）
- 患者モックデータ（`src/main/resources/patients-mock.json`）

## 起動方法
1. MySQLを起動し、データベースを用意します。
2. 環境変数（必要に応じて `DB_PASSWORD` など）を設定します。
3. プロジェクトルートでアプリを起動します。

```bash
./gradlew bootRun
