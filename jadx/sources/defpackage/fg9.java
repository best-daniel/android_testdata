package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fg9 {
    public final /* synthetic */ int a;

    public /* synthetic */ fg9(int i) {
        this.a = i;
    }

    public static jm7 a(hm7 hm7Var, x xVar) {
        try {
            q0 q0VarS = q0.s(xVar.y());
            if (!(q0VarS instanceof t0)) {
                return new jm7(hm7Var, n0.v(q0VarS).a);
            }
            t0 t0VarX = t0.x(q0VarS);
            return new jm7(hm7Var, n0.v(t0VarX.y(0)).a, n0.v(t0VarX.y(1)).a);
        } catch (Exception unused) {
            return new jm7(hm7Var, xVar.y());
        }
    }

    public static void b(byte[] bArr) {
        for (int i = 0; i < bArr.length / 2; i++) {
            byte b = bArr[i];
            bArr[i] = bArr[(bArr.length - 1) - i];
            bArr[(bArr.length - 1) - i] = b;
        }
    }
}
