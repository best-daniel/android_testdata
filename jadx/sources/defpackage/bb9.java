package defpackage;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bb9 implements l8 {
    public final /* synthetic */ int a = 0;
    public final String b;
    public final Object c;
    public final Object d;

    public bb9(mq1 mq1Var, nn6 nn6Var, String str) {
        mq1Var.getClass();
        nn6Var.getClass();
        str.getClass();
        this.c = mq1Var;
        this.d = nn6Var;
        this.b = str;
    }

    @Override // defpackage.l8
    public final Object a(r7 r7Var, jf3 jf3Var) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj = this.d;
        String str = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                mq1 mq1Var = (mq1) obj2;
                mq1Var.getClass();
                str.getClass();
                for (String str2 : mq1.b) {
                    rz rzVar = mq1Var.a;
                    List list = mq1.b;
                    rzVar.a(s4f.d(str2, str), null);
                }
                nn6 nn6Var = (nn6) obj;
                nn6Var.getClass();
                ((rz) nn6Var.a).a("profile.display_name.".concat(str), null);
                break;
            default:
                tfb tfbVar = (tfb) obj2;
                boolean zA = r7Var.a();
                qz qzVar = tfbVar.a;
                str.getClass();
                if (rg6.d(tfbVar.Z, str)) {
                    tfbVar.g();
                    tfbVar.Z = null;
                }
                if (zA) {
                    tfb.a0.getClass();
                    qzVar.a(tm6.a(str), null);
                    qzVar.a("social.requests_checked_at.".concat(str), null);
                }
                qc qcVar = (qc) obj;
                qcVar.b++;
                ((HashMap) qcVar.e).clear();
                ((vd3) qcVar.f).clear();
                ((y52) qcVar.g).g();
                break;
        }
        return iicVar;
    }

    public bb9(tfb tfbVar, qc qcVar, String str) {
        tfbVar.getClass();
        qcVar.getClass();
        str.getClass();
        this.c = tfbVar;
        this.d = qcVar;
        this.b = str;
    }
}
