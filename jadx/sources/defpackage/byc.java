package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class byc {
    public final String a;
    public final c13 b;
    public final c13 c;
    public final String d;

    public byc(iz2 iz2Var) {
        LinkedHashMap linkedHashMap = iz2Var.b;
        r03 r03Var = (r03) linkedHashMap.get("error_local");
        this.a = r03Var != null ? r03Var.j() : null;
        c13 c13VarK = ((r03) jq7.e("origin", linkedHashMap)).k();
        c13VarK.getClass();
        this.b = c13VarK;
        c13 c13VarK2 = ((r03) jq7.e("path", linkedHashMap)).k();
        c13VarK2.getClass();
        this.c = c13VarK2;
        r03 r03Var2 = (r03) linkedHashMap.get("phase_local");
        this.d = r03Var2 != null ? r03Var2.j() : null;
    }
}
