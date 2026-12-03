package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hl9 {
    public final dy2 a;
    public final dy2 b;
    public final pif c;
    public final pif d;
    public final pif e;
    public final dy2 f;
    public final Double g;

    public hl9(iz2 iz2Var) {
        LinkedHashMap linkedHashMap = iz2Var.b;
        dy2 dy2VarC = ((r03) jq7.e("center_color", linkedHashMap)).c();
        dy2VarC.getClass();
        this.a = dy2VarC;
        dy2 dy2VarC2 = ((r03) jq7.e("fill_color", linkedHashMap)).c();
        dy2VarC2.getClass();
        this.b = dy2VarC2;
        r03 r03Var = (r03) linkedHashMap.get("latitude");
        this.c = r03Var != null ? r03Var.e() : null;
        r03 r03Var2 = (r03) linkedHashMap.get("longitude");
        this.d = r03Var2 != null ? r03Var2.e() : null;
        pif pifVarE = ((r03) jq7.e("radius_m", linkedHashMap)).e();
        pifVarE.getClass();
        this.e = pifVarE;
        dy2 dy2VarC3 = ((r03) jq7.e("stroke_color", linkedHashMap)).c();
        dy2VarC3.getClass();
        this.f = dy2VarC3;
        r03 r03Var3 = (r03) linkedHashMap.get("stroke_width");
        this.g = r03Var3 != null ? r03Var3.h() : null;
    }
}
