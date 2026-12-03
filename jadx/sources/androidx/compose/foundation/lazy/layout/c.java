package androidx.compose.foundation.lazy.layout;

import defpackage.c68;
import defpackage.d78;
import defpackage.eg6;
import defpackage.jn;
import defpackage.ns3;
import defpackage.px3;
import defpackage.r86;
import defpackage.sa6;
import defpackage.yg8;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final c68 a;
    public final Object[] b;
    public final int c;

    /* JADX WARN: Code duplicated, block: B:31:0x00cb  */
    public c(sa6 sa6Var, b bVar) {
        Object defaultLazyKey;
        jn jnVarB = bVar.b();
        int i = sa6Var.a;
        if (i < 0) {
            r86.c("negative nearestRange.first");
        }
        int iMin = Math.min(sa6Var.b, jnVarB.b - 1);
        if (iMin < i) {
            c68 c68Var = yg8.a;
            c68Var.getClass();
            this.a = c68Var;
            this.b = new Object[0];
            this.c = 0;
            return;
        }
        int i2 = (iMin - i) + 1;
        this.b = new Object[i2];
        this.c = i;
        c68 c68Var2 = new c68(i2);
        d78 d78Var = (d78) jnVarB.c;
        if (i < 0 || i >= jnVarB.b) {
            StringBuilder sbM = px3.m(i, "Index ", ", size ");
            sbM.append(jnVarB.b);
            r86.e(sbM.toString());
        }
        if (iMin < 0 || iMin >= jnVarB.b) {
            StringBuilder sbM2 = px3.m(iMin, "Index ", ", size ");
            sbM2.append(jnVarB.b);
            r86.e(sbM2.toString());
        }
        if (iMin < i) {
            r86.a("toIndex (" + iMin + ") should be not smaller than fromIndex (" + i + ')');
        }
        int iA = ns3.a(i, d78Var);
        int i3 = ((eg6) d78Var.a[iA]).a;
        while (i3 <= iMin) {
            eg6 eg6Var = (eg6) d78Var.a[iA];
            Function1 key = eg6Var.c.getKey();
            int i4 = eg6Var.a;
            int iMax = Math.max(i, i4);
            int iMin2 = Math.min(iMin, (eg6Var.b + i4) - 1);
            if (iMax <= iMin2) {
                while (true) {
                    if (key != null) {
                        defaultLazyKey = key.invoke(Integer.valueOf(iMax - i4));
                        defaultLazyKey = defaultLazyKey == null ? new DefaultLazyKey(iMax) : defaultLazyKey;
                    }
                    c68Var2.h(iMax, defaultLazyKey);
                    this.b[iMax - this.c] = defaultLazyKey;
                    iMax = iMax != iMin2 ? iMax + 1 : iMax;
                }
            }
            i3 += eg6Var.b;
            iA++;
        }
        this.a = c68Var2;
    }

    public final int a(Object obj) {
        c68 c68Var = this.a;
        int iD = c68Var.d(obj);
        if (iD >= 0) {
            return c68Var.c[iD];
        }
        return -1;
    }

    public final Object b(int i) {
        int i2 = i - this.c;
        if (i2 < 0) {
            return null;
        }
        Object[] objArr = this.b;
        if (i2 < objArr.length) {
            return objArr[i2];
        }
        return null;
    }
}
