package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fra {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public fra f;
    public fra g;

    public fra(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final fra a() {
        fra fraVar = this.f;
        if (fraVar == this) {
            fraVar = null;
        }
        fra fraVar2 = this.g;
        fraVar2.getClass();
        fraVar2.f = this.f;
        fra fraVar3 = this.f;
        fraVar3.getClass();
        fraVar3.g = this.g;
        this.f = null;
        this.g = null;
        return fraVar;
    }

    public final void b(fra fraVar) {
        fraVar.getClass();
        fraVar.g = this;
        fraVar.f = this.f;
        fra fraVar2 = this.f;
        fraVar2.getClass();
        fraVar2.g = fraVar;
        this.f = fraVar;
    }

    public final fra c() {
        this.d = true;
        return new fra(this.a, this.b, this.c, true, false);
    }

    public final void d(fra fraVar, int i) {
        fraVar.getClass();
        byte[] bArr = fraVar.a;
        if (!fraVar.e) {
            oq3.j("only owner can write");
            return;
        }
        int i2 = fraVar.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (fraVar.d) {
                g8a.b();
                return;
            }
            int i4 = fraVar.b;
            if (i3 - i4 > 8192) {
                g8a.b();
                return;
            }
            x40.k(0, i4, i2, bArr, bArr);
            i2 = fraVar.c - fraVar.b;
            fraVar.c = i2;
            fraVar.b = 0;
        }
        int i5 = this.b;
        x40.k(i2, i5, i5 + i, this.a, bArr);
        fraVar.c += i;
        this.b += i;
    }

    public fra() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
