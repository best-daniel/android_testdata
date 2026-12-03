package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class df2 extends utb implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 0;
    public Object b;
    public int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public Object f;
    public Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df2(Bitmap bitmap, int i, int i2, yc0 yc0Var, uc2 uc2Var, y68 y68Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.X = bitmap;
        this.d = i;
        this.e = i2;
        this.Y = yc0Var;
        this.Z = uc2Var;
        this.g = y68Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        switch (i) {
            case 0:
                y68 y68Var = (y68) this.g;
                df2 df2Var = new df2((Bitmap) obj4, this.d, this.e, (yc0) obj3, (uc2) obj2, y68Var, jf3Var);
                df2Var.b = obj;
                return df2Var;
            default:
                return new df2((ArrayList) obj4, this.d, this.e, (i13) obj3, (mmb) obj2, jf3Var);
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
        }
        return ((df2) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0186, code lost:
    
        if (r0 == r8) goto L81;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00e4, please report this as an issue */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public df2(ArrayList arrayList, int i, int i2, i13 i13Var, mmb mmbVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.X = arrayList;
        this.d = i;
        this.e = i2;
        this.Y = i13Var;
        this.Z = mmbVar;
    }
}
