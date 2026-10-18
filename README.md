# create-nn-sample

ライブラリを使わずに(Kotlin + 標準ライブラリのみで)全結合層のニューラルネットワークを実装し、MNISTを分類するサンプルコード。
記事「全結合層をライブラリなしで実装する」の付属コードで、3つのphaseに分けて段階的に組み上げる。

最終的なネットワーク構成:

```
入力(28 * 28)
-> 全結合(32) -> バイアス項(32) -> sigmoid(32)
-> 全結合(10) -> バイアス項(10) -> sigmoid(10)
```

## 構成

| phase | 内容 | 主なファイル |
|---|---|---|
| [phase1](phase1) | 行列エンジン | `Vector.kt`, `Matrix.kt` |
| [phase2](phase2) | ニューラルネットワーク層 | `Compute.kt`, `Affine.kt`, `Bias.kt`, `Sigmoid.kt`, `SigmoidWithLoss.kt`, `Network.kt` |
| [phase3](phase3) | MNISTの学習と評価 | `Main.kt`, `MnistDataset.kt` |

依存関係は phase1 ← phase2 ← phase3。

### phase1: 行列エンジン

1次元配列`Vector`と2次元配列`Matrix`(内部は1次元の`FloatArray`)を実装する。

- 添字アクセス(`get` / `set`)、`Vector` <-> `Matrix`の変換(`toMatrix` / `toVector`)
- 四則演算(要素ごとの演算・スカラーとの演算)
- 数学関数(`exp`, `sigmoid`)
- 行列積(`matMul`)。三重ループの素朴な実装

### phase2: ニューラルネットワーク層

phase1のエンジンを使って、層とそれらを束ねる`Network`を実装する。

- `Compute`: 層のインターフェース。順伝播のみの`expect`と、順伝播と逆伝播を行う`train`を持つ
- `Affine`: 全結合層(重みとの行列積)
- `Bias`: バイアス項(重みの加算)
- `Sigmoid`: 活性化関数層
- `SigmoidWithLoss`: 出力層。sigmoidと交差エントロピー誤差をまとめたもの
- `Network`: 層を順に連結し、`expect`(推論)と`train`(学習)を提供する

### phase3: MNISTの学習と評価

`Main.kt`でMNISTを読み込み、ネットワークを学習してtest accuracyを表示する。

- 学習: SGD(lr=0.005)、1回のtrainに1サンプルのみ渡すオンラインSGD、3epoch
- 前処理: ピクセル値を255で割る正規化(`MnistDataset.kt`)
- 重み初期化: 一様乱数(-1〜1、シード固定)

## 使い方

JDKが必要。

```
# テスト(phase1, phase2)
./gradlew test

# MNISTの学習と評価
./gradlew :phase3:run
```

`:phase3:run`には、MNISTのデータセット4ファイルを`phase3/src/main/resources/`に配置しておく必要がある(リポジトリには含まれない)。

- `train-images-idx3-ubyte.gz`
- `train-labels-idx1-ubyte.gz`
- `t10k-images-idx3-ubyte.gz`
- `t10k-labels-idx1-ubyte.gz`

## 実測: 正規化の有無による比較

学習データの前処理としての正規化(ピクセル値を255で割って0〜1にする)の有無で、test accuracyを比較した。

### 条件

- ネットワーク: 784→32→10(Affine + Bias + Sigmoid、出力はSigmoidWithLoss)
- 学習: SGD lr=0.005、オンラインSGD、3epoch
- 重み初期化: 一様乱数(シード固定)
- 正規化あり: `pixel / 255`(0〜1)
- 正規化なし: `pixel`(0〜255のまま)
- 上記以外の条件は同一

### 結果

| 構成 | test accuracy |
|---|---|
| 正規化あり(pixel / 255) | 91.67% |
| 正規化なし(0〜255のまま) | 58.87% |

正規化をやめると約33ポイント低下した。

### 再現方法

`phase3/src/main/kotlin/com/wsr/nn/sample/phase3/MnistDataset.kt`の`/ 255f`を外すと正規化なしになる。
