package defpackage;

import android.location.Geocoder;
import android.net.Uri;
import io.livekit.android.room.a;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.Consumer;
import livekit.org.webrtc.SessionDescription;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a8 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(int i, jdc jdcVar, idc idcVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 7;
        this.c = i;
        this.d = jdcVar;
        this.e = idcVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                a8 a8Var = new a8((g8) obj2, jf3Var);
                a8Var.d = obj;
                return a8Var;
            case 1:
                return new a8((s81) this.d, this.c, (Consumer) obj2, jf3Var, 1);
            case 2:
                return new a8((List) this.d, jf3Var, (hk1) obj2, this.c);
            case 3:
                return new a8((yr) this.d, this.c, (y68) obj2, jf3Var, 3);
            case 4:
                return new a8((qc) this.d, (String) obj2, this.c, jf3Var, 4);
            case 5:
                return new a8((mz3) this.d, (ny3) obj2, this.c, jf3Var, 5);
            case 6:
                return new a8((m54) this.d, (String) obj2, this.c, jf3Var, 6);
            case 7:
                return new a8(this.c, (jdc) this.d, (idc) obj2, jf3Var);
            case 8:
                return new a8((ef7) this.d, (String) obj2, this.c, jf3Var, 8);
            case 9:
                return new a8((by8) this.d, (String) obj2, this.c, jf3Var, 9);
            case 10:
                return new a8((Geocoder) this.d, (String) obj2, this.c, jf3Var, 10);
            case 11:
                return new a8((xb9) this.d, this.c, (File) obj2, jf3Var, 11);
            case 12:
                return new a8((xb9) this.d, this.c, (Uri) obj2, jf3Var, 12);
            case 13:
                return new a8((a) this.d, (SessionDescription) obj2, this.c, jf3Var, 13);
            case 14:
                return new a8((yr) this.d, this.c, (ora) obj2, jf3Var, 14);
            case 15:
                return new a8((tfb) this.d, (LinkedHashSet) obj2, this.c, jf3Var, 15);
            default:
                return new a8((tfb) this.d, this.c, (peb) obj2, jf3Var, 16);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((a8) create((g8) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 5:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 10:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 12:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 14:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 15:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((a8) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:270:0x04e3 A[DONT_INVERT, PHI: r1 r2
      0x04e3: PHI (r1v2 java.lang.Object) = (r1v12 java.lang.Object), (r1v15 java.lang.Object) binds: [B:268:0x04e0, B:265:0x04ca] A[DONT_GENERATE, DONT_INLINE]
      0x04e3: PHI (r2v1 int) = (r2v3 int), (r2v5 int) binds: [B:268:0x04e0, B:265:0x04ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:271:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:348:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0127  */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0552, code lost:
    
        if (r1.invoke(r6, r24) == r8) goto L281;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:280:0x0552 -> B:282:0x0556). Please report as a decompilation issue!!! */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a8.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(g8 g8Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 0;
        this.e = g8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a8(Object obj, int i, Object obj2, jf3 jf3Var, int i2) {
        super(2, jf3Var);
        this.a = i2;
        this.d = obj;
        this.c = i;
        this.e = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a8(Object obj, Object obj2, int i, jf3 jf3Var, int i2) {
        super(2, jf3Var);
        this.a = i2;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(List list, jf3 jf3Var, hk1 hk1Var, int i) {
        super(2, jf3Var);
        this.a = 2;
        this.d = list;
        this.e = hk1Var;
        this.c = i;
    }
}
