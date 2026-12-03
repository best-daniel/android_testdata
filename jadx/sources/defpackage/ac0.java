package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import com.pickle.client.interpreter.bundle.DefinitionBundleStore$LoadFailure;
import com.pickle.client.interpreter.bundle.DefinitionBundleStore$WriteFailure;
import com.pickle.client.interpreter.bundle.DefinitionDeliveryError;
import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ac0 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac0(byte[] bArr, k14 k14Var, String str, vy3 vy3Var, mz3 mz3Var, String str2, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 1;
        this.b = bArr;
        this.c = k14Var;
        this.d = str;
        this.e = vy3Var;
        this.f = mz3Var;
        this.g = str2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (i) {
            case 0:
                ac0 ac0Var = new ac0((List) obj6, (ContentResolver) obj5, (xb0) obj4, (File) obj3, (o90) obj2, jf3Var, 0);
                ac0Var.b = obj;
                return ac0Var;
            case 1:
                return new ac0((byte[]) this.b, (k14) obj6, (String) obj5, (vy3) obj4, (mz3) obj3, (String) obj2, jf3Var);
            default:
                ac0 ac0Var2 = new ac0((v1b) obj6, (z68) obj5, (w10) obj4, (z68) obj3, (lha) obj2, jf3Var, 2);
                ac0Var2.b = obj;
                return ac0Var2;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws DefinitionBundleStore$LoadFailure, DefinitionBundleStore$WriteFailure {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                ((ac0) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            case 1:
                return ((ac0) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            default:
                ((ac0) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return iicVar;
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws DefinitionBundleStore$LoadFailure, DefinitionBundleStore$WriteFailure {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = 0;
        int i3 = 1;
        jf3 jf3Var = null;
        int i4 = 2;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        switch (i) {
            case 0:
                xh3 xh3Var = (xh3) this.b;
                mwc.g(obj);
                mo9 mo9Var = new mo9();
                List<Uri> list = (List) obj6;
                mo9Var.a = list.size();
                for (Uri uri : list) {
                    fv3 fv3Var = q84.a;
                    wye.e(xh3Var, in7.a, null, new zr((ContentResolver) obj5, uri, (xb0) obj4, (File) obj3, (o90) obj2, mo9Var, null, 2), 2);
                }
                return iicVar;
            case 1:
                mwc.g(obj);
                byte[] bArr = (byte[]) this.b;
                k14 k14Var = (k14) obj6;
                String str = (String) obj5;
                vy3 vy3Var = (vy3) obj4;
                xhc xhcVar = ((mz3) obj3).a;
                String str2 = (String) obj2;
                long jNanoTime = System.nanoTime();
                try {
                    nz3 nz3VarI = omf.i(bArr);
                    k14 k14Var2 = nz3VarI.a.b;
                    if (k14Var2 != k14Var) {
                        throw new DefinitionBundleStore$LoadFailure(px3.j("manifest tier ", k14Var2.a, " on the ", k14Var.a, " route"), false);
                    }
                    zr2 zr2Var = vy3Var.a;
                    nz3 nz3VarP = zr2Var.p(nz3VarI);
                    if (nz3VarP == null) {
                        throw new DefinitionBundleStore$LoadFailure("chunks named by the manifest are not all held", true);
                    }
                    ymf ymfVarO = mmf.o(nz3VarP, vy3Var);
                    cy2 cy2VarQ = mmf.q(ymfVarO, xhcVar, str2, vy3Var.f);
                    long jNanoTime2 = System.nanoTime();
                    try {
                        zr2Var.Q(nz3VarP, str);
                        if (k14Var == k14.Account) {
                            zr2Var.A().z();
                        }
                        return new wy3(nz3VarP, ymfVarO, cy2VarQ, nz3VarI.b.size(), (jNanoTime2 - jNanoTime) / 1000000.0d, (System.nanoTime() - jNanoTime2) / 1000000.0d);
                    } catch (Exception e) {
                        String message = e.getMessage();
                        if (message == null) {
                            message = e.toString();
                        }
                        message.getClass();
                        throw new DefinitionBundleStore$WriteFailure(message);
                    }
                } catch (DefinitionDeliveryError e2) {
                    String message2 = e2.getMessage();
                    if (message2 == null) {
                        message2 = e2.toString();
                    }
                    throw new DefinitionBundleStore$LoadFailure(message2, false);
                }
            default:
                xh3 xh3Var2 = (xh3) this.b;
                mwc.g(obj);
                v1b v1bVar = (v1b) obj6;
                z68 z68Var = (z68) obj5;
                w10 w10Var = (w10) obj4;
                wye.e(xh3Var2, null, null, new z0a(v1bVar, z68Var, w10Var, (jf3) null), 3);
                z68 z68Var2 = (z68) obj3;
                wye.e(xh3Var2, null, null, new c70(w10Var, z68Var2, jf3Var, 3), 3);
                wye.e(xh3Var2, null, null, new c70(w10Var, z68Var2, jf3Var, 4), 3);
                wye.e(xh3Var2, null, null, new c70(w10Var, z68Var2, jf3Var, 5), 3);
                wye.e(xh3Var2, null, null, new c70(w10Var, z68Var2, jf3Var, 6), 3);
                wye.e(xh3Var2, null, null, new c70(w10Var, z68Var2, jf3Var, 7), 3);
                wye.e(xh3Var2, null, null, new c70(w10Var, z68Var2, jf3Var, 8), 3);
                wye.e(xh3Var2, null, null, new c70(w10Var, z68Var2, jf3Var, 9), 3);
                lha lhaVar = (lha) obj2;
                wye.e(xh3Var2, null, null, new y0a(z68Var, lhaVar, jf3Var, i3), 3);
                wye.e(xh3Var2, null, null, new y0a(z68Var2, lhaVar, jf3Var, i2), 3);
                wye.e(xh3Var2, null, null, new z0a(v1bVar, w10Var, z68Var2, (jf3) null), 3);
                wye.e(xh3Var2, null, null, new c70(w10Var, z68Var2, jf3Var, i4), 3);
                wye.e(xh3Var2, null, null, new b70(v1bVar, z68Var2, null, 2), 3);
                wye.e(xh3Var2, null, null, new b70(v1bVar, z68Var2, null, 3), 3);
                wye.e(xh3Var2, null, null, new b70(v1bVar, z68Var2, null, 4), 3);
                return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ac0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }
}
