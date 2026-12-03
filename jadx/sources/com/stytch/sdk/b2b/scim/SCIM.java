package com.stytch.sdk.b2b.scim;

import com.stytch.sdk.b2b.network.models.B2BSCIMCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMDeleteConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMGetConnectionGroupsResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMGetConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateCancelResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateCompleteResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateStartResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.SCIMGroupImplicitRoleAssignment;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.jf3;
import defpackage.px3;
import defpackage.rg6;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface SCIM {
    Object createConnection(CreateConnectionParameters createConnectionParameters, jf3<? super StytchResult<B2BSCIMCreateConnectionResponseData>> jf3Var);

    void createConnection(CreateConnectionParameters createConnectionParameters, Function1 function1);

    CompletableFuture<StytchResult<B2BSCIMCreateConnectionResponseData>> createConnectionCompletable(CreateConnectionParameters createConnectionParameters);

    Object deleteConnection(String str, jf3<? super StytchResult<B2BSCIMDeleteConnectionResponseData>> jf3Var);

    void deleteConnection(String str, Function1 function1);

    CompletableFuture<StytchResult<B2BSCIMDeleteConnectionResponseData>> deleteConnectionCompletable(String str);

    Object getConnection(jf3<? super StytchResult<B2BSCIMGetConnectionResponseData>> jf3Var);

    void getConnection(Function1 function1);

    CompletableFuture<StytchResult<B2BSCIMGetConnectionResponseData>> getConnectionCompletable();

    Object getConnectionGroups(GetConnectionGroupsParameters getConnectionGroupsParameters, jf3<? super StytchResult<B2BSCIMGetConnectionGroupsResponseData>> jf3Var);

    void getConnectionGroups(GetConnectionGroupsParameters getConnectionGroupsParameters, Function1 function1);

    CompletableFuture<StytchResult<B2BSCIMGetConnectionGroupsResponseData>> getConnectionGroupsCompletable(GetConnectionGroupsParameters getConnectionGroupsParameters);

    Object rotateCancel(String str, jf3<? super StytchResult<B2BSCIMRotateCancelResponseData>> jf3Var);

    void rotateCancel(String str, Function1 function1);

    CompletableFuture<StytchResult<B2BSCIMRotateCancelResponseData>> rotateCancelCompletable(String str);

    Object rotateComplete(String str, jf3<? super StytchResult<B2BSCIMRotateCompleteResponseData>> jf3Var);

    void rotateComplete(String str, Function1 function1);

    CompletableFuture<StytchResult<B2BSCIMRotateCompleteResponseData>> rotateCompleteCompletable(String str);

    Object rotateStart(String str, jf3<? super StytchResult<B2BSCIMRotateStartResponseData>> jf3Var);

    void rotateStart(String str, Function1 function1);

    CompletableFuture<StytchResult<B2BSCIMRotateStartResponseData>> rotateStartCompletable(String str);

    Object updateConnection(UpdateConnectionParameters updateConnectionParameters, jf3<? super StytchResult<B2BSCIMUpdateConnectionResponseData>> jf3Var);

    void updateConnection(UpdateConnectionParameters updateConnectionParameters, Function1 function1);

    CompletableFuture<StytchResult<B2BSCIMUpdateConnectionResponseData>> updateConnectionCompletable(UpdateConnectionParameters updateConnectionParameters);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class CreateConnectionParameters {
        public static final int $stable = 0;
        private final String displayName;
        private final String identityProvider;

        public /* synthetic */ CreateConnectionParameters(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }

        public static /* synthetic */ CreateConnectionParameters copy$default(CreateConnectionParameters createConnectionParameters, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = createConnectionParameters.displayName;
            }
            if ((i & 2) != 0) {
                str2 = createConnectionParameters.identityProvider;
            }
            return createConnectionParameters.copy(str, str2);
        }

        public final String component1() {
            return this.displayName;
        }

        public final String component2() {
            return this.identityProvider;
        }

        public final CreateConnectionParameters copy(String str, String str2) {
            return new CreateConnectionParameters(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateConnectionParameters)) {
                return false;
            }
            CreateConnectionParameters createConnectionParameters = (CreateConnectionParameters) obj;
            return rg6.d(this.displayName, createConnectionParameters.displayName) && rg6.d(this.identityProvider, createConnectionParameters.identityProvider);
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getIdentityProvider() {
            return this.identityProvider;
        }

        public int hashCode() {
            String str = this.displayName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.identityProvider;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return px3.j("CreateConnectionParameters(displayName=", this.displayName, ", identityProvider=", this.identityProvider, ")");
        }

        public CreateConnectionParameters(String str, String str2) {
            this.displayName = str;
            this.identityProvider = str2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CreateConnectionParameters() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class GetConnectionGroupsParameters {
        public static final int $stable = 0;
        private final String cursor;
        private final Integer limit;

        public /* synthetic */ GetConnectionGroupsParameters(Integer num, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str);
        }

        public static /* synthetic */ GetConnectionGroupsParameters copy$default(GetConnectionGroupsParameters getConnectionGroupsParameters, Integer num, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                num = getConnectionGroupsParameters.limit;
            }
            if ((i & 2) != 0) {
                str = getConnectionGroupsParameters.cursor;
            }
            return getConnectionGroupsParameters.copy(num, str);
        }

        public final Integer component1() {
            return this.limit;
        }

        public final String component2() {
            return this.cursor;
        }

        public final GetConnectionGroupsParameters copy(Integer num, String str) {
            return new GetConnectionGroupsParameters(num, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GetConnectionGroupsParameters)) {
                return false;
            }
            GetConnectionGroupsParameters getConnectionGroupsParameters = (GetConnectionGroupsParameters) obj;
            return rg6.d(this.limit, getConnectionGroupsParameters.limit) && rg6.d(this.cursor, getConnectionGroupsParameters.cursor);
        }

        public final String getCursor() {
            return this.cursor;
        }

        public final Integer getLimit() {
            return this.limit;
        }

        public int hashCode() {
            Integer num = this.limit;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.cursor;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "GetConnectionGroupsParameters(limit=" + this.limit + ", cursor=" + this.cursor + ")";
        }

        public GetConnectionGroupsParameters(Integer num, String str) {
            this.limit = num;
            this.cursor = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public GetConnectionGroupsParameters() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateConnectionParameters {
        public static final int $stable = 8;
        private final String connectionId;
        private final String displayName;
        private final String identityProvider;
        private final List<SCIMGroupImplicitRoleAssignment> scimGroupImplicitRoleAssignments;

        public /* synthetic */ UpdateConnectionParameters(String str, String str2, String str3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : list);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdateConnectionParameters copy$default(UpdateConnectionParameters updateConnectionParameters, String str, String str2, String str3, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = updateConnectionParameters.connectionId;
            }
            if ((i & 2) != 0) {
                str2 = updateConnectionParameters.displayName;
            }
            if ((i & 4) != 0) {
                str3 = updateConnectionParameters.identityProvider;
            }
            if ((i & 8) != 0) {
                list = updateConnectionParameters.scimGroupImplicitRoleAssignments;
            }
            return updateConnectionParameters.copy(str, str2, str3, list);
        }

        public final String component1() {
            return this.connectionId;
        }

        public final String component2() {
            return this.displayName;
        }

        public final String component3() {
            return this.identityProvider;
        }

        public final List<SCIMGroupImplicitRoleAssignment> component4() {
            return this.scimGroupImplicitRoleAssignments;
        }

        public final UpdateConnectionParameters copy(String str, String str2, String str3, List<SCIMGroupImplicitRoleAssignment> list) {
            str.getClass();
            return new UpdateConnectionParameters(str, str2, str3, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateConnectionParameters)) {
                return false;
            }
            UpdateConnectionParameters updateConnectionParameters = (UpdateConnectionParameters) obj;
            return rg6.d(this.connectionId, updateConnectionParameters.connectionId) && rg6.d(this.displayName, updateConnectionParameters.displayName) && rg6.d(this.identityProvider, updateConnectionParameters.identityProvider) && rg6.d(this.scimGroupImplicitRoleAssignments, updateConnectionParameters.scimGroupImplicitRoleAssignments);
        }

        public final String getConnectionId() {
            return this.connectionId;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getIdentityProvider() {
            return this.identityProvider;
        }

        public final List<SCIMGroupImplicitRoleAssignment> getScimGroupImplicitRoleAssignments() {
            return this.scimGroupImplicitRoleAssignments;
        }

        public int hashCode() {
            int iHashCode = this.connectionId.hashCode() * 31;
            String str = this.displayName;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.identityProvider;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<SCIMGroupImplicitRoleAssignment> list = this.scimGroupImplicitRoleAssignments;
            return iHashCode3 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            String str = this.connectionId;
            String str2 = this.displayName;
            String str3 = this.identityProvider;
            List<SCIMGroupImplicitRoleAssignment> list = this.scimGroupImplicitRoleAssignments;
            StringBuilder sbO = ch0.o("UpdateConnectionParameters(connectionId=", str, ", displayName=", str2, ", identityProvider=");
            sbO.append(str3);
            sbO.append(", scimGroupImplicitRoleAssignments=");
            sbO.append(list);
            sbO.append(")");
            return sbO.toString();
        }

        public UpdateConnectionParameters(String str, String str2, String str3, List<SCIMGroupImplicitRoleAssignment> list) {
            str.getClass();
            this.connectionId = str;
            this.displayName = str2;
            this.identityProvider = str3;
            this.scimGroupImplicitRoleAssignments = list;
        }
    }
}
