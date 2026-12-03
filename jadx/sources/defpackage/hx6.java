package defpackage;

import androidx.compose.ui.Modifier;
import java.util.HashMap;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hx6 {
    public HashMap a = new HashMap();
    public HashMap b = new HashMap();

    public final gx6 a(String str, iz2 iz2Var, b bVar, int i, int i2, boolean z, nr4 nr4Var, Modifier modifier, ma5 ma5Var) {
        gx6 gx6Var = (gx6) this.a.get(str);
        if (gx6Var == null || gx6Var.c != iz2Var || gx6Var.d != bVar || gx6Var.e != i || gx6Var.f != i2 || gx6Var.g != z || gx6Var.h != nr4Var || !gx6Var.i.equals(modifier)) {
            gx6Var = null;
        }
        if (gx6Var == null) {
            gx6Var = (gx6) ma5Var.invoke();
        }
        this.b.put(str, gx6Var);
        return gx6Var;
    }
}
