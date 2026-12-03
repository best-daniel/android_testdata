package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import defpackage.oq3;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class StandardIntegrityException extends ApiException {
    private final Throwable a;
    private final boolean b;
    private boolean c;
    private final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardIntegrityException(int i, boolean z, Throwable th) {
        super(new Status(i, "Standard Integrity API error (" + i + "): " + com.google.android.play.core.integrity.model.b.a(i) + ".", null, null));
        Locale locale = Locale.ROOT;
        this.d = new Object();
        if (i == 0) {
            oq3.n("ErrorCode should not be 0.");
            throw null;
        }
        this.a = th;
        this.b = z;
    }

    public final void a(boolean z) {
        synchronized (this.d) {
            this.c = true;
        }
    }

    public final boolean b() {
        boolean z;
        synchronized (this.d) {
            try {
                z = false;
                if (!this.c && this.b) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }

    public boolean isRemediable() {
        return this.b;
    }
}
