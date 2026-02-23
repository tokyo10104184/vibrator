# Vibration App (バイブレーション アプリ)

Android向けのバイブレーション制御アプリです。
振動の「強さ」と「長さ」を自由にカスタマイズして実行することができます。

## 機能

- **強さ (Amplitude)**: 1 (最弱) 〜 255 (最強) の範囲で調整可能。
- **長さ (Duration)**: 10ms 〜 5000ms (5秒) の範囲で調整可能。
- **操作**: 「振動開始」ボタンで設定した振動を実行。「停止」ボタンでキャンセル。

## 動作環境

- Android 8.0 (API Level 26) 以上

## ビルド方法 (APKの入手方法)

### 方法1: GitHub Actions を使用する (推奨 - PC不要)

開発環境（Android Studioなど）をお持ちでない場合は、この方法が最も簡単です。

1. このリポジトリをあなたのGitHubアカウントに **Fork** します（右上の「Fork」ボタン）。
2. Forkしたリポジトリの **Actions** タブを開きます。
3. "I understand my workflows, go ahead and enable them" ボタンが表示されている場合はクリックして有効にします。
4. 任意のファイルを編集するか（例: READMEの微修正）、手動でワークフローを実行してビルドを開始します。
   - 手動実行の場合: Actionsタブ -> "Android Build" -> "Run workflow"
5. ビルドが成功すると（緑色のチェックマーク）、その実行結果のページ下部にある **Artifacts** セクションから `app-debug` をダウンロードできます。
6. ダウンロードしたzipファイルを解凍すると `app-debug.apk` が入っています。これをAndroid端末に転送してインストールしてください。

### 方法2: ローカルでビルドする

PCに開発環境がある場合は、以下の手順でビルドできます。

#### 必要条件
- JDK 17 以上
- Android SDK

#### コマンドライン (Mac/Linux/Windows)
```bash
./gradlew assembleDebug
```
ビルドが成功すると `app/build/outputs/apk/debug/app-debug.apk` が生成されます。

#### Android Studio
プロジェクトとして開き、緑色の再生ボタン（Run）を押すだけでビルドとインストールが行われます。

## 技術情報

- **言語**: Kotlin
- **UI**: Jetpack Compose
- **最小SDK**: Android 8.0 (API 26)
- **ターゲットSDK**: Android 14 (API 34)
