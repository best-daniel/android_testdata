package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gl2 {
    public final String a;
    public final String b;
    public final String c;
    public final ay2 d;
    public final ay2 e;
    public final ay2 f;
    public final ay2 g;
    public final c13 h;
    public final ay2 i;
    public final ay2 j;
    public final ay2 k;
    public final c13 l;
    public final iz2 m;

    public gl2(iz2 iz2Var) {
        LinkedHashMap linkedHashMap = iz2Var.b;
        String strJ = ((r03) jq7.e("activity_kind_local", linkedHashMap)).j();
        strJ.getClass();
        this.a = strJ;
        String strJ2 = ((r03) jq7.e("activity_label_local", linkedHashMap)).j();
        strJ2.getClass();
        this.b = strJ2;
        String strJ3 = ((r03) jq7.e("calendar_local", linkedHashMap)).j();
        strJ3.getClass();
        this.c = strJ3;
        r03 r03Var = (r03) linkedHashMap.get("composer_disabled");
        this.d = r03Var != null ? r03Var.d() : null;
        r03 r03Var2 = (r03) linkedHashMap.get("composer_hidden");
        this.e = r03Var2 != null ? r03Var2.d() : null;
        r03 r03Var3 = (r03) linkedHashMap.get("elevate_bundle_cards");
        this.f = r03Var3 != null ? r03Var3.d() : null;
        r03 r03Var4 = (r03) linkedHashMap.get("elevate_markdown_cards");
        this.g = r03Var4 != null ? r03Var4.d() : null;
        r03 r03Var5 = (r03) linkedHashMap.get("observer_text");
        this.h = r03Var5 != null ? r03Var5.k() : null;
        r03 r03Var6 = (r03) linkedHashMap.get("offer_file_delete");
        this.i = r03Var6 != null ? r03Var6.d() : null;
        r03 r03Var7 = (r03) linkedHashMap.get("search_active");
        this.j = r03Var7 != null ? r03Var7.d() : null;
        ay2 ay2VarD = ((r03) jq7.e("search_focus", linkedHashMap)).d();
        ay2VarD.getClass();
        this.k = ay2VarD;
        r03 r03Var8 = (r03) linkedHashMap.get("search_query");
        this.l = r03Var8 != null ? r03Var8.k() : null;
        r03 r03Var9 = (r03) linkedHashMap.get("tail");
        this.m = r03Var9 != null ? r03Var9.g() : null;
    }
}
