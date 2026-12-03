package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hze extends j0f {
    public final boolean a;

    public hze(boolean z) {
        this.a = z;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        j0f j0fVar = (j0f) obj;
        int iZza = j0fVar.zza();
        int iC = j0f.c((byte) -32);
        if (iC != iZza) {
            return iC - j0fVar.zza();
        }
        return (true != this.a ? 20 : 21) - (true != ((hze) j0fVar).a ? 20 : 21);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hze.class == obj.getClass() && this.a == ((hze) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(j0f.c((byte) -32)), Boolean.valueOf(this.a)});
    }

    public final String toString() {
        return Boolean.toString(this.a);
    }

    @Override // defpackage.j0f
    public final int zza() {
        return j0f.c((byte) -32);
    }
}
