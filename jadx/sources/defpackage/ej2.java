package defpackage;

import android.util.Log;
import androidx.compose.runtime.Composer;
import com.pickle.client.secure.SecureBridgeError;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ej2 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ cb5 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ej2(dm2 dm2Var, jh2 jh2Var, String str, Function1 function1, y28 y28Var, ma5 ma5Var, z23 z23Var) {
        this.a = 1;
        this.b = dm2Var;
        this.d = jh2Var;
        this.e = str;
        this.c = function1;
        this.f = y28Var;
        this.g = ma5Var;
        this.X = z23Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Object objC;
        boolean z = true;
        Object[] objArr = 0;
        switch (this.a) {
            case 0:
                cl2 cl2Var = (cl2) this.d;
                nc6 nc6Var = (nc6) this.e;
                dm2 dm2Var = (dm2) this.b;
                mi2 mi2Var = (mi2) this.f;
                gt2 gt2Var = (gt2) this.g;
                bb5 bb5Var = (bb5) this.X;
                Function1 function1 = (Function1) this.c;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (qc5Var.V(iIntValue & 1, (iIntValue & 3) != 2)) {
                    double d = mi2Var.c;
                    g9c g9cVar = mi2Var.a;
                    y28 y28Var = mi2Var.b;
                    boolean zI = qc5Var.i(gt2Var);
                    Object objS = qc5Var.S();
                    if (zI || objS == s43.a) {
                        objS = new ze2(gt2Var, 5);
                        qc5Var.o0(objS);
                    }
                    zk2.d(cl2Var, nc6Var, dm2Var, d, g9cVar, y28Var, (Function1) objS, bb5Var, function1, qc5Var, 512);
                } else {
                    qc5Var.Y();
                }
                return iic.a;
            case 1:
                dm2 dm2Var2 = (dm2) this.b;
                jh2 jh2Var = (jh2) this.d;
                String str2 = (String) this.e;
                Function1 function2 = (Function1) this.c;
                y28 y28Var2 = (y28) this.f;
                ma5 ma5Var = (ma5) this.g;
                z23 z23Var = (z23) this.X;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                qc5 qc5Var2 = (qc5) composer2;
                if (qc5Var2.V(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    oh2 oh2Var = dm2Var2.c;
                    boolean zI2 = qc5Var2.i(dm2Var2);
                    Object objS2 = qc5Var2.S();
                    if (zI2 || objS2 == s43.a) {
                        objS2 = new ul2(dm2Var2, objArr == true ? 1 : 0);
                        qc5Var2.o0(objS2);
                    }
                    mx1.l(oh2Var, jh2Var, (Function1) objS2, xse.k(-423009353, new v60(str2, dm2Var2, function2, y28Var2, ma5Var, z23Var, 7), qc5Var2), qc5Var2, 3072);
                } else {
                    qc5Var2.Y();
                }
                return iic.a;
            case 2:
                r26 r26Var = (r26) this.d;
                yaa yaaVar = (yaa) this.e;
                poa poaVar = (poa) this.b;
                Object ev9Var = (c) this.f;
                qoa qoaVar = (qoa) this.g;
                String str3 = (String) this.X;
                fm6 fm6Var = (fm6) this.c;
                String str4 = (String) obj;
                eoa eoaVar = (eoa) obj2;
                str4.getClass();
                eoaVar.getClass();
                Object obj3 = ((AtomicReference) r26Var.b).get();
                hoa hoaVar = hoa.b;
                if (obj3 == hoaVar) {
                    try {
                        if (goa.a.contains(str4)) {
                            ev9Var = goa.c(str4, eoaVar, yaaVar);
                        } else {
                            if (!poa.f.contains(str4)) {
                                switch (str4.hashCode()) {
                                    case -235365105:
                                        if (str4.equals("publish")) {
                                            Object obj4 = eoaVar.a.get("fields");
                                            c cVar = obj4 instanceof c ? (c) obj4 : null;
                                            Object objP = cVar != null ? jq7.p(cVar) : cn4.a;
                                            if (((AtomicReference) r26Var.b).get() != hoaVar) {
                                                z = false;
                                            }
                                            if (z) {
                                                fm6Var.invoke(objP);
                                            }
                                            ev9Var = JsonNull.INSTANCE;
                                            break;
                                        }
                                        int i = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str4));
                                    case 107332:
                                        if (str4.equals("log")) {
                                            eoaVar.i("message");
                                            Log.i("SecureBridgeHost", "program log");
                                            ev9Var = JsonNull.INSTANCE;
                                            break;
                                        }
                                        int i2 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str4));
                                    case 105010972:
                                        if (str4.equals("nowMs")) {
                                            ev9Var = tn6.b(Long.valueOf(System.currentTimeMillis()));
                                            break;
                                        }
                                        int i3 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str4));
                                    case 780852260:
                                        if (str4.equals("deviceInfo")) {
                                            break;
                                        }
                                        int i4 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str4));
                                    case 1717135029:
                                        if (str4.equals("storeGet")) {
                                            String strJ = eoaVar.j("key");
                                            qoaVar.getClass();
                                            str3.getClass();
                                            synchronized (qoaVar.b) {
                                                str = (String) qoaVar.d(str3).get(strJ);
                                            }
                                            if (str == null || (objC = tn6.c(str)) == null) {
                                                objC = JsonNull.INSTANCE;
                                            }
                                            ev9Var = objC;
                                            break;
                                        }
                                        int i5 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str4));
                                    case 1717146561:
                                        if (str4.equals("storeSet")) {
                                            qoaVar.c(str3, eoaVar.j("key"), eoaVar.i("value"));
                                            ev9Var = JsonNull.INSTANCE;
                                            break;
                                        }
                                        int i6 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str4));
                                    default:
                                        int i7 = SecureBridgeError.c;
                                        throw new SecureBridgeError("invalid_argument", "unknown operation ".concat(str4));
                                }
                            }
                            ev9Var = poaVar.a(str4, eoaVar);
                        }
                    } catch (SecureBridgeError e) {
                        ev9Var = new ev9(e);
                    }
                } else {
                    ev9Var = new ev9(new SecureBridgeError("cancelled", ""));
                }
                return new gv9(ev9Var);
            default:
                ((Integer) obj2).getClass();
                vkf.a((ma5) this.d, (ma5) this.e, (am9) this.b, (y28) this.f, (Map) this.g, (ma5) this.X, (z23) this.c, (Composer) obj, bc3.h(1572865));
                return iic.a;
        }
    }

    public /* synthetic */ ej2(ma5 ma5Var, ma5 ma5Var2, am9 am9Var, y28 y28Var, Map map, ma5 ma5Var3, z23 z23Var, int i) {
        this.a = 3;
        this.d = ma5Var;
        this.e = ma5Var2;
        this.b = am9Var;
        this.f = y28Var;
        this.g = map;
        this.X = ma5Var3;
        this.c = z23Var;
    }

    public /* synthetic */ ej2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Function1 function1, int i) {
        this.a = i;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
        this.g = obj5;
        this.X = obj6;
        this.c = function1;
    }
}
