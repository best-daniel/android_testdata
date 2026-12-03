package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fs1 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fs1(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    private final Object h(Object obj) {
        String str = (String) this.d;
        int i = this.b;
        if (i != 0) {
            if (i == 1) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        q7 q7Var = (q7) this.c;
        gca gcaVar = (gca) this.e;
        this.d = null;
        this.b = 1;
        Object objI = eb3.I(q7Var, gcaVar, str, this);
        zh3 zh3Var = zh3.a;
        return objI == zh3Var ? zh3Var : objI;
    }

    private final Object p(Object obj) {
        int i = this.b;
        if (i == 0) {
            mwc.g(obj);
            z9 z9Var = new z9((yaa) this.c, (String) this.d, (jyc) this.e, null, 5);
            this.b = 1;
            Object objQ = eb3.Q(z9Var, this);
            zh3 zh3Var = zh3.a;
            if (objQ == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.e;
        switch (i) {
            case 0:
                fs1 fs1Var = new fs1((File) obj2, jf3Var, 0);
                fs1Var.d = obj;
                return fs1Var;
            case 1:
                return new fs1((p32) this.c, (f05) this.d, (f05) obj2, jf3Var, 1);
            case 2:
                return new fs1((bb5) this.c, (String) this.d, (l42) obj2, jf3Var, 2);
            case 3:
                return new fs1((l42) this.c, (String) this.d, (d42) obj2, jf3Var, 3);
            case 4:
                return new fs1((File) obj2, (y68) this.d, jf3Var);
            case 5:
                return new fs1((f82) this.d, (b20) obj2, jf3Var, 5);
            case 6:
                return new fs1((tb2) this.c, (String) this.d, (fa2) obj2, jf3Var, 6);
            case 7:
                fs1 fs1Var2 = new fs1(this.c, jf3Var, false, obj2, 7);
                fs1Var2.d = obj;
                return fs1Var2;
            case 8:
                fs1 fs1Var3 = new fs1(this.c, jf3Var, false, obj2, 8);
                fs1Var3.d = obj;
                return fs1Var3;
            case 9:
                fs1 fs1Var4 = new fs1(this.c, jf3Var, false, obj2, 9);
                fs1Var4.d = obj;
                return fs1Var4;
            case 10:
                return new fs1((eq2) this.c, (fa2) this.d, (String) obj2, jf3Var, 10);
            case 11:
                return new fs1((fa2) this.c, (tb2) this.d, (jq2) obj2, jf3Var, 11);
            case 12:
                fs1 fs1Var5 = new fs1(this.c, jf3Var, false, obj2, 12);
                fs1Var5.d = obj;
                return fs1Var5;
            case 13:
                return new fs1(this.c, jf3Var, false, obj2, 13);
            case 14:
                return new fs1((bb5) this.c, (String) this.d, (dc2) obj2, jf3Var, 14);
            case 15:
                return new fs1((id0) this.c, (Context) this.d, (a37) obj2, jf3Var, 15);
            case 16:
                return new fs1((id0) this.c, (bb5) this.d, (y68) obj2, jf3Var, 16);
            case 17:
                return new fs1((o90) this.c, (Context) this.d, (Uri) obj2, jf3Var, 17);
            case 18:
                return new fs1((dm2) this.d, (Integer) obj2, jf3Var, 18);
            case 19:
                return new fs1((hn2) this.c, (String) this.d, (dz) obj2, jf3Var, 19);
            case 20:
                return new fs1((eq2) this.c, (tp2) this.d, (oo9) obj2, jf3Var, 20);
            case 21:
                fs1 fs1Var6 = new fs1(this.c, jf3Var, false, obj2, 21);
                fs1Var6.d = obj;
                return fs1Var6;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new fs1((xx3) this.d, (v8) obj2, jf3Var, 22);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                fs1 fs1Var7 = new fs1((p73) obj2, jf3Var, 23);
                fs1Var7.d = obj;
                return fs1Var7;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new fs1((bh1) this.c, (p73) this.d, (uz0) obj2, jf3Var, 24);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                fs1 fs1Var8 = new fs1(this.c, jf3Var, false, obj2, 25);
                fs1Var8.d = obj;
                return fs1Var8;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new fs1((el5) this.c, (p73) this.d, (String) obj2, jf3Var, 26);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                fs1 fs1Var9 = new fs1(this.c, jf3Var, false, obj2, 27);
                fs1Var9.d = obj;
                return fs1Var9;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new fs1((yaa) this.c, (String) this.d, (jyc) obj2, jf3Var, 28);
            default:
                return new fs1((yaa) this.c, (String) this.d, (String) obj2, jf3Var, 29);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((fs1) create((va9) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 5:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 10:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 12:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 14:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 15:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 16:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 17:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 18:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 19:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 20:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 21:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((fs1) create((String) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((fs1) create((String) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((fs1) create((String) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((fs1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:222:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:428:0x076b  */
    /* JADX WARN: Code duplicated, block: B:429:0x0773  */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0213, code lost:
    
        if (r0.c(r18) == r1) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x03dd, code lost:
    
        if (r2 == r1) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0796, code lost:
    
        if (defpackage.djf.g(getContext()).a(r1, r18) == r0) goto L431;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x0869, code lost:
    
        if (r3.d(r4, r7, r18) == r0) goto L474;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r10v34, types: [kotlinx.serialization.json.c] */
    /* JADX WARN: Type inference failed for: r10v72 */
    /* JADX WARN: Type inference failed for: r1v76, types: [oo9] */
    /* JADX WARN: Type inference failed for: r1v77, types: [oo9] */
    /* JADX WARN: Type inference failed for: r1v81, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v17, types: [int] */
    /* JADX WARN: Type inference failed for: r4v19, types: [fa2] */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fs1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fs1(Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.e = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fs1(Object obj, jf3 jf3Var, boolean z, Object obj2, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.e = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fs1(Object obj, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.e = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs1(File file, y68 y68Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 4;
        this.e = file;
        this.d = y68Var;
    }
}
