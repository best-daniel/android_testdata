package com.stytch.sdk.common.network.models;

import defpackage.ch0;
import defpackage.cn6;
import defpackage.fmc;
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
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class FeedbackJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<Feedback> constructorRef;
    private final cn6 listOfStringAdapter;
    private final cn6 nullableLUDSRequirementsAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public FeedbackJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("suggestions", "warning", "luds_requirements");
        fmc fmcVarI = idf.i(List.class, String.class);
        fn4 fn4Var = fn4.a;
        this.listOfStringAdapter = m18Var.a(fmcVarI, fn4Var, "suggestions");
        this.stringAdapter = m18Var.a(String.class, fn4Var, "warning");
        this.nullableLUDSRequirementsAdapter = m18Var.a(LUDSRequirements.class, fn4Var, "ludsRequirements");
    }

    @Override // defpackage.cn6
    public Feedback fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        List list = null;
        String str = null;
        LUDSRequirements lUDSRequirements = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                list = (List) this.listOfStringAdapter.fromJson(ro6Var);
                if (list == null) {
                    throw lmc.l("suggestions", "suggestions", ro6Var);
                }
            } else if (iK == 1) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("warning", "warning", ro6Var);
                }
            } else if (iK == 2) {
                lUDSRequirements = (LUDSRequirements) this.nullableLUDSRequirementsAdapter.fromJson(ro6Var);
                i = -5;
            }
        }
        ro6Var.h();
        if (i == -5) {
            if (list == null) {
                throw lmc.f("suggestions", "suggestions", ro6Var);
            }
            if (str != null) {
                return new Feedback(list, str, lUDSRequirements);
            }
            throw lmc.f("warning", "warning", ro6Var);
        }
        Constructor<Feedback> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = Feedback.class.getDeclaredConstructor(List.class, String.class, LUDSRequirements.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (list == null) {
            throw lmc.f("suggestions", "suggestions", ro6Var);
        }
        if (str == null) {
            throw lmc.f("warning", "warning", ro6Var);
        }
        Feedback feedbackNewInstance = declaredConstructor.newInstance(list, str, lUDSRequirements, Integer.valueOf(i), null);
        feedbackNewInstance.getClass();
        return feedbackNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, Feedback feedback) {
        pp6Var.getClass();
        if (feedback == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("suggestions");
        this.listOfStringAdapter.toJson(pp6Var, feedback.getSuggestions());
        pp6Var.p("warning");
        this.stringAdapter.toJson(pp6Var, feedback.getWarning());
        pp6Var.p("luds_requirements");
        this.nullableLUDSRequirementsAdapter.toJson(pp6Var, feedback.getLudsRequirements());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(30, "GeneratedJsonAdapter(Feedback)");
    }
}
