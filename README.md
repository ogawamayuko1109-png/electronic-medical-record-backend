# Electronic Medical Record (Backend)

看護記録・観察セット管理・バイタル/観察データ連携を扱う電子カルテWebアプリのバックエンドです。

## 使用技術
- Java / Spring Boot
- PostgreSQL
- Gradle
- Render（デプロイ）

## 主な機能・構成
- バイタル記録・観察記録の登録／取得／一括処理
- 記録セット・表示設定の管理（`setting`）
- 患者モックデータ（`src/main/resources/patients-mock.json`）
- バイタルサインのドクターコールライン逸脱チェック機能
- 稼働確認用ヘルスチェック（`/api/patients/health`）

## 起動方法
1. PostgreSQLを起動し、データベースを用意します。
2. 環境変数（`DB_URL`、`DB_USERNAME`、`DB_PASSWORD` など）を設定します。
3. プロジェクトルートでアプリを起動します。

```bash
./gradlew bootRun
```

## 関連リポジトリ
- Frontend: [https://github.com/ogawamayuko1109-png/electronic-medical-record-frontend]
