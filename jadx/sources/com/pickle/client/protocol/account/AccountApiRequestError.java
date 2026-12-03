package com.pickle.client.protocol.account;

import defpackage.qq6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class AccountApiRequestError extends Exception {
    public final String a;
    public final Integer b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountApiRequestError(String str, Integer num) {
        super(str.concat(num != null ? qq6.f(num.intValue(), " (", ")") : ""));
        str.getClass();
        this.a = str;
        this.b = num;
    }

    public final boolean a() {
        int iIntValue;
        Integer num = this.b;
        if (num == null || 400 > (iIntValue = num.intValue()) || iIntValue >= 500) {
            return false;
        }
        return num == null || num.intValue() != 429;
    }
}
