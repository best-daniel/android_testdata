package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f42 implements i42 {
    public final y32 a;
    public final Bitmap b;

    public f42(y32 y32Var, Bitmap bitmap) {
        y32Var.getClass();
        this.a = y32Var;
        this.b = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f42)) {
            return false;
        }
        f42 f42Var = (f42) obj;
        return rg6.d(this.a, f42Var.a) && rg6.d(this.b, f42Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Bitmap bitmap = this.b;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public final String toString() {
        return "Loaded(preview=" + this.a + ", image=" + this.b + ")";
    }
}
