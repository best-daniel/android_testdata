package defpackage;

import androidx.media3.common.b;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class if0 {
    public final b a;
    public final w56 b;
    public final b8c c;
    public final mu7 d;

    public if0(hxa hxaVar) {
        this.a = (b) hxaVar.b;
        this.b = (w56) hxaVar.c;
        this.c = (b8c) hxaVar.d;
        this.d = (mu7) hxaVar.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof if0)) {
            return false;
        }
        if0 if0Var = (if0) obj;
        return this.a.equals(if0Var.a) && Objects.equals(this.b, if0Var.b) && this.c.equals(if0Var.c) && Objects.equals(this.d, if0Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 961;
        w56 w56Var = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (w56Var == null ? 0 : w56Var.hashCode())) * 31)) * 31;
        mu7 mu7Var = this.d;
        return iHashCode2 + (mu7Var != null ? mu7Var.hashCode() : 0);
    }
}
