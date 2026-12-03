package com.stytch.sdk.consumer.network.models;

import com.stytch.sdk.common.network.models.NameData;
import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.idf;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ConsumerRequests_User_UpdateRequestJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ConsumerRequests.User.UpdateRequest> constructorRef;
    private final cn6 nullableMapOfStringNullableAnyAdapter;
    private final cn6 nullableNameDataAdapter;
    private final po6 options;

    public ConsumerRequests_User_UpdateRequestJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("name", "untrusted_metadata");
        fn4 fn4Var = fn4.a;
        this.nullableNameDataAdapter = m18Var.a(NameData.class, fn4Var, "name");
        this.nullableMapOfStringNullableAnyAdapter = m18Var.a(idf.i(Map.class, String.class, Object.class), fn4Var, "untrustedMetadata");
    }

    @Override // defpackage.cn6
    public ConsumerRequests.User.UpdateRequest fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        NameData nameData = null;
        Map map = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                nameData = (NameData) this.nullableNameDataAdapter.fromJson(ro6Var);
                i &= -2;
            } else if (iK == 1) {
                map = (Map) this.nullableMapOfStringNullableAnyAdapter.fromJson(ro6Var);
                i &= -3;
            }
        }
        ro6Var.h();
        if (i == -4) {
            return new ConsumerRequests.User.UpdateRequest(nameData, map);
        }
        Constructor<ConsumerRequests.User.UpdateRequest> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = ConsumerRequests.User.UpdateRequest.class.getDeclaredConstructor(NameData.class, Map.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        ConsumerRequests.User.UpdateRequest updateRequestNewInstance = declaredConstructor.newInstance(nameData, map, Integer.valueOf(i), null);
        updateRequestNewInstance.getClass();
        return updateRequestNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ConsumerRequests.User.UpdateRequest updateRequest) {
        pp6Var.getClass();
        if (updateRequest == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("name");
        this.nullableNameDataAdapter.toJson(pp6Var, updateRequest.getName());
        pp6Var.p("untrusted_metadata");
        this.nullableMapOfStringNullableAnyAdapter.toJson(pp6Var, updateRequest.getUntrustedMetadata());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(57, "GeneratedJsonAdapter(ConsumerRequests.User.UpdateRequest)");
    }
}
