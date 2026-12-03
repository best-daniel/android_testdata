package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c80 {
    public static final c80 a = new c80();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(im9 im9Var, t46 t46Var, kf3 kf3Var) {
        b80 b80Var;
        if (kf3Var instanceof b80) {
            b80Var = (b80) kf3Var;
            int i = b80Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                b80Var.d = i - Integer.MIN_VALUE;
            } else {
                b80Var = new b80(this, kf3Var);
            }
        } else {
            b80Var = new b80(this, kf3Var);
        }
        Object objB = b80Var.b;
        int i2 = b80Var.d;
        if (i2 == 0) {
            mwc.g(objB);
            b80Var.a = t46Var;
            b80Var.d = 1;
            objB = im9Var.b(t46Var, b80Var);
            Object obj = zh3.a;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t46Var = b80Var.a;
            mwc.g(objB);
        }
        a56 a56Var = (a56) objB;
        if (a56Var instanceof vrb) {
            vrb vrbVar = (vrb) a56Var;
            return new x70(bte.a(vrbVar.a, t46Var.a), vrbVar);
        }
        if (!(a56Var instanceof vq4)) {
            x21.d();
            return null;
        }
        vq4 vq4Var = (vq4) a56Var;
        e26 e26Var = vq4Var.a;
        return new v70(e26Var != null ? bte.a(e26Var, t46Var.a) : null, vq4Var);
    }
}
