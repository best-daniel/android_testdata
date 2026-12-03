package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import io.livekit.android.room.c;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class er5 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ Object c;
    public Object d;
    public Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er5(l09 l09Var, int i, j09 j09Var, dt0 dt0Var, nr4 nr4Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 15;
        this.d = l09Var;
        this.b = i;
        this.e = j09Var;
        this.c = dt0Var;
        this.f = nr4Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    private final Object h(Object obj) {
        p5c p5cVar;
        long j;
        x48 x48Var;
        f5c f5cVar;
        oo9 oo9Var = (oo9) this.c;
        oo9 oo9Var2 = (oo9) this.e;
        no9 no9Var = (no9) this.f;
        ita itaVar = (ita) this.d;
        mta mtaVar = itaVar.a;
        int i = this.b;
        jf3 jf3Var = null;
        if (i == 0) {
            mwc.g(obj);
            o19 o19Var = itaVar.w;
            if (o19Var != null) {
                CharSequence charSequence = (CharSequence) oo9Var2.a;
                long j2 = ((p5c) oo9Var.a).a;
                this.b = 1;
                obj = (charSequence.length() == 0 || p5c.c(j2)) ? null : wye.g(o19Var.a, new er5(o19Var, new n19(charSequence, j2, o19Var, null), jf3Var, 17), this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                p5cVar = null;
            }
            iic iicVar = iic.a;
            if (p5cVar != null) {
                j = p5cVar.a;
                if (!p5c.a(oo9Var.a, j) && (x48Var = (x48) mtaVar.c.e(no9Var.a)) != null && x48Var.d() == oo9Var2.a && (f5cVar = (f5c) x48Var.c.invoke()) != null) {
                    int i2 = (int) (j >> 32);
                    isa isaVar = new isa(uve.c(f5cVar, i2), i2, no9Var.a);
                    int i3 = (int) (j & 4294967295L);
                    eu9 eu9VarC = uve.c(f5cVar, i3);
                    long j3 = no9Var.a;
                    jsa jsaVar = new jsa(isaVar, new isa(eu9VarC, i3, j3), false);
                    w58 w58Var = sk7.a;
                    w58 w58Var2 = new w58();
                    w58Var2.h(jsaVar, j3);
                    ((tbb) mtaVar.k).setValue(w58Var2);
                    itaVar.d.invoke(jsaVar);
                    itaVar.t = null;
                }
            }
            return iicVar;
        }
        if (i != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        p5cVar = (p5c) obj;
        iic iicVar2 = iic.a;
        if (p5cVar != null) {
            j = p5cVar.a;
            if (!p5c.a(oo9Var.a, j)) {
                int i4 = (int) (j >> 32);
                isa isaVar2 = new isa(uve.c(f5cVar, i4), i4, no9Var.a);
                int i5 = (int) (j & 4294967295L);
                eu9 eu9VarC2 = uve.c(f5cVar, i5);
                long j4 = no9Var.a;
                jsa jsaVar2 = new jsa(isaVar2, new isa(eu9VarC2, i5, j4), false);
                w58 w58Var3 = sk7.a;
                w58 w58Var4 = new w58();
                w58Var4.h(jsaVar2, j4);
                ((tbb) mtaVar.k).setValue(w58Var4);
                itaVar.d.invoke(jsaVar2);
                itaVar.t = null;
            }
        }
        return iicVar2;
    }

    private final Object p(Object obj) throws Throwable {
        x0b x0bVar;
        Throwable th;
        x0b x0bVar2;
        bb5 bb5Var;
        AtomicReference atomicReference = (AtomicReference) this.c;
        int i = this.b;
        zh3 zh3Var = zh3.a;
        try {
            try {
                if (i == 0) {
                    mwc.g(obj);
                    xh3 xh3Var = (xh3) this.d;
                    x0bVar = new x0b(xze.q(xh3Var.t()), ((Function1) this.e).invoke(xh3Var));
                    x0b x0bVar3 = (x0b) atomicReference.getAndSet(x0bVar);
                    if (x0bVar3 != null) {
                        dm6 dm6Var = x0bVar3.a;
                        this.d = x0bVar;
                        this.b = 1;
                        if (xze.l(dm6Var, this) != zh3Var) {
                        }
                    }
                    return zh3Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x0bVar2 = (x0b) this.d;
                    try {
                        mwc.g(obj);
                        while (!atomicReference.compareAndSet(x0bVar2, null) && atomicReference.get() == x0bVar2) {
                        }
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        while (!atomicReference.compareAndSet(x0bVar2, null) && atomicReference.get() == x0bVar2) {
                        }
                        throw th;
                    }
                }
                x0bVar = (x0b) this.d;
                mwc.g(obj);
                Object obj2 = x0bVar.b;
                this.d = x0bVar;
                this.b = 2;
                obj = bb5Var.invoke(obj2, this);
                if (obj != zh3Var) {
                    x0bVar2 = x0bVar;
                    while (!atomicReference.compareAndSet(x0bVar2, null)) {
                    }
                    return obj;
                }
                return zh3Var;
            } catch (Throwable th3) {
                th = th3;
                x0bVar2 = x0bVar;
                while (!atomicReference.compareAndSet(x0bVar2, null)) {
                }
                throw th;
            }
            bb5Var = (bb5) this.f;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [er5, jf3] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v3 */
    private final Object q(Object obj) throws Throwable {
        xx3 xx3Var;
        lx0 lx0Var = (lx0) this.c;
        xh3 xh3Var = (xh3) this.e;
        int i = this.b;
        jf3 jf3Var = null;
        try {
            if (i == 0) {
                mwc.g(obj);
                xx3 xx3VarA = wye.a(xh3Var, null, bi3.d, new wx9((xia) this.f, jf3Var, 14), 1);
                lx0Var.b = xx3VarA;
                try {
                    this.e = xh3Var;
                    this.d = xx3VarA;
                    this.b = 1;
                    Object objW = xx3VarA.w(this);
                    zh3 zh3Var = zh3.a;
                    if (objW == zh3Var) {
                        return zh3Var;
                    }
                    xx3Var = xx3VarA;
                    if (((xx3) lx0Var.b) == xx3Var) {
                        lx0Var.b = null;
                    }
                } catch (CancellationException unused) {
                    xx3Var = xx3VarA;
                    qkf.e(xh3Var);
                    if (((xx3) lx0Var.b) == xx3Var) {
                    }
                    return iic.a;
                } catch (Throwable th) {
                    th = th;
                    this = xx3VarA;
                    if (((xx3) lx0Var.b) == this) {
                        lx0Var.b = null;
                    }
                    throw th;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                xx3Var = (xx3) this.d;
                try {
                    mwc.g(obj);
                    if (((xx3) lx0Var.b) == xx3Var) {
                        lx0Var.b = null;
                    }
                } catch (CancellationException unused2) {
                    qkf.e(xh3Var);
                    if (((xx3) lx0Var.b) == xx3Var) {
                    }
                    return iic.a;
                }
            }
            return iic.a;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:7:0x0015, B:17:0x0039, B:19:0x0043, B:23:0x0059, B:14:0x002e), top: B:31:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x006a -> B:17:0x0039). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object s(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f
            ubc r0 = (defpackage.ubc) r0
            int r1 = r8.b
            r2 = 2
            r3 = 1
            r4 = 0
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L32
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r8.c
            xh3 r1 = (defpackage.xh3) r1
            defpackage.mwc.g(r9)     // Catch: java.lang.Throwable -> L1a
            r9 = r1
            goto L39
        L1a:
            r8 = move-exception
            goto L71
        L1c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r8)
            return r4
        L22:
            java.lang.Object r1 = r8.e
            yja r1 = (defpackage.yja) r1
            java.lang.Object r6 = r8.d
            ubc r6 = (defpackage.ubc) r6
            java.lang.Object r7 = r8.c
            xh3 r7 = (defpackage.xh3) r7
            defpackage.mwc.g(r9)     // Catch: java.lang.Throwable -> L1a
            goto L59
        L32:
            defpackage.mwc.g(r9)
            java.lang.Object r9 = r8.c
            xh3 r9 = (defpackage.xh3) r9
        L39:
            lh3 r1 = r9.t()     // Catch: java.lang.Throwable -> L1a
            boolean r1 = defpackage.xze.s(r1)     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L6c
            yja r1 = r0.a     // Catch: java.lang.Throwable -> L1a
            l21 r6 = r0.f     // Catch: java.lang.Throwable -> L1a
            r8.c = r9     // Catch: java.lang.Throwable -> L1a
            r8.d = r0     // Catch: java.lang.Throwable -> L1a
            r8.e = r1     // Catch: java.lang.Throwable -> L1a
            r8.b = r3     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r6 = r6.b(r8)     // Catch: java.lang.Throwable -> L1a
            if (r6 != r5) goto L56
            goto L69
        L56:
            r7 = r9
            r9 = r6
            r6 = r0
        L59:
            sbc r9 = (defpackage.sbc) r9     // Catch: java.lang.Throwable -> L1a
            r8.c = r7     // Catch: java.lang.Throwable -> L1a
            r8.d = r4     // Catch: java.lang.Throwable -> L1a
            r8.e = r4     // Catch: java.lang.Throwable -> L1a
            r8.b = r2     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r9 = r6.c(r1, r9, r8)     // Catch: java.lang.Throwable -> L1a
            if (r9 != r5) goto L6a
        L69:
            return r5
        L6a:
            r9 = r7
            goto L39
        L6c:
            r0.g = r4
            iic r8 = defpackage.iic.a
            return r8
        L71:
            r0.g = r4
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er5.s(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.f;
        switch (i) {
            case 0:
                return new er5((er5) this.d, (ur5) this.e, (fr5) this.c, (tr5) obj2, jf3Var, 0);
            case 1:
                return new er5((CompletableFuture) this.e, (fr5) this.c, (wr5) obj2, jf3Var, 1);
            case 2:
                return new er5((wt5) this.d, (yt5) this.e, (String) this.c, (wr5) obj2, jf3Var, 2);
            case 3:
                return new er5((CompletableFuture) this.e, (yx5) this.c, (wr5) obj2, jf3Var, 3);
            case 4:
                er5 er5Var = new er5((vu4) this.e, (Context) this.c, (rn7) obj2, jf3Var, 4);
                er5Var.d = obj;
                return er5Var;
            case 5:
                er5 er5Var2 = new er5((y68) this.c, (d86) obj2, jf3Var, 5);
                er5Var2.e = obj;
                return er5Var2;
            case 6:
                return new er5((String) this.d, (w4b) this.e, (rd6) this.c, (y68) obj2, jf3Var, 6);
            case 7:
                return new er5((mz3) this.d, (cy2) this.e, (nq4) this.c, (y68) obj2, jf3Var, 7);
            case 8:
                return new er5((apa) this.e, (String) this.c, (Map) obj2, jf3Var, 8);
            case 9:
                return new er5((ze7) this.d, (vf7) this.e, (oo9) this.c, (eg0) obj2, jf3Var, 9);
            case 10:
                return new er5((yt1) this.e, (yr) this.c, (y68) obj2, jf3Var, 10);
            case 11:
                er5 er5Var3 = new er5((uf5) this.c, (bb5) obj2, jf3Var, 11);
                er5Var3.e = obj;
                return er5Var3;
            case 12:
                er5 er5Var4 = new er5((tqa) this.e, (n98) this.c, (fdc) obj2, jf3Var, 12);
                er5Var4.d = obj;
                return er5Var4;
            case 13:
                return new er5((x35) this.d, (w10) this.e, (nk8) this.c, (ek8) obj2, jf3Var, 13);
            case 14:
                return new er5((x7a) this.d, (String) this.e, (Bitmap) this.c, (iz8) obj2, jf3Var, 14);
            case 15:
                return new er5((l09) this.d, this.b, (j09) this.e, (dt0) this.c, (nr4) obj2, jf3Var);
            case 16:
                er5 er5Var5 = new er5((l09) this.e, (y09) this.c, (pue) obj2, jf3Var, 16);
                er5Var5.d = obj;
                return er5Var5;
            case 17:
                return new er5((o19) this.c, (bb5) obj2, jf3Var, 17);
            case 18:
                return new er5((bs9) this.d, (String) this.e, (String) this.c, (List) obj2, jf3Var, 18);
            case 19:
                return new er5((n78) this.c, (bb5) obj2, jf3Var, 19);
            case 20:
                er5 er5Var6 = new er5((j27) this.e, (h27) this.c, (bb5) obj2, jf3Var, 20);
                er5Var6.d = obj;
                return er5Var6;
            case 21:
                er5 er5Var7 = new er5((lh3) this.e, (by9) this.c, (c) obj2, jf3Var, 21);
                er5Var7.d = obj;
                return er5Var7;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new er5((j27) this.d, (lha) this.e, (v1b) this.c, (w10) obj2, jf3Var, 22);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new er5((cqa) this.d, (String) this.e, (String) this.c, (i13) obj2, jf3Var, 23);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new er5((ita) this.d, (oo9) this.e, (oo9) this.c, (no9) obj2, jf3Var, 24);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                er5 er5Var8 = new er5((Function1) this.e, (AtomicReference) this.c, (bb5) obj2, jf3Var, 25);
                er5Var8.d = obj;
                return er5Var8;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new er5((rd6) this.d, (List) this.e, (nr4) this.c, (y68) obj2, jf3Var, 26);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                er5 er5Var9 = new er5((lx0) this.c, (xia) obj2, jf3Var, 27);
                er5Var9.e = obj;
                return er5Var9;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                er5 er5Var10 = new er5((ubc) obj2, jf3Var);
                er5Var10.c = obj;
                return er5Var10;
            default:
                return new er5((wkc) this.d, (nkc) this.e, (Map) this.c, (r63) obj2, jf3Var, 29);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        zh3 zh3Var = zh3.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((er5) create((ur5) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 5:
                ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3Var;
            case 6:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3Var;
            case 10:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 12:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 14:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 15:
                ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 16:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 17:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 18:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 19:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 20:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 21:
                return ((er5) create((h2a) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((er5) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:427:0x0916 A[PHI: r12 r13
      0x0916: PHI (r12v7 lo9) = (r12v5 lo9), (r12v6 lo9), (r12v6 lo9), (r12v9 lo9) binds: [B:426:0x0904, B:433:0x094c, B:435:0x0969, B:422:0x08e0] A[DONT_GENERATE, DONT_INLINE]
      0x0916: PHI (r13v2 xh3) = (r13v0 xh3), (r13v1 xh3), (r13v1 xh3), (r13v4 xh3) binds: [B:426:0x0904, B:433:0x094c, B:435:0x0969, B:422:0x08e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:429:0x0939  */
    /* JADX WARN: Code duplicated, block: B:432:0x0948 A[PHI: r12 r13
      0x0948: PHI (r12v6 lo9) = (r12v7 lo9), (r12v8 lo9) binds: [B:430:0x0945, B:425:0x08f6] A[DONT_GENERATE, DONT_INLINE]
      0x0948: PHI (r13v1 xh3) = (r13v2 xh3), (r13v3 xh3) binds: [B:430:0x0945, B:425:0x08f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:434:0x094e  */
    /* JADX WARN: Code duplicated, block: B:437:0x096d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v120 */
    /* JADX WARN: Type inference failed for: r1v121, types: [bb5] */
    /* JADX WARN: Type inference failed for: r1v165 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:345:0x076f -> B:347:0x0773). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:433:0x094c -> B:427:0x0916). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:435:0x0969 -> B:427:0x0916). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.er5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er5(ubc ubcVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 28;
        this.f = ubcVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er5(Object obj, Object obj2, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.f = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er5(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.e = obj;
        this.c = obj2;
        this.f = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ er5(Object obj, Object obj2, Object obj3, Object obj4, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
        this.f = obj4;
    }
}
