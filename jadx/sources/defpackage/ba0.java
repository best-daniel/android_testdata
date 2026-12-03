package defpackage;

import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ba0 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ea0 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba0(ea0 ea0Var, File file, String str, String str2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = ea0Var;
        this.c = file;
        this.d = str;
        this.e = str2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new ba0(this.b, this.c, this.d, this.e, jf3Var, 0);
            case 1:
                return new ba0(this.b, this.c, this.d, this.e, jf3Var, 1);
            default:
                return new ba0(this.b, this.c, this.d, this.e, jf3Var, 2);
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
                break;
            case 1:
                break;
        }
        return ((ba0) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws IOException {
        int i = this.a;
        String str = this.e;
        String str2 = this.d;
        File file = this.c;
        ea0 ea0Var = this.b;
        switch (i) {
            case 0:
                mwc.g(obj);
                File fileH = ea0Var.h(str2, str);
                fileH.delete();
                sz4.g(file, fileH);
                return fileH;
            case 1:
                mwc.g(obj);
                File fileH2 = ea0Var.h(str2, str);
                fileH2.delete();
                sz4.g(file, fileH2);
                return fileH2;
            default:
                mwc.g(obj);
                ea0Var.a.g(file, str2);
                File fileL = ea0Var.a.l(str2);
                File fileH3 = ea0Var.h(str2, str);
                fileH3.delete();
                sz4.g(fileL, fileH3);
                return fileH3;
        }
    }
}
