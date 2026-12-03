package com.google.android.gms.auth.api.identity;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public boolean a;
    public String b;
    public String c;

    public final BeginSignInRequest.GoogleIdTokenRequestOptions a() {
        return new BeginSignInRequest.GoogleIdTokenRequestOptions(this.a, this.b, this.c, true, null, null, false);
    }
}
