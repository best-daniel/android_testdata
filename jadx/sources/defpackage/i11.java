package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i11 {
    public final jy2 a;
    public final pif b;
    public final c13 c;
    public final String d;

    public i11(iz2 iz2Var) {
        LinkedHashMap linkedHashMap = iz2Var.b;
        r03 r03Var = (r03) jq7.e("day_counts", linkedHashMap);
        r03Var.getClass();
        xz2 xz2Var = r03Var instanceof xz2 ? (xz2) r03Var : null;
        jy2 jy2Var = xz2Var != null ? xz2Var.a : null;
        jy2Var.getClass();
        this.a = jy2Var;
        r03 r03Var2 = (r03) linkedHashMap.get("horizontal_inset");
        this.b = r03Var2 != null ? r03Var2.e() : null;
        c13 c13VarK = ((r03) jq7.e("value", linkedHashMap)).k();
        c13VarK.getClass();
        this.c = c13VarK;
        String strJ = ((r03) jq7.e("value_local", linkedHashMap)).j();
        strJ.getClass();
        this.d = strJ;
    }
}
