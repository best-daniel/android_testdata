package com.stytch.sdk.common.network;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.b2b.network.models.SetMFAEnrollment;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.consumer.network.models.CryptoWalletType;
import defpackage.bn4;
import defpackage.cn6;
import defpackage.ka5;
import defpackage.lw9;
import defpackage.m18;
import defpackage.n18;
import defpackage.pp6;
import defpackage.qo6;
import defpackage.rg6;
import defpackage.ro6;
import defpackage.t8c;
import defpackage.the;
import defpackage.uv9;
import defpackage.vv9;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal._UtilJvmKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class ApiService {
    public static final int $stable = 8;
    private final OkHttpClient client;
    private final m18 moshi;
    private final vv9 retrofit;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface ApiEndpoints {
    }

    public ApiService(String str, List<? extends Interceptor> list) {
        str.getClass();
        list.getClass();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.getClass();
        builder.y = _UtilJvmKt.b(120L, timeUnit);
        builder.z = _UtilJvmKt.b(120L, timeUnit);
        builder.x = _UtilJvmKt.b(120L, timeUnit);
        builder.d.add(new Interceptor() { // from class: com.stytch.sdk.common.network.ApiService$special$$inlined$-addNetworkInterceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                chain.getClass();
                Request.Builder builderA = chain.a().a();
                builderA.a("Content-Type", "application/json");
                return chain.b(new Request(builderA));
            }
        });
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            builder.a((Interceptor) it.next());
        }
        OkHttpClient okHttpClient = new OkHttpClient(builder);
        this.client = okHttpClient;
        the theVar = new the(8);
        theVar.g(new lw9(0));
        theVar.f(new cn6() { // from class: com.stytch.sdk.common.network.ApiService$special$$inlined$createEnumJsonAdapter$1
            @Override // defpackage.cn6
            @ka5
            public AllowedAuthMethods fromJson(ro6 ro6Var) {
                ro6Var.getClass();
                if (ro6Var.C() == qo6.Y) {
                    ro6Var.z();
                    return null;
                }
                String strB = ro6Var.B();
                for (AllowedAuthMethods allowedAuthMethods : AllowedAuthMethods.values()) {
                    if (rg6.d(allowedAuthMethods.getJsonName(), strB)) {
                        return allowedAuthMethods;
                    }
                }
                return null;
            }

            @Override // defpackage.cn6
            @t8c
            public void toJson(pp6 pp6Var, AllowedAuthMethods allowedAuthMethods) {
                pp6Var.getClass();
                pp6Var.J(allowedAuthMethods != null ? allowedAuthMethods.getJsonName() : null);
            }
        });
        theVar.f(new cn6() { // from class: com.stytch.sdk.common.network.ApiService$special$$inlined$createEnumJsonAdapter$2
            @Override // defpackage.cn6
            @ka5
            public MfaMethod fromJson(ro6 ro6Var) {
                ro6Var.getClass();
                if (ro6Var.C() == qo6.Y) {
                    ro6Var.z();
                    return null;
                }
                String strB = ro6Var.B();
                for (MfaMethod mfaMethod : MfaMethod.values()) {
                    if (rg6.d(mfaMethod.getJsonName(), strB)) {
                        return mfaMethod;
                    }
                }
                return null;
            }

            @Override // defpackage.cn6
            @t8c
            public void toJson(pp6 pp6Var, MfaMethod mfaMethod) {
                pp6Var.getClass();
                pp6Var.J(mfaMethod != null ? mfaMethod.getJsonName() : null);
            }
        });
        theVar.f(new cn6() { // from class: com.stytch.sdk.common.network.ApiService$special$$inlined$createEnumJsonAdapter$3
            @Override // defpackage.cn6
            @ka5
            public SetMFAEnrollment fromJson(ro6 ro6Var) {
                ro6Var.getClass();
                if (ro6Var.C() == qo6.Y) {
                    ro6Var.z();
                    return null;
                }
                String strB = ro6Var.B();
                for (SetMFAEnrollment setMFAEnrollment : SetMFAEnrollment.values()) {
                    if (rg6.d(setMFAEnrollment.getJsonName(), strB)) {
                        return setMFAEnrollment;
                    }
                }
                return null;
            }

            @Override // defpackage.cn6
            @t8c
            public void toJson(pp6 pp6Var, SetMFAEnrollment setMFAEnrollment) {
                pp6Var.getClass();
                pp6Var.J(setMFAEnrollment != null ? setMFAEnrollment.getJsonName() : null);
            }
        });
        theVar.f(new cn6() { // from class: com.stytch.sdk.common.network.ApiService$special$$inlined$createEnumJsonAdapter$4
            @Override // defpackage.cn6
            @ka5
            public CryptoWalletType fromJson(ro6 ro6Var) {
                ro6Var.getClass();
                if (ro6Var.C() == qo6.Y) {
                    ro6Var.z();
                    return null;
                }
                String strB = ro6Var.B();
                for (CryptoWalletType cryptoWalletType : CryptoWalletType.values()) {
                    if (rg6.d(cryptoWalletType.getJsonName(), strB)) {
                        return cryptoWalletType;
                    }
                }
                return null;
            }

            @Override // defpackage.cn6
            @t8c
            public void toJson(pp6 pp6Var, CryptoWalletType cryptoWalletType) {
                pp6Var.getClass();
                pp6Var.J(cryptoWalletType != null ? cryptoWalletType.getJsonName() : null);
            }
        });
        theVar.f(new cn6() { // from class: com.stytch.sdk.common.network.ApiService$special$$inlined$createEnumJsonAdapter$5
            @Override // defpackage.cn6
            @ka5
            public Locale fromJson(ro6 ro6Var) {
                ro6Var.getClass();
                if (ro6Var.C() == qo6.Y) {
                    ro6Var.z();
                    return null;
                }
                String strB = ro6Var.B();
                for (Locale locale : Locale.values()) {
                    if (rg6.d(locale.getJsonName(), strB)) {
                        return locale;
                    }
                }
                return null;
            }

            @Override // defpackage.cn6
            @t8c
            public void toJson(pp6 pp6Var, Locale locale) {
                pp6Var.getClass();
                pp6Var.J(locale != null ? locale.getJsonName() : null);
            }
        });
        m18 m18Var = new m18(theVar);
        this.moshi = m18Var;
        uv9 uv9Var = new uv9();
        uv9Var.a(str);
        uv9Var.c.add(new n18(m18Var));
        uv9Var.a = okHttpClient;
        this.retrofit = uv9Var.b();
    }

    public final vv9 getRetrofit$sdk_release() {
        return this.retrofit;
    }

    public /* synthetic */ ApiService(String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? bn4.a : list);
    }
}
