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
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class X509CertificateJsonAdapter extends cn6 {
    public static final int $stable = 8;
    private volatile Constructor<X509Certificate> constructorRef;
    private final cn6 nullableDateAdapter;
    private final po6 options;
    private final cn6 stringAdapter;

    public X509CertificateJsonAdapter(m18 m18Var) {
        m18Var.getClass();
        this.options = po6.a("certificate_id", "certificate", "issuer", "created_at", "expires_at");
        fn4 fn4Var = fn4.a;
        this.stringAdapter = m18Var.a(String.class, fn4Var, "certificateId");
        this.nullableDateAdapter = m18Var.a(Date.class, fn4Var, "createdAt");
    }

    @Override // defpackage.cn6
    public X509Certificate fromJson(ro6 ro6Var) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        ro6Var.getClass();
        ro6Var.c();
        String str = null;
        String str2 = null;
        String str3 = null;
        Date date = null;
        Date date2 = null;
        int i = -1;
        while (ro6Var.l()) {
            int iK = ro6Var.K(this.options);
            if (iK == -1) {
                ro6Var.c0();
                ro6Var.f0();
            } else if (iK == 0) {
                str = (String) this.stringAdapter.fromJson(ro6Var);
                if (str == null) {
                    throw lmc.l("certificateId", "certificate_id", ro6Var);
                }
            } else if (iK == 1) {
                str2 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str2 == null) {
                    throw lmc.l("certificate", "certificate", ro6Var);
                }
            } else if (iK == 2) {
                str3 = (String) this.stringAdapter.fromJson(ro6Var);
                if (str3 == null) {
                    throw lmc.l("issuer", "issuer", ro6Var);
                }
            } else if (iK == 3) {
                date = (Date) this.nullableDateAdapter.fromJson(ro6Var);
                i &= -9;
            } else if (iK == 4) {
                date2 = (Date) this.nullableDateAdapter.fromJson(ro6Var);
                i &= -17;
            }
        }
        ro6Var.h();
        if (i == -25) {
            Date date3 = date2;
            Date date4 = date;
            String str4 = str3;
            String str5 = str2;
            String str6 = str;
            if (str6 == null) {
                throw lmc.f("certificateId", "certificate_id", ro6Var);
            }
            if (str5 == null) {
                throw lmc.f("certificate", "certificate", ro6Var);
            }
            if (str4 != null) {
                return new X509Certificate(str6, str5, str4, date4, date3);
            }
            throw lmc.f("issuer", "issuer", ro6Var);
        }
        Date date5 = date2;
        Date date6 = date;
        String str7 = str3;
        String str8 = str2;
        String str9 = str;
        Constructor<X509Certificate> declaredConstructor = this.constructorRef;
        if (declaredConstructor == null) {
            declaredConstructor = X509Certificate.class.getDeclaredConstructor(String.class, String.class, String.class, Date.class, Date.class, Integer.TYPE, lmc.c);
            this.constructorRef = declaredConstructor;
            declaredConstructor.getClass();
        }
        if (str9 == null) {
            throw lmc.f("certificateId", "certificate_id", ro6Var);
        }
        if (str8 == null) {
            throw lmc.f("certificate", "certificate", ro6Var);
        }
        if (str7 == null) {
            throw lmc.f("issuer", "issuer", ro6Var);
        }
        X509Certificate x509CertificateNewInstance = declaredConstructor.newInstance(str9, str8, str7, date6, date5, Integer.valueOf(i), null);
        x509CertificateNewInstance.getClass();
        return x509CertificateNewInstance;
    }

    @Override // defpackage.cn6
    public void toJson(pp6 pp6Var, X509Certificate x509Certificate) {
        pp6Var.getClass();
        if (x509Certificate == null) {
            s16.u("value_ was null! Wrap in .nullSafe() to write nullable values.");
            return;
        }
        pp6Var.c();
        pp6Var.p("certificate_id");
        this.stringAdapter.toJson(pp6Var, x509Certificate.getCertificateId());
        pp6Var.p("certificate");
        this.stringAdapter.toJson(pp6Var, x509Certificate.getCertificate());
        pp6Var.p("issuer");
        this.stringAdapter.toJson(pp6Var, x509Certificate.getIssuer());
        pp6Var.p("created_at");
        this.nullableDateAdapter.toJson(pp6Var, x509Certificate.getCreatedAt());
        pp6Var.p("expires_at");
        this.nullableDateAdapter.toJson(pp6Var, x509Certificate.getExpiresAt());
        pp6Var.i();
    }

    public String toString() {
        return ch0.g(37, "GeneratedJsonAdapter(X509Certificate)");
    }
}
