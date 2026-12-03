package com.pickle.client.app.auth;

import defpackage.d20;
import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class LoginSessionRequestError extends Exception {
    public static final /* synthetic */ int Y = 0;
    public final String X;
    public final String a;
    public final Integer b;
    public final String c;
    public final String d;
    public final Long e;
    public final d20 f;
    public final boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginSessionRequestError(String str, Integer num, String str2, String str3, Long l, d20 d20Var, boolean z, String str4) {
        super(str.concat(num != null ? qq6.f(num.intValue(), " (", ")") : ""));
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = num;
        this.c = str2;
        this.d = str3;
        this.e = l;
        this.f = d20Var;
        this.g = z;
        this.X = str4;
    }

    public final LoginSessionRequestError a(d20 d20Var, boolean z) {
        return new LoginSessionRequestError(this.a, this.b, this.c, this.d, this.e, d20Var, z, this.X);
    }

    public /* synthetic */ LoginSessionRequestError(String str, Integer num, String str2, String str3, Long l, String str4, int i) {
        this(str, num, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? null : l, null, false, (i & 128) != 0 ? "" : str4);
    }
}
