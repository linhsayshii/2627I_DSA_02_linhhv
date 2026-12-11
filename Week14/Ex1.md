# Tuần 14 - Bài tập cơ bản - Bài 1

Cho đồ thị vô hướng có trọng số gồm 8 đỉnh $V = \{A, B, C, D, E, F, G, H\}$ và 15 cạnh:

`A-B (7), A-C (6), A-D (9), B-C (2), B-E (5), B-F (10), C-D (12), C-G (1), D-G (14), D-H (20), E-F (4), E-H (13), F-G (3), F-H (8), G-H (16)`.

---

## a. Vẽ đồ thị

```mermaid
graph LR
    A((A)) ---|7| B((B))
    A ---|6| C((C))
    A ---|9| D((D))
    B ---|2| C
    B ---|5| E((E))
    B ---|10| F((F))
    C ---|12| D
    C ---|1| G((G))
    D ---|14| G
    D ---|20| H((H))
    E ---|4| F
    E ---|13| H
    F ---|3| G
    F ---|8| H
    G ---|16| H
```

---

## b. Tìm cây bao trùm nhỏ nhất (MST) bằng thuật toán Prim

Khởi tạo từ đỉnh $A$: tập đỉnh đã thăm $T = \{A\}$.

| Bước | Tập đỉnh $T$ | Các cạnh biên nhỏ nhất ứng viên | Cạnh được chọn | Trọng số |
|---|---|---|---|---|
| 1 | $\{A\}$ | $(A,C)=6,\ (A,B)=7,\ (A,D)=9$ | $(A, C)$ | $6$ |
| 2 | $\{A, C\}$ | $(C,G)=1,\ (C,B)=2,\ (A,B)=7,\ (A,D)=9,\ (C,D)=12$ | $(C, G)$ | $1$ |
| 3 | $\{A, C, G\}$ | $(C,B)=2,\ (G,F)=3,\ (A,B)=7,\ (A,D)=9,\ (G,H)=16$ | $(C, B)$ | $2$ |
| 4 | $\{A, C, G, B\}$ | $(G,F)=3,\ (B,E)=5,\ (A,D)=9,\ (B,F)=10,\ (G,H)=16$ | $(G, F)$ | $3$ |
| 5 | $\{A, C, G, B, F\}$ | $(F,E)=4,\ (B,E)=5,\ (F,H)=8,\ (A,D)=9$ | $(F, E)$ | $4$ |
| 6 | $\{A, C, G, B, F, E\}$ | $(F,H)=8,\ (A,D)=9,\ (E,H)=13,\ (G,H)=16$ | $(F, H)$ | $8$ |
| 7 | $\{A, C, G, B, F, E, H\}$ | $(A,D)=9,\ (C,D)=12,\ (G,D)=14,\ (H,D)=20$ | $(A, D)$ | $9$ |

**Kết quả MST (Prim):**
- Tập 7 cạnh: $(A, C), (C, G), (C, B), (G, F), (F, E), (F, H), (A, D)$.
- Tổng trọng số: $6 + 1 + 2 + 3 + 4 + 8 + 9 = 33$.

---

## c. Tìm cây bao trùm nhỏ nhất (MST) bằng thuật toán Kruskal

Sắp xếp các cạnh theo thứ tự trọng số tăng dần rồi lần lượt chọn nếu không tạo chu trình:

| Thứ tự | Cạnh | Trọng số | Kết quả | Lý do |
|---|---|---|---|---|
| 1 | $(C, G)$ | $1$ | Chọn | Không tạo chu trình (1/7) |
| 2 | $(B, C)$ | $2$ | Chọn | Không tạo chu trình (2/7) |
| 3 | $(F, G)$ | $3$ | Chọn | Không tạo chu trình (3/7) |
| 4 | $(E, F)$ | $4$ | Chọn | Không tạo chu trình (4/7) |
| 5 | $(B, E)$ | $5$ | Bỏ qua | Tạo chu trình $B - C - G - F - E - B$ |
| 6 | $(A, C)$ | $6$ | Chọn | Không tạo chu trình (5/7) |
| 7 | $(A, B)$ | $7$ | Bỏ qua | Tạo chu trình $A - C - B - A$ |
| 8 | $(F, H)$ | $8$ | Chọn | Không tạo chu trình (6/7) |
| 9 | $(A, D)$ | $9$ | Chọn | Không tạo chu trình (7/7 — đủ $V - 1 = 7$ cạnh, dừng) |

**Kết quả MST (Kruskal):**
- Tập 7 cạnh: $(C, G), (B, C), (F, G), (E, F), (A, C), (F, H), (A, D)$.
- Tổng trọng số: $1 + 2 + 3 + 4 + 6 + 8 + 9 = 33$.

---

## d. Tìm đường đi ngắn nhất từ A đến H bằng thuật toán Dijkstra

Khởi tạo: `dist[A] = 0`, các đỉnh còn lại bằng $\infty$.

| Bước | Đỉnh lấy ra (min) | $A$ | $B$ | $C$ | $D$ | $E$ | $F$ | $G$ | $H$ |
|---|---|---|---|---|---|---|---|---|---|
| Khởi tạo | — | $0$ | $\infty$ | $\infty$ | $\infty$ | $\infty$ | $\infty$ | $\infty$ | $\infty$ |
| 1 | $A\ (0)$ | **0** | $7\ (A)$ | $6\ (A)$ | $9\ (A)$ | $\infty$ | $\infty$ | $\infty$ | $\infty$ |
| 2 | $C\ (6)$ | **0** | $7\ (A)$ | **6** | $9\ (A)$ | $\infty$ | $\infty$ | $7\ (C)$ | $\infty$ |
| 3 | $B\ (7)$ | **0** | **7** | **6** | $9\ (A)$ | $12\ (B)$ | $17\ (B)$ | $7\ (C)$ | $\infty$ |
| 4 | $G\ (7)$ | **0** | **7** | **6** | $9\ (A)$ | $12\ (B)$ | $10\ (G)$ | **7** | $23\ (G)$ |
| 5 | $D\ (9)$ | **0** | **7** | **6** | **9** | $12\ (B)$ | $10\ (G)$ | **7** | $23\ (G)$ |
| 6 | $F\ (10)$ | **0** | **7** | **6** | **9** | $12\ (B)$ | **10** | **7** | $18\ (F)$ |
| 7 | $E\ (12)$ | **0** | **7** | **6** | **9** | **12** | **10** | **7** | $18\ (F)$ |
| 8 | $H\ (18)$ | **0** | **7** | **6** | **9** | **12** | **10** | **7** | **18** |

**Kết quả:**
- Đường đi ngắn nhất từ $A$ đến $H$: $A \to C \to G \to F \to H$.
- Tổng độ dài: $6 + 1 + 3 + 8 = 18$.
