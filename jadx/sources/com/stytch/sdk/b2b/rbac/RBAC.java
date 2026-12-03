package com.stytch.sdk.b2b.rbac;

import defpackage.jf3;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface RBAC {
    Object allPermissions(jf3<? super Map<String, ? extends Map<String, Boolean>>> jf3Var);

    void allPermissions(Function1 function1);

    CompletableFuture<Map<String, Map<String, Boolean>>> allPermissionsCompletable();

    Object isAuthorized(String str, String str2, jf3<? super Boolean> jf3Var);

    void isAuthorized(String str, String str2, Function1 function1);

    CompletableFuture<Boolean> isAuthorizedCompletable(String str, String str2);

    boolean isAuthorizedSync(String str, String str2);
}
