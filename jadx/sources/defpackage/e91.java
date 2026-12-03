package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e91 extends utb implements Function1 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e91(int i, jf3 jf3Var, int i2) {
        super(i, jf3Var);
        this.a = i2;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new e91(1, jf3Var, 0);
            case 1:
                return new e91(1, jf3Var, 1);
            default:
                return new e91(1, jf3Var, 2);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        jf3 jf3Var = (jf3) obj;
        switch (i) {
            case 0:
                ((e91) create(jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            case 1:
                ((e91) create(jf3Var)).invokeSuspend(iicVar);
                return iicVar;
            default:
                ((e91) create(jf3Var)).invokeSuspend(iicVar);
                return "window.pickleArtifactLeave&&window.pickleArtifactLeave();";
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                mwc.g(obj);
                return iicVar;
            case 1:
                mwc.g(obj);
                return iicVar;
            default:
                mwc.g(obj);
                return "window.pickleArtifactLeave&&window.pickleArtifactLeave();";
        }
    }
}
