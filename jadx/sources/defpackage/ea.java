package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ea extends utb implements Function1 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea(Object obj, Object obj2, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        Object obj = this.d;
        switch (i) {
            case 0:
                return new ea((bb5) this.c, (String) obj, jf3Var, 0);
            case 1:
                return new ea((wx3) obj, jf3Var, 1);
            case 2:
                return new ea((bb5) this.c, (mc6) obj, jf3Var, 2);
            case 3:
                return new ea((ej) this.c, (Function3) obj, jf3Var, 3);
            case 4:
                return new ea((fq) this.c, (r1c) obj, jf3Var, 4);
            case 5:
                return new ea((rq0) this.c, (qq0) obj, jf3Var, 5);
            case 6:
                return new ea((p73) obj, jf3Var, 6);
            case 7:
                return new ea((p73) this.c, (Map) obj, jf3Var, 7);
            case 8:
                return new ea((yaa) this.c, (String) obj, jf3Var, 8);
            case 9:
                return new ea((bca) this.c, (p73) obj, jf3Var, 9);
            case 10:
                return new ea((gq3) obj, jf3Var, 10);
            case 11:
                return new ea((bz4) obj, jf3Var, 11);
            case 12:
                return new ea((ux5) this.c, (rx5) obj, jf3Var, 12);
            case 13:
                return new ea((ek8) this.c, (svb) obj, jf3Var, 13);
            case 14:
                return new ea((ek8) this.c, (LinkedHashMap) obj, jf3Var, 14);
            case 15:
                return new ea((ek8) this.c, (String) obj, jf3Var, 15);
            case 16:
                return new ea((ek8) this.c, (ewb) obj, jf3Var, 16);
            case 17:
                return new ea((ek8) this.c, (fwb) obj, jf3Var, 17);
            case 18:
                return new ea((ek8) this.c, (awb) obj, jf3Var, 18);
            case 19:
                return new ea((ek8) this.c, (yub) obj, jf3Var, 19);
            case 20:
                return new ea((ek8) this.c, (bwb) obj, jf3Var, 20);
            case 21:
                return new ea((ek8) this.c, (jwb) obj, jf3Var, 21);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new ea((bb5) this.c, obj, jf3Var, 22);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new ea((d26) this.c, (String) obj, jf3Var, 23);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new ea((tb2) this.c, (ddb) obj, jf3Var, 24);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new ea((tb2) this.c, (List) obj, jf3Var, 25);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new ea((wkc) obj, jf3Var, 26);
            default:
                return new ea((wkc) this.c, (List) obj, jf3Var, 27);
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
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                break;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                break;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                break;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                break;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                break;
        }
        return ((ea) create(jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x014e A[Catch: CancellationException -> 0x00d3, TRY_ENTER, TryCatch #9 {CancellationException -> 0x00d3, blocks: (B:29:0x00cc, B:75:0x015c, B:77:0x017e, B:83:0x0187, B:84:0x018a, B:72:0x014e, B:76:0x015f, B:81:0x0185), top: B:496:0x00c2, inners: #2, #4 }] */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0473, code lost:
    
        if (r0 == r2) goto L270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x0505, code lost:
    
        if (r1 == r2) goto L306;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0158, code lost:
    
        if (r0 == r9) goto L74;
     */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2106
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ea(Object obj, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.d = obj;
    }
}
