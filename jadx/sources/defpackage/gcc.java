package defpackage;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gcc {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final long e;
    public final long f;

    public gcc(String str, String str2, String str3, boolean z, long j) {
        long time = new Date().getTime();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = j;
        this.f = time;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gcc)) {
            return false;
        }
        gcc gccVar = (gcc) obj;
        return this.a.equals(gccVar.a) && this.b.equals(gccVar.b) && this.c.equals(gccVar.c) && this.d == gccVar.d && this.e == gccVar.e && this.f == gccVar.f;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "TranscriptionSegment(id=" + this.a + ", text=" + this.b + ", language=" + this.c + ", final=" + this.d + ", firstReceivedTime=" + this.e + ", lastReceivedTime=" + this.f + ')';
    }
}
