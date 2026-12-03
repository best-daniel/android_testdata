package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h0c {
    public final double a;
    public final double b;
    public final String c;
    public final String d;
    public final double e;
    public final double f;
    public final double g;

    public h0c(iz2 iz2Var) {
        LinkedHashMap linkedHashMap = iz2Var.b;
        this.a = hh3.b((r03) jq7.e("completion_interval_ms", linkedHashMap));
        this.b = hh3.b((r03) jq7.e("haptic_step", linkedHashMap));
        r03 r03Var = (r03) linkedHashMap.get("pressed_local");
        this.c = r03Var != null ? r03Var.j() : null;
        String strJ = ((r03) jq7.e("progress_local", linkedHashMap)).j();
        strJ.getClass();
        this.d = strJ;
        this.e = hh3.b((r03) jq7.e("rubber_band", linkedHashMap));
        this.f = hh3.b((r03) jq7.e("threshold_ratio", linkedHashMap));
        this.g = hh3.b((r03) jq7.e("travel", linkedHashMap));
    }
}
