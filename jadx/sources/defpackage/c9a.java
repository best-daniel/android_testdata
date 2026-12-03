package defpackage;

import androidx.compose.runtime.Composer;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c9a implements a9a {
    public static final z9a e = new z9a(new jc9(6), new pg9(9));
    public final Map a;
    public final q68 b;
    public e9a c;
    public final b9a d;

    public c9a(Map map) {
        this.a = map;
        long[] jArr = qaa.a;
        this.b = new q68();
        this.d = new b9a(this, 0);
    }

    @Override // defpackage.a9a
    public final void e(Object obj, bb5 bb5Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(533563200);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(bb5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(this) ? 256 : 128;
        }
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            qc5Var.h0(obj);
            Object objS = qc5Var.S();
            j48 j48Var = s43.a;
            if (objS == j48Var) {
                b9a b9aVar = this.d;
                if (!((Boolean) b9aVar.invoke(obj)).booleanValue()) {
                    g8a.k("Type of the key ", obj, " is not supported. On Android you can only use types which can be stored inside the Bundle.");
                    return;
                }
                Map map = (Map) this.a.get(obj);
                nf4 nf4Var = g9a.a;
                h9a h9aVar = new h9a(new f9a(map, b9aVar));
                qc5Var.o0(h9aVar);
                objS = h9aVar;
            }
            h9a h9aVar2 = (h9a) objS;
            jjf.b(new we9[]{g9a.a.a(h9aVar2), zf7.a.a(h9aVar2)}, bb5Var, qc5Var, (i2 & 112) | 8);
            boolean zI = qc5Var.i(this) | qc5Var.i(obj) | qc5Var.i(h9aVar2);
            Object objS2 = qc5Var.S();
            if (zI || objS2 == j48Var) {
                objS2 = new fc4(18, this, obj, h9aVar2);
                qc5Var.o0(objS2);
            }
            xze.c(iic.a, (Function1) objS2, qc5Var);
            if (qc5Var.y && qc5Var.G.i == qc5Var.z) {
                qc5Var.z = -1;
                qc5Var.y = false;
            }
            qc5Var.q(false);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new xg(this, obj, bb5Var, i, 25);
        }
    }

    @Override // defpackage.a9a
    public final void f(Object obj) {
        if (this.b.k(obj) == null) {
            this.a.remove(obj);
        }
    }
}
