# Design Document

## Overview

画像ファイル完全性チェッカーは、Groovyで実装されるコマンドラインツールです。このツールは指定されたディレクトリから再帰的にサブディレクトリを検索し、画像ファイルの完全性を検証して、壊れたファイルを削除するためのWindowsバッチファイルを生成します。

## Architecture

### システム構成

```mermaid
graph TD
    A[Main Script] --> B[Directory Scanner]
    A --> C[Image Validator]
    A --> D[Batch File Generator]
    A --> E[Logger]
    
    B --> F[File System]
    C --> G[Image Files]
    D --> H[removebrokenFiles.bat]
    E --> I[Console Output]
```

### 主要コンポーネント

1. **Main Script**: エントリーポイントとなるメインクラス
2. **Directory Scanner**: ディレクトリの再帰的スキャン機能
3. **Image Validator**: 画像ファイルの完全性検証
4. **Batch File Generator**: バッチファイルの生成と書き込み
5. **Logger**: 進行状況とエラーのログ出力

## Components and Interfaces

### ImageIntegrityChecker (Main Class)

```groovy
class ImageIntegrityChecker {
    static void main(String[] args)
    void processDirectory(File startDir)
    void generateReport()
}
```

**責任:**
- アプリケーションのエントリーポイント
- 全体的な処理フローの制御
- 統計情報の管理

### DirectoryScanner

```groovy
class DirectoryScanner {
    List<File> scanForImageFiles(File rootDir)
    boolean isImageFile(File file)
}
```

**責任:**
- ディレクトリの再帰的スキャン
- 画像ファイルの識別（拡張子ベース）
- ファイルリストの生成

**サポート対象拡張子:**
- .jpg, .jpeg, .png, .gif, .bmp, .tiff, .webp

### ImageValidator

```groovy
class ImageValidator {
    boolean validateImage(File imageFile)
    ValidationResult checkImageIntegrity(File file)
}
```

**責任:**
- 画像ファイルの完全性検証
- Java ImageIOを使用した画像読み込みテスト
- 検証結果の返却

**検証方法:**
- ImageIO.read()を使用してファイルを読み込み
- 例外が発生した場合は壊れたファイルと判定
- nullが返された場合も壊れたファイルと判定

### BatchFileGenerator

```groovy
class BatchFileGenerator {
    void initializeBatchFile(File outputFile)
    void addDeleteCommand(File brokenFile)
    void finalizeBatchFile()
}
```

**責任:**
- removebrokenFiles.batファイルの作成
- 削除コマンドの追加
- ファイルパスの適切なエスケープ処理

**出力フォーマット:**
```batch
@echo off
echo Removing broken image files...
del "C:\full\path\to\broken\image.jpg"
del "C:\another\path\to\broken\file.png"
echo Done.
pause
```

### ProgressLogger

```groovy
class ProgressLogger {
    void logProgress(String message)
    void logBrokenFile(File file)
    void logStatistics(int totalFiles, int brokenFiles)
    void logError(String error, Exception e)
}
```

**責任:**
- コンソールへの進行状況出力
- エラーメッセージの表示
- 統計情報の表示

## Data Models

### ValidationResult

```groovy
class ValidationResult {
    boolean isValid
    String errorMessage
    File file
}
```

### ProcessingStatistics

```groovy
class ProcessingStatistics {
    int totalFilesScanned
    int imageFilesFound
    int brokenFilesDetected
    long processingTimeMs
    List<File> brokenFiles
}
```

## Error Handling

### エラー処理戦略

1. **ファイルアクセスエラー**
   - SecurityExceptionをキャッチ
   - エラーメッセージを表示して次のファイルに進む
   - 処理を継続

2. **画像検証エラー**
   - IOException, ImageFormatExceptionをキャッチ
   - 壊れたファイルとして扱う
   - バッチファイルに削除コマンドを追加

3. **バッチファイル書き込みエラー**
   - FileNotFoundExceptionをキャッチ
   - 致命的エラーとして処理を停止
   - 適切なエラーメッセージを表示

4. **メモリ不足エラー**
   - OutOfMemoryErrorをキャッチ
   - 大きなファイルをスキップ
   - 警告メッセージを表示

### エラーログ形式

```
[ERROR] Failed to access file: C:\path\to\file.jpg - Access denied
[WARN] Large file skipped: C:\path\to\huge.bmp - Out of memory
[INFO] Broken file detected: C:\path\to\corrupt.png
```

## Testing Strategy

### 単体テスト

1. **DirectoryScanner Tests**
   - 正常なディレクトリスキャン
   - 空ディレクトリの処理
   - アクセス権限のないディレクトリの処理
   - 画像ファイル識別の正確性

2. **ImageValidator Tests**
   - 正常な画像ファイルの検証
   - 壊れた画像ファイルの検出
   - サポートされていない形式の処理
   - 大きなファイルの処理

3. **BatchFileGenerator Tests**
   - バッチファイルの正常な生成
   - 特殊文字を含むパスの処理
   - ファイル書き込み権限エラーの処理

### 統合テスト

1. **End-to-End Tests**
   - テスト用ディレクトリ構造の作成
   - 正常な画像と壊れた画像の混在テスト
   - 生成されたバッチファイルの検証

2. **Performance Tests**
   - 大量ファイルの処理性能
   - メモリ使用量の監視
   - 深いディレクトリ構造での動作

### テストデータ

- 正常な画像ファイル（各形式）
- 意図的に破損させた画像ファイル
- 空ファイル
- 画像以外のファイル（拡張子偽装）
- 特殊文字を含むファイル名

## Implementation Notes

### 技術的考慮事項

1. **メモリ効率**
   - ファイルリストを一度にメモリに保持しない
   - ストリーミング処理でファイルを順次処理

2. **パフォーマンス**
   - 並列処理は行わない（シンプルさを優先）
   - 大きなファイルのスキップ機能

3. **互換性**
   - Java 8以上で動作
   - Windows環境でのバッチファイル生成

4. **セキュリティ**
   - ファイルパスのサニタイズ
   - バッチファイル実行前の確認メッセージ