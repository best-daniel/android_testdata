package defpackage;

import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import com.pickle.client.platform.media.PhotoImportException;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class di2 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di2(p73 p73Var, String str, String str2, boolean z, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 1;
        this.c = p73Var;
        this.d = str;
        this.e = str2;
        this.b = z;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (i) {
            case 0:
                di2 di2Var = new di2(this.b, (yr) obj3, (yr) obj2, jf3Var);
                di2Var.c = obj;
                return di2Var;
            case 1:
                return new di2((p73) this.c, (String) obj3, (String) obj2, this.b, jf3Var);
            case 2:
                di2 di2Var2 = new di2((v7) obj3, (String) obj2, this.b, jf3Var, 2);
                di2Var2.c = obj;
                return di2Var2;
            default:
                di2 di2Var3 = new di2((File) obj3, (String) obj2, this.b, jf3Var, 3);
                di2Var3.c = obj;
                return di2Var3;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                ((di2) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            case 1:
                ((di2) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            case 2:
                return ((di2) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            default:
                return ((di2) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0238  */
    /* JADX WARN: Code duplicated, block: B:104:0x023e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0106  */
    /* JADX WARN: Code duplicated, block: B:49:0x010d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0123  */
    /* JADX WARN: Code duplicated, block: B:59:0x0128  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x020a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0231  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Typeface typeface;
        Paint paint;
        Object ev9Var;
        boolean z;
        Object obj2;
        ArrayList arrayList;
        int size;
        ekb ekbVar;
        Object ev9Var2;
        Object ev9Var3;
        Object ev9Var4;
        int i = this.a;
        int i2 = 0;
        int i3 = 3;
        int i4 = 1;
        iic iicVar = iic.a;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = this.b;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (i) {
            case 0:
                yr yrVar = (yr) obj3;
                yr yrVar2 = (yr) obj4;
                xh3 xh3Var = (xh3) this.c;
                mwc.g(obj);
                rib ribVarA = ei2.a.a();
                if (z7) {
                    wye.e(xh3Var, null, null, new ci2(yrVar2, ribVarA, z5 ? 1 : 0, i2), 3);
                    wye.e(xh3Var, null, null, new ci2(yrVar, ribVarA, z4 ? 1 : 0, i4), 3);
                } else {
                    wye.e(xh3Var, null, null, new ci2(yrVar, ribVarA, z3 ? 1 : 0, 2), 3);
                    wye.e(xh3Var, null, null, new ci2(yrVar2, ribVarA, z2 ? 1 : 0, i3), 3);
                }
                return iicVar;
            case 1:
                mwc.g(obj);
                ui1 ui1Var = ((p73) this.c).a.m0;
                String str = (String) obj4;
                String str2 = (String) obj3;
                ui1Var.getClass();
                if (!str.equals(ui1Var.j)) {
                    ui1Var.j = str;
                    ui1Var.k = 0;
                }
                double dMax = Math.max(ui1Var.f - 48.0d, 0.0d);
                tz8 tz8Var = tz8.a;
                Integer numC = tz8.c();
                lr8 lr8Var = ui1Var.i;
                if (lr8Var != null) {
                    Integer num = (Integer) lr8Var.a;
                    Paint paint2 = (Paint) lr8Var.b;
                    if (rg6.d(num, numC)) {
                        paint = paint2;
                    } else {
                        Paint paint3 = new Paint(1);
                        if (numC != null) {
                            try {
                                ev9Var = ui1Var.g.getFont(numC.intValue());
                            } catch (Throwable th) {
                                ev9Var = new ev9(th);
                            }
                            z = ev9Var instanceof ev9;
                            obj2 = ev9Var;
                            if (z) {
                                obj2 = null;
                            }
                            typeface = (Typeface) obj2;
                            if (typeface == null) {
                                typeface = Typeface.DEFAULT;
                            }
                        } else {
                            typeface = Typeface.DEFAULT;
                        }
                        paint3.setTypeface(typeface);
                        paint3.setFontVariationSettings("'wght' 400");
                        paint3.setTextSize((float) (((double) ui1Var.h) * 17.0d));
                        paint3.setLetterSpacing(0.0f);
                        ui1Var.i = new lr8(numC, paint3);
                        ui1Var.o = null;
                        paint = paint3;
                    }
                    break;
                } else {
                    Paint paint4 = new Paint(1);
                    if (numC != null) {
                        ev9Var = ui1Var.g.getFont(numC.intValue());
                        z = ev9Var instanceof ev9;
                        obj2 = ev9Var;
                        if (z) {
                            obj2 = null;
                        }
                        typeface = (Typeface) obj2;
                        if (typeface == null) {
                            typeface = Typeface.DEFAULT;
                        }
                    } else {
                        typeface = Typeface.DEFAULT;
                    }
                    paint4.setTypeface(typeface);
                    paint4.setFontVariationSettings("'wght' 400");
                    paint4.setTextSize((float) (((double) ui1Var.h) * 17.0d));
                    paint4.setLetterSpacing(0.0f);
                    ui1Var.i = new lr8(numC, paint4);
                    ui1Var.o = null;
                    paint = paint4;
                }
                List listH = ui1.r.h(str2);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj5 : listH) {
                    if (((String) obj5).length() > 0) {
                        arrayList2.add(obj5);
                    }
                }
                jec jecVar = ui1Var.o;
                boolean zIsEmpty = arrayList2.isEmpty();
                List listC = bn4.a;
                if (!zIsEmpty) {
                    if (dMax <= 0) {
                        arrayList = arrayList2;
                        listC = kv2.m(jv2.V(arrayList2, " ", null, null, null, 62));
                    } else {
                        arrayList = arrayList2;
                        if (jecVar != null) {
                            Object obj6 = jecVar.c;
                            Object obj7 = jecVar.a;
                            if (((Number) jecVar.b).doubleValue() == dMax && !((Collection) obj6).isEmpty()) {
                                List list = (List) obj7;
                                if (arrayList.size() >= list.size() && rg6.d(arrayList.subList(0, list.size()), obj7)) {
                                    listC = ui1Var.c(arrayList.subList(list.size(), arrayList.size()), dMax, (List) obj6, paint);
                                }
                            }
                            arrayList2 = arrayList;
                            listC = ui1Var.c(arrayList2, dMax, listC, paint);
                        } else {
                            arrayList2 = arrayList;
                            listC = ui1Var.c(arrayList2, dMax, listC, paint);
                        }
                    }
                    ui1Var.o = new jec(arrayList, Double.valueOf(dMax), listC);
                    ui1Var.l = listC;
                    size = listC.size();
                    if (!z7) {
                        size = Math.max(size - 1, 0);
                    }
                    if (size > ui1Var.k && size > 0) {
                        ui1Var.k = size;
                        ui1Var.m = (String) listC.get(size - 1);
                        ui1Var.n = Long.valueOf(System.currentTimeMillis());
                        if (ui1Var.e) {
                            ui1Var.a();
                        }
                    }
                    ekbVar = ui1Var.p;
                    if (ekbVar != null) {
                        ekbVar.cancel(null);
                    }
                    if (!z7) {
                        ui1Var.p = wye.e(ui1Var.a, null, null, new db((Object) ui1Var, (jf3) (z6 ? 1 : 0), 13), 3);
                    }
                    return iicVar;
                }
                arrayList = arrayList2;
                ui1Var.o = new jec(arrayList, Double.valueOf(dMax), listC);
                ui1Var.l = listC;
                size = listC.size();
                if (!z7) {
                    size = Math.max(size - 1, 0);
                }
                if (size > ui1Var.k) {
                    ui1Var.k = size;
                    ui1Var.m = (String) listC.get(size - 1);
                    ui1Var.n = Long.valueOf(System.currentTimeMillis());
                    if (ui1Var.e) {
                        ui1Var.a();
                    }
                }
                ekbVar = ui1Var.p;
                if (ekbVar != null) {
                    ekbVar.cancel(null);
                }
                if (!z7) {
                    ui1Var.p = wye.e(ui1Var.a, null, null, new db((Object) ui1Var, (jf3) (z6 ? 1 : 0), 13), 3);
                }
                return iicVar;
            case 2:
                mwc.g(obj);
                v7 v7Var = (v7) obj4;
                g23 g23Var = ((wy) v7Var.b).b.L;
                if (g23Var == null) {
                    return Boolean.FALSE;
                }
                try {
                    ev9Var2 = Uri.parse((String) obj3);
                    break;
                } catch (Throwable th2) {
                    ev9Var2 = new ev9(th2);
                }
                Uri uri = (Uri) (ev9Var2 instanceof ev9 ? null : ev9Var2);
                if (uri == null) {
                    return Boolean.FALSE;
                }
                try {
                    zr2 zr2Var = new zr2(4);
                    ((Intent) zr2Var.b).putExtra("androidx.browser.customtabs.extra.ENABLE_EPHEMERAL_BROWSING", z7);
                    zr2Var.M(((Number) ((pk) v7Var.c).invoke()).intValue());
                    pz0 pz0VarQ = zr2Var.q();
                    String strK = plf.k(g23Var);
                    if (strK != null) {
                        ((Intent) pz0VarQ.b).setPackage(strK);
                    }
                    Intent intent = (Intent) pz0VarQ.b;
                    intent.setData(uri);
                    g23Var.startActivity(intent, (Bundle) pz0VarQ.c);
                    ev9Var3 = iicVar;
                    break;
                } catch (Throwable th3) {
                    ev9Var3 = new ev9(th3);
                }
                return Boolean.valueOf(!(ev9Var3 instanceof ev9));
            default:
                mwc.g(obj);
                File file = (File) obj4;
                String str3 = (String) obj3;
                try {
                    file.getClass();
                    try {
                        ev9Var4 = lpf.b(str3, z7, sz4.k(file));
                        return new gv9(ev9Var4);
                    } catch (Exception unused) {
                        throw new PhotoImportException(dz8.b);
                    }
                } catch (Throwable th4) {
                    ev9Var4 = new ev9(th4);
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ di2(Object obj, String str, boolean z, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.e = str;
        this.b = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public di2(boolean z, yr yrVar, yr yrVar2, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 0;
        this.b = z;
        this.d = yrVar;
        this.e = yrVar2;
    }
}
