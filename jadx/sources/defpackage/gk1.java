package defpackage;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gk1 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk1(Object obj, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                return new gk1((lv9) this.c, (hk1) obj2, jf3Var, 0);
            case 1:
                return new gk1((List) this.c, (jk1) obj2, jf3Var, 1);
            case 2:
                gk1 gk1Var = new gk1((zo1) obj2, jf3Var, 2);
                gk1Var.c = obj;
                return gk1Var;
            case 3:
                gk1 gk1Var2 = new gk1((cp1) obj2, jf3Var, 3);
                gk1Var2.c = obj;
                return gk1Var2;
            case 4:
                return new gk1((u25) this.c, (qua) obj2, jf3Var, 4);
            case 5:
                return new gk1((yr) this.c, (w28) obj2, jf3Var, 5);
            case 6:
                return new gk1((px1) obj2, jf3Var, 6);
            case 7:
                return new gk1((bz1) this.c, (ma5) obj2, jf3Var, 7);
            case 8:
                return new gk1((v44) this.c, (wx3[]) obj2, jf3Var, 8);
            case 9:
                return new gk1((wx3) this.c, (y68) obj2, jf3Var, 9);
            case 10:
                gk1 gk1Var3 = new gk1((Function1) obj2, jf3Var, 10);
                gk1Var3.c = obj;
                return gk1Var3;
            case 11:
                return new gk1((y68) this.c, (y68) obj2, jf3Var, 11);
            case 12:
                return new gk1((ws6) this.c, (f82) obj2, jf3Var, 12);
            case 13:
                gk1 gk1Var4 = new gk1((tb2) obj2, jf3Var, 13);
                gk1Var4.c = obj;
                return gk1Var4;
            case 14:
                return new gk1((dc2) this.c, (String) obj2, jf3Var, 14);
            case 15:
                return new gk1((yr) this.c, (mo9) obj2, jf3Var, 15);
            case 16:
                return new gk1((yr) this.c, (wec) obj2, jf3Var, 16);
            case 17:
                return new gk1((x23) this.c, (ma5) obj2, jf3Var, 17);
            case 18:
                return new gk1((yr) this.c, (cl2) obj2, jf3Var, 18);
            case 19:
                return new gk1((h9d) this.c, (cl2) obj2, jf3Var, 19);
            case 20:
                return new gk1((hn2) this.c, (LocalDate) obj2, jf3Var, 20);
            case 21:
                return new gk1((hn2) obj2, jf3Var, 21);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new gk1((jn2) this.c, (id0) obj2, jf3Var, 22);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                gk1 gk1Var5 = new gk1((lo2) obj2, jf3Var, 23);
                gk1Var5.c = obj;
                return gk1Var5;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new gk1((c43) obj2, jf3Var, 24);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new gk1((g43) this.c, (Runnable) obj2, jf3Var, 25);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new gk1((p73) this.c, (uy7) obj2, jf3Var, 26);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new gk1((p73) this.c, (ArrayList) obj2, jf3Var, 27);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new gk1((bh1) this.c, (p73) obj2, jf3Var, 28);
            default:
                return new gk1((p73) this.c, (List) obj2, jf3Var, 29);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((gk1) create((wa9) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((gk1) create((x25) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 5:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 10:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 12:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 14:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 15:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 16:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 17:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 18:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 19:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 20:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 21:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3.a;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((gk1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x02d2, code lost:
    
        if (r0 == r12) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x06c3, code lost:
    
        if (defpackage.sbf.g(1000, r2, r18) == r12) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0815, code lost:
    
        if (r0.join(r18) == r12) goto L441;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 2190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gk1(Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
    }
}
