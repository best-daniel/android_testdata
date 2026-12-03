package defpackage;

import android.net.Uri;
import androidx.media3.exoplayer.ExoPlayer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i4c implements Function1 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ y68 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ i4c(nt6 nt6Var, cg7 cg7Var, t3c t3cVar, Function1 function1, Function1 function2, iz2 iz2Var, y68 y68Var) {
        this.c = nt6Var;
        this.d = cg7Var;
        this.e = t3cVar;
        this.f = function1;
        this.g = function2;
        this.X = iz2Var;
        this.b = y68Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        b bVarA;
        String strG;
        int i = this.a;
        Object obj2 = this.X;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        int i2 = 0;
        switch (i) {
            case 0:
                nt6 nt6Var = (nt6) obj7;
                cg7 cg7Var = (cg7) obj6;
                t3c t3cVar = (t3c) obj5;
                Function1 function1 = (Function1) obj4;
                Function1 function2 = (Function1) obj3;
                iz2 iz2Var = (iz2) obj2;
                t3c t3cVar2 = (t3c) obj;
                t3cVar2.getClass();
                su suVar = t3cVar2.a;
                boolean z = nt6Var.h;
                Integer num = nt6Var.c;
                mt6 mt6Var = nt6Var.i;
                y68 y68Var = this.b;
                String str = "";
                if (z) {
                    String str2 = suVar.b;
                    if (rg6.d(str2, t3cVar.a.b)) {
                        y68Var.setValue(t3cVar2);
                    } else {
                        String str3 = t3cVar.a.b;
                        long j = t3cVar2.b;
                        int i3 = p5c.c;
                        int iD = pj1.d((int) (j & 4294967295L), 0, str2.length());
                        int length = p9f.f(str2.substring(0, iD), null, mt6Var).length();
                        String strF = p9f.f(str2, num, mt6Var);
                        if (nt6Var.g != null && str2.length() < str3.length() && p9f.f(str2, null, mt6Var).equals(p9f.f(str3, null, mt6Var)) && length > 0) {
                            strF = p9f.f(sob.C(1, p9f.f(str2.substring(0, iD), null, mt6Var)).concat(p9f.f(str2.substring(iD), null, mt6Var)), num, mt6Var);
                            length--;
                        }
                        lr8 lr8Var = (lr8) function1.invoke(strF);
                        String str4 = (String) lr8Var.a;
                        List list = (List) lr8Var.b;
                        int iD2 = pj1.d(length, 0, strF.length());
                        int iIntValue = list != null ? ((Number) list.get(pj1.d(iD2, 0, list.size() - 1))).intValue() : pj1.d(iD2, 0, str4.length());
                        y68Var.setValue(new t3c(str4, faf.d(iIntValue, iIntValue), 4));
                        if (cg7Var != null && (bVarA = cg7Var.a()) != null && (strG = sd6.g(bVarA)) != null) {
                            str = strG;
                        }
                        if (!strF.equals(str)) {
                            if (cg7Var != null) {
                                cg7Var.b(tn6.c(strF));
                            }
                            Integer num2 = nt6Var.d;
                            if (num2 != null && str.length() < num2.intValue() && strF.length() >= num2.intValue()) {
                                function2.invoke(iz2Var.i.get("filled"));
                            }
                        }
                    }
                } else {
                    y68Var.setValue(t3cVar2);
                    if (cg7Var != null) {
                        String strG2 = sd6.g(cg7Var.a());
                        if (!(strG2 != null ? strG2 : "").equals(suVar.b)) {
                            cg7Var.b(tn6.c(suVar.b));
                        }
                    }
                }
                return iic.a;
            default:
                ExoPlayer exoPlayer = (ExoPlayer) obj7;
                String str5 = (String) obj5;
                String str6 = (String) obj4;
                ((b94) obj).getClass();
                erc ercVar = new erc(str6, exoPlayer, str5, this.b, null, (y68) obj3, (y68) obj2);
                cu4 cu4Var = (cu4) exoPlayer;
                cu4Var.A1.a(ercVar);
                cu4Var.m1(rg6.d((Boolean) ((x23) obj6).b, Boolean.TRUE) ? 1.0f : 0.0f);
                cu4Var.i1(str5 == null ? 1 : 0);
                List listV = x40.v(new String[]{str5, str6});
                ArrayList arrayList = new ArrayList(kv2.d(listV, 10));
                ArrayList arrayList2 = (ArrayList) listV;
                int size = arrayList2.size();
                while (i2 < size) {
                    Object obj8 = arrayList2.get(i2);
                    i2++;
                    String str7 = (String) obj8;
                    int i4 = xt7.g;
                    pt7 pt7Var = new pt7();
                    f45 f45Var = b66.b;
                    up9 up9Var = up9.e;
                    List list2 = Collections.EMPTY_LIST;
                    f45 f45Var2 = b66.b;
                    up9 up9Var2 = up9.e;
                    st7 st7Var = new st7();
                    vt7 vt7Var = vt7.a;
                    Uri uri = str7 == null ? null : Uri.parse(str7);
                    arrayList.add(new xt7("", new rt7(pt7Var), uri != null ? new ut7(uri, null, null, list2, up9Var2, -9223372036854775807L) : null, new tt7(st7Var), au7.C, vt7Var));
                }
                ((aq0) exoPlayer).Z(arrayList);
                cu4Var.Z0();
                return new mdc(2, exoPlayer, ercVar);
        }
    }

    public /* synthetic */ i4c(ExoPlayer exoPlayer, x23 x23Var, String str, String str2, y68 y68Var, kk1 kk1Var, y68 y68Var2, y68 y68Var3) {
        this.c = exoPlayer;
        this.d = x23Var;
        this.e = str;
        this.f = str2;
        this.b = y68Var;
        this.g = y68Var2;
        this.X = y68Var3;
    }
}
