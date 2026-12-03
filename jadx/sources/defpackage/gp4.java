package defpackage;

import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gp4 {
    public static final gp4 b = new gp4(new qff());
    public static final gp4 c = new gp4(new gj4(25));
    public static final gp4 d = new gp4(new i08());
    public static final gp4 e = new gp4(new mm5());
    public static final gp4 f;
    public static final gp4 g;
    public final fp4 a;

    static {
        new gp4(new mnf(24));
        f = new gp4(new pt2(25));
        g = new gp4(new tsf(24));
    }

    public gp4(tp4 tp4Var) {
        if (n8c.a()) {
            this.a = new yn7(tp4Var, 26);
        } else if ("The Android Project".equals(System.getProperty("java.vendor"))) {
            this.a = new uf5(tp4Var);
        } else {
            this.a = new pm7(tp4Var);
        }
    }

    public static ArrayList a(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }
}
