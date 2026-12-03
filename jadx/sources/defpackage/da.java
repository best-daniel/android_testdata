package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class da extends utb implements Function1 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(ek8 ek8Var, rj8 rj8Var, zna znaVar, String str, jf3 jf3Var) {
        super(1, jf3Var);
        this.a = 9;
        this.c = ek8Var;
        this.d = rj8Var;
        this.f = znaVar;
        this.e = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                return new da((Function3) this.d, (String) obj2, (String) obj, jf3Var, 0);
            case 1:
                return new da((p73) this.c, (oo9) this.d, (q44) obj2, (m54) obj, jf3Var, 1);
            case 2:
                return new da((oo9) this.d, (gq3) obj2, (mo9) obj, jf3Var, 2);
            case 3:
                return new da((gq3) this.d, (lh3) obj2, (bb5) obj, jf3Var, 3);
            case 4:
                return new da((mz3) obj, (String) obj2, jf3Var);
            case 5:
                return new da((rz4) obj2, obj, jf3Var);
            case 6:
                return new da((yn7) this.c, (byte[]) this.d, (String) obj2, (String) obj, jf3Var, 6);
            case 7:
                return new da((oo9) this.d, (ek8) obj, (String) obj2, jf3Var);
            case 8:
                return new da((ki7) this.c, (ek8) this.d, (oo9) obj2, (oo9) obj, jf3Var, 8);
            case 9:
                return new da((ek8) this.c, (rj8) this.d, (zna) obj, (String) obj2, jf3Var);
            case 10:
                return new da((v1b) this.c, (String) obj2, (String) obj, (String) this.d, jf3Var);
            default:
                return new da((v1b) this.c, (String) obj2, (Map) this.d, (ma5) obj, jf3Var);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        jf3 jf3Var = (jf3) obj;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
        }
        return ((da) create(jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:142:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:145:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:148:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:151:0x02d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:154:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:176:0x0341  */
    /* JADX WARN: Code duplicated, block: B:179:0x0349  */
    /* JADX WARN: Code duplicated, block: B:181:0x0351  */
    /* JADX WARN: Code duplicated, block: B:185:0x035f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0453  */
    /* JADX WARN: Code duplicated, block: B:239:0x045c  */
    /* JADX WARN: Code duplicated, block: B:240:0x046b  */
    /* JADX WARN: Code duplicated, block: B:242:0x0473  */
    /* JADX WARN: Code duplicated, block: B:244:0x047b  */
    /* JADX WARN: Code duplicated, block: B:250:0x0488 A[Catch: all -> 0x04b9, TRY_ENTER, TryCatch #4 {, blocks: (B:246:0x0482, B:250:0x0488, B:252:0x0492, B:256:0x049e, B:257:0x04af, B:259:0x04b5, B:263:0x04bc, B:264:0x04bf, B:270:0x04ed), top: B:297:0x0482, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:259:0x04b5 A[Catch: all -> 0x04b9, TRY_LEAVE, TryCatch #4 {, blocks: (B:246:0x0482, B:250:0x0488, B:252:0x0492, B:256:0x049e, B:257:0x04af, B:259:0x04b5, B:263:0x04bc, B:264:0x04bf, B:270:0x04ed), top: B:297:0x0482, inners: #7 }] */
    /* JADX WARN: Code duplicated, block: B:276:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:297:0x0482 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x04bc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0359, code lost:
    
        if (r0.i(r14, true, r13) == r6) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x03e3, code lost:
    
        if (r14 == r7) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x042d, code lost:
    
        if (r14 == r0) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x04e2, code lost:
    
        if (r14 == r0) goto L268;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 1372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.da.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(rz4 rz4Var, Object obj, jf3 jf3Var) {
        super(1, jf3Var);
        this.a = 5;
        this.e = rz4Var;
        this.f = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(mz3 mz3Var, String str, jf3 jf3Var) {
        super(1, jf3Var);
        this.a = 4;
        this.f = mz3Var;
        this.e = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(oo9 oo9Var, ek8 ek8Var, String str, jf3 jf3Var) {
        super(1, jf3Var);
        this.a = 7;
        this.d = oo9Var;
        this.f = ek8Var;
        this.e = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(v1b v1bVar, String str, String str2, String str3, jf3 jf3Var) {
        super(1, jf3Var);
        this.a = 10;
        this.c = v1bVar;
        this.e = str;
        this.f = str2;
        this.d = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(v1b v1bVar, String str, Map map, ma5 ma5Var, jf3 jf3Var) {
        super(1, jf3Var);
        this.a = 11;
        this.c = v1bVar;
        this.e = str;
        this.d = map;
        this.f = ma5Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da(Object obj, Object obj2, Object obj3, Object obj4, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
