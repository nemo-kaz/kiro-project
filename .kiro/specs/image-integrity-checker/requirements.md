# Requirements Document

## Introduction

画像ファイルの完全性をチェックし、壊れた画像ファイルを削除するためのバッチファイルを生成するGroovyコマンドラインツールです。このツールは指定されたディレクトリから再帰的にサブディレクトリを検索し、すべての画像ファイルの完全性を確認して、壊れたファイルの削除コマンドを含むバッチファイルを生成します。

## Requirements

### Requirement 1

**User Story:** システム管理者として、ディレクトリ内の壊れた画像ファイルを効率的に特定・削除したいので、自動化されたツールが必要です。

#### Acceptance Criteria

1. WHEN Groovyスクリプトが実行される THEN システムは実行されたディレクトリに `removebrokenFiles.bat` ファイルを作成する SHALL
2. WHEN スクリプトが開始される THEN システムは起動ディレクトリから再帰的にすべてのサブディレクトリを検索する SHALL
3. WHEN 画像ファイルが見つかる THEN システムはそのファイルの完全性を検証する SHALL

### Requirement 2

**User Story:** ユーザーとして、様々な画像形式に対応したツールが欲しいので、主要な画像フォーマットをサポートする必要があります。

#### Acceptance Criteria

1. WHEN システムがファイルを検索する THEN システムは .jpg, .jpeg, .png, .gif, .bmp, .tiff, .webp 形式の画像ファイルを対象とする SHALL
2. WHEN 画像ファイルの完全性チェックを行う THEN システムは各フォーマットに適した検証方法を使用する SHALL
3. IF 画像ファイルが壊れている THEN システムはそのファイルを削除対象リストに追加する SHALL

### Requirement 3

**User Story:** バッチファイルの実行者として、安全で確実な削除コマンドが生成されることを期待するので、適切なフォーマットでコマンドを出力する必要があります。

#### Acceptance Criteria

1. WHEN 壊れた画像ファイルが検出される THEN システムは `del "フルパス"` 形式でコマンドを生成する SHALL
2. WHEN バッチファイルに書き込む THEN システムはファイルパスを完全なフルパスで記録する SHALL
3. WHEN 特殊文字を含むパスを処理する THEN システムは適切にエスケープ処理を行う SHALL

### Requirement 4

**User Story:** ツールの利用者として、処理の進行状況と結果を把握したいので、適切なログ出力が必要です。

#### Acceptance Criteria

1. WHEN スクリプトが実行される THEN システムは処理中のディレクトリとファイル数を表示する SHALL
2. WHEN 壊れた画像が見つかる THEN システムはコンソールにファイル名を出力する SHALL
3. WHEN 処理が完了する THEN システムは検査したファイル数と壊れたファイル数の統計を表示する SHALL

### Requirement 5

**User Story:** エラーハンドリングの観点から、予期しない状況でも安全に動作するツールが必要です。

#### Acceptance Criteria

1. IF ファイルアクセス権限がない THEN システムはエラーメッセージを表示して次のファイルに進む SHALL
2. IF バッチファイルの作成に失敗する THEN システムは適切なエラーメッセージを表示する SHALL
3. WHEN 画像ファイルの読み込みでエラーが発生する THEN システムはそのファイルを壊れたファイルとして扱う SHALL