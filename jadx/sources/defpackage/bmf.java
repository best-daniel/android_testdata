package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bmf {
    public static final float a(rq3 rq3Var, float f) {
        o25 o25Var = rq3Var.a;
        iu iuVar = new iu(0.0f);
        int iB = iuVar.b();
        int i = 0;
        while (i < iB) {
            iuVar.e(i, o25Var.q(0.0f, i == 0 ? f : 0.0f));
            i++;
        }
        return iuVar.a;
    }

    public static boolean b(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final t08 c(r14 r14Var, int i) {
        t08 t08Var = ((t08) r14Var).a.f;
        if (t08Var == null || (t08Var.d & i) == 0) {
            return null;
        }
        while (t08Var != null) {
            int i2 = t08Var.c;
            if ((i2 & 2) != 0) {
                return null;
            }
            if ((i2 & i) != 0) {
                return t08Var;
            }
            t08Var = t08Var.f;
        }
        return null;
    }
}
