package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.credentials.exceptions.CreateCredentialException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.navigation.NavBackStackEntryState;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fi extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fi(qb8 qb8Var, pa8 pa8Var) {
        super(1);
        this.a = 24;
        this.b = qb8Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        xdc xdcVar = xdc.a;
        int i2 = 3;
        jf3 jf3Var = null;
        int i3 = 0;
        iic iicVar = iic.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                gi giVar = (gi) obj;
                mw6 mw6Var = (mw6) obj2;
                if (giVar.o() != Integer.MAX_VALUE) {
                    if (giVar.a().b) {
                        giVar.H();
                    }
                    for (Map.Entry entry : giVar.a().i.entrySet()) {
                        mw6Var.a((ai) entry.getKey(), ((Number) entry.getValue()).intValue(), giVar.e());
                    }
                    we8 we8Var = giVar.e().E1;
                    we8Var.getClass();
                    while (!we8Var.equals(mw6Var.a.e())) {
                        for (ai aiVar : mw6Var.b(we8Var).keySet()) {
                            mw6Var.a(aiVar, mw6Var.c(we8Var, aiVar), we8Var);
                        }
                        we8Var = we8Var.E1;
                        we8Var.getClass();
                    }
                }
                return iicVar;
            case 1:
                return Boolean.valueOf(((l55) obj).h1(((l45) obj2).a));
            case 2:
                kl7 kl7Var = (kl7) obj;
                zk zkVar = ((mk) obj2).D1;
                if (((obb) zkVar.getInsetsListener().X).k() > 0) {
                    o58 o58Var = w0d.a;
                    kl7Var.a = true;
                    nl7 nl7Var = kl7Var.d;
                    uv6 uv6VarA0 = nl7Var.A0();
                    if (pa6.c(kl7Var.b, 9223372034707292159L)) {
                        kl7Var.b = gwe.f(uv6VarA0.x(0L));
                        kl7Var.c = uv6VarA0.m();
                    }
                    nl7Var.G0().U1.b();
                    long jM = uv6VarA0.m();
                    q68 q68Var = zkVar.getInsetsListener().g;
                    int i4 = (int) (jM >> 32);
                    int i5 = (int) (jM & 4294967295L);
                    for (u0d u0dVar : w0d.b) {
                        Object objG = q68Var.g(u0dVar);
                        objG.getClass();
                        l1d l1dVar = (l1d) objG;
                        w0d.a(kl7Var, ((v0d) u0dVar).c, l1dVar.h, i4, i5);
                        if (((Boolean) ((tbb) l1dVar.b).getValue()).booleanValue()) {
                            w0d.a(kl7Var, l1dVar.f, l1dVar.j, i4, i5);
                            w0d.a(kl7Var, l1dVar.g, l1dVar.k, i4, i5);
                        }
                        w0d.a(kl7Var, ((v0d) u0dVar).d, l1dVar.i, i4, i5);
                    }
                    g68 g68Var = zkVar.getInsetsListener().Y;
                    if (g68Var.i()) {
                        SnapshotStateList snapshotStateList = zkVar.getInsetsListener().Z;
                        Object[] objArr = g68Var.a;
                        int i6 = g68Var.b;
                        while (i3 < i6) {
                            y68 y68Var = (y68) objArr[i3];
                            w86 w86Var = (w86) snapshotStateList.get(i3);
                            Rect rect = (Rect) y68Var.getValue();
                            kl7Var.a(w86Var.b(), rect.left);
                            kl7Var.a(w86Var.d(), rect.top);
                            kl7Var.a(w86Var.c(), rect.right);
                            kl7Var.a(w86Var.a(), rect.bottom);
                            i3++;
                        }
                    }
                }
                return iicVar;
            case 3:
                return Boolean.valueOf(((na6) obj2).a(((vta) obj).f));
            case 4:
                return Boolean.valueOf(qr7.i((vta) obj, (Resources) obj2));
            case 5:
                ((lw6) obj2).a0((p24) obj);
                return iicVar;
            case 6:
                fn9 fn9Var = (fn9) obj;
                dz0 dz0Var = (dz0) obj2;
                if (dz0Var.B1) {
                    wye.e(dz0Var.O0(), null, null, new p1(dz0Var, fn9Var, jf3Var, 17), 3);
                }
                return iicVar;
            case 7:
                lu luVar = (lu) obj;
                float f = luVar.b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = luVar.c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = luVar.d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = luVar.a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new qv2(qv2.b(tcf.a(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, dw2.x), (bw2) obj2));
            case 8:
                return new fc((e94) obj2, 13);
            case 9:
                GetCredentialException getCredentialException = (GetCredentialException) obj;
                getCredentialException.getClass();
                bj3 bj3Var = (bj3) obj2;
                bj3Var.f().execute(new aj3(bj3Var, getCredentialException, i3));
                return iicVar;
            case 10:
                CreateCredentialException createCredentialException = (CreateCredentialException) obj;
                createCredentialException.getClass();
                kj3 kj3Var = (kj3) obj2;
                Executor executor = kj3Var.f;
                if (executor != null) {
                    executor.execute(new fj3(kj3Var, createCredentialException, i3));
                    return iicVar;
                }
                rg6.l("executor");
                throw null;
            case 11:
                return Boolean.valueOf(!rg6.d(obj, ((tbb) ((fdc) obj2).d).getValue()));
            case 12:
                ((fw9) obj).b(((Number) ((ykb) obj2).getValue()).floatValue());
                return iicVar;
            case 13:
                sa4 sa4Var = (sa4) obj;
                if (!sa4Var.a.B1) {
                    return xdc.b;
                }
                ta4 ta4Var = sa4Var.E1;
                if (ta4Var != null) {
                    ta4Var.D((qa4) obj2);
                }
                sa4Var.E1 = null;
                sa4Var.D1 = null;
                return xdcVar;
            case 14:
                View view = (View) obj;
                view.getClass();
                Integer num = ((rl4) obj2).k;
                num.getClass();
                view.setMinimumHeight(num.intValue());
                return iicVar;
            case 15:
                if (lg5.b.compareAndSet(false, true)) {
                    ((l21) obj2).m(iicVar);
                }
                return iicVar;
            case 16:
                pc4 pc4Var = (pc4) obj;
                pi5 pi5Var = (pi5) obj2;
                ko koVar = pi5Var.l;
                if (pi5Var.n && pi5Var.w && koVar != null) {
                    b20 b20VarP0 = pc4Var.p0();
                    long jL = b20VarP0.L();
                    b20VarP0.B().i();
                    try {
                        ((h9d) b20VarP0.a).m(koVar, 1);
                        pi5Var.c(pc4Var);
                    } finally {
                        ch0.u(b20VarP0, jL);
                    }
                } else {
                    pi5Var.c(pc4Var);
                }
                return iicVar;
            case 17:
                pc4 pc4Var2 = (pc4) obj;
                qi1 qi1VarB = pc4Var2.p0().B();
                bb5 bb5Var = ((ri5) obj2).d;
                if (bb5Var != null) {
                    bb5Var.invoke(qi1VarB, (pi5) pc4Var2.p0().b);
                }
                return iicVar;
            case 18:
                inc incVar = (inc) obj;
                ij5 ij5Var = (ij5) obj2;
                ij5Var.g(incVar);
                Function1 function1 = ij5Var.i;
                if (function1 != null) {
                    function1.invoke(incVar);
                }
                return iicVar;
            case 19:
                if (!((mp5) obj).E1) {
                    return xdcVar;
                }
                ((jo9) obj2).a = false;
                return xdc.c;
            case 20:
                mg8 mg8Var = (mg8) obj;
                cn9 cn9Var = mg8Var.b;
                if (cn9Var != null) {
                    cn9Var.closeConnection();
                    mg8Var.b = null;
                }
                d96 d96Var = (d96) obj2;
                d78 d78Var = d96Var.d;
                Object[] objArr2 = d78Var.a;
                int i7 = d78Var.c;
                while (true) {
                    if (i3 >= i7) {
                        i3 = -1;
                    } else if (!rg6.d((fwc) objArr2[i3], mg8Var)) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    d78Var.l(i3);
                }
                if (d78Var.c == 0) {
                    d96Var.b.invoke();
                }
                return iicVar;
            case 21:
                ((n67) obj2).cancel(false);
                return iicVar;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ua7 ua7Var = (ua7) obj;
                ua7Var.getClass();
                eg0 eg0Var = (eg0) obj2;
                boolean z = !eg0Var.e;
                ua7Var.g();
                ((va7) ua7Var.b).y(z);
                boolean z2 = !eg0Var.f;
                ua7Var.g();
                ((va7) ua7Var.b).z(z2);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (!eg0Var.e) {
                    linkedHashSet.add(b87.TF_NO_DTX);
                }
                if (eg0Var.i) {
                    linkedHashSet.add(b87.TF_PRECONNECT_BUFFER);
                }
                ua7Var.g();
                ((va7) ua7Var.b).r(linkedHashSet);
                qac qacVar = eg0Var.g;
                la7 la7VarA = qacVar != null ? qacVar.a() : la7.MICROPHONE;
                ua7Var.g();
                ((va7) ua7Var.b).F(la7VarA);
                return iicVar;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                Bundle bundle = (Bundle) obj;
                ha8 ha8VarE = llf.e((Context) obj2);
                LinkedHashMap linkedHashMap = ha8VarE.n;
                if (bundle != null) {
                    bundle.setClassLoader(ha8VarE.a.getClassLoader());
                    ha8VarE.d = bundle.getBundle("android-support-nav:controller:navigatorState");
                    ha8VarE.e = bundle.getParcelableArray("android-support-nav:controller:backStack");
                    linkedHashMap.clear();
                    int[] intArray = bundle.getIntArray("android-support-nav:controller:backStackDestIds");
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("android-support-nav:controller:backStackIds");
                    if (intArray != null && stringArrayList != null) {
                        int length = intArray.length;
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < length) {
                            ha8VarE.m.put(Integer.valueOf(intArray[i8]), stringArrayList.get(i9));
                            i8++;
                            i9++;
                        }
                    }
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("android-support-nav:controller:backStackStates");
                    if (stringArrayList2 != null) {
                        int size = stringArrayList2.size();
                        int i10 = 0;
                        while (i10 < size) {
                            String str = stringArrayList2.get(i10);
                            i10++;
                            String str2 = str;
                            Parcelable[] parcelableArray = bundle.getParcelableArray("android-support-nav:controller:backStackStates:" + str2);
                            if (parcelableArray != null) {
                                str2.getClass();
                                f40 f40Var = new f40(parcelableArray.length);
                                int i11 = 0;
                                while (i11 < parcelableArray.length) {
                                    int i12 = i11 + 1;
                                    try {
                                        Parcelable parcelable = parcelableArray[i11];
                                        parcelable.getClass();
                                        f40Var.addLast((NavBackStackEntryState) parcelable);
                                        i11 = i12;
                                    } catch (ArrayIndexOutOfBoundsException e) {
                                        g8a.j(e.getMessage());
                                        return null;
                                    }
                                }
                                linkedHashMap.put(str2, f40Var);
                            }
                        }
                    }
                    ha8VarE.f = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
                }
                return ha8VarE;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                n98 n98Var = (n98) obj;
                qb8 qb8Var = (qb8) obj2;
                n98Var.getClass();
                ba8 ba8Var = n98Var.b;
                if (ba8Var == null) {
                    ba8Var = null;
                }
                if (ba8Var == null) {
                    return null;
                }
                n98Var.a();
                ba8 ba8VarC = qb8Var.c(ba8Var);
                if (ba8VarC == null) {
                    return null;
                }
                if (ba8VarC.equals(ba8Var)) {
                    return n98Var;
                }
                q98 q98VarB = qb8Var.b();
                Bundle bundleA = ba8VarC.a(n98Var.a());
                ha8 ha8Var = q98VarB.h;
                return dy6.b(ha8Var.a, ba8VarC, bundleA, ha8Var.g(), ha8Var.p);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((b94) obj).getClass();
                return new qz6((pb8) obj2, i2);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                ((d78) obj2).b((s08) obj);
                return Boolean.TRUE;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return obj == ((g68) obj2) ? "(this)" : String.valueOf(obj);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                ((RealCall) obj2).cancel();
                return iicVar;
            default:
                ((Throwable) obj).getClass();
                try {
                    ((Response) obj2).close();
                    break;
                } catch (RuntimeException e2) {
                    throw e2;
                } catch (Exception unused) {
                }
                return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fi(Object obj, int i) {
        super(1);
        this.a = i;
        this.b = obj;
    }
}
