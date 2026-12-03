package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ia extends utb implements Function1 {
    public int a;
    public int b;
    public Iterator c;
    public kda d;
    public int e;
    public final /* synthetic */ ArrayList f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(ArrayList arrayList, jf3 jf3Var) {
        super(1, jf3Var);
        this.f = arrayList;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new ia(this.f, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ia) create((jf3) obj)).invokeSuspend(iic.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:13:0x0051 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:14:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0060
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            int r0 = r7.e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 != r2) goto L14
            int r0 = r7.b
            int r3 = r7.a
            kda r4 = r7.d
            java.util.Iterator r5 = r7.c
            defpackage.mwc.g(r8)
            goto L52
        L14:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r7)
            r7 = 0
            return r7
        L1b:
            defpackage.mwc.g(r8)
            java.util.ArrayList r8 = r7.f
            java.util.Iterator r8 = r8.iterator()
            r5 = r8
            r3 = r2
        L26:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L78
            java.lang.Object r8 = r5.next()
            lr8 r8 = (defpackage.lr8) r8
            java.lang.Object r0 = r8.a
            r4 = r0
            kda r4 = (defpackage.kda) r4
            java.lang.Object r8 = r8.b
            java.lang.Number r8 = (java.lang.Number) r8
            int r0 = r8.intValue()
            r7.c = r5
            r7.d = r4
            r7.a = r3
            r7.b = r0
            r7.e = r2
            java.lang.Object r8 = r4.e(r0, r7)
            zh3 r6 = defpackage.zh3.a
            if (r8 != r6) goto L52
            return r6
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L26
            lr8 r8 = r4.r
            if (r8 != 0) goto L60
        L5e:
            r8 = r1
            goto L74
        L60:
            java.lang.Object r4 = r8.a
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 > r0) goto L6b
            goto L5e
        L6b:
            java.lang.Object r8 = r8.b
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            r8 = r8 ^ r2
        L74:
            if (r8 == 0) goto L26
            r3 = r1
            goto L26
        L78:
            gj4 r7 = defpackage.jc6.d
            if (r3 == 0) goto L7d
            r1 = r2
        L7d:
            jc6 r7 = defpackage.gj4.q(r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ia.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
