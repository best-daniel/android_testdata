package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g4a extends pk7 {
    public g4a() {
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
        reset();
        return 48;
    }

    @Override // defpackage.hv7
    public final hv7 b() {
        g4a g4aVar = new g4a(this);
        njf.f(g4aVar);
        tk3.a();
        return g4aVar;
    }

    @Override // defpackage.hv7
    public final void d(hv7 hv7Var) {
        m((g4a) hv7Var);
    }

    @Override // defpackage.z64
    public final int f() {
        return 48;
    }

    @Override // defpackage.z64
    public final String getAlgorithmName() {
        return "SHA-384";
    }

    @Override // defpackage.pk7, defpackage.z64
    public final void reset() {
        super.reset();
        this.f = -3766243637369397544L;
        this.g = 7105036623409894663L;
        this.h = -7973340178411365097L;
        this.i = 1526699215303891257L;
        this.j = 7436329637833083697L;
        this.k = -8163818279084223215L;
        this.l = -2662702644619276377L;
        this.m = 5167115440072839076L;
    }
}
