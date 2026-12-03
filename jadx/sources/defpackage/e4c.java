package defpackage;

import android.content.Context;
import android.view.TextureView;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e4c implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e4c(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0238 A[LOOP:1: B:69:0x0232->B:71:0x0238, LOOP_END] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        oe1 oe1VarC;
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((b94) obj).getClass();
                return new qz6((ws6) obj2, 16);
            case 1:
                String str = (String) obj;
                str.getClass();
                String str2 = ((nt6) obj2).g;
                if (str2 == null) {
                    return new lr8(str, null);
                }
                StringBuilder sb = new StringBuilder();
                ArrayList arrayListP = kv2.p(0);
                StringBuilder sb2 = new StringBuilder();
                int length = str2.length();
                StringBuilder sb3 = sb2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = str2.charAt(i3);
                    if (cCharAt != '#') {
                        sb3.append(cCharAt);
                    } else {
                        if (i2 >= str.length()) {
                            if (i2 > 0) {
                                sb.append((CharSequence) sb3);
                                arrayListP.set(arrayListP.size() - 1, Integer.valueOf(sb.length()));
                            }
                            while (i2 < str.length()) {
                                sb.append(str.charAt(i2));
                                i2++;
                                arrayListP.add(Integer.valueOf(sb.length()));
                            }
                            return new lr8(sb.toString(), arrayListP);
                        }
                        sb.append((CharSequence) sb3);
                        sb3 = new StringBuilder();
                        arrayListP.set(arrayListP.size() - 1, Integer.valueOf(sb.length()));
                        sb.append(str.charAt(i2));
                        i2++;
                        arrayListP.add(Integer.valueOf(sb.length()));
                    }
                }
                while (i2 < str.length()) {
                    sb.append(str.charAt(i2));
                    i2++;
                    arrayListP.add(Integer.valueOf(sb.length()));
                }
                return new lr8(sb.toString(), arrayListP);
            case 2:
                d55 d55Var = ((dy4) obj2).a;
                d55 d55Var2 = d55.b;
                d55Var.a();
                return iic.a;
            case 3:
                k5c k5cVar = (k5c) obj2;
                ru ruVar = (ru) obj;
                ou ouVar = (ou) ruVar.a;
                if (ouVar instanceof w47) {
                    w47 w47Var = (w47) ouVar;
                    if (w47Var.b == null) {
                        return ru.a(ruVar, new w47(w47Var.a, k5cVar, w47Var.c), 0, 14);
                    }
                }
                if (!(ouVar instanceof v47)) {
                    return ruVar;
                }
                v47 v47Var = (v47) ouVar;
                return v47Var.b == null ? ru.a(ruVar, new v47(v47Var.a, k5cVar, v47Var.c), 0, 14) : ruVar;
            case 4:
                f5c f5cVar = (f5c) obj;
                f5cVar.getClass();
                ((i5c) obj2).a = f5cVar;
                return iic.a;
            case 5:
                ((gac) obj2).j = null;
                return iic.a;
            case 6:
                kec kecVar = (kec) obj2;
                ns2 ns2Var = (ns2) obj;
                ns2Var.getClass();
                ns2.a(ns2Var, "first", kecVar.a.getDescriptor());
                ns2.a(ns2Var, "second", kecVar.b.getDescriptor());
                ns2.a(ns2Var, "third", kecVar.c.getDescriptor());
                return iic.a;
            case 7:
                return ((ohc) obj2).a.f((String) obj);
            case 8:
                ge1 ge1Var = (ge1) obj;
                ge1Var.getClass();
                rf1 rf1Var = ((llc) obj2).a;
                synchronized (rf1Var.c) {
                    if (rf1Var.d) {
                        throw new IllegalStateException("Check failed.");
                    }
                    StringBuilder sb4 = new StringBuilder("CameraGraph-");
                    f90 f90Var = me1.b;
                    f90Var.getClass();
                    sb4.append(f90.b.incrementAndGet(f90Var));
                    oe1VarC = rf1Var.c(ge1Var, new me1(sb4.toString()));
                }
                return oe1VarC;
            case 9:
                Context context = (Context) obj;
                context.getClass();
                TextureView textureView = new TextureView(context);
                textureView.addOnLayoutChangeListener(new um1((mrc) obj2, 6));
                return textureView;
            case 10:
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                mh8 mh8Var = (mh8) ((x23) obj2).a;
                if (mh8Var != null) {
                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                }
                return iic.a;
            case 11:
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return pc6.a(pc6Var, null, null, null, false, false, false, null, null, null, false, null, null, null, false, false, false, 0.0d, null, null, null, (d5b) obj2, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -4194305);
            case 12:
                zyc zycVar = (zyc) obj;
                zycVar.getClass();
                ((l21) obj2).m(zycVar);
                return iic.a;
            case 13:
                ryc rycVar = (ryc) obj2;
                String str3 = (String) obj;
                str3.getClass();
                if (!rycVar.n) {
                    ((u93) rycVar.c.d).invoke(rycVar.a, str3);
                }
                return iic.a;
            default:
                k1d k1dVar = (k1d) obj2;
                uv6 uv6Var = (uv6) obj;
                uv6Var.getClass();
                k1dVar.getClass();
                k1dVar.a = uv6Var;
                return iic.a;
        }
    }
}
