package defpackage;

import android.os.Build;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ed0 {
    public static final ed0 d;
    public final int a;
    public final int b;
    public final i66 c;

    static {
        ed0 ed0Var;
        if (Build.VERSION.SDK_INT >= 33) {
            h66 h66Var = new h66(4);
            for (int i = 1; i <= 10; i++) {
                h66Var.b(Integer.valueOf(mmc.n(i)));
            }
            ed0Var = new ed0(2, h66Var.i());
        } else {
            ed0Var = new ed0(2, 10);
        }
        d = ed0Var;
    }

    public ed0(int i, Set set) {
        this.a = i;
        i66 i66VarP = i66.p(set);
        this.c = i66VarP;
        oic it = i66VarP.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.b = iMax;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ed0)) {
            return false;
        }
        ed0 ed0Var = (ed0) obj;
        return this.a == ed0Var.a && this.b == ed0Var.b && Objects.equals(this.c, ed0Var.c);
    }

    public final int hashCode() {
        int i = ((this.a * 31) + this.b) * 31;
        i66 i66Var = this.c;
        return i + (i66Var == null ? 0 : i66Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + this.c + "]";
    }

    public ed0(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
