package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import defpackage.f6d;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface StandardIntegrityManager {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static abstract class PrepareIntegrityTokenRequest {

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static abstract class Builder {
            public abstract PrepareIntegrityTokenRequest build();

            public abstract Builder setCloudProjectNumber(long j);

            public abstract Builder setWebViewRequestMode(int i);
        }

        public static Builder builder() {
            i iVar = new i();
            iVar.setWebViewRequestMode(0);
            return iVar;
        }

        public abstract int a();

        public abstract long b();

        public abstract String c();
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static abstract class StandardIntegrityToken {
        @Deprecated
        public abstract Task<Integer> showDialog(Activity activity, int i);

        public abstract String token();
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface StandardIntegrityTokenProvider {
        Task<StandardIntegrityToken> request(StandardIntegrityTokenRequest standardIntegrityTokenRequest);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static abstract class StandardIntegrityTokenRequest {

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static abstract class Builder {
            public abstract StandardIntegrityTokenRequest build();

            public abstract Builder setRequestHash(String str);

            public abstract Builder setVerdictOptOut(Set<Integer> set);
        }

        public static Builder builder() {
            o oVar = new o();
            oVar.setVerdictOptOut(f6d.y1);
            return oVar;
        }

        public abstract String requestHash();

        public abstract Set<Integer> verdictOptOut();
    }

    Task<StandardIntegrityTokenProvider> prepareIntegrityToken(PrepareIntegrityTokenRequest prepareIntegrityTokenRequest);

    Task<Integer> showDialog(StandardIntegrityDialogRequest standardIntegrityDialogRequest);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static abstract class StandardIntegrityDialogRequest {

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        /* JADX INFO: loaded from: classes2.dex */
        public static abstract class Builder {
            public abstract StandardIntegrityDialogRequest build();

            public abstract Builder setActivity(Activity activity);

            public abstract Builder setStandardIntegrityResponse(StandardIntegrityResponse standardIntegrityResponse);

            public abstract Builder setTypeCode(int i);
        }

        public static Builder builder() {
            return new l();
        }

        public abstract Activity activity();

        public abstract StandardIntegrityResponse standardIntegrityResponse();

        public abstract int typeCode();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static abstract class StandardIntegrityResponse {

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class ExceptionDetails extends StandardIntegrityResponse {
                private final StandardIntegrityException a;

                public ExceptionDetails(StandardIntegrityException standardIntegrityException) {
                    super(null);
                    standardIntegrityException.getClass();
                    this.a = standardIntegrityException;
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final void a(boolean z) {
                    this.a.a(true);
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final boolean b(int i) {
                    if (i == 4 || i == 5) {
                        return this.a.b();
                    }
                    return false;
                }

                public StandardIntegrityException getException() {
                    return this.a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class TokenResponse extends StandardIntegrityResponse {
                private final StandardIntegrityToken a;

                public TokenResponse(StandardIntegrityToken standardIntegrityToken) {
                    super(null);
                    standardIntegrityToken.getClass();
                    this.a = standardIntegrityToken;
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final void a(boolean z) {
                    StandardIntegrityToken standardIntegrityToken = this.a;
                    if (standardIntegrityToken instanceof bw) {
                        ((bw) standardIntegrityToken).b(true);
                    }
                }

                @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityDialogRequest.StandardIntegrityResponse
                public final boolean b(int i) {
                    StandardIntegrityToken standardIntegrityToken = this.a;
                    if (standardIntegrityToken instanceof bw) {
                        return ((bw) standardIntegrityToken).c();
                    }
                    return false;
                }

                public StandardIntegrityToken getToken() {
                    return this.a;
                }
            }

            public /* synthetic */ StandardIntegrityResponse(bc bcVar) {
            }

            public abstract void a(boolean z);

            public abstract boolean b(int i);

            private StandardIntegrityResponse() {
                throw null;
            }
        }
    }
}
