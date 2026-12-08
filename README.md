# 대학교 JAVA 수업 과제

Java Swing으로 만든 대학교 JAVA 수업 실습 과제 모음입니다.
각 과제는 교재의 실습 문제를 구현한 뒤, **추가 기능**을 직접 설계해 덧붙였습니다.

- 작성자: 이정우 (22010613)
- 개발 환경: Java 17 (JavaSE-17), Eclipse IDE
- 사용 기술: Java Swing / AWT (JFrame, JPanel, JLabel, 레이아웃 관리자, 이벤트 리스너)

## 목차

| 장 | 과제 | 추가 기능 | 메인 클래스 |
|---|---|---|---|
| 9장 | [바둑판](#9장-바둑판) | 바둑돌 올리기 | `자바실습.Main` |
| 10장 | [스윙 (키로 블록 이동)](#10장-스윙-키로-블록-이동) | 5칸 이동할 때마다 블록 색 바꾸기 | `BlockMovingByKeyFrame` |
| 10장 | [블록 이동 (드래그)](#10장-블록-이동-드래그) | 블록 4개를 큰 블록 1개로 합치기 | `BlockCreationAndDraggingFrame` |
| 11장 | [동전 교환기](#11장-동전-교환기) | 교환 단위 활성화/비활성화 | `MoneyChangerFrame` |

## 폴더 구조

```
.
├── 9장_바둑판_이정우_22010613/
│   ├── src/자바실습/Main.java
│   ├── images/                         # 실행 화면
│   └── 9장_바둑판_보고서_이정우_22010613.docx
├── 10장_스윙_이정우_22010613/
│   ├── src/BlockMovingByKeyFrame.java
│   ├── images/
│   └── 10장_스윙_이정우_22010613.docx
├── 10장_2블록이동_이정우_22010613/
│   ├── src/BlockCreationAndDraggingFrame.java
│   ├── images/
│   └── 10장_2블록이동_보고서_이정우_22010613.docx
└── 11장_동전교환기_이정우_22010613/
    ├── src/MoneyChangerFrame.java
    ├── images/
    └── 11장_동전교환기_이정우_22010613.docx
```

각 폴더는 Eclipse 프로젝트(`.project`, `.classpath`)이며, 과제 보고서(.docx)가 함께 들어 있습니다.

## 실행 방법

**Eclipse**: `File > Import > Existing Projects into Workspace`로 원하는 과제 폴더를 불러온 뒤 메인 클래스를 실행합니다.

**명령줄**:

```bash
# 예: 11장 동전 교환기
cd 11장_동전교환기_이정우_22010613
javac -encoding UTF-8 -d bin src/*.java
java -cp bin MoneyChangerFrame

# 9장은 패키지(자바실습) 안에 있습니다
cd 9장_바둑판_이정우_22010613
javac -encoding UTF-8 -d bin src/자바실습/Main.java
java -cp bin 자바실습.Main
```

---

## 9장. 바둑판

4×4 `GridLayout`에 16가지 색의 `JLabel`을 배치하는 실습에, 칸 위에 바둑돌을 무작위로 올리는 기능을 추가했습니다.

### 추가 기능: 바둑돌 올리기

- 라벨을 붙이는 `for`문 안에서 **40% 확률**(`Math.random() < 0.4`)로 각 칸에 돌을 올립니다. 0.4는 돌이 6~7개 정도 나오도록 정한 값입니다.
- 흑돌/백돌은 50% 확률로 정하되, **흰 칸에는 항상 흑돌, 검은 칸에는 항상 백돌**을 놓아 잘 보이게 했습니다.
- 돌은 `"●"` 문자를 가진 `JLabel`이며, 칸 라벨의 배치 관리자를 `BorderLayout`으로 바꾼 뒤 `CENTER`에 붙여 칸 중앙에 오게 했습니다.
- 각 칸 왼쪽 위의 숫자(0~15)는 원래 문제의 결과 그대로 유지됩니다.

| 실행 화면 1 | 실행 화면 2 |
|---|---|
| ![바둑판 실행 1](9장_바둑판_이정우_22010613/images/before.png) | ![바둑판 실행 2](9장_바둑판_이정우_22010613/images/after.png) |

돌의 위치와 색은 실행할 때마다 바뀝니다.

### 핵심 코드

```java
if (Math.random() < 0.4) {                      // 40% 확률로 돌 놓기
    boolean black = Math.random() < 0.5;        // 흑돌 / 백돌 반반
    if (color[i] == Color.BLACK) black = false; // 검은 칸엔 백돌
    if (color[i] == Color.WHITE) black = true;  // 흰 칸엔 흑돌

    JLabel stone = new JLabel("●", SwingConstants.CENTER);
    stone.setForeground(black ? Color.BLACK : Color.WHITE);
    label[i].setLayout(new BorderLayout());     // 라벨도 컨테이너
    label[i].add(stone, BorderLayout.CENTER);   // 라벨 안에 돌 라벨 부착
}
```

흑돌과 백돌은 같은 `●` 문자에 `setForeground()`로 글자색만 다르게 지정했습니다.

---

## 10장. 스윙 (키로 블록 이동)

5×5 격자에서 방향키로 블록을 움직이는 실습에, 이동 거리에 따라 블록 색이 바뀌는 기능을 추가했습니다.

### 추가 기능: 5칸 이동할 때마다 블록 색 바꾸기

블록이 5칸 이동할 때마다 **파랑 → 빨강 → 주황 → 초록 → 자홍** 순서로 색이 바뀝니다.

| 처음 화면 | → → → → ↓ 이동 후 |
|---|---|
| ![처음 화면](10장_스윙_이정우_22010613/images/before.png) | ![색 변화 후](10장_스윙_이정우_22010613/images/after.png) |

### 핵심 코드

```java
private final static Color[] COLORS = {BLOCKCOLOR, Color.RED, Color.ORANGE, Color.GREEN, Color.MAGENTA};
private int colorIndex = 0;   // 현재 블록 색의 위치
private int moveCount = 0;    // 실제로 이동한 칸 수
```

```java
if (oldRow != curRow || oldCol != curCol) {   // 실제로 이동했을 때만
    moveCount++;
    if (moveCount % 5 == 0) {
        colorIndex = (colorIndex + 1) % COLORS.length;
    }
}
```

키를 누르기 전 위치와 비교해 블록이 **실제로 움직였을 때만** `moveCount`를 올립니다(벽에 막힌 입력은 세지 않음). `moveCount`가 5의 배수가 되면 다음 색으로 넘어갑니다.

---

## 10장. 블록 이동 (드래그)

`m` 키를 누르면 무작위 색의 블록이 생기고, 마우스로 드래그해 배치하는 실습에, 블록을 합치는 기능을 추가했습니다.

### 추가 기능: 블록 4개를 큰 블록 1개로 합치기

- 블록을 마우스로 **놓는 순간** 주변을 검사해, 작은 블록 4개가 2×2 모양을 이루면 큰 블록 1개로 합칩니다.
- 손으로 정확히 맞추기는 어려우므로 **20px 오차 범위**를 허용했습니다.
- 마지막에 놓은 블록이 2×2의 어느 자리인지 알 수 없으므로 **4가지 경우를 모두 검사**합니다.
- 큰 블록의 색은 작은 블록 4개의 **RGB 평균**입니다.
- 이미 합쳐진 큰 블록은 다시 합쳐지지 않습니다.

| 합치기 전 | 합친 후 |
|---|---|
| ![합치기 전](10장_2블록이동_이정우_22010613/images/before.png) | ![합친 후](10장_2블록이동_이정우_22010613/images/after.png) |

### 핵심 코드

**오차 범위 안에 블록이 있는지 찾기**

```java
private JLabel findBlockNear(int x, int y) {
    Component[] comps = getComponents();          // 패널에 붙은 모든 컴포넌트
    for (int i = 0; i < comps.length; i++) {
        JLabel la = (JLabel) comps[i];
        if (la.getWidth() != SIZE) continue;      // 합쳐진 블록은 제외
        if (Math.abs(la.getX() - x) <= TOL && Math.abs(la.getY() - y) <= TOL) return la;
    }
    return null;                                  // 오차 범위 밖이면 없음
}
```

**2×2를 이루면 합치기**

```java
int[] dx = {0, -SIZE, 0, -SIZE};   // 왼쪽 위, 오른쪽 위, 왼쪽 아래, 오른쪽 아래
int[] dy = {0, 0, -SIZE, -SIZE};

for (int k = 0; k < 4; k++) {
    int bx = dropped.getX() + dx[k];             // 기준점을 2×2의 왼쪽 위로 맞춤
    int by = dropped.getY() + dy[k];
    JLabel b1 = findBlockNear(bx, by);
    JLabel b2 = findBlockNear(bx + SIZE, by);
    JLabel b3 = findBlockNear(bx, by + SIZE);
    JLabel b4 = findBlockNear(bx + SIZE, by + SIZE);
    if (b1 != null && b2 != null && b3 != null && b4 != null) {
        // RGB 평균으로 큰 블록(SIZE*2) 생성, 작은 블록 4개 remove()
    }
}
```

놓은 블록이 2×2의 왼쪽 위·오른쪽 위·왼쪽 아래·오른쪽 아래인 경우를 각각 가정해 기준점을 왼쪽 위로 옮긴 뒤(`(0,0)`, `(-80,0)`, `(0,-80)`, `(-80,-80)`), 네 칸 모두에 블록이 있으면 합칩니다.

---

## 11장. 동전 교환기

입력한 금액을 오만원부터 1원까지 단위별 개수로 바꿔 주는 실습에, 단위를 골라 쓰는 기능을 추가했습니다.

### 추가 기능: 교환 단위 활성화/비활성화

- 단위마다 체크박스를 달아, 그 단위로 교환할지 선택할 수 있습니다.
- 체크를 해제한 단위는 건너뛰고 `-`로 표시하며, 남은 금액은 다음 단위로 넘어갑니다.
- **1원은 항상 활성화**되어 있습니다(해제하면 정확히 교환할 수 없기 때문).
- 체크 상태를 바꾸면 바로 다시 계산합니다.

| 전부 활성화 | 만원, 500원 비활성화 |
|---|---|
| ![전부 활성화](11장_동전교환기_이정우_22010613/images/before.png) | ![일부 비활성화](11장_동전교환기_이정우_22010613/images/after.png) |

### 핵심 코드

```java
cb[i] = new JCheckBox("", true);          // 처음엔 모두 체크
cb[i].setOpaque(false);
cb[i].setSize(25, 20);
cb[i].setLocation(200, 50 + i * 20);      // 각 단위 텍스트필드 오른쪽
cb[i].addItemListener(listener);          // 상태가 바뀌면 calculate()
add(cb[i]);
...
cb[unit.length - 1].setEnabled(false);    // 1원은 무조건 활성화
```

```java
private void calculate() {
    String str = source.getText();
    if (str.length() == 0) return;
    int money = Integer.parseInt(str);
    for (int i = 0; i < unit.length; i++) {
        if (!cb[i].isSelected()) {        // 비활성화된 단위는 건너뜀
            tf[i].setText("-");
            continue;
        }
        int res = money / unit[i];
        tf[i].setText(Integer.toString(res));
        if (res > 0) money = money % unit[i];
    }
}
```

`ItemListener`(체크박스)와 `ActionListener`(계산 버튼) 두 곳에서 호출하므로 계산 로직을 `calculate()` 메소드로 분리했습니다.
