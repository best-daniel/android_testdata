package defpackage;

import java.util.Map;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gb9 {
    public static hb9 a(jp6 jp6Var) {
        Map mapD;
        jp6 jp6Var2;
        String strE;
        jp6 jp6Var3;
        String strE2;
        jp6 jp6Var4;
        String strE3;
        jp6 jp6Var5;
        String strE4;
        if (jp6Var == null || (mapD = jp6Var.d()) == null || (jp6Var2 = (jp6) mapD.get("kind")) == null || (strE = jp6Var2.e()) == null || (jp6Var3 = (jp6) mapD.get("label")) == null || (strE2 = jp6Var3.e()) == null || (jp6Var4 = (jp6) mapD.get("value")) == null || (strE3 = jp6Var4.e()) == null || (jp6Var5 = (jp6) mapD.get("url")) == null || (strE4 = jp6Var5.e()) == null) {
            return null;
        }
        return new hb9(strE, strE2, strE3, strE4);
    }

    public final KSerializer serializer() {
        return fb9.a;
    }
}
