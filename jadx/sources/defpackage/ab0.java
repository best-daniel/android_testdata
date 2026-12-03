package defpackage;

import android.graphics.Bitmap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ab0 {
    public final UUID a;
    public final bb0 b;
    public final String c;
    public final Bitmap d;
    public final bc0 e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Integer i;
    public final boolean j;
    public final Double k;
    public final boolean l;

    public /* synthetic */ ab0(UUID uuid, bb0 bb0Var, String str, Bitmap bitmap, bc0 bc0Var, String str2, Integer num, Integer num2, Double d, boolean z, int i) {
        this(uuid, bb0Var, str, bitmap, bc0Var, null, str2, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : num2, false, (i & 1024) != 0 ? null : d, (i & 2048) != 0 ? false : z);
    }

    public static ab0 a(ab0 ab0Var, bc0 bc0Var, String str, Integer num, Integer num2, boolean z, int i) {
        UUID uuid = ab0Var.a;
        bb0 bb0Var = ab0Var.b;
        String str2 = ab0Var.c;
        Bitmap bitmap = ab0Var.d;
        if ((i & 16) != 0) {
            bc0Var = ab0Var.e;
        }
        bc0 bc0Var2 = bc0Var;
        String str3 = (i & 32) != 0 ? ab0Var.f : str;
        String str4 = ab0Var.g;
        Integer num3 = (i & 128) != 0 ? ab0Var.h : num;
        Integer num4 = (i & 256) != 0 ? ab0Var.i : num2;
        boolean z2 = (i & 512) != 0 ? ab0Var.j : z;
        Double d = ab0Var.k;
        boolean z3 = ab0Var.l;
        uuid.getClass();
        bb0Var.getClass();
        str2.getClass();
        bc0Var2.getClass();
        str4.getClass();
        return new ab0(uuid, bb0Var, str2, bitmap, bc0Var2, str3, str4, num3, num4, z2, d, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab0)) {
            return false;
        }
        ab0 ab0Var = (ab0) obj;
        return rg6.d(this.a, ab0Var.a) && this.b == ab0Var.b && rg6.d(this.c, ab0Var.c) && rg6.d(this.d, ab0Var.d) && this.e == ab0Var.e && rg6.d(this.f, ab0Var.f) && rg6.d(this.g, ab0Var.g) && rg6.d(this.h, ab0Var.h) && rg6.d(this.i, ab0Var.i) && this.j == ab0Var.j && rg6.d(this.k, ab0Var.k) && this.l == ab0Var.l;
    }

    public final int hashCode() {
        int iH = ksb.h((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        Bitmap bitmap = this.d;
        int iHashCode = (this.e.hashCode() + ((iH + (bitmap == null ? 0 : bitmap.hashCode())) * 31)) * 31;
        String str = this.f;
        int iH2 = ksb.h((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.g);
        Integer num = this.h;
        int iHashCode2 = (iH2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.i;
        int i = ksb.i((iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.j);
        Double d = this.k;
        return Boolean.hashCode(this.l) + ((i + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "AttachmentItem(id=" + this.a + ", kind=" + this.b + ", fileName=" + this.c + ", previewImage=" + this.d + ", status=" + this.e + ", ref=" + this.f + ", uploadId=" + this.g + ", pixelWidth=" + this.h + ", pixelHeight=" + this.i + ", animated=" + this.j + ", durationSeconds=" + this.k + ", pasted=" + this.l + ")";
    }

    public ab0(UUID uuid, bb0 bb0Var, String str, Bitmap bitmap, bc0 bc0Var, String str2, String str3, Integer num, Integer num2, boolean z, Double d, boolean z2) {
        this.a = uuid;
        this.b = bb0Var;
        this.c = str;
        this.d = bitmap;
        this.e = bc0Var;
        this.f = str2;
        this.g = str3;
        this.h = num;
        this.i = num2;
        this.j = z;
        this.k = d;
        this.l = z2;
    }
}
