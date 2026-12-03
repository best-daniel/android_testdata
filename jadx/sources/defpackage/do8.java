package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class do8 {
    public final boolean a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final co8 f;
    public final c90 g = xud.b(false);

    public do8(boolean z, long j, long j2, long j3, long j4, co8 co8Var) {
        this.a = z;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = co8Var;
    }

    public final void a(Object obj, long j) {
        if (this.g.a()) {
            this.f.b(obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Output ");
        sb.append(this.d);
        sb.append(" at ");
        sb.append((Object) p95.a(this.b));
        sb.append(" for ");
        lb8.h(ksb.n(j, " was completed multiple times!", sb));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof do8) {
            do8 do8Var = (do8) obj;
            if (this.a == do8Var.a && this.b == do8Var.b && this.c == do8Var.c && this.d == do8Var.d && this.e == do8Var.e && this.f.equals(do8Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + hh3.e(hh3.e(hh3.e(hh3.e(Boolean.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31);
    }

    public final String toString() {
        return "StartedOutput(isOutOfOrder=" + this.a + ", cameraFrameNumber=" + ((Object) p95.a(this.b)) + ", cameraTimestamp=" + ((Object) ("CameraTimestamp(value=" + this.c + ')')) + ", cameraOutputSequence=" + this.d + ", cameraOutputNumber=" + this.e + ", outputListener=" + this.f + ')';
    }
}
