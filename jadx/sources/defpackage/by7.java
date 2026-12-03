package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class by7 {
    public final b85 a;
    public final zr2 b;
    public final HashMap c;

    public by7(Context context, zr2 zr2Var) {
        b85 b85Var = new b85(context, 26);
        this.c = new HashMap();
        this.a = b85Var;
        this.b = zr2Var;
    }

    public final synchronized sdc a(String str) {
        if (this.c.containsKey(str)) {
            return (sdc) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryZ = this.a.z(str);
        if (cctBackendFactoryZ == null) {
            return null;
        }
        zr2 zr2Var = this.b;
        sdc sdcVarCreate = cctBackendFactoryZ.create(new bi0((Context) zr2Var.b, (mt2) zr2Var.c, (mt2) zr2Var.d, str));
        this.c.put(str, sdcVarCreate);
        return sdcVarCreate;
    }
}
