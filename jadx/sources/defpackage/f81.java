package defpackage;

import android.credentials.ClearCredentialStateException;
import android.credentials.ClearCredentialStateRequest;
import android.credentials.CreateCredentialException;
import android.credentials.CreateCredentialResponse;
import android.credentials.CredentialManager;
import android.credentials.GetCredentialException;
import android.os.Bundle;
import android.telecom.CallControl;
import android.telecom.CallEndpoint;
import android.telecom.CallException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f81 {
    public static /* bridge */ /* synthetic */ ClearCredentialStateException c(Throwable th) {
        return (ClearCredentialStateException) th;
    }

    public static /* synthetic */ ClearCredentialStateRequest d(Bundle bundle) {
        return new ClearCredentialStateRequest(bundle);
    }

    public static /* bridge */ /* synthetic */ CreateCredentialException e(Throwable th) {
        return (CreateCredentialException) th;
    }

    public static /* bridge */ /* synthetic */ CreateCredentialResponse f(Object obj) {
        return (CreateCredentialResponse) obj;
    }

    public static /* bridge */ /* synthetic */ CredentialManager h(Object obj) {
        return (CredentialManager) obj;
    }

    public static /* bridge */ /* synthetic */ GetCredentialException i(Throwable th) {
        return (GetCredentialException) th;
    }

    public static /* bridge */ /* synthetic */ CallControl m(Object obj) {
        return (CallControl) obj;
    }

    public static /* bridge */ /* synthetic */ CallEndpoint n(Object obj) {
        return (CallEndpoint) obj;
    }

    public static /* bridge */ /* synthetic */ CallException o(Throwable th) {
        return (CallException) th;
    }

    public static /* synthetic */ void t() {
    }

    public static /* bridge */ /* synthetic */ CallEndpoint y(Object obj) {
        return (CallEndpoint) obj;
    }
}
