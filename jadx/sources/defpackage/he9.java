package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class he9 implements lva {
    public static final i30 a = new i30("Once we’re friends, our Pickles can talk too.", "친구가 되면 서로의 피클과도 이야기할 수 있어요.", "友だちになると、お互いのピクルとも話せます。", "Arkadaş olursak Pickle’larımız da konuşabilir.", "成為朋友後，我們的Pickle也能互相聊天。");

    public static final void a(m48 m48Var, qi1 qi1Var, f11 f11Var, float f, b3b b3bVar, g2c g2cVar, qc4 qc4Var) {
        qi1Var.i();
        ArrayList arrayList = m48Var.h;
        if (arrayList.size() <= 1 || (f11Var instanceof rgb)) {
            b(m48Var, qi1Var, f11Var, f, b3bVar, g2cVar, qc4Var);
        } else {
            if (!(f11Var instanceof s2b)) {
                x21.d();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i = 0; i < size; i++) {
                pr8 pr8Var = (pr8) arrayList.get(i);
                fB += pr8Var.a.b();
                fMax = Math.max(fMax, pr8Var.a.d());
            }
            Shader shaderB = ((s2b) f11Var).b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                fo foVar = ((pr8) arrayList.get(i2)).a;
                foVar.g(qi1Var, new g11(shaderB), f, b3bVar, g2cVar, qc4Var);
                qi1Var.n(0.0f, foVar.b());
                matrix.setTranslate(0.0f, -foVar.b());
                shaderB.setLocalMatrix(matrix);
            }
        }
        qi1Var.o();
    }

    public static final void b(m48 m48Var, qi1 qi1Var, f11 f11Var, float f, b3b b3bVar, g2c g2cVar, qc4 qc4Var) {
        ArrayList arrayList = m48Var.h;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            pr8 pr8Var = (pr8) arrayList.get(i);
            pr8Var.a.g(qi1Var, f11Var, f, b3bVar, g2cVar, qc4Var);
            qi1Var.n(0.0f, pr8Var.a.b());
        }
    }

    public static p56 c(Object obj) {
        return obj == null ? p56.b : new p56(obj);
    }

    public static final Object d(j27 j27Var, h27 h27Var, bb5 bb5Var, utb utbVar) {
        Object objD;
        if (h27Var != h27.b) {
            return (((c37) j27Var).d != h27.a && (objD = qkf.d(new er5(j27Var, h27Var, bb5Var, null, 20), utbVar)) == zh3.a) ? objD : iic.a;
        }
        oq3.n("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        return null;
    }
}
