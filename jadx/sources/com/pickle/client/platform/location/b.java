package com.pickle.client.platform.location;

import android.app.Application;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import defpackage.am9;
import defpackage.anf;
import defpackage.bn4;
import defpackage.cf3;
import defpackage.ch0;
import defpackage.clb;
import defpackage.cp6;
import defpackage.cy5;
import defpackage.dy6;
import defpackage.eh7;
import defpackage.ekb;
import defpackage.ep6;
import defpackage.fh7;
import defpackage.gh7;
import defpackage.hnf;
import defpackage.ho0;
import defpackage.ih7;
import defpackage.j;
import defpackage.ji1;
import defpackage.jp6;
import defpackage.kf3;
import defpackage.kh7;
import defpackage.kj;
import defpackage.kv2;
import defpackage.kxe;
import defpackage.lh7;
import defpackage.m64;
import defpackage.mwc;
import defpackage.nh7;
import defpackage.ny7;
import defpackage.oh7;
import defpackage.oq3;
import defpackage.pj1;
import defpackage.qh7;
import defpackage.qj1;
import defpackage.qz;
import defpackage.r26;
import defpackage.rg6;
import defpackage.tg7;
import defpackage.ti3;
import defpackage.w10;
import defpackage.ws5;
import defpackage.wy;
import defpackage.wye;
import defpackage.x95;
import defpackage.xg7;
import defpackage.xh3;
import defpackage.zh3;
import defpackage.zx4;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static final List v = kv2.n(Double.valueOf(1.0d), Double.valueOf(2.0d), Double.valueOf(4.0d), Double.valueOf(8.0d), Double.valueOf(15.0d), Double.valueOf(30.0d));
    public final Application a;
    public final ny7 b;
    public final a c;
    public final wy d;
    public final qz e;
    public final xh3 f;
    public final zx4 g;
    public final clb h;
    public final am9 i;
    public xg7 j;
    public boolean k;
    public boolean l;
    public boolean m;
    public xg7 n;
    public Long o;
    public final ArrayList p;
    public ekb q;
    public boolean r;
    public ekb s;
    public boolean t;
    public final ws5 u;

    /* JADX WARN: Code duplicated, block: B:43:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    public b(Application application, ny7 ny7Var, a aVar, wy wyVar, qz qzVar, cf3 cf3Var) {
        List list;
        List<jp6> listB;
        lh7 lh7Var;
        String strE;
        jp6 jp6VarH;
        String strE2;
        jp6 jp6VarH2;
        Double dC;
        Double dC2;
        Double dC3;
        Boolean boolF;
        String strE3;
        ny7Var.getClass();
        cf3Var.getClass();
        this.a = application;
        this.b = ny7Var;
        this.c = aVar;
        this.d = wyVar;
        this.e = qzVar;
        this.f = cf3Var;
        this.g = qh7.a(application);
        w10 w10Var = qzVar.a;
        clb clbVarA = anf.a(Boolean.valueOf(rg6.d(w10Var.d.b("location.enabled").d("location.enabled"), "1")));
        this.h = clbVarA;
        this.i = qj1.c(clbVarA);
        int i = 1;
        this.m = true;
        String strD = w10Var.d.b("location.pending").d("location.pending");
        if (strD != null) {
            jp6.Companion.getClass();
            jp6 jp6VarB = ep6.b(strD);
            if (jp6VarB == null || (listB = jp6VarB.b()) == null) {
                list = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (jp6 jp6Var : listB) {
                    jp6Var.getClass();
                    jp6 jp6VarH3 = jp6Var.h("observation_id");
                    if (jp6VarH3 == null || (strE = jp6VarH3.e()) == null || (jp6VarH = jp6Var.h("kind")) == null || (strE2 = jp6VarH.e()) == null || (jp6VarH2 = jp6Var.h("latitude")) == null || (dC = jp6VarH2.c()) == null) {
                        lh7Var = null;
                    } else {
                        double dDoubleValue = dC.doubleValue();
                        jp6 jp6VarH4 = jp6Var.h("longitude");
                        if (jp6VarH4 == null || (dC2 = jp6VarH4.c()) == null) {
                            lh7Var = null;
                        } else {
                            double dDoubleValue2 = dC2.doubleValue();
                            jp6 jp6VarH5 = jp6Var.h("accuracy_m");
                            if (jp6VarH5 == null || (dC3 = jp6VarH5.c()) == null) {
                                lh7Var = null;
                            } else {
                                double dDoubleValue3 = dC3.doubleValue();
                                jp6 jp6VarH6 = jp6Var.h("precise");
                                if (jp6VarH6 == null || (boolF = jp6VarH6.f()) == null) {
                                    lh7Var = null;
                                } else {
                                    boolean zBooleanValue = boolF.booleanValue();
                                    jp6 jp6VarH7 = jp6Var.h("observed_at");
                                    if (jp6VarH7 == null || (strE3 = jp6VarH7.e()) == null) {
                                        lh7Var = null;
                                    } else {
                                        lh7Var = new lh7(strE, strE2, dDoubleValue, dDoubleValue2, dDoubleValue3, zBooleanValue, strE3);
                                    }
                                }
                            }
                        }
                    }
                    if (lh7Var != null) {
                        arrayList.add(lh7Var);
                    }
                }
                list = arrayList;
            }
            list = list == null ? bn4.a : list;
        }
        this.p = new ArrayList(list);
        this.u = new ws5(this, i);
    }

    public static lh7 h(xg7 xg7Var) {
        String strE = ch0.e();
        double d = xg7Var.a;
        double d2 = xg7Var.b;
        double d3 = xg7Var.c;
        boolean z = xg7Var.d;
        String str = DateTimeFormatter.ISO_INSTANT.format(xg7Var.e.atOffset(ZoneOffset.UTC).withNano(0));
        str.getClass();
        return new lh7(strE, "fix", d, d2, d3, z, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(kf3 kf3Var) {
        eh7 eh7Var;
        if (kf3Var instanceof eh7) {
            eh7Var = (eh7) kf3Var;
            int i = eh7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                eh7Var.c = i - Integer.MIN_VALUE;
            } else {
                eh7Var = new eh7(this, kf3Var);
            }
        } else {
            eh7Var = new eh7(this, kf3Var);
        }
        Object objS = eh7Var.a;
        int i2 = eh7Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objS);
                if (e()) {
                    boolean zF = f("android.permission.ACCESS_FINE_LOCATION");
                    eh7Var.c = 1;
                    ji1 ji1Var = new ji1(1, kxe.j(eh7Var));
                    ji1Var.u();
                    CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
                    zx4 zx4Var = this.g;
                    int i3 = zF ? 100 : 102;
                    hnf.c(i3);
                    Task taskE = zx4Var.e(new CurrentLocationRequest(10000L, 0, i3, 20000L, false, 0, new WorkSource(null), null), cancellationTokenSource.getToken());
                    taskE.getClass();
                    taskE.addOnSuccessListener(new r26(new fh7(ji1Var, zF), 7));
                    taskE.addOnFailureListener(new kj(ji1Var, 2));
                    taskE.addOnCanceledListener(new ti3(ji1Var, 1));
                    ji1Var.w(new tg7(cancellationTokenSource, 1));
                    objS = ji1Var.s();
                    zh3 zh3Var = zh3.a;
                    if (objS == zh3Var) {
                        return zh3Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objS);
            return (xg7) objS;
        } catch (SecurityException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(kf3 kf3Var) {
        gh7 gh7Var;
        if (kf3Var instanceof gh7) {
            gh7Var = (gh7) kf3Var;
            int i = gh7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gh7Var.c = i - Integer.MIN_VALUE;
            } else {
                gh7Var = new gh7(this, kf3Var);
            }
        } else {
            gh7Var = new gh7(this, kf3Var);
        }
        Object objC = gh7Var.a;
        int i2 = gh7Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objC);
                a aVar = this.c;
                String strJ = this.d.b.j();
                gh7Var.c = 1;
                objC = aVar.c(gh7Var, strJ, false);
                zh3 zh3Var = zh3.a;
                if (objC == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objC);
            }
            ((Boolean) objC).getClass();
            p();
            return Boolean.TRUE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x00ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0113 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0094 A[Catch: TokenRejected -> 0x0054, LocationHttpClientError -> 0x00a4, NoCredentials -> 0x01f7, LOOP:0: B:33:0x0092->B:34:0x0094, LOOP_END, TryCatch #1 {NoCredentials -> 0x01f7, blocks: (B:27:0x0068, B:30:0x007e, B:32:0x0084, B:34:0x0094, B:37:0x00a6, B:39:0x00b2, B:40:0x00bf, B:42:0x00c5, B:43:0x00d1, B:44:0x00d5, B:47:0x00ec, B:49:0x00f3, B:52:0x0101, B:54:0x0109, B:58:0x0115, B:16:0x004a), top: B:95:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2 A[Catch: TokenRejected -> 0x0054, LocationHttpClientError -> 0x00a4, NoCredentials -> 0x01f7, TryCatch #1 {NoCredentials -> 0x01f7, blocks: (B:27:0x0068, B:30:0x007e, B:32:0x0084, B:34:0x0094, B:37:0x00a6, B:39:0x00b2, B:40:0x00bf, B:42:0x00c5, B:43:0x00d1, B:44:0x00d5, B:47:0x00ec, B:49:0x00f3, B:52:0x0101, B:54:0x0109, B:58:0x0115, B:16:0x004a), top: B:95:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5 A[Catch: TokenRejected -> 0x0054, LocationHttpClientError -> 0x00a4, NoCredentials -> 0x01f7, LOOP:1: B:40:0x00bf->B:42:0x00c5, LOOP_END, TryCatch #1 {NoCredentials -> 0x01f7, blocks: (B:27:0x0068, B:30:0x007e, B:32:0x0084, B:34:0x0094, B:37:0x00a6, B:39:0x00b2, B:40:0x00bf, B:42:0x00c5, B:43:0x00d1, B:44:0x00d5, B:47:0x00ec, B:49:0x00f3, B:52:0x0101, B:54:0x0109, B:58:0x0115, B:16:0x004a), top: B:95:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00ec A[Catch: TokenRejected -> 0x0054, LocationHttpClientError -> 0x00a4, NoCredentials -> 0x01f7, TryCatch #1 {NoCredentials -> 0x01f7, blocks: (B:27:0x0068, B:30:0x007e, B:32:0x0084, B:34:0x0094, B:37:0x00a6, B:39:0x00b2, B:40:0x00bf, B:42:0x00c5, B:43:0x00d1, B:44:0x00d5, B:47:0x00ec, B:49:0x00f3, B:52:0x0101, B:54:0x0109, B:58:0x0115, B:16:0x004a), top: B:95:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f3 A[Catch: TokenRejected -> 0x0054, LocationHttpClientError -> 0x00a4, NoCredentials -> 0x01f7, TRY_LEAVE, TryCatch #1 {NoCredentials -> 0x01f7, blocks: (B:27:0x0068, B:30:0x007e, B:32:0x0084, B:34:0x0094, B:37:0x00a6, B:39:0x00b2, B:40:0x00bf, B:42:0x00c5, B:43:0x00d1, B:44:0x00d5, B:47:0x00ec, B:49:0x00f3, B:52:0x0101, B:54:0x0109, B:58:0x0115, B:16:0x004a), top: B:95:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0101 A[Catch: TokenRejected -> 0x0054, LocationHttpClientError -> 0x00a4, NoCredentials -> 0x01f7, TRY_ENTER, TryCatch #1 {NoCredentials -> 0x01f7, blocks: (B:27:0x0068, B:30:0x007e, B:32:0x0084, B:34:0x0094, B:37:0x00a6, B:39:0x00b2, B:40:0x00bf, B:42:0x00c5, B:43:0x00d1, B:44:0x00d5, B:47:0x00ec, B:49:0x00f3, B:52:0x0101, B:54:0x0109, B:58:0x0115, B:16:0x004a), top: B:95:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x01b3 -> B:85:0x01b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.kf3 r18) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.platform.location.b.c(kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(kf3 kf3Var) {
        ih7 ih7Var;
        if (kf3Var instanceof ih7) {
            ih7Var = (ih7) kf3Var;
            int i = ih7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ih7Var.c = i - Integer.MIN_VALUE;
            } else {
                ih7Var = new ih7(this, kf3Var);
            }
        } else {
            ih7Var = new ih7(this, kf3Var);
        }
        Object objC = ih7Var.a;
        int i2 = ih7Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objC);
                a aVar = this.c;
                String strJ = this.d.b.j();
                ih7Var.c = 1;
                objC = aVar.c(ih7Var, strJ, true);
                zh3 zh3Var = zh3.a;
                if (objC == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objC);
            }
            if (!((Boolean) objC).booleanValue()) {
                return Boolean.FALSE;
            }
            m(true);
            g();
            return Boolean.TRUE;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return Boolean.FALSE;
        }
    }

    public final boolean e() {
        return f("android.permission.ACCESS_FINE_LOCATION") || f("android.permission.ACCESS_COARSE_LOCATION");
    }

    public final boolean f(String str) {
        return pj1.a(this.a, str) == 0;
    }

    public final void g() {
        if (this.p.isEmpty()) {
            return;
        }
        if (this.q != null) {
            this.r = true;
            return;
        }
        this.q = wye.e(this.f, null, null, new m64(this, null, 18), 3);
    }

    public final void i() {
        String strI;
        ArrayList arrayList = this.p;
        if (arrayList.isEmpty()) {
            strI = null;
        } else {
            ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                arrayList2.add(((lh7) obj).a());
            }
            strI = new cp6(arrayList2).i();
        }
        this.e.a.d.b("location.pending").f("location.pending", strI);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r1 == r7) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(defpackage.kf3 r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            boolean r2 = r1 instanceof defpackage.jh7
            if (r2 == 0) goto L17
            r2 = r1
            jh7 r2 = (defpackage.jh7) r2
            int r3 = r2.c
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.c = r3
            goto L1c
        L17:
            jh7 r2 = new jh7
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.a
            int r3 = r2.c
            r4 = 0
            r5 = 2
            r6 = 1
            zh3 r7 = defpackage.zh3.a
            if (r3 == 0) goto L39
            if (r3 == r6) goto L35
            if (r3 != r5) goto L2f
            defpackage.mwc.g(r1)
            return r1
        L2f:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r0)
            return r4
        L35:
            defpackage.mwc.g(r1)
            goto L49
        L39:
            defpackage.mwc.g(r1)
            xg7 r1 = r0.j
            if (r1 != 0) goto L50
            r2.c = r6
            java.lang.Object r1 = r0.a(r2)
            if (r1 != r7) goto L49
            goto L8f
        L49:
            xg7 r1 = (defpackage.xg7) r1
            if (r1 != 0) goto L50
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L50:
            r0.j = r1
            ny7 r3 = r0.b
            r3.d = r1
            java.lang.Object r6 = r3.c
            mh7 r6 = (defpackage.mh7) r6
            if (r6 != 0) goto L5e
            r8 = r1
            goto L6f
        L5e:
            double r9 = r6.a
            double r11 = r6.b
            double r13 = r1.c
            boolean r15 = r1.d
            java.time.Instant r6 = r1.e
            xg7 r8 = new xg7
            r16 = r6
            r8.<init>(r9, r11, r13, r15, r16)
        L6f:
            java.lang.Object r3 = r3.a
            clb r3 = (defpackage.clb) r3
            r3.k(r4, r8)
            r0.n = r1
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r3)
            r0.o = r6
            lh7 r1 = h(r1)
            r2.c = r5
            java.lang.Object r0 = r0.k(r1, r2)
            if (r0 != r7) goto L90
        L8f:
            return r7
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.platform.location.b.j(kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(lh7 lh7Var, kf3 kf3Var) {
        kh7 kh7Var;
        if (kf3Var instanceof kh7) {
            kh7Var = (kh7) kf3Var;
            int i = kh7Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kh7Var.d = i - Integer.MIN_VALUE;
            } else {
                kh7Var = new kh7(this, kf3Var);
            }
        } else {
            kh7Var = new kh7(this, kf3Var);
        }
        Object objE = kh7Var.b;
        int i2 = kh7Var.d;
        boolean z = false;
        try {
            if (i2 == 0) {
                mwc.g(objE);
                a aVar = this.c;
                String strJ = this.d.b.j();
                List listM = kv2.m(lh7Var);
                kh7Var.a = lh7Var;
                kh7Var.d = 1;
                objE = aVar.e(kh7Var, strJ, listM);
                zh3 zh3Var = zh3.a;
                if (objE == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lh7Var = kh7Var.a;
                mwc.g(objE);
            }
            ArrayList arrayList = ((nh7) objE).a;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    oh7 oh7Var = (oh7) obj;
                    if (oh7Var.a.equals(lh7Var.a) && oh7Var.b) {
                        z = true;
                        break;
                    }
                }
            }
        } catch (LocationHttpClientError unused) {
        }
        return Boolean.valueOf(z);
    }

    public final void l(boolean z) {
        if (this.m == z) {
            return;
        }
        this.m = z;
        if (z) {
            if (this.l && !this.k && e()) {
                n();
                return;
            }
            return;
        }
        if (this.k) {
            this.k = false;
            this.g.g(this.u);
        }
        if (this.j != null) {
            this.j = null;
            ny7 ny7Var = this.b;
            ny7Var.d = null;
            ((clb) ny7Var.a).setValue(null);
        }
    }

    public final void m(boolean z) {
        this.h.k(null, Boolean.valueOf(z));
        this.e.a.d.b("location.enabled").f("location.enabled", z ? "1" : null);
    }

    public final void n() {
        this.l = true;
        if (!e()) {
            if (this.j != null) {
                this.j = null;
                this.k = false;
                ny7 ny7Var = this.b;
                ny7Var.d = null;
                ((clb) ny7Var.a).setValue(null);
                return;
            }
            return;
        }
        if (this.k || !this.m) {
            return;
        }
        this.k = true;
        boolean zF = f("android.permission.ACCESS_FINE_LOCATION");
        try {
            xg7 xg7Var = this.j;
            zx4 zx4Var = this.g;
            if (xg7Var == null) {
                j jVarB = j.b();
                jVarB.d = dy6.b;
                jVarB.b = 2414;
                zx4Var.c(0, jVarB.a()).addOnSuccessListener(new x95(new ho0(this, zF, 9), 13));
            }
            this.n = null;
            this.o = null;
            hnf.c(102);
            zx4Var.h(new LocationRequest(102, 60000L, Math.min(-1L, 60000L), Math.max(0L, 60000L), Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 250.0f, true, -1L, 0, 0, false, new WorkSource(null), null), this.u, Looper.getMainLooper()).getClass();
        } catch (SecurityException unused) {
            this.k = false;
        }
    }

    public final void o() {
        g();
        if (((Boolean) this.c.d.invoke()).booleanValue() && this.s == null) {
            if (((Boolean) this.i.a.getValue()).booleanValue() || !this.t) {
                this.s = wye.e(this.f, null, null, new cy5(this, null, 10), 3);
            }
        }
    }

    public final void p() {
        m(false);
        this.c.c.c();
        this.p.clear();
        i();
    }
}
