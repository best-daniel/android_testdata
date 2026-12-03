package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ct3 {
    public static final m14 a;

    static {
        String property;
        yk5 yk5Var;
        m14 m14Var;
        int i = nxb.a;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null ? Boolean.parseBoolean(property) : false) {
            fv3 fv3Var = q84.a;
            yk5Var = in7.a;
            yk5 yk5Var2 = yk5Var.f;
            if (yk5Var == null) {
                m14Var = yk5Var;
                m14Var = bt3.y1;
            }
        } else {
            m14Var = bt3.y1;
        }
        m14Var = yk5Var;
        a = m14Var;
    }
}
