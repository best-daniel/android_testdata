package defpackage;

import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class af2 extends dv9 implements bb5 {
    public final /* synthetic */ Function1 A1;
    public final /* synthetic */ y68 B1;
    public final /* synthetic */ double X;
    public final /* synthetic */ yr Y;
    public final /* synthetic */ double Z;
    public b59 b;
    public Float c;
    public mo9 d;
    public int e;
    public /* synthetic */ Object f;
    public final /* synthetic */ int g;
    public final /* synthetic */ ArrayList y1;
    public final /* synthetic */ xh3 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af2(int i, double d, yr yrVar, double d2, ArrayList arrayList, xh3 xh3Var, Function1 function1, y68 y68Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.g = i;
        this.X = d;
        this.Y = yrVar;
        this.Z = d2;
        this.y1 = arrayList;
        this.z1 = xh3Var;
        this.A1 = function1;
        this.B1 = y68Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        af2 af2Var = new af2(this.g, this.X, this.Y, this.Z, this.y1, this.z1, this.A1, this.B1, jf3Var);
        af2Var.f = obj;
        return af2Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((af2) create((ztb) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r2 == r7) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r10 == r7) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        return r7;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0058 -> B:17:0x005b). Please report as a decompilation issue!!! */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.af2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
