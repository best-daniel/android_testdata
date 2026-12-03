package defpackage;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class id8 implements xx4 {
    public final xub a;
    public final xub b;
    public final zw9 c;

    public id8(gd8 gd8Var) {
        gd8 gd8Var2 = new gd8(0);
        hd8 hd8Var = hd8.a;
        this.a = new xub(gd8Var);
        this.b = tob.d(gd8Var2);
        zw9 zw9Var = new zw9(13, false);
        zw9Var.b = hd8Var;
        zw9Var.c = ike.z1;
        this.c = zw9Var;
    }

    @Override // defpackage.xx4
    public final yx4 a(Object obj, vm8 vm8Var, im9 im9Var) {
        sjc sjcVar = (sjc) obj;
        if (!rg6.d(sjcVar.c, "http") && !rg6.d(sjcVar.c, "https")) {
            return null;
        }
        String str = sjcVar.a;
        xub xubVar = this.a;
        xub xubVar2 = new xub(new nd6(im9Var, 10));
        xub xubVar3 = this.b;
        zw9 zw9Var = this.c;
        Context context = vm8Var.a;
        Object obj2 = zw9Var.c;
        ike ikeVar = ike.z1;
        if (obj2 == ikeVar) {
            synchronized (zw9Var) {
                obj2 = zw9Var.c;
                if (obj2 == ikeVar) {
                    Function1 function1 = (Function1) zw9Var.b;
                    function1.getClass();
                    Object objInvoke = function1.invoke(context);
                    zw9Var.c = objInvoke;
                    zw9Var.b = null;
                    obj2 = objInvoke;
                }
            }
        }
        return new nd8(str, vm8Var, xubVar, xubVar2, xubVar3, (zb3) obj2);
    }
}
