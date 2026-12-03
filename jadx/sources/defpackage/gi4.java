package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gi4 {
    public final int[] a;
    public final int[] b;

    public gi4(int i) {
        switch (i) {
            case 1:
                this.a = new int[10];
                this.b = new int[10];
                break;
            case 2:
                this.a = new int[16];
                this.b = new int[16];
                break;
            default:
                this.a = new int[10];
                this.b = new int[10];
                break;
        }
    }

    public gi4(int[] iArr, int[] iArr2) {
        this.a = iArr;
        this.b = iArr2;
    }
}
