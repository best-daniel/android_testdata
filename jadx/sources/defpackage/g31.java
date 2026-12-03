package defpackage;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g31 implements ma5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ g31(x23 x23Var, String str, iz2 iz2Var, y68 y68Var, dt0 dt0Var, rd6 rd6Var, nr4 nr4Var) {
        this.a = 4;
        this.b = x23Var;
        this.c = str;
        this.d = iz2Var;
        this.X = y68Var;
        this.g = dt0Var;
        this.f = rd6Var;
        this.e = nr4Var;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0135  */
    /* JADX WARN: Code duplicated, block: B:43:0x013f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0150  */
    /* JADX WARN: Code duplicated, block: B:48:0x0156  */
    /* JADX WARN: Code duplicated, block: B:51:0x0165  */
    /* JADX WARN: Code duplicated, block: B:58:0x019a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[LOOP:1: B:47:0x0154->B:85:?, LOOP_END, SYNTHETIC] */
    @Override // defpackage.ma5
    public final Object invoke() {
        InputMethodSubtype currentInputMethodSubtype;
        String str;
        String str2;
        ArrayList arrayListX0;
        int size;
        Object obj;
        List list;
        int i = this.a;
        Object obj2 = null;
        iic iicVar = iic.a;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.g;
        Object obj6 = this.X;
        Object obj7 = this.d;
        Object obj8 = this.c;
        Object obj9 = this.b;
        switch (i) {
            case 0:
                jf5 jf5Var = (jf5) obj8;
                iz2 iz2Var = (iz2) obj7;
                nr4 nr4Var = (nr4) obj3;
                rd6 rd6Var = (rd6) obj4;
                ol5 ol5Var = (ol5) obj5;
                y68 y68Var = (y68) obj6;
                t31 t31Var = (t31) ((ji0) obj9).k;
                if (t31Var != null) {
                    ol5Var.b(t31Var.a);
                }
                if (jf5Var != null) {
                    jf5Var.a();
                }
                l31.c(iz2Var, nr4Var, rd6Var, new gq(y68Var, 6));
                break;
            case 1:
                Context context = (Context) obj9;
                Function1 function1 = (Function1) obj8;
                String str3 = (String) obj7;
                xh3 xh3Var = (xh3) obj3;
                v44 v44Var = (v44) obj4;
                Function1 function2 = (Function1) obj5;
                ma5 ma5Var = (ma5) obj6;
                context.getClass();
                Object systemService = context.getSystemService("input_method");
                InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                if (inputMethodManager == null || (currentInputMethodSubtype = inputMethodManager.getCurrentInputMethodSubtype()) == null) {
                    str = null;
                } else {
                    String languageTag = currentInputMethodSubtype.getLanguageTag();
                    languageTag.getClass();
                    if (languageTag.length() <= 0) {
                        String locale = currentInputMethodSubtype.getLocale();
                        locale.getClass();
                        if (locale.length() <= 0) {
                            locale = null;
                        }
                        if (locale != null) {
                            languageTag = locale.replace('_', '-');
                            languageTag.getClass();
                        } else {
                            str = null;
                        }
                    }
                    str = languageTag;
                }
                function1.invoke(Boolean.FALSE);
                wye.e(xh3Var, null, null, new pn(v44Var, str, function2, str3, ma5Var, (jf3) null, 7), 3);
                break;
            case 2:
                Function1 function3 = (Function1) obj9;
                aj0 aj0Var = (aj0) obj8;
                ArrayList arrayList = (ArrayList) obj7;
                ma5 ma5Var2 = (ma5) obj3;
                bb5 bb5Var = (bb5) obj4;
                y68 y68Var2 = (y68) obj6;
                String string = sob.k0(zob.p((String) y68Var2.getValue(), ',', ' ')).toString();
                y68Var2.setValue("");
                ((y68) obj5).setValue(Boolean.FALSE);
                if (string.length() > 0) {
                    String str4 = (String) aj0Var.i;
                    String str5 = (String) aj0Var.b;
                    ArrayList arrayListX1 = jv2.x0((Collection) function3.invoke(str4));
                    int size2 = arrayList.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj10 = arrayList.get(i3);
                        i3++;
                        if (zob.l((String) obj10, string, true)) {
                            obj2 = obj10;
                            str2 = (String) obj2;
                            if (str2 != null) {
                                arrayListX0 = jv2.x0((Collection) function3.invoke(str5));
                                if (arrayListX0.isEmpty()) {
                                    size = arrayListX0.size();
                                    while (i2 < size) {
                                        obj = arrayListX0.get(i2);
                                        i2++;
                                        if (zob.l((String) obj, string, true)) {
                                            break;
                                        }
                                    }
                                    arrayListX0.add(string);
                                    arrayListX1.add(string);
                                    ma5Var2.invoke();
                                    bb5Var.invoke(str5, arrayListX0);
                                    bb5Var.invoke(str4, arrayListX1);
                                } else {
                                    arrayListX0.add(string);
                                    arrayListX1.add(string);
                                    ma5Var2.invoke();
                                    bb5Var.invoke(str5, arrayListX0);
                                    bb5Var.invoke(str4, arrayListX1);
                                }
                            } else if (!arrayListX1.contains(str2)) {
                                arrayListX1.add(str2);
                                ma5Var2.invoke();
                                bb5Var.invoke(str4, arrayListX1);
                            }
                            break;
                        }
                    }
                    str2 = (String) obj2;
                    if (str2 != null) {
                        arrayListX0 = jv2.x0((Collection) function3.invoke(str5));
                        if (arrayListX0.isEmpty()) {
                            size = arrayListX0.size();
                            while (i2 < size) {
                                obj = arrayListX0.get(i2);
                                i2++;
                                if (zob.l((String) obj, string, true)) {
                                    break;
                                }
                            }
                            arrayListX0.add(string);
                            arrayListX1.add(string);
                            ma5Var2.invoke();
                            bb5Var.invoke(str5, arrayListX0);
                            bb5Var.invoke(str4, arrayListX1);
                        } else {
                            arrayListX0.add(string);
                            arrayListX1.add(string);
                            ma5Var2.invoke();
                            bb5Var.invoke(str5, arrayListX0);
                            bb5Var.invoke(str4, arrayListX1);
                        }
                    } else if (!arrayListX1.contains(str2)) {
                        arrayListX1.add(str2);
                        ma5Var2.invoke();
                        bb5Var.invoke(str4, arrayListX1);
                    }
                }
                break;
            case 3:
                lha lhaVar = (lha) obj9;
                oo9 oo9Var = (oo9) obj8;
                oo9 oo9Var2 = (oo9) obj7;
                ag6 ag6Var = (ag6) obj3;
                oo9 oo9Var3 = (oo9) obj4;
                w10 w10Var = (w10) obj5;
                z68 z68Var = (z68) obj6;
                String strI = lhaVar.i();
                kha khaVar = (kha) lhaVar.d.a.getValue();
                jec jecVar = new jec(khaVar.d, Boolean.valueOf(khaVar.e), khaVar.f);
                Set setG = !strI.equals(oo9Var.a) ? i1a.m : i1a.o;
                if (!strI.equals(oo9Var.a) || !jecVar.equals(oo9Var2.a)) {
                    setG = q2b.g(setG, i1a.n);
                }
                i1a.h(z68Var, setG);
                oo9Var.a = strI;
                oo9Var2.a = jecVar;
                obj2 = ag6Var != null ? (b) ag6Var.a.invoke() : null;
                if (!rg6.d(obj2, oo9Var3.a)) {
                    oo9Var3.a = obj2;
                    w10Var.p();
                }
                break;
            default:
                String str6 = (String) obj8;
                iz2 iz2Var2 = (iz2) obj7;
                y68 y68Var3 = (y68) obj6;
                dt0 dt0Var = (dt0) obj5;
                rd6 rd6Var2 = (rd6) obj4;
                nr4 nr4Var2 = (nr4) obj3;
                String str7 = (String) ((x23) obj9).d;
                Boolean bool = (Boolean) y68Var3.getValue();
                bool.booleanValue();
                if (str7 != null) {
                    dt0Var.h(str7, tn6.a(bool), null);
                }
                if (((Boolean) y68Var3.getValue()).booleanValue() && str6 != null && (list = (List) iz2Var2.i.get("finished")) != null) {
                    rd6Var2.b.j(list, nr4Var2);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ g31(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
        this.X = obj7;
    }

    public /* synthetic */ g31(Function1 function1, aj0 aj0Var, ArrayList arrayList, ma5 ma5Var, bb5 bb5Var, y68 y68Var, y68 y68Var2) {
        this.a = 2;
        this.b = function1;
        this.c = aj0Var;
        this.d = arrayList;
        this.e = ma5Var;
        this.f = bb5Var;
        this.X = y68Var;
        this.g = y68Var2;
    }
}
