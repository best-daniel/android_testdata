package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bi1 {
    public static final Object s = new Object();
    public static final SparseArray t = new SparseArray();
    public final di1 c;
    public final Executor d;
    public final Handler e;
    public final HandlerThread f;
    public i9 g;
    public mh1 h;
    public xh1 i;
    public zw9 j;
    public hxa k;
    public final xv9 l;
    public final q91 m;
    public final ig1 n;
    public final xub o;
    public int p;
    public final Integer r;
    public final ng1 a = new ng1();
    public final Object b = new Object();
    public n67 q = o56.c;

    /* JADX WARN: Code restructure failed: missing block: B:120:0x027c, code lost:
    
        r5 = r11;
        r11 = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public bi1(android.content.Context r11, defpackage.n27 r12) {
        /*
            Method dump skipped, instruction units count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi1.<init>(android.content.Context, n27):void");
    }

    public static void a(Integer num) {
        synchronized (s) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray sparseArray = t;
                int iIntValue = ((Integer) sparseArray.get(num.intValue())).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        SparseArray sparseArray = t;
        if (sparseArray.size() == 0) {
            s9f.b = 3;
            return;
        }
        if (sparseArray.get(3) != null) {
            s9f.b = 3;
            return;
        }
        if (sparseArray.get(4) != null) {
            s9f.b = 4;
        } else if (sparseArray.get(5) != null) {
            s9f.b = 5;
        } else if (sparseArray.get(6) != null) {
            s9f.b = 6;
        }
    }
}
