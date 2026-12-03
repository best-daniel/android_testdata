package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h01 {
    public final String a;
    public final String b;
    public final pif c;
    public final String d;
    public final pif e;
    public final pif f;
    public final c13 g;
    public final String h;
    public final String i;
    public final String j;
    public final ay2 k;

    public h01(iz2 iz2Var) {
        LinkedHashMap linkedHashMap = iz2Var.b;
        r03 r03Var = (r03) linkedHashMap.get("answer_retrying_local");
        this.a = r03Var != null ? r03Var.j() : null;
        r03 r03Var2 = (r03) linkedHashMap.get("connect_retry_local");
        this.b = r03Var2 != null ? r03Var2.j() : null;
        r03 r03Var3 = (r03) linkedHashMap.get("done_signal");
        this.c = r03Var3 != null ? r03Var3.e() : null;
        r03 r03Var4 = (r03) linkedHashMap.get("keyboard_open_local");
        this.d = r03Var4 != null ? r03Var4.j() : null;
        r03 r03Var5 = (r03) linkedHashMap.get("paste_signal");
        this.e = r03Var5 != null ? r03Var5.e() : null;
        r03 r03Var6 = (r03) linkedHashMap.get("recenter_signal");
        this.f = r03Var6 != null ? r03Var6.e() : null;
        c13 c13VarK = ((r03) jq7.e("request_id", linkedHashMap)).k();
        c13VarK.getClass();
        this.g = c13VarK;
        r03 r03Var7 = (r03) linkedHashMap.get("sending_local");
        this.h = r03Var7 != null ? r03Var7.j() : null;
        r03 r03Var8 = (r03) linkedHashMap.get("stream_ready_local");
        this.i = r03Var8 != null ? r03Var8.j() : null;
        r03 r03Var9 = (r03) linkedHashMap.get("terminal_notice_local");
        this.j = r03Var9 != null ? r03Var9.j() : null;
        r03 r03Var10 = (r03) linkedHashMap.get("trackpad_mode");
        this.k = r03Var10 != null ? r03Var10.d() : null;
    }
}
