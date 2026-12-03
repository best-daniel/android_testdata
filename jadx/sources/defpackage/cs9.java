package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cs9 {
    public final String a;
    public final double b;
    public final dy2 c;
    public final String d;
    public final pif e;
    public final String f;

    public cs9(iz2 iz2Var) {
        LinkedHashMap linkedHashMap = iz2Var.b;
        String strJ = ((r03) jq7.e("after_id_local", linkedHashMap)).j();
        strJ.getClass();
        this.a = strJ;
        this.b = hh3.b((r03) jq7.e("lifted_corner_radius", linkedHashMap));
        dy2 dy2VarC = ((r03) jq7.e("lifted_fill", linkedHashMap)).c();
        dy2VarC.getClass();
        this.c = dy2VarC;
        String strJ2 = ((r03) jq7.e("lifted_shadow", linkedHashMap)).j();
        strJ2.getClass();
        this.d = strJ2;
        r03 r03Var = (r03) linkedHashMap.get("locked_leading");
        this.e = r03Var != null ? r03Var.e() : null;
        String strJ3 = ((r03) jq7.e("moved_id_local", linkedHashMap)).j();
        strJ3.getClass();
        this.f = strJ3;
    }
}
