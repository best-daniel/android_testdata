package com.pickle.client.app.auth;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {
    public static PhoneSignInFailure a(LoginSessionRequestError loginSessionRequestError) {
        Object next;
        Iterator it = PhoneSignInFailure.b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((PhoneSignInFailure) next).a.equals(loginSessionRequestError.a));
        PhoneSignInFailure phoneSignInFailure = (PhoneSignInFailure) next;
        if (phoneSignInFailure != null) {
            return phoneSignInFailure;
        }
        Integer num = loginSessionRequestError.b;
        return (num != null && num.intValue() == 503) ? PhoneSignInFailure.Unavailable.c : PhoneSignInFailure.Failed.c;
    }
}
