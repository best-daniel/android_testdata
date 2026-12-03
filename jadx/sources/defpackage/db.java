package defpackage;

import android.app.Application;
import android.telecom.DisconnectCause;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class db extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(int i, h91 h91Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 8;
        this.b = i;
        this.c = h91Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                return new db((eb) obj2, jf3Var, 0);
            case 1:
                return new db((es) obj2, jf3Var, 1);
            case 2:
                return new db((gs) obj2, jf3Var, 2);
            case 3:
                return new db((ls) obj2, jf3Var, 3);
            case 4:
                return new db((Application) obj2, jf3Var, 4);
            case 5:
                return new db((r20) obj2, jf3Var, 5);
            case 6:
                return new db((hxa) obj2, jf3Var, 6);
            case 7:
                return new db((x7a) obj2, jf3Var, 7);
            case 8:
                return new db(this.b, (h91) obj2, jf3Var);
            case 9:
                return new db((ab1) obj2, jf3Var, 9);
            case 10:
                return new db((bc1) obj2, jf3Var, 10);
            case 11:
                return new db((bh1) obj2, jf3Var, 11);
            case 12:
                return new db((bk) obj2, jf3Var, 12);
            case 13:
                return new db((ui1) obj2, jf3Var, 13);
            case 14:
                return new db((lv9) obj2, jf3Var, 14);
            case 15:
                return new db((y68) obj2, jf3Var, 15);
            case 16:
                return new db((tm1) obj2, jf3Var, 16);
            case 17:
                return new db((km1) obj2, jf3Var, 17);
            case 18:
                return new db((ss1) obj2, jf3Var, 18);
            case 19:
                return new db((px1) obj2, jf3Var, 19);
            case 20:
                return new db((hf0) obj2, jf3Var, 20);
            case 21:
                return new db((bz1) obj2, jf3Var, 21);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new db((f82) obj2, jf3Var, 22);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new db((nc6) obj2, jf3Var, 23);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new db((kx2) obj2, jf3Var, 24);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new db((z43) obj2, jf3Var, 25);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new db((os3) obj2, jf3Var, 26);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new db((re0) obj2, jf3Var, 27);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new db((qm6) obj2, jf3Var, 28);
            default:
                return new db((s54) obj2, jf3Var, 29);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 5:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                ((db) create((DisconnectCause) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 9:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 10:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 12:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 14:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 15:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 16:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 17:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 18:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 19:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 20:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 21:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((db) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:169:0x0356, code lost:
    
        if (r0 == r8) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f8, code lost:
    
        if (defpackage.yr.a(r0, r2, r1, null, null, r20, 12) == r8) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:169:0x0356 -> B:171:0x035a). Please report as a decompilation issue!!! */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.db.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ db(Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
    }
}
