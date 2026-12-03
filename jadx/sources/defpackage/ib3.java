package defpackage;

import android.content.Context;
import com.pickle.client.app.auth.i;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.b;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ib3 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ Object c;
    public Object d;
    public Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(Function1 function1, ByteBuffer byteBuffer, pk6 pk6Var, int i, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 20;
        this.d = function1;
        this.e = byteBuffer;
        this.c = pk6Var;
        this.b = i;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                ib3 ib3Var = new ib3((p73) obj2, jf3Var, 0);
                ib3Var.e = obj;
                return ib3Var;
            case 1:
                return new ib3((p73) obj2, (n20) this.e, (String) this.d, jf3Var);
            case 2:
                ib3 ib3Var2 = new ib3((gq3) obj2, jf3Var, 2);
                ib3Var2.e = obj;
                return ib3Var2;
            case 3:
                ib3 ib3Var3 = new ib3((gq3) this.d, (bb5) obj2, jf3Var, 3);
                ib3Var3.e = obj;
                return ib3Var3;
            case 4:
                ib3 ib3Var4 = new ib3((jv3) this.d, (bb5) obj2, jf3Var, 4);
                ib3Var4.e = obj;
                return ib3Var4;
            case 5:
                return new ib3((jv3) this.d, (f78) this.e, (bb5) obj2, jf3Var, 5);
            case 6:
                return new ib3((dy3) this.d, jf3Var, (Map) this.e, (r63) obj2, 6);
            case 7:
                return new ib3((dy3) this.d, jf3Var, (tb1) this.e, (Map) obj2, 7);
            case 8:
                ib3 ib3Var5 = new ib3((zb4) this.d, (jc4) obj2, jf3Var, 8);
                ib3Var5.e = obj;
                return ib3Var5;
            case 9:
                ib3 ib3Var6 = new ib3((jc4) this.d, (kb4) obj2, jf3Var, 9);
                ib3Var6.e = obj;
                return ib3Var6;
            case 10:
                ib3 ib3Var7 = new ib3((gm4) this.d, (Context) obj2, jf3Var, 10);
                ib3Var7.e = obj;
                return ib3Var7;
            case 11:
                ib3 ib3Var8 = new ib3((ds4) this.d, (Response) obj2, jf3Var, 11);
                ib3Var8.e = obj;
                return ib3Var8;
            case 12:
                ib3 ib3Var9 = new ib3((zkb) this.d, (oo3) obj2, jf3Var, 12);
                ib3Var9.e = obj;
                return ib3Var9;
            case 13:
                return new ib3((lh3) this.d, (u25) this.e, (va9) obj2, jf3Var, 13);
            case 14:
                return new ib3((r58) this.d, (hb6) this.e, (d94) obj2, jf3Var, 14);
            case 15:
                return new ib3((l21) obj2, jf3Var, 15);
            case 16:
                return new ib3(16, jf3Var, (ou5) this.e, (d76) obj2, (String) this.d);
            case 17:
                return new ib3((dy5) this.d, (nz5) this.e, (oy5) obj2, jf3Var, 17);
            case 18:
                return new ib3(18, jf3Var, (Function3) this.e, (Map) obj2, (String) this.d);
            case 19:
                return new ib3((zkb) this.d, (bra) this.e, (y68) obj2, jf3Var, 19);
            case 20:
                return new ib3((Function1) this.d, (ByteBuffer) this.e, (pk6) obj2, this.b, jf3Var);
            case 21:
                return new ib3((pk6) obj2, jf3Var, 21);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new ib3((bl6) this.d, (u69) obj2, this.e, jf3Var);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new ib3((bl6) this.d, (u69) this.e, (Long) obj2, jf3Var, 23);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new ib3((xr6) this.d, (y68) this.e, (y68) obj2, jf3Var, 24);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new ib3((zy6) this.d, (f05) this.e, (pi5) obj2, jf3Var, 25);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new ib3((i) this.e, (g23) obj2, (String) this.d, jf3Var);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new ib3((vf7) this.d, (n87) this.e, (z97) obj2, jf3Var, 27);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ib3 ib3Var10 = new ib3((pr7) this.d, (f05) obj2, jf3Var, 28);
                ib3Var10.e = obj;
                return ib3Var10;
            default:
                return new ib3((tqa) this.d, (y68) this.e, (mbb) obj2, jf3Var, 29);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((ib3) create((byte[]) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((ib3) create((x25) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((ib3) create((fja) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 5:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                return ((ib3) create((dj) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 10:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 12:
                return ((ib3) create((x25) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 14:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 15:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 16:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 17:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 18:
                return ((ib3) create((b) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 19:
                ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3.a;
            case 20:
                ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 21:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((ib3) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x04be */
    /* JADX WARN: Code duplicated, block: B:201:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ea A[Catch: all -> 0x04be, TryCatch #5 {, blocks: (B:192:0x04b8, B:202:0x04e2, B:204:0x04ea, B:205:0x04f7, B:212:0x0507, B:199:0x04d4, B:214:0x050a, B:216:0x050f, B:217:0x0510, B:198:0x04cf, B:206:0x04f8, B:208:0x04fe), top: B:491:0x04ac, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:208:0x04fe A[Catch: all -> 0x050e, TRY_LEAVE, TryCatch #4 {all -> 0x050e, blocks: (B:206:0x04f8, B:208:0x04fe), top: B:489:0x04f8, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x050a A[Catch: all -> 0x04be, TryCatch #5 {, blocks: (B:192:0x04b8, B:202:0x04e2, B:204:0x04ea, B:205:0x04f7, B:212:0x0507, B:199:0x04d4, B:214:0x050a, B:216:0x050f, B:217:0x0510, B:198:0x04cf, B:206:0x04f8, B:208:0x04fe), top: B:491:0x04ac, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:489:0x04f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:208:0x04fe, B:211:0x0506], limit reached: 550 */
    /* JADX WARN: Type inference failed for: r10v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r10v33, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v133 */
    /* JADX WARN: Type inference failed for: r2v134 */
    /* JADX WARN: Type inference failed for: r2v71, types: [wo1] */
    /* JADX WARN: Type inference failed for: r2v73, types: [l21] */
    /* JADX WARN: Type inference failed for: r2v74, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v75, types: [wo1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x0342 -> B:133:0x0346). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:200:0x04de -> B:202:0x04e2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(p73 p73Var, n20 n20Var, String str, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 1;
        this.c = p73Var;
        this.e = n20Var;
        this.d = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib3(dy3 dy3Var, jf3 jf3Var, Object obj, Object obj2, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = dy3Var;
        this.e = obj;
        this.c = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(bl6 bl6Var, u69 u69Var, Object obj, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 22;
        this.d = bl6Var;
        this.c = u69Var;
        this.e = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib3(i iVar, g23 g23Var, String str, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 26;
        this.e = iVar;
        this.c = g23Var;
        this.d = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib3(Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib3(Object obj, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.c = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib3(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib3(int i, jf3 jf3Var, Object obj, Object obj2, String str) {
        super(2, jf3Var);
        this.a = i;
        this.e = obj;
        this.d = str;
        this.c = obj2;
    }
}
