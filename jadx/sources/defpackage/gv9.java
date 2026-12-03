package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gv9 implements Serializable {
    public final Object a;

    public /* synthetic */ gv9(Object obj) {
        this.a = obj;
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof ev9) {
            return ((ev9) obj).a;
        }
        return null;
    }

    public static int b(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gv9) {
            return rg6.d(this.a, ((gv9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return b(this.a);
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof ev9) {
            return ((ev9) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
