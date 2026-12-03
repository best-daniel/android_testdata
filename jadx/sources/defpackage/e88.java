package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class e88 {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e88(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, 1, (byte) 0);
        this.a = 1;
    }

    public abstract void a(c62 c62Var, q30 q30Var, aab aabVar, bn1 bn1Var, mm8 mm8Var);

    public mc5 b(c62 c62Var) {
        return null;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                String strG = yo9.a(getClass()).g();
                return strG == null ? "" : strG;
            default:
                return super.toString();
        }
    }

    public /* synthetic */ e88(int i, int i2, int i3, byte b) {
        this.a = i3;
        this.b = i;
        this.c = i2;
    }
}
