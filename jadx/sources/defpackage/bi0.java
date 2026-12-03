package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bi0 extends pi3 {
    public final Context a;
    public final mt2 b;
    public final mt2 c;
    public final String d;

    public bi0(Context context, mt2 mt2Var, mt2 mt2Var2, String str) {
        if (context == null) {
            s16.u("Null applicationContext");
            throw null;
        }
        this.a = context;
        if (mt2Var == null) {
            s16.u("Null wallClock");
            throw null;
        }
        this.b = mt2Var;
        if (mt2Var2 == null) {
            s16.u("Null monotonicClock");
            throw null;
        }
        this.c = mt2Var2;
        if (str != null) {
            this.d = str;
        } else {
            s16.u("Null backendName");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pi3) {
            bi0 bi0Var = (bi0) ((pi3) obj);
            if (this.a.equals(bi0Var.a) && this.b.equals(bi0Var.b) && this.c.equals(bi0Var.c) && this.d.equals(bi0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreationContext{applicationContext=");
        sb.append(this.a);
        sb.append(", wallClock=");
        sb.append(this.b);
        sb.append(", monotonicClock=");
        sb.append(this.c);
        sb.append(", backendName=");
        return ch0.l(sb, this.d, "}");
    }
}
