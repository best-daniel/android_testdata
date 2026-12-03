package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gb4 {
    public final double a;
    public final ay2 b;
    public final gz2 c;
    public final double d;
    public final String e;
    public final gz2 f;

    public gb4(iz2 iz2Var) {
        LinkedHashMap linkedHashMap = iz2Var.b;
        this.a = hh3.b((r03) jq7.e("dismiss_threshold", linkedHashMap));
        r03 r03Var = (r03) linkedHashMap.get("enabled");
        this.b = r03Var != null ? r03Var.d() : null;
        r03 r03Var2 = (r03) linkedHashMap.get("exit");
        this.c = r03Var2 != null ? r03Var2.f() : null;
        this.d = hh3.b((r03) jq7.e("min_distance", linkedHashMap));
        r03 r03Var3 = (r03) linkedHashMap.get("offset_local");
        this.e = r03Var3 != null ? r03Var3.j() : null;
        gz2 gz2VarF = ((r03) jq7.e("snapback", linkedHashMap)).f();
        gz2VarF.getClass();
        this.f = gz2VarF;
    }
}
