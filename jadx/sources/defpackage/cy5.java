package defpackage;

import android.content.Intent;
import android.content.res.Configuration;
import android.view.textclassifier.TextClassifier;
import com.pickle.client.app.PickleApplication;
import com.pickle.client.platform.location.b;
import java.io.UnsupportedEncodingException;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cy5 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy5(Object obj, Object obj2, jf3 jf3Var, int i) {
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
                return new cy5((dy5) this.c, (ky5) obj2, jf3Var, 0);
            case 1:
                return new cy5((Configuration) this.c, (q58) obj2, jf3Var, 1);
            case 2:
                return new cy5((zf6) this.c, (uf6) obj2, jf3Var, 2);
            case 3:
                return new cy5((zf6) obj2, jf3Var, 3);
            case 4:
                return new cy5((zf6) this.c, (tf6) obj2, jf3Var, 4);
            case 5:
                return new cy5((bl6) this.c, (Function1) obj2, jf3Var, 5);
            case 6:
                return new cy5((f59) this.c, (dr8) obj2, jf3Var, 6);
            case 7:
                return new cy5((o17) this.c, (qn) obj2, jf3Var, 7);
            case 8:
                return new cy5((h77) this.c, obj2, jf3Var, 8);
            case 9:
                return new cy5((jg7) this.c, (s71) obj2, jf3Var, 9);
            case 10:
                cy5 cy5Var = new cy5((b) obj2, jf3Var, 10);
                cy5Var.c = obj;
                return cy5Var;
            case 11:
                return new cy5((PickleApplication) this.c, (Intent) obj2, jf3Var, 11);
            case 12:
                return new cy5((ny7) this.c, (un7) obj2, jf3Var, 12);
            case 13:
                return new cy5((zkb) this.c, (e28) obj2, jf3Var, 13);
            case 14:
                cy5 cy5Var2 = new cy5((h38) obj2, jf3Var, 14);
                cy5Var2.c = obj;
                return cy5Var2;
            case 15:
                return new cy5((zgb) obj2, jf3Var, 15);
            case 16:
                cy5 cy5Var3 = new cy5((j34) obj2, jf3Var, 16);
                cy5Var3.c = obj;
                return cy5Var3;
            case 17:
                return new cy5((kc8) this.c, (List) obj2, jf3Var, 17);
            case 18:
                cy5 cy5Var4 = new cy5((nd8) obj2, jf3Var, 18);
                cy5Var4.c = obj;
                return cy5Var4;
            case 19:
                return new cy5((kf8) this.c, (bb5) obj2, jf3Var, 19);
            case 20:
                cy5 cy5Var5 = new cy5((l21) obj2, jf3Var, 20);
                cy5Var5.c = obj;
                return cy5Var5;
            case 21:
                return new cy5((ek8) this.c, (rj8) obj2, jf3Var, 21);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new cy5((w10) this.c, (ek8) obj2, jf3Var, 22);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new cy5((bl8) this.c, (zp) obj2, jf3Var, 23);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new cy5((bb5) this.c, (sw8) obj2, jf3Var, 24);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new cy5((bh1) this.c, (ww8) obj2, jf3Var, 25);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new cy5((PickleApplication) this.c, (String) obj2, jf3Var, 26);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new cy5((PickleApplication) obj2, jf3Var, 27);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new cy5((TextClassifier) this.c, (bb5) obj2, jf3Var, 28);
            default:
                return new cy5((z29) this.c, (d29) obj2, jf3Var, 29);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws UnsupportedEncodingException {
        int i = this.a;
        zh3 zh3Var = zh3.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 5:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3Var;
            case 8:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 10:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 12:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3Var;
            case 14:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 15:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 16:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 17:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 18:
                return ((cy5) create((ud8) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 19:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 20:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 21:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3Var;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((cy5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:350:0x063a A[PHI: r1
      0x063a: PHI (r1v14 java.util.List) = (r1v13 java.util.List), (r1v48 java.util.List) binds: [B:348:0x0636, B:345:0x061d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:352:0x0644  */
    /* JADX WARN: Code duplicated, block: B:354:0x064e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0651  */
    /* JADX WARN: Code duplicated, block: B:358:0x0658  */
    /* JADX WARN: Code duplicated, block: B:361:0x0667  */
    /* JADX WARN: Code duplicated, block: B:363:0x067f  */
    /* JADX WARN: Code duplicated, block: B:365:0x0693  */
    /* JADX WARN: Code duplicated, block: B:367:0x06b8  */
    /* JADX WARN: Code duplicated, block: B:368:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:369:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:373:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:375:0x0701 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:376:0x0703  */
    /* JADX WARN: Code duplicated, block: B:378:0x0707  */
    /* JADX WARN: Code duplicated, block: B:382:0x0711  */
    /* JADX WARN: Code duplicated, block: B:383:0x0713  */
    /* JADX WARN: Code duplicated, block: B:386:0x0718  */
    /* JADX WARN: Code duplicated, block: B:388:0x0754  */
    /* JADX WARN: Code duplicated, block: B:389:0x0759  */
    /* JADX WARN: Code duplicated, block: B:394:0x0772  */
    /* JADX WARN: Code duplicated, block: B:514:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v110 */
    /* JADX WARN: Type inference failed for: r1v111 */
    /* JADX WARN: Type inference failed for: r1v74, types: [dm6] */
    /* JADX WARN: Type inference failed for: r1v77, types: [dm6] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:202:0x03df -> B:196:0x03ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:348:0x0636 -> B:350:0x063a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r20) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 2152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cy5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy5(Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
    }
}
