package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dga implements ega {
    public final String b;
    public final String c;
    public final String d;

    public dga(String str, String str2, String str3) {
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dga)) {
            return false;
        }
        dga dgaVar = (dga) obj;
        return this.b.equals(dgaVar.b) && this.c.equals(dgaVar.c) && this.d.equals(dgaVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ksb.h(this.b.hashCode() * 31, 31, this.c);
    }

    public final String toString() {
        return ch0.l(ch0.o("Widget(path=", this.b, ", title=", this.c, ", origin="), this.d, ")");
    }
}
