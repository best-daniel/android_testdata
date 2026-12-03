package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import com.google.android.gms.maps.model.LatLng;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dl9 implements Function3 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ double b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dl9(ma5 ma5Var, yr yrVar, double d) {
        this.c = ma5Var;
        this.d = yrVar;
        this.b = d;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        yr yrVar;
        qc5 qc5Var;
        int i = this.a;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (i) {
            case 0:
                LatLng latLng = (LatLng) obj5;
                f05 f05Var = (f05) obj4;
                zy0 zy0Var = (zy0) obj;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                zy0Var.getClass();
                long j = zy0Var.b;
                p24 p24Var = zy0Var.a;
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((qc5) composer).g(zy0Var) ? 4 : 2;
                }
                qc5 qc5Var2 = (qc5) composer;
                if (qc5Var2.V(1 & iIntValue, (iIntValue & 19) != 18)) {
                    double dMin = Math.min(bd3.d(j) ? p24Var.S(bd3.h(j)) : Float.POSITIVE_INFINITY, bd3.c(j) ? p24Var.S(bd3.g(j)) : Float.POSITIVE_INFINITY);
                    Object objS = qc5Var2.S();
                    double d = this.b;
                    j48 j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = yl3.a((float) d);
                        qc5Var2.o0(objS);
                    }
                    yr yrVar2 = (yr) objS;
                    bg1 bg1Var = (bg1) qr7.l(new Object[0], bg1.g, new y93(new la2(latLng, d, dMin, 1), 3), qc5Var2, 0);
                    y68 y68VarG = j.g(latLng, qc5Var2);
                    y68 y68VarG2 = j.g(Double.valueOf(dMin), qc5Var2);
                    boolean zI = qc5Var2.i(bg1Var) | qc5Var2.i(latLng) | qc5Var2.i(yrVar2) | qc5Var2.c(dMin);
                    Object objS2 = qc5Var2.S();
                    if (zI || objS2 == j48Var) {
                        yrVar = yrVar2;
                        el9 el9Var = new el9(bg1Var, latLng, yrVar, dMin, 0);
                        qc5Var2.o0(el9Var);
                        objS2 = el9Var;
                    } else {
                        yrVar = yrVar2;
                    }
                    xze.j((ma5) objS2, qc5Var2);
                    Double dValueOf = Double.valueOf(d);
                    boolean zI2 = qc5Var2.i(yrVar) | qc5Var2.c(d) | qc5Var2.i(f05Var) | qc5Var2.g(y68VarG) | qc5Var2.g(y68VarG2) | qc5Var2.i(bg1Var);
                    Object objS3 = qc5Var2.S();
                    if (zI2 || objS3 == j48Var) {
                        yr yrVar3 = yrVar;
                        qc5Var = qc5Var2;
                        fl9 fl9Var = new fl9(yrVar3, d, f05Var, y68VarG, y68VarG2, bg1Var, null);
                        qc5Var.o0(fl9Var);
                        objS3 = fl9Var;
                    } else {
                        qc5Var = qc5Var2;
                    }
                    xze.f((bb5) objS3, qc5Var, dValueOf);
                    kid.b(m8b.c, bg1Var, null, new sp7(499), new yp7(2), null, null, azc.a() ? u33.DARK : u33.LIGHT, null, null, qc5Var, 6);
                } else {
                    qc5Var2.Y();
                }
                return iic.a;
            default:
                ls7 ls7Var = (ls7) obj;
                fs7 fs7Var = (fs7) obj2;
                ls7Var.getClass();
                fs7Var.getClass();
                int iZ0 = ls7Var.z0((float) ((((Number) ((ma5) obj5).invoke()).doubleValue() * ((double) (1.0f - ((Number) ((yr) obj4).e()).floatValue()))) + this.b));
                int iH = bd3.h(((bd3) obj3).a);
                if (!((iZ0 >= 0) & (iH >= 0))) {
                    q86.a("width and height must be >= 0");
                }
                p09 p09VarZ = fs7Var.z(dd3.h(iH, iH, iZ0, iZ0));
                return ls7Var.w(p09VarZ.a, p09VarZ.b, cn4.a, new e2(p09VarZ, 12));
        }
    }

    public /* synthetic */ dl9(LatLng latLng, double d, f05 f05Var) {
        this.c = latLng;
        this.b = d;
        this.d = f05Var;
    }
}
