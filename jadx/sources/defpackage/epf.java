package defpackage;

import android.os.Build;
import android.widget.EdgeEffect;
import com.google.android.gms.common.Feature;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class epf {
    public static final Feature a;
    public static final Feature b;
    public static final Feature[] c;

    static {
        Feature feature = new Feature("CLIENT_TELEMETRY", 1L);
        a = feature;
        Feature feature2 = new Feature("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        b = feature2;
        c = new Feature[]{feature, feature2};
    }

    public static float a(EdgeEffect edgeEffect, float f, float f2, p24 p24Var) {
        float f3 = yi4.a;
        double dC = p24Var.c() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f) * 0.35f;
        double d = ((double) yi4.a) * dC;
        float fExp = (float) (Math.exp((yi4.b / yi4.c) * Math.log(dAbs / d)) * d);
        int i = Build.VERSION.SDK_INT;
        if (fExp > (i >= 31 ? rl.f(edgeEffect) : 0.0f) * f2) {
            return 0.0f;
        }
        int iO = qr7.o(f);
        if (i >= 31) {
            edgeEffect.onAbsorb(iO);
            return f;
        }
        if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(iO);
        }
        return f;
    }

    public static hc2 b(jp6 jp6Var, String str) {
        List listB;
        String str2;
        boolean zBooleanValue;
        String strE;
        String strE2;
        Boolean boolF;
        Boolean boolF2;
        String strE3;
        qc2 qc2Var;
        String strE4;
        jp6 jp6VarH;
        String strE5;
        Boolean boolF3;
        Boolean boolF4;
        String strE6;
        str.getClass();
        jp6 jp6VarH2 = jp6Var.h("kind");
        Object obj = null;
        if (!rg6.d(jp6VarH2 != null ? jp6VarH2.e() : null, "phone_call")) {
            return null;
        }
        jp6 jp6VarH3 = jp6Var.h("lines");
        if (jp6VarH3 == null || (listB = jp6VarH3.b()) == null) {
            listB = bn4.a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (true) {
            str2 = "";
            zBooleanValue = false;
            if (!it.hasNext()) {
                break;
            }
            jp6 jp6Var2 = (jp6) it.next();
            jp6 jp6VarH4 = jp6Var2.h("id");
            if (jp6VarH4 == null || (strE4 = jp6VarH4.e()) == null || (jp6VarH = jp6Var2.h("text")) == null || (strE5 = jp6VarH.e()) == null) {
                qc2Var = null;
            } else {
                jp6 jp6VarH5 = jp6Var2.h("speaker");
                boolean zD = rg6.d(jp6VarH5 != null ? jp6VarH5.e() : null, "me");
                jp6 jp6VarH6 = jp6Var2.h("keys");
                String str3 = (jp6VarH6 == null || (strE6 = jp6VarH6.e()) == null) ? "" : strE6;
                jp6 jp6VarH7 = jp6Var2.h("joins_previous");
                boolean zBooleanValue2 = (jp6VarH7 == null || (boolF4 = jp6VarH7.f()) == null) ? false : boolF4.booleanValue();
                jp6 jp6VarH8 = jp6Var2.h("joins_next");
                if (jp6VarH8 != null && (boolF3 = jp6VarH8.f()) != null) {
                    zBooleanValue = boolF3.booleanValue();
                }
                qc2Var = new qc2(strE4, zD, strE5, str3, zBooleanValue2, zBooleanValue);
            }
            if (qc2Var != null) {
                arrayList.add(qc2Var);
            }
        }
        jp6 jp6VarH9 = jp6Var.h("call_id");
        if (jp6VarH9 == null || (strE = jp6VarH9.e()) == null) {
            strE = str;
        }
        jp6 jp6VarH10 = jp6Var.h("title");
        if (jp6VarH10 == null || (strE2 = jp6VarH10.e()) == null) {
            strE2 = "";
        }
        jp6 jp6VarH11 = jp6Var.h("counterpart_label");
        if (jp6VarH11 != null && (strE3 = jp6VarH11.e()) != null) {
            str2 = strE3;
        }
        jp6 jp6VarH12 = jp6Var.h("live");
        boolean zBooleanValue3 = (jp6VarH12 == null || (boolF2 = jp6VarH12.f()) == null) ? false : boolF2.booleanValue();
        jp6 jp6VarH13 = jp6Var.h("hangup_requested");
        if (jp6VarH13 != null && (boolF = jp6VarH13.f()) != null) {
            zBooleanValue = boolF.booleanValue();
        }
        boolean z = zBooleanValue;
        jp6 jp6VarH14 = jp6Var.h("started_at_epoch_ms");
        Double dC = jp6VarH14 != null ? jp6VarH14.c() : null;
        jp6 jp6VarH15 = jp6Var.h("answered_at_epoch_ms");
        Double dC2 = jp6VarH15 != null ? jp6VarH15.c() : null;
        jp6 jp6VarH16 = jp6Var.h("ended_at_epoch_ms");
        Double dC3 = jp6VarH16 != null ? jp6VarH16.c() : null;
        jp6 jp6VarH17 = jp6Var.h("outcome");
        String strE7 = jp6VarH17 != null ? jp6VarH17.e() : null;
        rc2.b.getClass();
        for (Object obj2 : rc2.d) {
            if (((rc2) obj2).a.equals(strE7)) {
                obj = obj2;
                break;
            }
        }
        return new hc2(strE, strE2, str2, zBooleanValue3, z, dC, dC2, dC3, (rc2) obj, arrayList);
    }

    public static /* synthetic */ String c(int i) {
        return i != 1 ? "OUTBOUND" : "INBOUND";
    }
}
