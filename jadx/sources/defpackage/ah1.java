package defpackage;

import android.content.Intent;
import com.pickle.client.app.MainActivity;
import com.pickle.client.app.PickleApplication;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ah1 extends utb implements bb5 {
    public final /* synthetic */ Object X;
    public Serializable Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a;
    public Object b;
    public int c;
    public /* synthetic */ Object d;
    public Object e;
    public Object f;
    public Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(j09 j09Var, String str, l09 l09Var, dt0 dt0Var, rd6 rd6Var, z80 z80Var, nr4 nr4Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 4;
        this.b = j09Var;
        this.e = str;
        this.f = l09Var;
        this.g = dt0Var;
        this.d = rd6Var;
        this.X = z80Var;
        this.Z = nr4Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.Z;
        Object obj3 = this.X;
        switch (i) {
            case 0:
                ah1 ah1Var = new ah1((bh1) obj3, (String) this.Y, (bk) obj2, jf3Var, 0);
                ah1Var.d = obj;
                return ah1Var;
            case 1:
                ah1 ah1Var2 = new ah1((ma5) obj3, (ArrayList) this.Y, (yo1) obj2, jf3Var, 1);
                ah1Var2.d = obj;
                return ah1Var2;
            case 2:
                ah1 ah1Var3 = new ah1((byte[]) this.e, (jq1) this.f, (qi6) this.g, (oo9) this.b, (uo5) obj3, (String) this.Y, (ro5) obj2, jf3Var);
                ah1Var3.d = obj;
                return ah1Var3;
            case 3:
                ah1 ah1Var4 = new ah1((PickleApplication) this.g, (MainActivity) obj3, (jo9) this.Y, (Intent) obj2, jf3Var);
                ah1Var4.d = obj;
                return ah1Var4;
            default:
                return new ah1((j09) this.b, (String) this.e, (l09) this.f, (dt0) this.g, (rd6) this.d, (z80) obj3, (nr4) obj2, jf3Var);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((ah1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((ah1) create((wa9) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((ah1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((ah1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((ah1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:223:0x064c A[Catch: all -> 0x05eb, TRY_ENTER, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:225:0x065b A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:228:0x066e A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:232:0x0685 A[Catch: all -> 0x05eb, TRY_ENTER, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:233:0x06be  */
    /* JADX WARN: Code duplicated, block: B:236:0x06ce A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:237:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:240:0x070d A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:241:0x0712 A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0718  */
    /* JADX WARN: Code duplicated, block: B:244:0x0719  */
    /* JADX WARN: Code duplicated, block: B:247:0x0722 A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:249:0x073c A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:252:0x0745 A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:255:0x074e A[Catch: all -> 0x05eb, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0757 A[Catch: all -> 0x05eb, TRY_LEAVE, TryCatch #1 {all -> 0x05eb, blocks: (B:215:0x05de, B:245:0x071e, B:247:0x0722, B:249:0x073c, B:250:0x073f, B:252:0x0745, B:253:0x0748, B:255:0x074e, B:256:0x0751, B:258:0x0757, B:223:0x064c, B:225:0x065b, B:226:0x0668, B:228:0x066e, B:229:0x067b, B:232:0x0685, B:234:0x06c8, B:236:0x06ce, B:238:0x06f4, B:240:0x070d, B:241:0x0712), top: B:267:0x05de }] */
    /* JADX WARN: Code duplicated, block: B:260:0x075c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [dm6] */
    /* JADX WARN: Type inference failed for: r0v12, types: [dm6] */
    /* JADX WARN: Type inference failed for: r0v6, types: [dm6, wx3] */
    /* JADX WARN: Type inference failed for: r0v8, types: [dm6, wx3] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v3, types: [jf3] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [jf3] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v5, types: [bk] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [jf3] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:244:0x0719 -> B:245:0x071e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 1924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ah1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(PickleApplication pickleApplication, MainActivity mainActivity, jo9 jo9Var, Intent intent, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 3;
        this.g = pickleApplication;
        this.X = mainActivity;
        this.Y = jo9Var;
        this.Z = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah1(Object obj, Serializable serializable, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.X = obj;
        this.Y = serializable;
        this.Z = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah1(byte[] bArr, jq1 jq1Var, qi6 qi6Var, oo9 oo9Var, uo5 uo5Var, String str, ro5 ro5Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 2;
        this.e = bArr;
        this.f = jq1Var;
        this.g = qi6Var;
        this.b = oo9Var;
        this.X = uo5Var;
        this.Y = str;
        this.Z = ro5Var;
    }
}
