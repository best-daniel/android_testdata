package com.stytch.sdk.b2b.sso;

import android.app.Activity;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BSSODeleteConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSODiscoveryConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOGetConnectionsResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOOIDCCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOOIDCUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLDeleteVerificationCertificateResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLUpdateConnectionByURLResponseData;
import com.stytch.sdk.b2b.network.models.B2BSSOSAMLUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.ConnectionRoleAssignment;
import com.stytch.sdk.b2b.network.models.GroupRoleAssignment;
import com.stytch.sdk.b2b.network.models.SSOAuthenticateResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.Locale;
import defpackage.ch0;
import defpackage.g23;
import defpackage.jf3;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface SSO {
    Object authenticate(AuthenticateParams authenticateParams, jf3<? super StytchResult<SSOAuthenticateResponseData>> jf3Var);

    void authenticate(AuthenticateParams authenticateParams, Function1 function1);

    CompletableFuture<StytchResult<SSOAuthenticateResponseData>> authenticateCompletable(AuthenticateParams authenticateParams);

    Object deleteConnection(String str, jf3<? super StytchResult<B2BSSODeleteConnectionResponseData>> jf3Var);

    void deleteConnection(String str, Function1 function1);

    CompletableFuture<StytchResult<B2BSSODeleteConnectionResponseData>> deleteConnectionCompletable(String str);

    Object discoverConnections(String str, jf3<? super StytchResult<B2BSSODiscoveryConnectionResponseData>> jf3Var);

    void discoverConnections(String str, Function1 function1);

    Object discoverConnectionsCompletable(String str, jf3<? super CompletableFuture<StytchResult<B2BSSODiscoveryConnectionResponseData>>> jf3Var);

    Object getConnections(jf3<? super StytchResult<B2BSSOGetConnectionsResponseData>> jf3Var);

    void getConnections(Function1 function1);

    CompletableFuture<StytchResult<B2BSSOGetConnectionsResponseData>> getConnectionsCompletable();

    OIDC getOidc();

    SAML getSaml();

    Object getTokenForProvider(GetTokenForProviderParams getTokenForProviderParams, jf3<? super StytchResult<String>> jf3Var);

    void getTokenForProvider(GetTokenForProviderParams getTokenForProviderParams, Function1 function1);

    CompletableFuture<StytchResult<String>> getTokenForProviderCompletable(GetTokenForProviderParams getTokenForProviderParams);

    void setSSOReceiverActivity(g23 g23Var);

    void start(StartParams startParams);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface OIDC {
        Object createConnection(CreateParameters createParameters, jf3<? super StytchResult<B2BSSOOIDCCreateConnectionResponseData>> jf3Var);

        void createConnection(CreateParameters createParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BSSOOIDCCreateConnectionResponseData>> createConnectionCompletable(CreateParameters createParameters);

        Object updateConnection(UpdateParameters updateParameters, jf3<? super StytchResult<B2BSSOOIDCUpdateConnectionResponseData>> jf3Var);

        void updateConnection(UpdateParameters updateParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BSSOOIDCUpdateConnectionResponseData>> updateConnectionCompletable(UpdateParameters updateParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class CreateParameters {
            public static final int $stable = 0;
            private final String displayName;

            public /* synthetic */ CreateParameters(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }

            public static /* synthetic */ CreateParameters copy$default(CreateParameters createParameters, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = createParameters.displayName;
                }
                return createParameters.copy(str);
            }

            public final String component1() {
                return this.displayName;
            }

            public final CreateParameters copy(String str) {
                return new CreateParameters(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof CreateParameters) && rg6.d(this.displayName, ((CreateParameters) obj).displayName);
            }

            public final String getDisplayName() {
                return this.displayName;
            }

            public int hashCode() {
                String str = this.displayName;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return oe9.m("CreateParameters(displayName=", this.displayName, ")");
            }

            public CreateParameters(String str) {
                this.displayName = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public CreateParameters() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class UpdateParameters {
            public static final int $stable = 0;
            private final String authorizationUrl;
            private final String clientId;
            private final String clientSecret;
            private final String connectionId;
            private final String displayName;
            private final String issuer;
            private final String jwksUrl;
            private final String tokenUrl;
            private final String userInfoUrl;

            public /* synthetic */ UpdateParameters(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
            }

            public static /* synthetic */ UpdateParameters copy$default(UpdateParameters updateParameters, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateParameters.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = updateParameters.displayName;
                }
                if ((i & 4) != 0) {
                    str3 = updateParameters.issuer;
                }
                if ((i & 8) != 0) {
                    str4 = updateParameters.clientId;
                }
                if ((i & 16) != 0) {
                    str5 = updateParameters.clientSecret;
                }
                if ((i & 32) != 0) {
                    str6 = updateParameters.authorizationUrl;
                }
                if ((i & 64) != 0) {
                    str7 = updateParameters.tokenUrl;
                }
                if ((i & 128) != 0) {
                    str8 = updateParameters.userInfoUrl;
                }
                if ((i & 256) != 0) {
                    str9 = updateParameters.jwksUrl;
                }
                String str10 = str8;
                String str11 = str9;
                String str12 = str6;
                String str13 = str7;
                String str14 = str5;
                String str15 = str3;
                return updateParameters.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
            }

            public final String component1() {
                return this.connectionId;
            }

            public final String component2() {
                return this.displayName;
            }

            public final String component3() {
                return this.issuer;
            }

            public final String component4() {
                return this.clientId;
            }

            public final String component5() {
                return this.clientSecret;
            }

            public final String component6() {
                return this.authorizationUrl;
            }

            public final String component7() {
                return this.tokenUrl;
            }

            public final String component8() {
                return this.userInfoUrl;
            }

            public final String component9() {
                return this.jwksUrl;
            }

            public final UpdateParameters copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
                str.getClass();
                return new UpdateParameters(str, str2, str3, str4, str5, str6, str7, str8, str9);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdateParameters)) {
                    return false;
                }
                UpdateParameters updateParameters = (UpdateParameters) obj;
                return rg6.d(this.connectionId, updateParameters.connectionId) && rg6.d(this.displayName, updateParameters.displayName) && rg6.d(this.issuer, updateParameters.issuer) && rg6.d(this.clientId, updateParameters.clientId) && rg6.d(this.clientSecret, updateParameters.clientSecret) && rg6.d(this.authorizationUrl, updateParameters.authorizationUrl) && rg6.d(this.tokenUrl, updateParameters.tokenUrl) && rg6.d(this.userInfoUrl, updateParameters.userInfoUrl) && rg6.d(this.jwksUrl, updateParameters.jwksUrl);
            }

            public final String getAuthorizationUrl() {
                return this.authorizationUrl;
            }

            public final String getClientId() {
                return this.clientId;
            }

            public final String getClientSecret() {
                return this.clientSecret;
            }

            public final String getConnectionId() {
                return this.connectionId;
            }

            public final String getDisplayName() {
                return this.displayName;
            }

            public final String getIssuer() {
                return this.issuer;
            }

            public final String getJwksUrl() {
                return this.jwksUrl;
            }

            public final String getTokenUrl() {
                return this.tokenUrl;
            }

            public final String getUserInfoUrl() {
                return this.userInfoUrl;
            }

            public int hashCode() {
                int iHashCode = this.connectionId.hashCode() * 31;
                String str = this.displayName;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.issuer;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.clientId;
                int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.clientSecret;
                int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
                String str5 = this.authorizationUrl;
                int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
                String str6 = this.tokenUrl;
                int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
                String str7 = this.userInfoUrl;
                int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
                String str8 = this.jwksUrl;
                return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
            }

            public String toString() {
                String str = this.connectionId;
                String str2 = this.displayName;
                String str3 = this.issuer;
                String str4 = this.clientId;
                String str5 = this.clientSecret;
                String str6 = this.authorizationUrl;
                String str7 = this.tokenUrl;
                String str8 = this.userInfoUrl;
                String str9 = this.jwksUrl;
                StringBuilder sbO = ch0.o("UpdateParameters(connectionId=", str, ", displayName=", str2, ", issuer=");
                qq6.o(sbO, str3, ", clientId=", str4, ", clientSecret=");
                qq6.o(sbO, str5, ", authorizationUrl=", str6, ", tokenUrl=");
                qq6.o(sbO, str7, ", userInfoUrl=", str8, ", jwksUrl=");
                return ch0.l(sbO, str9, ")");
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2) {
                this(str, str2, null, null, null, null, null, null, null, 508, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, null, null, null, null, null, 504, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, String str4) {
                this(str, str2, str3, str4, null, null, null, null, null, 496, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, String str4, String str5) {
                this(str, str2, str3, str4, str5, null, null, null, null, 480, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, String str4, String str5, String str6) {
                this(str, str2, str3, str4, str5, str6, null, null, null, 448, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
                this(str, str2, str3, str4, str5, str6, str7, null, null, 384, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
                this(str, str2, str3, str4, str5, str6, str7, str8, null, 256, null);
                str.getClass();
            }

            public UpdateParameters(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
                str.getClass();
                this.connectionId = str;
                this.displayName = str2;
                this.issuer = str3;
                this.clientId = str4;
                this.clientSecret = str5;
                this.authorizationUrl = str6;
                this.tokenUrl = str7;
                this.userInfoUrl = str8;
                this.jwksUrl = str9;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str) {
                this(str, null, null, null, null, null, null, null, null, 510, null);
                str.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface SAML {

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class DeleteVerificationCertificateParameters {
            public static final int $stable = 0;
            private final String certificateId;
            private final String connectionId;

            public DeleteVerificationCertificateParameters(String str, String str2) {
                str.getClass();
                str2.getClass();
                this.connectionId = str;
                this.certificateId = str2;
            }

            public static /* synthetic */ DeleteVerificationCertificateParameters copy$default(DeleteVerificationCertificateParameters deleteVerificationCertificateParameters, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = deleteVerificationCertificateParameters.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = deleteVerificationCertificateParameters.certificateId;
                }
                return deleteVerificationCertificateParameters.copy(str, str2);
            }

            public final String component1() {
                return this.connectionId;
            }

            public final String component2() {
                return this.certificateId;
            }

            public final DeleteVerificationCertificateParameters copy(String str, String str2) {
                str.getClass();
                str2.getClass();
                return new DeleteVerificationCertificateParameters(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DeleteVerificationCertificateParameters)) {
                    return false;
                }
                DeleteVerificationCertificateParameters deleteVerificationCertificateParameters = (DeleteVerificationCertificateParameters) obj;
                return rg6.d(this.connectionId, deleteVerificationCertificateParameters.connectionId) && rg6.d(this.certificateId, deleteVerificationCertificateParameters.certificateId);
            }

            public final String getCertificateId() {
                return this.certificateId;
            }

            public final String getConnectionId() {
                return this.connectionId;
            }

            public int hashCode() {
                return this.certificateId.hashCode() + (this.connectionId.hashCode() * 31);
            }

            public String toString() {
                return px3.j("DeleteVerificationCertificateParameters(connectionId=", this.connectionId, ", certificateId=", this.certificateId, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class UpdateByURLParameters {
            public static final int $stable = 0;
            private final String connectionId;
            private final String metadataUrl;

            public UpdateByURLParameters(String str, String str2) {
                str.getClass();
                str2.getClass();
                this.connectionId = str;
                this.metadataUrl = str2;
            }

            public static /* synthetic */ UpdateByURLParameters copy$default(UpdateByURLParameters updateByURLParameters, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateByURLParameters.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = updateByURLParameters.metadataUrl;
                }
                return updateByURLParameters.copy(str, str2);
            }

            public final String component1() {
                return this.connectionId;
            }

            public final String component2() {
                return this.metadataUrl;
            }

            public final UpdateByURLParameters copy(String str, String str2) {
                str.getClass();
                str2.getClass();
                return new UpdateByURLParameters(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdateByURLParameters)) {
                    return false;
                }
                UpdateByURLParameters updateByURLParameters = (UpdateByURLParameters) obj;
                return rg6.d(this.connectionId, updateByURLParameters.connectionId) && rg6.d(this.metadataUrl, updateByURLParameters.metadataUrl);
            }

            public final String getConnectionId() {
                return this.connectionId;
            }

            public final String getMetadataUrl() {
                return this.metadataUrl;
            }

            public int hashCode() {
                return this.metadataUrl.hashCode() + (this.connectionId.hashCode() * 31);
            }

            public String toString() {
                return px3.j("UpdateByURLParameters(connectionId=", this.connectionId, ", metadataUrl=", this.metadataUrl, ")");
            }
        }

        Object createConnection(CreateParameters createParameters, jf3<? super StytchResult<B2BSSOSAMLCreateConnectionResponseData>> jf3Var);

        void createConnection(CreateParameters createParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BSSOSAMLCreateConnectionResponseData>> createConnectionCompletable(CreateParameters createParameters);

        Object deleteVerificationCertificate(DeleteVerificationCertificateParameters deleteVerificationCertificateParameters, jf3<? super StytchResult<B2BSSOSAMLDeleteVerificationCertificateResponseData>> jf3Var);

        void deleteVerificationCertificate(DeleteVerificationCertificateParameters deleteVerificationCertificateParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BSSOSAMLDeleteVerificationCertificateResponseData>> deleteVerificationCertificateCompletable(DeleteVerificationCertificateParameters deleteVerificationCertificateParameters);

        Object updateConnection(UpdateParameters updateParameters, jf3<? super StytchResult<B2BSSOSAMLUpdateConnectionResponseData>> jf3Var);

        void updateConnection(UpdateParameters updateParameters, Function1 function1);

        Object updateConnectionByUrl(UpdateByURLParameters updateByURLParameters, jf3<? super StytchResult<B2BSSOSAMLUpdateConnectionByURLResponseData>> jf3Var);

        void updateConnectionByUrl(UpdateByURLParameters updateByURLParameters, Function1 function1);

        CompletableFuture<StytchResult<B2BSSOSAMLUpdateConnectionByURLResponseData>> updateConnectionByUrlCompletable(UpdateByURLParameters updateByURLParameters);

        CompletableFuture<StytchResult<B2BSSOSAMLUpdateConnectionResponseData>> updateConnectionCompletable(UpdateParameters updateParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class CreateParameters {
            public static final int $stable = 0;
            private final String displayName;

            public /* synthetic */ CreateParameters(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }

            public static /* synthetic */ CreateParameters copy$default(CreateParameters createParameters, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = createParameters.displayName;
                }
                return createParameters.copy(str);
            }

            public final String component1() {
                return this.displayName;
            }

            public final CreateParameters copy(String str) {
                return new CreateParameters(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof CreateParameters) && rg6.d(this.displayName, ((CreateParameters) obj).displayName);
            }

            public final String getDisplayName() {
                return this.displayName;
            }

            public int hashCode() {
                String str = this.displayName;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return oe9.m("CreateParameters(displayName=", this.displayName, ")");
            }

            public CreateParameters(String str) {
                this.displayName = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public CreateParameters() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class UpdateParameters {
            public static final int $stable = 8;
            private final Map<String, String> attributeMapping;
            private final String connectionId;
            private final String displayName;
            private final String idpEntityId;
            private final String idpSsoUrl;
            private final List<ConnectionRoleAssignment> samlConnectionImplicitRoleAssignment;
            private final List<GroupRoleAssignment> samlGroupImplicitRoleAssignment;
            private final String x509Certificate;

            public /* synthetic */ UpdateParameters(String str, String str2, String str3, Map map, String str4, String str5, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : list, (i & 128) != 0 ? null : list2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UpdateParameters copy$default(UpdateParameters updateParameters, String str, String str2, String str3, Map map, String str4, String str5, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateParameters.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = updateParameters.idpEntityId;
                }
                if ((i & 4) != 0) {
                    str3 = updateParameters.displayName;
                }
                if ((i & 8) != 0) {
                    map = updateParameters.attributeMapping;
                }
                if ((i & 16) != 0) {
                    str4 = updateParameters.idpSsoUrl;
                }
                if ((i & 32) != 0) {
                    str5 = updateParameters.x509Certificate;
                }
                if ((i & 64) != 0) {
                    list = updateParameters.samlConnectionImplicitRoleAssignment;
                }
                if ((i & 128) != 0) {
                    list2 = updateParameters.samlGroupImplicitRoleAssignment;
                }
                List list3 = list;
                List list4 = list2;
                String str6 = str4;
                String str7 = str5;
                return updateParameters.copy(str, str2, str3, map, str6, str7, list3, list4);
            }

            public final String component1() {
                return this.connectionId;
            }

            public final String component2() {
                return this.idpEntityId;
            }

            public final String component3() {
                return this.displayName;
            }

            public final Map<String, String> component4() {
                return this.attributeMapping;
            }

            public final String component5() {
                return this.idpSsoUrl;
            }

            public final String component6() {
                return this.x509Certificate;
            }

            public final List<ConnectionRoleAssignment> component7() {
                return this.samlConnectionImplicitRoleAssignment;
            }

            public final List<GroupRoleAssignment> component8() {
                return this.samlGroupImplicitRoleAssignment;
            }

            public final UpdateParameters copy(String str, String str2, String str3, Map<String, String> map, String str4, String str5, List<ConnectionRoleAssignment> list, List<GroupRoleAssignment> list2) {
                str.getClass();
                return new UpdateParameters(str, str2, str3, map, str4, str5, list, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdateParameters)) {
                    return false;
                }
                UpdateParameters updateParameters = (UpdateParameters) obj;
                return rg6.d(this.connectionId, updateParameters.connectionId) && rg6.d(this.idpEntityId, updateParameters.idpEntityId) && rg6.d(this.displayName, updateParameters.displayName) && rg6.d(this.attributeMapping, updateParameters.attributeMapping) && rg6.d(this.idpSsoUrl, updateParameters.idpSsoUrl) && rg6.d(this.x509Certificate, updateParameters.x509Certificate) && rg6.d(this.samlConnectionImplicitRoleAssignment, updateParameters.samlConnectionImplicitRoleAssignment) && rg6.d(this.samlGroupImplicitRoleAssignment, updateParameters.samlGroupImplicitRoleAssignment);
            }

            public final Map<String, String> getAttributeMapping() {
                return this.attributeMapping;
            }

            public final String getConnectionId() {
                return this.connectionId;
            }

            public final String getDisplayName() {
                return this.displayName;
            }

            public final String getIdpEntityId() {
                return this.idpEntityId;
            }

            public final String getIdpSsoUrl() {
                return this.idpSsoUrl;
            }

            public final List<ConnectionRoleAssignment> getSamlConnectionImplicitRoleAssignment() {
                return this.samlConnectionImplicitRoleAssignment;
            }

            public final List<GroupRoleAssignment> getSamlGroupImplicitRoleAssignment() {
                return this.samlGroupImplicitRoleAssignment;
            }

            public final String getX509Certificate() {
                return this.x509Certificate;
            }

            public int hashCode() {
                int iHashCode = this.connectionId.hashCode() * 31;
                String str = this.idpEntityId;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.displayName;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Map<String, String> map = this.attributeMapping;
                int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
                String str3 = this.idpSsoUrl;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.x509Certificate;
                int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
                List<ConnectionRoleAssignment> list = this.samlConnectionImplicitRoleAssignment;
                int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
                List<GroupRoleAssignment> list2 = this.samlGroupImplicitRoleAssignment;
                return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
            }

            public String toString() {
                String str = this.connectionId;
                String str2 = this.idpEntityId;
                String str3 = this.displayName;
                Map<String, String> map = this.attributeMapping;
                String str4 = this.idpSsoUrl;
                String str5 = this.x509Certificate;
                List<ConnectionRoleAssignment> list = this.samlConnectionImplicitRoleAssignment;
                List<GroupRoleAssignment> list2 = this.samlGroupImplicitRoleAssignment;
                StringBuilder sbO = ch0.o("UpdateParameters(connectionId=", str, ", idpEntityId=", str2, ", displayName=");
                sbO.append(str3);
                sbO.append(", attributeMapping=");
                sbO.append(map);
                sbO.append(", idpSsoUrl=");
                qq6.o(sbO, str4, ", x509Certificate=", str5, ", samlConnectionImplicitRoleAssignment=");
                sbO.append(list);
                sbO.append(", samlGroupImplicitRoleAssignment=");
                sbO.append(list2);
                sbO.append(")");
                return sbO.toString();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2) {
                this(str, str2, null, null, null, null, null, null, 252, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, null, null, null, null, 248, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, Map<String, String> map) {
                this(str, str2, str3, map, null, null, null, null, 240, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, Map<String, String> map, String str4) {
                this(str, str2, str3, map, str4, null, null, null, 224, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, Map<String, String> map, String str4, String str5) {
                this(str, str2, str3, map, str4, str5, null, null, 192, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str, String str2, String str3, Map<String, String> map, String str4, String str5, List<ConnectionRoleAssignment> list) {
                this(str, str2, str3, map, str4, str5, list, null, 128, null);
                str.getClass();
            }

            public UpdateParameters(String str, String str2, String str3, Map<String, String> map, String str4, String str5, List<ConnectionRoleAssignment> list, List<GroupRoleAssignment> list2) {
                str.getClass();
                this.connectionId = str;
                this.idpEntityId = str2;
                this.displayName = str3;
                this.attributeMapping = map;
                this.idpSsoUrl = str4;
                this.x509Certificate = str5;
                this.samlConnectionImplicitRoleAssignment = list;
                this.samlGroupImplicitRoleAssignment = list2;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateParameters(String str) {
                this(str, null, null, null, null, null, null, null, 254, null);
                str.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class GetTokenForProviderParams {
        public static final int $stable = 0;
        private final String connectionId;
        private final String loginRedirectUrl;
        private final String signupRedirectUrl;

        public /* synthetic */ GetTokenForProviderParams(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
        }

        public static /* synthetic */ GetTokenForProviderParams copy$default(GetTokenForProviderParams getTokenForProviderParams, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = getTokenForProviderParams.connectionId;
            }
            if ((i & 2) != 0) {
                str2 = getTokenForProviderParams.loginRedirectUrl;
            }
            if ((i & 4) != 0) {
                str3 = getTokenForProviderParams.signupRedirectUrl;
            }
            return getTokenForProviderParams.copy(str, str2, str3);
        }

        public final String component1() {
            return this.connectionId;
        }

        public final String component2() {
            return this.loginRedirectUrl;
        }

        public final String component3() {
            return this.signupRedirectUrl;
        }

        public final GetTokenForProviderParams copy(String str, String str2, String str3) {
            str.getClass();
            return new GetTokenForProviderParams(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GetTokenForProviderParams)) {
                return false;
            }
            GetTokenForProviderParams getTokenForProviderParams = (GetTokenForProviderParams) obj;
            return rg6.d(this.connectionId, getTokenForProviderParams.connectionId) && rg6.d(this.loginRedirectUrl, getTokenForProviderParams.loginRedirectUrl) && rg6.d(this.signupRedirectUrl, getTokenForProviderParams.signupRedirectUrl);
        }

        public final String getConnectionId() {
            return this.connectionId;
        }

        public final String getLoginRedirectUrl() {
            return this.loginRedirectUrl;
        }

        public final String getSignupRedirectUrl() {
            return this.signupRedirectUrl;
        }

        public int hashCode() {
            int iHashCode = this.connectionId.hashCode() * 31;
            String str = this.loginRedirectUrl;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.signupRedirectUrl;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            String str = this.connectionId;
            String str2 = this.loginRedirectUrl;
            return ch0.l(ch0.o("GetTokenForProviderParams(connectionId=", str, ", loginRedirectUrl=", str2, ", signupRedirectUrl="), this.signupRedirectUrl, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public GetTokenForProviderParams(String str, String str2) {
            this(str, str2, null, 4, null);
            str.getClass();
        }

        public GetTokenForProviderParams(String str, String str2, String str3) {
            str.getClass();
            this.connectionId = str;
            this.loginRedirectUrl = str2;
            this.signupRedirectUrl = str3;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public GetTokenForProviderParams(String str) {
            this(str, null, null, 6, null);
            str.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class StartParams {
        public static final int $stable = 8;
        private final String connectionId;
        private final Activity context;
        private final String loginRedirectUrl;
        private final String signupRedirectUrl;
        private final int ssoAuthRequestIdentifier;

        public StartParams(Activity activity, int i, String str, String str2, String str3) {
            activity.getClass();
            str.getClass();
            this.context = activity;
            this.ssoAuthRequestIdentifier = i;
            this.connectionId = str;
            this.loginRedirectUrl = str2;
            this.signupRedirectUrl = str3;
        }

        public static /* synthetic */ StartParams copy$default(StartParams startParams, Activity activity, int i, String str, String str2, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                activity = startParams.context;
            }
            if ((i2 & 2) != 0) {
                i = startParams.ssoAuthRequestIdentifier;
            }
            if ((i2 & 4) != 0) {
                str = startParams.connectionId;
            }
            if ((i2 & 8) != 0) {
                str2 = startParams.loginRedirectUrl;
            }
            if ((i2 & 16) != 0) {
                str3 = startParams.signupRedirectUrl;
            }
            String str4 = str3;
            String str5 = str;
            return startParams.copy(activity, i, str5, str2, str4);
        }

        public final Activity component1() {
            return this.context;
        }

        public final int component2() {
            return this.ssoAuthRequestIdentifier;
        }

        public final String component3() {
            return this.connectionId;
        }

        public final String component4() {
            return this.loginRedirectUrl;
        }

        public final String component5() {
            return this.signupRedirectUrl;
        }

        public final StartParams copy(Activity activity, int i, String str, String str2, String str3) {
            activity.getClass();
            str.getClass();
            return new StartParams(activity, i, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartParams)) {
                return false;
            }
            StartParams startParams = (StartParams) obj;
            return rg6.d(this.context, startParams.context) && this.ssoAuthRequestIdentifier == startParams.ssoAuthRequestIdentifier && rg6.d(this.connectionId, startParams.connectionId) && rg6.d(this.loginRedirectUrl, startParams.loginRedirectUrl) && rg6.d(this.signupRedirectUrl, startParams.signupRedirectUrl);
        }

        public final String getConnectionId() {
            return this.connectionId;
        }

        public final Activity getContext() {
            return this.context;
        }

        public final String getLoginRedirectUrl() {
            return this.loginRedirectUrl;
        }

        public final String getSignupRedirectUrl() {
            return this.signupRedirectUrl;
        }

        public final int getSsoAuthRequestIdentifier() {
            return this.ssoAuthRequestIdentifier;
        }

        public int hashCode() {
            int iH = ksb.h(px3.c(this.ssoAuthRequestIdentifier, this.context.hashCode() * 31, 31), 31, this.connectionId);
            String str = this.loginRedirectUrl;
            int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.signupRedirectUrl;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            Activity activity = this.context;
            int i = this.ssoAuthRequestIdentifier;
            String str = this.connectionId;
            String str2 = this.loginRedirectUrl;
            String str3 = this.signupRedirectUrl;
            StringBuilder sb = new StringBuilder("StartParams(context=");
            sb.append(activity);
            sb.append(", ssoAuthRequestIdentifier=");
            sb.append(i);
            sb.append(", connectionId=");
            qq6.o(sb, str, ", loginRedirectUrl=", str2, ", signupRedirectUrl=");
            return ch0.l(sb, str3, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public StartParams(Activity activity, int i, String str, String str2) {
            this(activity, i, str, str2, null, 16, null);
            activity.getClass();
            str.getClass();
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public StartParams(Activity activity, int i, String str) {
            this(activity, i, str, null, null, 24, null);
            activity.getClass();
            str.getClass();
        }

        public /* synthetic */ StartParams(Activity activity, int i, String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(activity, i, str, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : str3);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class AuthenticateParams {
        public static final int $stable = 0;
        private final Locale locale;
        private final int sessionDurationMinutes;
        private final String ssoToken;

        public /* synthetic */ AuthenticateParams(String str, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getOptions$sdk_release().getDefaultSessionDuration() : i, (i2 & 4) != 0 ? null : locale);
        }

        public static /* synthetic */ AuthenticateParams copy$default(AuthenticateParams authenticateParams, String str, int i, Locale locale, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = authenticateParams.ssoToken;
            }
            if ((i2 & 2) != 0) {
                i = authenticateParams.sessionDurationMinutes;
            }
            if ((i2 & 4) != 0) {
                locale = authenticateParams.locale;
            }
            return authenticateParams.copy(str, i, locale);
        }

        public final String component1() {
            return this.ssoToken;
        }

        public final int component2() {
            return this.sessionDurationMinutes;
        }

        public final Locale component3() {
            return this.locale;
        }

        public final AuthenticateParams copy(String str, int i, Locale locale) {
            str.getClass();
            return new AuthenticateParams(str, i, locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AuthenticateParams)) {
                return false;
            }
            AuthenticateParams authenticateParams = (AuthenticateParams) obj;
            return rg6.d(this.ssoToken, authenticateParams.ssoToken) && this.sessionDurationMinutes == authenticateParams.sessionDurationMinutes && this.locale == authenticateParams.locale;
        }

        public final Locale getLocale() {
            return this.locale;
        }

        public final int getSessionDurationMinutes() {
            return this.sessionDurationMinutes;
        }

        public final String getSsoToken() {
            return this.ssoToken;
        }

        public int hashCode() {
            int iC = px3.c(this.sessionDurationMinutes, this.ssoToken.hashCode() * 31, 31);
            Locale locale = this.locale;
            return iC + (locale == null ? 0 : locale.hashCode());
        }

        public String toString() {
            String str = this.ssoToken;
            int i = this.sessionDurationMinutes;
            return ch0.k(ch0.m(i, "AuthenticateParams(ssoToken=", str, ", sessionDurationMinutes=", ", locale="), this.locale, ")");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParams(String str, int i) {
            this(str, i, null, 4, null);
            str.getClass();
        }

        public AuthenticateParams(String str, int i, Locale locale) {
            str.getClass();
            this.ssoToken = str;
            this.sessionDurationMinutes = i;
            this.locale = locale;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public AuthenticateParams(String str) {
            this(str, 0, null, 6, null);
            str.getClass();
        }
    }
}
