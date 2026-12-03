package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h98 extends zm8 implements Serializable {
    public static final h98 b = new h98(0);
    public static final h98 c = new h98(1);
    public static final h98 d = new h98(2);
    public final /* synthetic */ int a;

    public /* synthetic */ h98(int i) {
        this.a = i;
    }

    @Override // defpackage.zm8
    public zm8 a() {
        switch (this.a) {
            case 0:
                return d;
            case 1:
            default:
                return super.a();
            case 2:
                return b;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            case 1:
                nl9 nl9Var = (nl9) obj;
                nl9 nl9Var2 = (nl9) obj2;
                return ux2.a.c(nl9Var.a, nl9Var2.a).c(nl9Var.b, nl9Var2.b).g();
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "Ordering.natural()";
            case 1:
            default:
                return super.toString();
            case 2:
                return "Ordering.natural().reverse()";
        }
    }
}
