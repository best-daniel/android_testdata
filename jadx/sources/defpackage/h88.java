package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h88 extends l {
    public final byte[] c;

    public h88(g88 g88Var, byte[] bArr) {
        super((Object) g88Var, true);
        if (bArr.length == g88Var.b) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'sk' has invalid length");
            throw null;
        }
    }
}
