package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d4d extends w4a implements hn4 {
    public final v3d c;
    public final int d;
    public final byte[] e;
    public final byte[] f;

    /* JADX WARN: Illegal instructions before constructor call */
    public d4d(pvc pvcVar) {
        v3d v3dVar = (v3d) pvcVar.d;
        h4d h4dVar = v3dVar.b;
        super(false, h4dVar.e);
        this.c = v3dVar;
        zn4 zn4VarB = zn4.b(h4dVar.f, v3dVar.a, (byte[]) pvcVar.e, (byte[]) pvcVar.b, (byte[]) pvcVar.c);
        this.d = zn4VarB.a;
        this.e = zn4VarB.b;
        this.f = zn4VarB.c;
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        return zn4.a(this.d, this.e, this.f);
    }
}
