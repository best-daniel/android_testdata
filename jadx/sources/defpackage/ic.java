package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ic {
    public final int a;
    public final Uri[] b;
    public final xt7[] c;
    public final int[] d;
    public final long[] e;
    public final String[] f;
    public final jc[] g;

    static {
        hh3.t(0, 1, 2, 3, 4);
        hh3.t(5, 6, 7, 8, 9);
        mmc.C(10);
        mmc.C(11);
    }

    public ic(int i, int[] iArr, xt7[] xt7VarArr, long[] jArr, String[] strArr, jc[] jcVarArr) {
        Uri uri;
        int i2 = 0;
        crf.f(iArr.length == xt7VarArr.length);
        crf.f(iArr.length == jcVarArr.length);
        this.a = i;
        this.d = iArr;
        this.c = xt7VarArr;
        this.e = jArr;
        this.b = new Uri[xt7VarArr.length];
        while (true) {
            Uri[] uriArr = this.b;
            if (i2 >= uriArr.length) {
                this.f = strArr;
                this.g = jcVarArr;
                return;
            }
            xt7 xt7Var = xt7VarArr[i2];
            if (xt7Var == null) {
                uri = null;
            } else {
                ut7 ut7Var = xt7Var.b;
                ut7Var.getClass();
                uri = ut7Var.a;
            }
            uriArr[i2] = uri;
            i2++;
        }
    }

    public final int a(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.d;
            if (i3 >= iArr.length || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ic.class != obj.getClass()) {
            return false;
        }
        ic icVar = (ic) obj;
        return this.a == icVar.a && Arrays.equals(this.c, icVar.c) && Arrays.equals(this.d, icVar.d) && Arrays.equals(this.e, icVar.e) && Arrays.equals(this.f, icVar.f) && Arrays.equals(this.g, icVar.g);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.g) + ((((Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((Arrays.hashCode(this.c) + (((this.a * 31) - 1) * 961)) * 31)) * 31)) * 29791) + Arrays.hashCode(this.f)) * 31)) * 31;
    }
}
