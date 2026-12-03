package defpackage;

import com.google.android.libraries.places.widget.model.SearchMediaOptions;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class csc extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ csc(Object obj, Object obj2, Object obj3, Object obj4, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (i) {
            case 0:
                csc cscVar = new csc((ucc) obj4, (td0) obj3, (Function1) obj2, jf3Var, 0);
                cscVar.c = obj;
                return cscVar;
            case 1:
                return new csc((ryc) this.c, (String) obj4, (dt0) obj3, (String) obj2, jf3Var, 1);
            case 2:
                return new csc((dm6) obj4, (ryc) obj3, (Map) obj2, jf3Var, 2);
            case 3:
                return new csc((oo9) this.c, (ym9) obj4, (a37) obj3, (h1d) obj2, jf3Var, 3);
            case 4:
                csc cscVar2 = new csc((hhf) obj4, (String) obj3, (qif) obj2, jf3Var, 4);
                cscVar2.c = obj;
                return cscVar2;
            default:
                csc cscVar3 = new csc((List) obj4, (ssf) obj3, (SearchMediaOptions) obj2, jf3Var, 5);
                cscVar3.c = obj;
                return cscVar3;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                return ((csc) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 1:
                ((csc) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
                return zh3.a;
            case 2:
                return ((csc) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 3:
                return ((csc) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            case 4:
                return ((csc) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
            default:
                return ((csc) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ef  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01e2, code lost:
    
        if (r0 == r10) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01bc, code lost:
    
        if (r1 == r10) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2, types: [dm6] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.csc.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ csc(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }
}
