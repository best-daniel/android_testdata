package com.stytch.sdk.b2b.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fn4;
import defpackage.lmc;
import defpackage.m18;
import defpackage.po6;
import defpackage.pp6;
import defpackage.ro6;
import defpackage.s16;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ResultsMetadataJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<ResultsMetadata> constructorRef;
    private final cn6 intAdapter;
    private final cn6 nullableStringAdapter;
    private final po6 options;

    public ResultsMetadataJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("total", "next_cursor");
        Class cls = Integer.TYPE;
        fn4 fn4Var = fn4.a;
        this.intAdapter = m18Var.a(cls, fn4Var, "total");
        this.nullableStringAdapter = m18Var.a(String.class, fn4Var, "nextCursor");
    }

    @Override // defpackage.cn6
    public ResultsMetadata fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        Integer num = null;
        String str = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                num = (Integer) this.intAdapter.fromJson(ro6Var);
                if (num == null) {
                    throw lmc.l("total", "total", ro6Var);
                }
            } else if (iK == 1) {
                str = (String) this.nullableStringAdapter.fromJson(ro6Var);
                i = -3;
            }
        }
        ro6Var.h();
        if (i == -3) {
            if (num != null) {
                return new ResultsMetadata(num.intValue(), str);
            }
            throw lmc.f("total", "total", ro6Var);
        }
        Constructor<ResultsMetadata> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            Class cls = lmc.c;
            Class cls2 = Integer.TYPE;
            declaredConstructor = ResultsMetadata.class.getDeclaredConstructor(cls2, String.class, cls2, cls);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (num == null) {
            throw lmc.f("total", "total", ro6Var);
        }
        ResultsMetadata resultsMetadataNewInstance = declaredConstructor.newInstance(num, str, Integer.valueOf(i), null);
        resultsMetadataNewInstance.getClass();
        return resultsMetadataNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, ResultsMetadata resultsMetadata) {
        pp6Var.getClass();
        if (resultsMetadata == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("total");
        this.intAdapter.toJson(pp6Var, Integer.valueOf(resultsMetadata.getTotal()));
        pp6Var.p("next_cursor");
        this.nullableStringAdapter.toJson(pp6Var, resultsMetadata.getNextCursor());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(37, "GeneratedJsonAdapter(ResultsMetadata)");
    }
}
