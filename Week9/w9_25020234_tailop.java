class CayTongQuat {
    private int[] firstChild;
    private int[] nextSibling;
    private int n;

    public CayTongQuat(int n) {
        this.n = n;
        firstChild = new int[n+1];
        nextSibling = new int[n+1];
    }

    public void addChild (int u, int v) {   //Thêm v làm con của u
        if (firstChild[u] == 0) {
            firstChild[u] = v;
        } else {
            int p = firstChild[u];
            while (nextSibling[p] != 0) p = nextSibling[p];
            nextSibling[p] = v;
        }
    }

    public void listChildren (int u) {
        for (int v = firstChild[u]; v != 0; v = nextSibling[v]) {
            System.out.print(v + " ");
        }
    }

    public int findParent (int u) {
        for (int i=1; i<=n; i++) {
            for (int v=firstChild[i]; v!=0; v=nextSibling[v]) {
                if (v==u) return i;
            }
        }
        return -1; // u is not found
    }

    public static void main(String[] args) {
        CayTongQuat t = new CayTongQuat(7);
        t.addChild(1, 2); t.addChild(1, 3); t.addChild(1, 4);
        t.addChild(2, 5); t.addChild(2, 6);
        t.addChild(4, 7);

        t.listChildren(1);                          // 2 3 4
        System.out.println();
        System.out.println(t.findParent(3));        // 1
        System.out.println(t.findParent(7));        // 4
        System.out.println(t.findParent(2));        // 1
        System.out.println(t.findParent(1));        // -1 (gốc)
    }
}