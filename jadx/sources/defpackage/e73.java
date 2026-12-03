package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e73 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public e73(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e73)) {
            return false;
        }
        e73 e73Var = (e73) obj;
        return this.a == e73Var.a && this.b == e73Var.b && this.c == e73Var.c && this.d == e73Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ksb.i(ksb.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "FirstReplyInputs(replied=" + this.a + ", typingVisible=" + this.b + ", announcedRowsPending=" + this.c + ", firstMeeting=" + this.d + ")";
    }
}
