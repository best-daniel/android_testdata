package defpackage;

import android.webkit.WebView;
import com.stytch.sdk.common.smsRetriever.StytchSMSRetrieverImpl;
import com.stytch.sdk.ui.shared.components.PhoneEntryKt;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d91 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d91(int i, Object obj, int i2) {
        this.a = i2;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        Object[] objArr = 0;
        iic iicVar = iic.a;
        Object obj2 = this.c;
        int i2 = this.b;
        switch (i) {
            case 0:
                h91 h91Var = (h91) obj2;
                i71 i71Var = (i71) obj;
                jf3 jf3Var = null;
                if (i2 != h91Var.a) {
                    wye.e(i71Var, null, null, new p1(h91Var, i71Var, jf3Var, 25), 3);
                } else {
                    h91Var.h = i71Var;
                    i71Var.getClass();
                    ny7 ny7Var = new ny7();
                    ny7Var.a = i71Var;
                    ny7Var.b = bn4.a;
                    wye.e(i71Var, null, null, new g91(i71Var, ny7Var, h91Var, jf3Var, 0), 3);
                    wye.e(i71Var, null, null, new g91(i71Var, ny7Var, h91Var, jf3Var, 1), 3);
                    hf0 hf0Var = (hf0) h91Var.c;
                    hf0Var.d = ff0.c;
                    hf0Var.e = ny7Var;
                    hf0Var.a();
                    if (h91Var.b) {
                        wye.e(i71Var, null, null, new c91(i71Var, jf3Var, 1), 3);
                    }
                }
                return iicVar;
            case 1:
                ma5 ma5Var = (ma5) obj;
                ma5Var.getClass();
                ((HashMap) obj2).put(Integer.valueOf(i2), ma5Var);
                return iicVar;
            case 2:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                float fFloatValue = ((Number) ((ma5) obj2).invoke()).floatValue();
                fw9Var.z((1.0f - fFloatValue) * fw9Var.E1.c() * i2 * 59.0f);
                float f = (fFloatValue * 0.5f) + 0.5f;
                fw9Var.m(f);
                fw9Var.n(f);
                fw9Var.v(icf.a(0.5f, 1.0f));
                fw9Var.b(fFloatValue);
                return iicVar;
            case 3:
                sz6 sz6Var = (sz6) obj;
                cu3 cu3Var = ((iy6) obj2).a;
                abb abbVarP = xze.p();
                xze.v(abbVarP, xze.t(abbVarP), abbVarP != null ? abbVarP.e() : null);
                cu3Var.getClass();
                int i3 = sz6Var.a;
                if (i3 == -1) {
                    i3 = 2;
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    sz6Var.a(i2 + i4);
                }
                return iicVar;
            case 4:
                return PhoneEntryKt.PhoneEntry$lambda$10$lambda$9$lambda$8$lambda$7(i2, (Function1) obj2, (String) obj);
            case 5:
                vha vhaVar = (vha) obj2;
                Set set = vha.p;
                ekb ekbVar = vhaVar.n;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                vhaVar.n = wye.e(vhaVar.h, null, null, new v11(vhaVar, i2, objArr == true ? 1 : 0, 13), 3);
                return iicVar;
            case 6:
                pi5 pi5Var = (pi5) obj2;
                pc4 pc4Var = (pc4) obj;
                pc4Var.getClass();
                float f2 = i2;
                ((h9d) pc4Var.p0().a).z(f2, f2);
                try {
                    zid.c(pc4Var, pi5Var);
                    return iicVar;
                } finally {
                    float f3 = -f2;
                    ((h9d) pc4Var.p0().a).z(f3, f3);
                }
            case 7:
                return Boolean.valueOf(((List) obj).addAll(i2, (Collection) obj2));
            case 8:
                return StytchSMSRetrieverImpl.start$lambda$0((StytchSMSRetrieverImpl) obj2, i2, (String) obj);
            default:
                WebView webView = (WebView) obj;
                webView.getClass();
                kp9 kp9Var = tyc.a;
                webView.setVisibility(((Boolean) ((y68) obj2).getValue()).booleanValue() ? 4 : 0);
                webView.setBackgroundColor(i2);
                return iicVar;
        }
    }

    public /* synthetic */ d91(Object obj, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = i;
    }
}
