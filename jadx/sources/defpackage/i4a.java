package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i4a extends pk7 {
    public i4a() {
        njf.f(this);
        tk3.a();
        reset();
    }

    @Override // defpackage.z64
    public final int a(byte[] bArr, int i) {
        n();
        eof.h(this.f, i, bArr);
        eof.h(this.g, i + 8, bArr);
        eof.h(this.h, i + 16, bArr);
        eof.h(this.i, i + 24, bArr);
        eof.h(this.j, i + 32, bArr);
        eof.h(this.k, i + 40, bArr);
        eof.h(this.l, i + 48, bArr);
        eof.h(this.m, i + 56, bArr);
        reset();
        return 64;
    }

    @Override // defpackage.hv7
    public final hv7 b() {
        i4a i4aVar = new i4a(this);
        njf.f(i4aVar);
        tk3.a();
        return i4aVar;
    }

    @Override // defpackage.hv7
    public final void d(hv7 hv7Var) {
        m((i4a) hv7Var);
    }

    @Override // defpackage.z64
    public final int f() {
        return 64;
    }

    @Override // defpackage.z64
    public final String getAlgorithmName() {
        return "SHA-512";
    }

    @Override // defpackage.pk7, defpackage.z64
    public final void reset() {
        super.reset();
        this.f = 7640891576956012808L;
        this.g = -4942790177534073029L;
        this.h = 4354685564936845355L;
        this.i = -6534734903238641935L;
        this.j = 5840696475078001361L;
        this.k = -7276294671716946913L;
        this.l = 2270897969802886507L;
        this.m = 6620516959819538809L;
    }
}
