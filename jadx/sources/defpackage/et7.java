package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class et7 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public et7(String str, boolean z, boolean z2) {
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == et7.class) {
            et7 et7Var = (et7) obj;
            if (TextUtils.equals(this.a, et7Var.a) && this.b == et7Var.b && this.c == et7Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((ksb.h(31, 31, this.a) + (this.b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
