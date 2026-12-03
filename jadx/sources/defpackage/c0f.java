package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c0f extends j0f {
    public final String a;

    public c0f(String str) {
        this.a = str;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        j0f j0fVar = (j0f) obj;
        int iZza = j0fVar.zza();
        int iC = j0f.c((byte) 96);
        if (iC != iZza) {
            return iC - j0fVar.zza();
        }
        String str = ((c0f) j0fVar).a;
        int length = str.length();
        String str2 = this.a;
        if (str2.length() == length) {
            return str2.compareTo(str);
        }
        return str2.length() - str.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c0f.class == obj.getClass()) {
            return this.a.equals(((c0f) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(j0f.c((byte) 96)), this.a});
    }

    public final String toString() {
        return ch0.l(new StringBuilder("\""), this.a, "\"");
    }

    @Override // defpackage.j0f
    public final int zza() {
        return j0f.c((byte) 96);
    }
}
