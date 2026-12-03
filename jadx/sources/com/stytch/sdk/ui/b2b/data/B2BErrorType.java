package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.R;
import defpackage.iqf;
import defpackage.pq4;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum B2BErrorType {
    Default(R.string.stytch_b2b_error_default),
    EmailMagicLink(R.string.stytch_b2b_error_eml),
    Organization(R.string.stytch_b2b_error_organization),
    CannotJoinOrgDueToAuthPolicy(R.string.stytch_b2b_error_auth_policy),
    NoAuthenticationMethodsFound(R.string.stytch_b2b_error_product_configuration);

    private static final /* synthetic */ pq4 $ENTRIES = iqf.b(values());
    private final int id;

    B2BErrorType(int i) {
        this.id = i;
    }

    public static pq4 getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }
}
