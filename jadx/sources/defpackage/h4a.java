package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h4a extends pq6 implements hv7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4a(int i) {
        super(i);
        if (i == 224 || i == 256 || i == 384 || i == 512) {
        } else {
            oq3.n(qq6.f(i, "'bitLength' ", " not supported for SHA-3"));
            throw null;
        }
    }

    @Override // defpackage.z64
    public final int a(byte[] bArr, int i) {
        i(2, 2);
        m(this.f, i, bArr);
        reset();
        return f();
    }

    @Override // defpackage.hv7
    public final hv7 b() {
        return new h4a(this);
    }

    @Override // defpackage.hv7
    public final void d(hv7 hv7Var) {
        j((h4a) hv7Var);
    }

    @Override // defpackage.z64
    public final String getAlgorithmName() {
        return "SHA3-" + this.f;
    }
}
