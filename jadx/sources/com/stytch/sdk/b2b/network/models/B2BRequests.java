package com.stytch.sdk.b2b.network.models;

import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.in6;
import defpackage.ksb;
import defpackage.oe9;
import defpackage.px3;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zm6;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BRequests {
    public static final int $stable = 0;
    public static final B2BRequests INSTANCE = new B2BRequests();

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SCIM {
        public static final int $stable = 0;
        public static final SCIM INSTANCE = new SCIM();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMCreateConnection {
            public static final int $stable = 0;
            private final String displayName;
            private final String identityProvider;

            public B2BSCIMCreateConnection(@zm6(name = "display_name") String str, @zm6(name = "identity_provider") String str2) {
                this.displayName = str;
                this.identityProvider = str2;
            }

            public static /* synthetic */ B2BSCIMCreateConnection copy$default(B2BSCIMCreateConnection b2BSCIMCreateConnection, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = b2BSCIMCreateConnection.displayName;
                }
                if ((i & 2) != 0) {
                    str2 = b2BSCIMCreateConnection.identityProvider;
                }
                return b2BSCIMCreateConnection.copy(str, str2);
            }

            public final String component1() {
                return this.displayName;
            }

            public final String component2() {
                return this.identityProvider;
            }

            public final B2BSCIMCreateConnection copy(@zm6(name = "display_name") String str, @zm6(name = "identity_provider") String str2) {
                return new B2BSCIMCreateConnection(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof B2BSCIMCreateConnection)) {
                    return false;
                }
                B2BSCIMCreateConnection b2BSCIMCreateConnection = (B2BSCIMCreateConnection) obj;
                return rg6.d(this.displayName, b2BSCIMCreateConnection.displayName) && rg6.d(this.identityProvider, b2BSCIMCreateConnection.identityProvider);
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
                return px3.j("B2BSCIMCreateConnection(displayName=", this.displayName, ", identityProvider=", this.identityProvider, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMGetConnectionGroups {
            public static final int $stable = 0;
            private final String cursor;
            private final Integer limit;

            public B2BSCIMGetConnectionGroups(Integer num, String str) {
                this.limit = num;
                this.cursor = str;
            }

            public static /* synthetic */ B2BSCIMGetConnectionGroups copy$default(B2BSCIMGetConnectionGroups b2BSCIMGetConnectionGroups, Integer num, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = b2BSCIMGetConnectionGroups.limit;
                }
                if ((i & 2) != 0) {
                    str = b2BSCIMGetConnectionGroups.cursor;
                }
                return b2BSCIMGetConnectionGroups.copy(num, str);
            }

            public final Integer component1() {
                return this.limit;
            }

            public final String component2() {
                return this.cursor;
            }

            public final B2BSCIMGetConnectionGroups copy(Integer num, String str) {
                return new B2BSCIMGetConnectionGroups(num, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof B2BSCIMGetConnectionGroups)) {
                    return false;
                }
                B2BSCIMGetConnectionGroups b2BSCIMGetConnectionGroups = (B2BSCIMGetConnectionGroups) obj;
                return rg6.d(this.limit, b2BSCIMGetConnectionGroups.limit) && rg6.d(this.cursor, b2BSCIMGetConnectionGroups.cursor);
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
                return "B2BSCIMGetConnectionGroups(limit=" + this.limit + ", cursor=" + this.cursor + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMRotateConnectionRequest {
            public static final int $stable = 0;
            private final String connectionId;

            public B2BSCIMRotateConnectionRequest(@zm6(name = "connection_id") String str) {
                str.getClass();
                this.connectionId = str;
            }

            public static /* synthetic */ B2BSCIMRotateConnectionRequest copy$default(B2BSCIMRotateConnectionRequest b2BSCIMRotateConnectionRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = b2BSCIMRotateConnectionRequest.connectionId;
                }
                return b2BSCIMRotateConnectionRequest.copy(str);
            }

            public final String component1() {
                return this.connectionId;
            }

            public final B2BSCIMRotateConnectionRequest copy(@zm6(name = "connection_id") String str) {
                str.getClass();
                return new B2BSCIMRotateConnectionRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof B2BSCIMRotateConnectionRequest) && rg6.d(this.connectionId, ((B2BSCIMRotateConnectionRequest) obj).connectionId);
            }

            public final String getConnectionId() {
                return this.connectionId;
            }

            public int hashCode() {
                return this.connectionId.hashCode();
            }

            public String toString() {
                return oe9.m("B2BSCIMRotateConnectionRequest(connectionId=", this.connectionId, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSCIMUpdateConnection {
            public static final int $stable = 8;
            private final String connectionId;
            private final String displayName;
            private final String identityProvider;
            private final List<SCIMGroupImplicitRoleAssignment> scimGroupImplicitRoleAssignments;

            public B2BSCIMUpdateConnection(@zm6(name = "connection_id") String str, @zm6(name = "display_name") String str2, @zm6(name = "identity_provider") String str3, @zm6(name = "scim_group_implicit_role_assignments") List<SCIMGroupImplicitRoleAssignment> list) {
                str.getClass();
                this.connectionId = str;
                this.displayName = str2;
                this.identityProvider = str3;
                this.scimGroupImplicitRoleAssignments = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ B2BSCIMUpdateConnection copy$default(B2BSCIMUpdateConnection b2BSCIMUpdateConnection, String str, String str2, String str3, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = b2BSCIMUpdateConnection.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = b2BSCIMUpdateConnection.displayName;
                }
                if ((i & 4) != 0) {
                    str3 = b2BSCIMUpdateConnection.identityProvider;
                }
                if ((i & 8) != 0) {
                    list = b2BSCIMUpdateConnection.scimGroupImplicitRoleAssignments;
                }
                return b2BSCIMUpdateConnection.copy(str, str2, str3, list);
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

            public final B2BSCIMUpdateConnection copy(@zm6(name = "connection_id") String str, @zm6(name = "display_name") String str2, @zm6(name = "identity_provider") String str3, @zm6(name = "scim_group_implicit_role_assignments") List<SCIMGroupImplicitRoleAssignment> list) {
                str.getClass();
                return new B2BSCIMUpdateConnection(str, str2, str3, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof B2BSCIMUpdateConnection)) {
                    return false;
                }
                B2BSCIMUpdateConnection b2BSCIMUpdateConnection = (B2BSCIMUpdateConnection) obj;
                return rg6.d(this.connectionId, b2BSCIMUpdateConnection.connectionId) && rg6.d(this.displayName, b2BSCIMUpdateConnection.displayName) && rg6.d(this.identityProvider, b2BSCIMUpdateConnection.identityProvider) && rg6.d(this.scimGroupImplicitRoleAssignments, b2BSCIMUpdateConnection.scimGroupImplicitRoleAssignments);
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
                StringBuilder sbO = ch0.o("B2BSCIMUpdateConnection(connectionId=", str, ", displayName=", str2, ", identityProvider=");
                sbO.append(str3);
                sbO.append(", scimGroupImplicitRoleAssignments=");
                sbO.append(list);
                sbO.append(")");
                return sbO.toString();
            }
        }

        private SCIM() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SearchManager {
        public static final int $stable = 0;
        public static final SearchManager INSTANCE = new SearchManager();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SearchMember {
            public static final int $stable = 0;
            private final String emailAddress;
            private final String organizationId;

            public SearchMember(@zm6(name = "email_address") String str, @zm6(name = "organization_id") String str2) {
                str.getClass();
                str2.getClass();
                this.emailAddress = str;
                this.organizationId = str2;
            }

            public static /* synthetic */ SearchMember copy$default(SearchMember searchMember, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = searchMember.emailAddress;
                }
                if ((i & 2) != 0) {
                    str2 = searchMember.organizationId;
                }
                return searchMember.copy(str, str2);
            }

            public final String component1() {
                return this.emailAddress;
            }

            public final String component2() {
                return this.organizationId;
            }

            public final SearchMember copy(@zm6(name = "email_address") String str, @zm6(name = "organization_id") String str2) {
                str.getClass();
                str2.getClass();
                return new SearchMember(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SearchMember)) {
                    return false;
                }
                SearchMember searchMember = (SearchMember) obj;
                return rg6.d(this.emailAddress, searchMember.emailAddress) && rg6.d(this.organizationId, searchMember.organizationId);
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public int hashCode() {
                return this.organizationId.hashCode() + (this.emailAddress.hashCode() * 31);
            }

            public String toString() {
                return px3.j("SearchMember(emailAddress=", this.emailAddress, ", organizationId=", this.organizationId, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SearchOrganization {
            public static final int $stable = 0;
            private final String organizationSlug;

            public SearchOrganization(@zm6(name = "organization_slug") String str) {
                str.getClass();
                this.organizationSlug = str;
            }

            public static /* synthetic */ SearchOrganization copy$default(SearchOrganization searchOrganization, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = searchOrganization.organizationSlug;
                }
                return searchOrganization.copy(str);
            }

            public final String component1() {
                return this.organizationSlug;
            }

            public final SearchOrganization copy(@zm6(name = "organization_slug") String str) {
                str.getClass();
                return new SearchOrganization(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SearchOrganization) && rg6.d(this.organizationSlug, ((SearchOrganization) obj).organizationSlug);
            }

            public final String getOrganizationSlug() {
                return this.organizationSlug;
            }

            public int hashCode() {
                return this.organizationSlug.hashCode();
            }

            public String toString() {
                return oe9.m("SearchOrganization(organizationSlug=", this.organizationSlug, ")");
            }
        }

        private SearchManager() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class SearchQuery {
        public static final int $stable = 8;
        private final List<SearchQueryOperand> operands;
        private final SearchOperator operator;

        public SearchQuery(SearchOperator searchOperator, List<SearchQueryOperand> list) {
            searchOperator.getClass();
            list.getClass();
            this.operator = searchOperator;
            this.operands = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SearchQuery copy$default(SearchQuery searchQuery, SearchOperator searchOperator, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                searchOperator = searchQuery.operator;
            }
            if ((i & 2) != 0) {
                list = searchQuery.operands;
            }
            return searchQuery.copy(searchOperator, list);
        }

        public final SearchOperator component1() {
            return this.operator;
        }

        public final List<SearchQueryOperand> component2() {
            return this.operands;
        }

        public final SearchQuery copy(SearchOperator searchOperator, List<SearchQueryOperand> list) {
            searchOperator.getClass();
            list.getClass();
            return new SearchQuery(searchOperator, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SearchQuery)) {
                return false;
            }
            SearchQuery searchQuery = (SearchQuery) obj;
            return this.operator == searchQuery.operator && rg6.d(this.operands, searchQuery.operands);
        }

        public final List<SearchQueryOperand> getOperands() {
            return this.operands;
        }

        public final SearchOperator getOperator() {
            return this.operator;
        }

        public int hashCode() {
            return this.operands.hashCode() + (this.operator.hashCode() * 31);
        }

        public String toString() {
            return "SearchQuery(operator=" + this.operator + ", operands=" + this.operands + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @in6(generateAdapter = true)
    public static final class SearchQueryOperand {
        public static final int $stable = 8;
        private final String filterName;
        private final Object filterValue;

        public SearchQueryOperand(@zm6(name = "filter_name") String str, @zm6(name = "filter_value") Object obj) {
            str.getClass();
            obj.getClass();
            this.filterName = str;
            this.filterValue = obj;
        }

        public static /* synthetic */ SearchQueryOperand copy$default(SearchQueryOperand searchQueryOperand, String str, Object obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                str = searchQueryOperand.filterName;
            }
            if ((i & 2) != 0) {
                obj = searchQueryOperand.filterValue;
            }
            return searchQueryOperand.copy(str, obj);
        }

        public final String component1() {
            return this.filterName;
        }

        public final Object component2() {
            return this.filterValue;
        }

        public final SearchQueryOperand copy(@zm6(name = "filter_name") String str, @zm6(name = "filter_value") Object obj) {
            str.getClass();
            obj.getClass();
            return new SearchQueryOperand(str, obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SearchQueryOperand)) {
                return false;
            }
            SearchQueryOperand searchQueryOperand = (SearchQueryOperand) obj;
            return rg6.d(this.filterName, searchQueryOperand.filterName) && rg6.d(this.filterValue, searchQueryOperand.filterValue);
        }

        public final String getFilterName() {
            return this.filterName;
        }

        public final Object getFilterValue() {
            return this.filterValue;
        }

        public int hashCode() {
            return this.filterValue.hashCode() + (this.filterName.hashCode() * 31);
        }

        public String toString() {
            return "SearchQueryOperand(filterName=" + this.filterName + ", filterValue=" + this.filterValue + ")";
        }
    }

    private B2BRequests() {
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Discovery {
        public static final int $stable = 0;
        public static final Discovery INSTANCE = new Discovery();

        private Discovery() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class MembershipsRequest {
            public static final int $stable = 0;
            private final String intermediateSessionToken;

            public /* synthetic */ MembershipsRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }

            public static /* synthetic */ MembershipsRequest copy$default(MembershipsRequest membershipsRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = membershipsRequest.intermediateSessionToken;
                }
                return membershipsRequest.copy(str);
            }

            public final String component1() {
                return this.intermediateSessionToken;
            }

            public final MembershipsRequest copy(@zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str) {
                return new MembershipsRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof MembershipsRequest) && rg6.d(this.intermediateSessionToken, ((MembershipsRequest) obj).intermediateSessionToken);
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public int hashCode() {
                String str = this.intermediateSessionToken;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return oe9.m("MembershipsRequest(intermediateSessionToken=", this.intermediateSessionToken, ")");
            }

            public MembershipsRequest(@zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str) {
                this.intermediateSessionToken = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public MembershipsRequest() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SessionExchangeRequest {
            public static final int $stable = 0;
            private final String intermediateSessionToken;
            private final String organizationId;
            private final int sessionDurationMinutes;

            public SessionExchangeRequest(@zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str, @zm6(name = "organization_id") String str2, @zm6(name = "session_duration_minutes") int i) {
                str2.getClass();
                this.intermediateSessionToken = str;
                this.organizationId = str2;
                this.sessionDurationMinutes = i;
            }

            public static /* synthetic */ SessionExchangeRequest copy$default(SessionExchangeRequest sessionExchangeRequest, String str, String str2, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = sessionExchangeRequest.intermediateSessionToken;
                }
                if ((i2 & 2) != 0) {
                    str2 = sessionExchangeRequest.organizationId;
                }
                if ((i2 & 4) != 0) {
                    i = sessionExchangeRequest.sessionDurationMinutes;
                }
                return sessionExchangeRequest.copy(str, str2, i);
            }

            public final String component1() {
                return this.intermediateSessionToken;
            }

            public final String component2() {
                return this.organizationId;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final SessionExchangeRequest copy(@zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str, @zm6(name = "organization_id") String str2, @zm6(name = "session_duration_minutes") int i) {
                str2.getClass();
                return new SessionExchangeRequest(str, str2, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SessionExchangeRequest)) {
                    return false;
                }
                SessionExchangeRequest sessionExchangeRequest = (SessionExchangeRequest) obj;
                return rg6.d(this.intermediateSessionToken, sessionExchangeRequest.intermediateSessionToken) && rg6.d(this.organizationId, sessionExchangeRequest.organizationId) && this.sessionDurationMinutes == sessionExchangeRequest.sessionDurationMinutes;
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                String str = this.intermediateSessionToken;
                return Integer.hashCode(this.sessionDurationMinutes) + ksb.h((str == null ? 0 : str.hashCode()) * 31, 31, this.organizationId);
            }

            public String toString() {
                return ch0.h(this.sessionDurationMinutes, ")", ch0.o("SessionExchangeRequest(intermediateSessionToken=", this.intermediateSessionToken, ", organizationId=", this.organizationId, ", sessionDurationMinutes="));
            }

            public /* synthetic */ SessionExchangeRequest(String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : str, str2, i);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CreateRequest {
            public static final int $stable = 8;
            private final List<AllowedAuthMethods> allowedAuthMethods;
            private final AuthMethods authMethods;
            private final List<String> emailAllowedDomains;
            private final EmailInvites emailInvites;
            private final EmailJitProvisioning emailJitProvisioning;
            private final String intermediateSessionToken;
            private final String organizationLogoUrl;
            private final String organizationName;
            private final String organizationSlug;
            private final int sessionDurationMinutes;
            private final SsoJitProvisioning ssoJitProvisioning;

            /* JADX WARN: Multi-variable type inference failed */
            public CreateRequest(@zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str, @zm6(name = "session_duration_minutes") int i, @zm6(name = "organization_name") String str2, @zm6(name = "organization_slug") String str3, @zm6(name = "organization_logo_url") String str4, @zm6(name = "sso_jit_provisioning") SsoJitProvisioning ssoJitProvisioning, @zm6(name = "email_allowed_domains") List<String> list, @zm6(name = "email_jit_provisioning") EmailJitProvisioning emailJitProvisioning, @zm6(name = "email_invites") EmailInvites emailInvites, @zm6(name = "auth_methods") AuthMethods authMethods, @zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list2) {
                this.intermediateSessionToken = str;
                this.sessionDurationMinutes = i;
                this.organizationName = str2;
                this.organizationSlug = str3;
                this.organizationLogoUrl = str4;
                this.ssoJitProvisioning = ssoJitProvisioning;
                this.emailAllowedDomains = list;
                this.emailJitProvisioning = emailJitProvisioning;
                this.emailInvites = emailInvites;
                this.authMethods = authMethods;
                this.allowedAuthMethods = list2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CreateRequest copy$default(CreateRequest createRequest, String str, int i, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List list2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = createRequest.intermediateSessionToken;
                }
                if ((i2 & 2) != 0) {
                    i = createRequest.sessionDurationMinutes;
                }
                if ((i2 & 4) != 0) {
                    str2 = createRequest.organizationName;
                }
                if ((i2 & 8) != 0) {
                    str3 = createRequest.organizationSlug;
                }
                if ((i2 & 16) != 0) {
                    str4 = createRequest.organizationLogoUrl;
                }
                if ((i2 & 32) != 0) {
                    ssoJitProvisioning = createRequest.ssoJitProvisioning;
                }
                if ((i2 & 64) != 0) {
                    list = createRequest.emailAllowedDomains;
                }
                if ((i2 & 128) != 0) {
                    emailJitProvisioning = createRequest.emailJitProvisioning;
                }
                if ((i2 & 256) != 0) {
                    emailInvites = createRequest.emailInvites;
                }
                if ((i2 & 512) != 0) {
                    authMethods = createRequest.authMethods;
                }
                if ((i2 & 1024) != 0) {
                    list2 = createRequest.allowedAuthMethods;
                }
                AuthMethods authMethods2 = authMethods;
                List list3 = list2;
                EmailJitProvisioning emailJitProvisioning2 = emailJitProvisioning;
                EmailInvites emailInvites2 = emailInvites;
                SsoJitProvisioning ssoJitProvisioning2 = ssoJitProvisioning;
                List list4 = list;
                String str5 = str4;
                String str6 = str2;
                return createRequest.copy(str, i, str6, str3, str5, ssoJitProvisioning2, list4, emailJitProvisioning2, emailInvites2, authMethods2, list3);
            }

            public final String component1() {
                return this.intermediateSessionToken;
            }

            public final AuthMethods component10() {
                return this.authMethods;
            }

            public final List<AllowedAuthMethods> component11() {
                return this.allowedAuthMethods;
            }

            public final int component2() {
                return this.sessionDurationMinutes;
            }

            public final String component3() {
                return this.organizationName;
            }

            public final String component4() {
                return this.organizationSlug;
            }

            public final String component5() {
                return this.organizationLogoUrl;
            }

            public final SsoJitProvisioning component6() {
                return this.ssoJitProvisioning;
            }

            public final List<String> component7() {
                return this.emailAllowedDomains;
            }

            public final EmailJitProvisioning component8() {
                return this.emailJitProvisioning;
            }

            public final EmailInvites component9() {
                return this.emailInvites;
            }

            public final CreateRequest copy(@zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str, @zm6(name = "session_duration_minutes") int i, @zm6(name = "organization_name") String str2, @zm6(name = "organization_slug") String str3, @zm6(name = "organization_logo_url") String str4, @zm6(name = "sso_jit_provisioning") SsoJitProvisioning ssoJitProvisioning, @zm6(name = "email_allowed_domains") List<String> list, @zm6(name = "email_jit_provisioning") EmailJitProvisioning emailJitProvisioning, @zm6(name = "email_invites") EmailInvites emailInvites, @zm6(name = "auth_methods") AuthMethods authMethods, @zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list2) {
                return new CreateRequest(str, i, str2, str3, str4, ssoJitProvisioning, list, emailJitProvisioning, emailInvites, authMethods, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CreateRequest)) {
                    return false;
                }
                CreateRequest createRequest = (CreateRequest) obj;
                return rg6.d(this.intermediateSessionToken, createRequest.intermediateSessionToken) && this.sessionDurationMinutes == createRequest.sessionDurationMinutes && rg6.d(this.organizationName, createRequest.organizationName) && rg6.d(this.organizationSlug, createRequest.organizationSlug) && rg6.d(this.organizationLogoUrl, createRequest.organizationLogoUrl) && this.ssoJitProvisioning == createRequest.ssoJitProvisioning && rg6.d(this.emailAllowedDomains, createRequest.emailAllowedDomains) && this.emailJitProvisioning == createRequest.emailJitProvisioning && this.emailInvites == createRequest.emailInvites && this.authMethods == createRequest.authMethods && rg6.d(this.allowedAuthMethods, createRequest.allowedAuthMethods);
            }

            public final List<AllowedAuthMethods> getAllowedAuthMethods() {
                return this.allowedAuthMethods;
            }

            public final AuthMethods getAuthMethods() {
                return this.authMethods;
            }

            public final List<String> getEmailAllowedDomains() {
                return this.emailAllowedDomains;
            }

            public final EmailInvites getEmailInvites() {
                return this.emailInvites;
            }

            public final EmailJitProvisioning getEmailJitProvisioning() {
                return this.emailJitProvisioning;
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final String getOrganizationLogoUrl() {
                return this.organizationLogoUrl;
            }

            public final String getOrganizationName() {
                return this.organizationName;
            }

            public final String getOrganizationSlug() {
                return this.organizationSlug;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final SsoJitProvisioning getSsoJitProvisioning() {
                return this.ssoJitProvisioning;
            }

            public int hashCode() {
                String str = this.intermediateSessionToken;
                int iC = px3.c(this.sessionDurationMinutes, (str == null ? 0 : str.hashCode()) * 31, 31);
                String str2 = this.organizationName;
                int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.organizationSlug;
                int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.organizationLogoUrl;
                int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
                SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
                int iHashCode4 = (iHashCode3 + (ssoJitProvisioning == null ? 0 : ssoJitProvisioning.hashCode())) * 31;
                List<String> list = this.emailAllowedDomains;
                int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
                EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
                int iHashCode6 = (iHashCode5 + (emailJitProvisioning == null ? 0 : emailJitProvisioning.hashCode())) * 31;
                EmailInvites emailInvites = this.emailInvites;
                int iHashCode7 = (iHashCode6 + (emailInvites == null ? 0 : emailInvites.hashCode())) * 31;
                AuthMethods authMethods = this.authMethods;
                int iHashCode8 = (iHashCode7 + (authMethods == null ? 0 : authMethods.hashCode())) * 31;
                List<AllowedAuthMethods> list2 = this.allowedAuthMethods;
                return iHashCode8 + (list2 != null ? list2.hashCode() : 0);
            }

            public String toString() {
                String str = this.intermediateSessionToken;
                int i = this.sessionDurationMinutes;
                String str2 = this.organizationName;
                String str3 = this.organizationSlug;
                String str4 = this.organizationLogoUrl;
                SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
                List<String> list = this.emailAllowedDomains;
                EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
                EmailInvites emailInvites = this.emailInvites;
                AuthMethods authMethods = this.authMethods;
                List<AllowedAuthMethods> list2 = this.allowedAuthMethods;
                StringBuilder sbM = ch0.m(i, "CreateRequest(intermediateSessionToken=", str, ", sessionDurationMinutes=", ", organizationName=");
                qq6.o(sbM, str2, ", organizationSlug=", str3, ", organizationLogoUrl=");
                sbM.append(str4);
                sbM.append(", ssoJitProvisioning=");
                sbM.append(ssoJitProvisioning);
                sbM.append(", emailAllowedDomains=");
                sbM.append(list);
                sbM.append(", emailJitProvisioning=");
                sbM.append(emailJitProvisioning);
                sbM.append(", emailInvites=");
                sbM.append(emailInvites);
                sbM.append(", authMethods=");
                sbM.append(authMethods);
                sbM.append(", allowedAuthMethods=");
                return ih1.k(sbM, list2, ")");
            }

            public /* synthetic */ CreateRequest(String str, int i, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List list, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? null : str, i, str2, str3, str4, ssoJitProvisioning, list, emailJitProvisioning, emailInvites, authMethods, list2);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class SSO {
        public static final int $stable = 0;
        public static final SSO INSTANCE = new SSO();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOSAMLDeleteVerificationCertificateRequest {
            public static final int $stable = 0;
            private final String certificateId;
            private final String connectionId;

            public B2BSSOSAMLDeleteVerificationCertificateRequest(@zm6(name = "connection_id") String str, @zm6(name = "certificate_id") String str2) {
                str.getClass();
                str2.getClass();
                this.connectionId = str;
                this.certificateId = str2;
            }

            public static /* synthetic */ B2BSSOSAMLDeleteVerificationCertificateRequest copy$default(B2BSSOSAMLDeleteVerificationCertificateRequest b2BSSOSAMLDeleteVerificationCertificateRequest, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = b2BSSOSAMLDeleteVerificationCertificateRequest.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = b2BSSOSAMLDeleteVerificationCertificateRequest.certificateId;
                }
                return b2BSSOSAMLDeleteVerificationCertificateRequest.copy(str, str2);
            }

            public final String component1() {
                return this.connectionId;
            }

            public final String component2() {
                return this.certificateId;
            }

            public final B2BSSOSAMLDeleteVerificationCertificateRequest copy(@zm6(name = "connection_id") String str, @zm6(name = "certificate_id") String str2) {
                str.getClass();
                str2.getClass();
                return new B2BSSOSAMLDeleteVerificationCertificateRequest(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof B2BSSOSAMLDeleteVerificationCertificateRequest)) {
                    return false;
                }
                B2BSSOSAMLDeleteVerificationCertificateRequest b2BSSOSAMLDeleteVerificationCertificateRequest = (B2BSSOSAMLDeleteVerificationCertificateRequest) obj;
                return rg6.d(this.connectionId, b2BSSOSAMLDeleteVerificationCertificateRequest.connectionId) && rg6.d(this.certificateId, b2BSSOSAMLDeleteVerificationCertificateRequest.certificateId);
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
                return px3.j("B2BSSOSAMLDeleteVerificationCertificateRequest(connectionId=", this.connectionId, ", certificateId=", this.certificateId, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class B2BSSOSAMLUpdateConnectionByURLRequest {
            public static final int $stable = 0;
            private final String connectionId;
            private final String metadataUrl;

            public B2BSSOSAMLUpdateConnectionByURLRequest(@zm6(name = "connection_id") String str, @zm6(name = "metadata_url") String str2) {
                str.getClass();
                str2.getClass();
                this.connectionId = str;
                this.metadataUrl = str2;
            }

            public static /* synthetic */ B2BSSOSAMLUpdateConnectionByURLRequest copy$default(B2BSSOSAMLUpdateConnectionByURLRequest b2BSSOSAMLUpdateConnectionByURLRequest, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = b2BSSOSAMLUpdateConnectionByURLRequest.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = b2BSSOSAMLUpdateConnectionByURLRequest.metadataUrl;
                }
                return b2BSSOSAMLUpdateConnectionByURLRequest.copy(str, str2);
            }

            public final String component1() {
                return this.connectionId;
            }

            public final String component2() {
                return this.metadataUrl;
            }

            public final B2BSSOSAMLUpdateConnectionByURLRequest copy(@zm6(name = "connection_id") String str, @zm6(name = "metadata_url") String str2) {
                str.getClass();
                str2.getClass();
                return new B2BSSOSAMLUpdateConnectionByURLRequest(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof B2BSSOSAMLUpdateConnectionByURLRequest)) {
                    return false;
                }
                B2BSSOSAMLUpdateConnectionByURLRequest b2BSSOSAMLUpdateConnectionByURLRequest = (B2BSSOSAMLUpdateConnectionByURLRequest) obj;
                return rg6.d(this.connectionId, b2BSSOSAMLUpdateConnectionByURLRequest.connectionId) && rg6.d(this.metadataUrl, b2BSSOSAMLUpdateConnectionByURLRequest.metadataUrl);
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
                return px3.j("B2BSSOSAMLUpdateConnectionByURLRequest(connectionId=", this.connectionId, ", metadataUrl=", this.metadataUrl, ")");
            }
        }

        private SSO() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class OIDCCreateRequest {
            public static final int $stable = 0;
            private final String displayName;

            public /* synthetic */ OIDCCreateRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }

            public static /* synthetic */ OIDCCreateRequest copy$default(OIDCCreateRequest oIDCCreateRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = oIDCCreateRequest.displayName;
                }
                return oIDCCreateRequest.copy(str);
            }

            public final String component1() {
                return this.displayName;
            }

            public final OIDCCreateRequest copy(@zm6(name = "display_name") String str) {
                return new OIDCCreateRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof OIDCCreateRequest) && rg6.d(this.displayName, ((OIDCCreateRequest) obj).displayName);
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
                return oe9.m("OIDCCreateRequest(displayName=", this.displayName, ")");
            }

            public OIDCCreateRequest(@zm6(name = "display_name") String str) {
                this.displayName = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public OIDCCreateRequest() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SAMLCreateRequest {
            public static final int $stable = 0;
            private final String displayName;

            public /* synthetic */ SAMLCreateRequest(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }

            public static /* synthetic */ SAMLCreateRequest copy$default(SAMLCreateRequest sAMLCreateRequest, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sAMLCreateRequest.displayName;
                }
                return sAMLCreateRequest.copy(str);
            }

            public final String component1() {
                return this.displayName;
            }

            public final SAMLCreateRequest copy(@zm6(name = "display_name") String str) {
                return new SAMLCreateRequest(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SAMLCreateRequest) && rg6.d(this.displayName, ((SAMLCreateRequest) obj).displayName);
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
                return oe9.m("SAMLCreateRequest(displayName=", this.displayName, ")");
            }

            public SAMLCreateRequest(@zm6(name = "display_name") String str) {
                this.displayName = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public SAMLCreateRequest() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final String codeVerifier;
            private final String intermediateSessionToken;
            private final Locale locale;
            private final int sessionDurationMinutes;
            private final String ssoToken;

            public AuthenticateRequest(@zm6(name = "sso_token") String str, @zm6(name = "session_duration_minutes") int i, @zm6(name = "pkce_code_verifier") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3, Locale locale) {
                str.getClass();
                str2.getClass();
                this.ssoToken = str;
                this.sessionDurationMinutes = i;
                this.codeVerifier = str2;
                this.intermediateSessionToken = str3;
                this.locale = locale;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, int i, String str2, String str3, Locale locale, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.ssoToken;
                }
                if ((i2 & 2) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                if ((i2 & 4) != 0) {
                    str2 = authenticateRequest.codeVerifier;
                }
                if ((i2 & 8) != 0) {
                    str3 = authenticateRequest.intermediateSessionToken;
                }
                if ((i2 & 16) != 0) {
                    locale = authenticateRequest.locale;
                }
                Locale locale2 = locale;
                String str4 = str2;
                return authenticateRequest.copy(str, i, str4, str3, locale2);
            }

            public final String component1() {
                return this.ssoToken;
            }

            public final int component2() {
                return this.sessionDurationMinutes;
            }

            public final String component3() {
                return this.codeVerifier;
            }

            public final String component4() {
                return this.intermediateSessionToken;
            }

            public final Locale component5() {
                return this.locale;
            }

            public final AuthenticateRequest copy(@zm6(name = "sso_token") String str, @zm6(name = "session_duration_minutes") int i, @zm6(name = "pkce_code_verifier") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3, Locale locale) {
                str.getClass();
                str2.getClass();
                return new AuthenticateRequest(str, i, str2, str3, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.ssoToken, authenticateRequest.ssoToken) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.codeVerifier, authenticateRequest.codeVerifier) && rg6.d(this.intermediateSessionToken, authenticateRequest.intermediateSessionToken) && this.locale == authenticateRequest.locale;
            }

            public final String getCodeVerifier() {
                return this.codeVerifier;
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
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
                int iH = ksb.h(px3.c(this.sessionDurationMinutes, this.ssoToken.hashCode() * 31, 31), 31, this.codeVerifier);
                String str = this.intermediateSessionToken;
                int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.ssoToken;
                int i = this.sessionDurationMinutes;
                String str2 = this.codeVerifier;
                String str3 = this.intermediateSessionToken;
                Locale locale = this.locale;
                StringBuilder sbM = ch0.m(i, "AuthenticateRequest(ssoToken=", str, ", sessionDurationMinutes=", ", codeVerifier=");
                qq6.o(sbM, str2, ", intermediateSessionToken=", str3, ", locale=");
                return ch0.k(sbM, locale, ")");
            }

            public /* synthetic */ AuthenticateRequest(String str, int i, String str2, String str3, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, i, str2, (i2 & 8) != 0 ? null : str3, (i2 & 16) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SAMLUpdateRequest {
            public static final int $stable = 8;
            private final Map<String, String> attributeMapping;
            private final String connectionId;
            private final String displayName;
            private final String idpEntityId;
            private final String idpSsoUrl;
            private final List<ConnectionRoleAssignment> samlConnectionImplicitRoleAssignment;
            private final List<GroupRoleAssignment> samlGroupImplicitRoleAssignment;
            private final String x509Certificate;

            public /* synthetic */ SAMLUpdateRequest(String str, String str2, String str3, Map map, String str4, String str5, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : map, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : list, (i & 128) != 0 ? null : list2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ SAMLUpdateRequest copy$default(SAMLUpdateRequest sAMLUpdateRequest, String str, String str2, String str3, Map map, String str4, String str5, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sAMLUpdateRequest.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = sAMLUpdateRequest.idpEntityId;
                }
                if ((i & 4) != 0) {
                    str3 = sAMLUpdateRequest.displayName;
                }
                if ((i & 8) != 0) {
                    map = sAMLUpdateRequest.attributeMapping;
                }
                if ((i & 16) != 0) {
                    str4 = sAMLUpdateRequest.idpSsoUrl;
                }
                if ((i & 32) != 0) {
                    str5 = sAMLUpdateRequest.x509Certificate;
                }
                if ((i & 64) != 0) {
                    list = sAMLUpdateRequest.samlConnectionImplicitRoleAssignment;
                }
                if ((i & 128) != 0) {
                    list2 = sAMLUpdateRequest.samlGroupImplicitRoleAssignment;
                }
                List list3 = list;
                List list4 = list2;
                String str6 = str4;
                String str7 = str5;
                return sAMLUpdateRequest.copy(str, str2, str3, map, str6, str7, list3, list4);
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

            public final SAMLUpdateRequest copy(@zm6(name = "connection_id") String str, @zm6(name = "idp_entity_id") String str2, @zm6(name = "display_name") String str3, @zm6(name = "attribute_mapping") Map<String, String> map, @zm6(name = "idp_sso_url") String str4, @zm6(name = "x509_certificate") String str5, @zm6(name = "saml_connection_implicit_role_assignments") List<ConnectionRoleAssignment> list, @zm6(name = "saml_group_implicit_role_assignments") List<GroupRoleAssignment> list2) {
                str.getClass();
                return new SAMLUpdateRequest(str, str2, str3, map, str4, str5, list, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SAMLUpdateRequest)) {
                    return false;
                }
                SAMLUpdateRequest sAMLUpdateRequest = (SAMLUpdateRequest) obj;
                return rg6.d(this.connectionId, sAMLUpdateRequest.connectionId) && rg6.d(this.idpEntityId, sAMLUpdateRequest.idpEntityId) && rg6.d(this.displayName, sAMLUpdateRequest.displayName) && rg6.d(this.attributeMapping, sAMLUpdateRequest.attributeMapping) && rg6.d(this.idpSsoUrl, sAMLUpdateRequest.idpSsoUrl) && rg6.d(this.x509Certificate, sAMLUpdateRequest.x509Certificate) && rg6.d(this.samlConnectionImplicitRoleAssignment, sAMLUpdateRequest.samlConnectionImplicitRoleAssignment) && rg6.d(this.samlGroupImplicitRoleAssignment, sAMLUpdateRequest.samlGroupImplicitRoleAssignment);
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
                StringBuilder sbO = ch0.o("SAMLUpdateRequest(connectionId=", str, ", idpEntityId=", str2, ", displayName=");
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

            public SAMLUpdateRequest(@zm6(name = "connection_id") String str, @zm6(name = "idp_entity_id") String str2, @zm6(name = "display_name") String str3, @zm6(name = "attribute_mapping") Map<String, String> map, @zm6(name = "idp_sso_url") String str4, @zm6(name = "x509_certificate") String str5, @zm6(name = "saml_connection_implicit_role_assignments") List<ConnectionRoleAssignment> list, @zm6(name = "saml_group_implicit_role_assignments") List<GroupRoleAssignment> list2) {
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
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class OIDCUpdateRequest {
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

            public /* synthetic */ OIDCUpdateRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
            }

            public static /* synthetic */ OIDCUpdateRequest copy$default(OIDCUpdateRequest oIDCUpdateRequest, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = oIDCUpdateRequest.connectionId;
                }
                if ((i & 2) != 0) {
                    str2 = oIDCUpdateRequest.displayName;
                }
                if ((i & 4) != 0) {
                    str3 = oIDCUpdateRequest.issuer;
                }
                if ((i & 8) != 0) {
                    str4 = oIDCUpdateRequest.clientId;
                }
                if ((i & 16) != 0) {
                    str5 = oIDCUpdateRequest.clientSecret;
                }
                if ((i & 32) != 0) {
                    str6 = oIDCUpdateRequest.authorizationUrl;
                }
                if ((i & 64) != 0) {
                    str7 = oIDCUpdateRequest.tokenUrl;
                }
                if ((i & 128) != 0) {
                    str8 = oIDCUpdateRequest.userInfoUrl;
                }
                if ((i & 256) != 0) {
                    str9 = oIDCUpdateRequest.jwksUrl;
                }
                String str10 = str8;
                String str11 = str9;
                String str12 = str6;
                String str13 = str7;
                String str14 = str5;
                String str15 = str3;
                return oIDCUpdateRequest.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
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

            public final OIDCUpdateRequest copy(@zm6(name = "connection_id") String str, @zm6(name = "display_name") String str2, String str3, @zm6(name = "client_id") String str4, @zm6(name = "client_secret") String str5, @zm6(name = "authorization_url") String str6, @zm6(name = "token_url") String str7, @zm6(name = "userinfo_url") String str8, @zm6(name = "jwks_url") String str9) {
                str.getClass();
                return new OIDCUpdateRequest(str, str2, str3, str4, str5, str6, str7, str8, str9);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof OIDCUpdateRequest)) {
                    return false;
                }
                OIDCUpdateRequest oIDCUpdateRequest = (OIDCUpdateRequest) obj;
                return rg6.d(this.connectionId, oIDCUpdateRequest.connectionId) && rg6.d(this.displayName, oIDCUpdateRequest.displayName) && rg6.d(this.issuer, oIDCUpdateRequest.issuer) && rg6.d(this.clientId, oIDCUpdateRequest.clientId) && rg6.d(this.clientSecret, oIDCUpdateRequest.clientSecret) && rg6.d(this.authorizationUrl, oIDCUpdateRequest.authorizationUrl) && rg6.d(this.tokenUrl, oIDCUpdateRequest.tokenUrl) && rg6.d(this.userInfoUrl, oIDCUpdateRequest.userInfoUrl) && rg6.d(this.jwksUrl, oIDCUpdateRequest.jwksUrl);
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
                StringBuilder sbO = ch0.o("OIDCUpdateRequest(connectionId=", str, ", displayName=", str2, ", issuer=");
                qq6.o(sbO, str3, ", clientId=", str4, ", clientSecret=");
                qq6.o(sbO, str5, ", authorizationUrl=", str6, ", tokenUrl=");
                qq6.o(sbO, str7, ", userInfoUrl=", str8, ", jwksUrl=");
                return ch0.l(sbO, str9, ")");
            }

            public OIDCUpdateRequest(@zm6(name = "connection_id") String str, @zm6(name = "display_name") String str2, String str3, @zm6(name = "client_id") String str4, @zm6(name = "client_secret") String str5, @zm6(name = "authorization_url") String str6, @zm6(name = "token_url") String str7, @zm6(name = "userinfo_url") String str8, @zm6(name = "jwks_url") String str9) {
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
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OTP {
        public static final int $stable = 0;
        public static final OTP INSTANCE = new OTP();

        private OTP() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Email {
            public static final int $stable = 0;
            public static final Email INSTANCE = new Email();

            private Email() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            public static final class Discovery {
                public static final int $stable = 0;
                public static final Discovery INSTANCE = new Discovery();

                /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
                @in6(generateAdapter = true)
                public static final class AuthenticateRequest {
                    public static final int $stable = 0;
                    private final String code;
                    private final String emailAddress;

                    public AuthenticateRequest(String str, @zm6(name = "email_address") String str2) {
                        str.getClass();
                        str2.getClass();
                        this.code = str;
                        this.emailAddress = str2;
                    }

                    public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = authenticateRequest.code;
                        }
                        if ((i & 2) != 0) {
                            str2 = authenticateRequest.emailAddress;
                        }
                        return authenticateRequest.copy(str, str2);
                    }

                    public final String component1() {
                        return this.code;
                    }

                    public final String component2() {
                        return this.emailAddress;
                    }

                    public final AuthenticateRequest copy(String str, @zm6(name = "email_address") String str2) {
                        str.getClass();
                        str2.getClass();
                        return new AuthenticateRequest(str, str2);
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof AuthenticateRequest)) {
                            return false;
                        }
                        AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                        return rg6.d(this.code, authenticateRequest.code) && rg6.d(this.emailAddress, authenticateRequest.emailAddress);
                    }

                    public final String getCode() {
                        return this.code;
                    }

                    public final String getEmailAddress() {
                        return this.emailAddress;
                    }

                    public int hashCode() {
                        return this.emailAddress.hashCode() + (this.code.hashCode() * 31);
                    }

                    public String toString() {
                        return px3.j("AuthenticateRequest(code=", this.code, ", emailAddress=", this.emailAddress, ")");
                    }
                }

                private Discovery() {
                }

                /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
                @in6(generateAdapter = true)
                public static final class SendRequest {
                    public static final int $stable = 0;
                    private final String emailAddress;
                    private final Locale locale;
                    private final String loginTemplateId;

                    public /* synthetic */ SendRequest(String str, String str2, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : locale);
                    }

                    public static /* synthetic */ SendRequest copy$default(SendRequest sendRequest, String str, String str2, Locale locale, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = sendRequest.emailAddress;
                        }
                        if ((i & 2) != 0) {
                            str2 = sendRequest.loginTemplateId;
                        }
                        if ((i & 4) != 0) {
                            locale = sendRequest.locale;
                        }
                        return sendRequest.copy(str, str2, locale);
                    }

                    public final String component1() {
                        return this.emailAddress;
                    }

                    public final String component2() {
                        return this.loginTemplateId;
                    }

                    public final Locale component3() {
                        return this.locale;
                    }

                    public final SendRequest copy(@zm6(name = "email_address") String str, @zm6(name = "login_template_id") String str2, Locale locale) {
                        str.getClass();
                        return new SendRequest(str, str2, locale);
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof SendRequest)) {
                            return false;
                        }
                        SendRequest sendRequest = (SendRequest) obj;
                        return rg6.d(this.emailAddress, sendRequest.emailAddress) && rg6.d(this.loginTemplateId, sendRequest.loginTemplateId) && this.locale == sendRequest.locale;
                    }

                    public final String getEmailAddress() {
                        return this.emailAddress;
                    }

                    public final Locale getLocale() {
                        return this.locale;
                    }

                    public final String getLoginTemplateId() {
                        return this.loginTemplateId;
                    }

                    public int hashCode() {
                        int iHashCode = this.emailAddress.hashCode() * 31;
                        String str = this.loginTemplateId;
                        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                        Locale locale = this.locale;
                        return iHashCode2 + (locale != null ? locale.hashCode() : 0);
                    }

                    public String toString() {
                        String str = this.emailAddress;
                        String str2 = this.loginTemplateId;
                        return ch0.k(ch0.o("SendRequest(emailAddress=", str, ", loginTemplateId=", str2, ", locale="), this.locale, ")");
                    }

                    public SendRequest(@zm6(name = "email_address") String str, @zm6(name = "login_template_id") String str2, Locale locale) {
                        str.getClass();
                        this.emailAddress = str;
                        this.loginTemplateId = str2;
                        this.locale = locale;
                    }
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateRequest {
                public static final int $stable = 0;
                private final String code;
                private final String emailAddress;
                private final Locale locale;
                private final String organizationId;
                private final int sessionDurationMinutes;

                public AuthenticateRequest(String str, @zm6(name = "organization_id") String str2, @zm6(name = "email_address") String str3, Locale locale, @zm6(name = "session_duration_minutes") int i) {
                    ih1.x(str, str2, str3);
                    this.code = str;
                    this.organizationId = str2;
                    this.emailAddress = str3;
                    this.locale = locale;
                    this.sessionDurationMinutes = i;
                }

                public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, String str3, Locale locale, int i, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        str = authenticateRequest.code;
                    }
                    if ((i2 & 2) != 0) {
                        str2 = authenticateRequest.organizationId;
                    }
                    if ((i2 & 4) != 0) {
                        str3 = authenticateRequest.emailAddress;
                    }
                    if ((i2 & 8) != 0) {
                        locale = authenticateRequest.locale;
                    }
                    if ((i2 & 16) != 0) {
                        i = authenticateRequest.sessionDurationMinutes;
                    }
                    int i3 = i;
                    String str4 = str3;
                    return authenticateRequest.copy(str, str2, str4, locale, i3);
                }

                public final String component1() {
                    return this.code;
                }

                public final String component2() {
                    return this.organizationId;
                }

                public final String component3() {
                    return this.emailAddress;
                }

                public final Locale component4() {
                    return this.locale;
                }

                public final int component5() {
                    return this.sessionDurationMinutes;
                }

                public final AuthenticateRequest copy(String str, @zm6(name = "organization_id") String str2, @zm6(name = "email_address") String str3, Locale locale, @zm6(name = "session_duration_minutes") int i) {
                    str.getClass();
                    str2.getClass();
                    str3.getClass();
                    return new AuthenticateRequest(str, str2, str3, locale, i);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof AuthenticateRequest)) {
                        return false;
                    }
                    AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                    return rg6.d(this.code, authenticateRequest.code) && rg6.d(this.organizationId, authenticateRequest.organizationId) && rg6.d(this.emailAddress, authenticateRequest.emailAddress) && this.locale == authenticateRequest.locale && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes;
                }

                public final String getCode() {
                    return this.code;
                }

                public final String getEmailAddress() {
                    return this.emailAddress;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getOrganizationId() {
                    return this.organizationId;
                }

                public final int getSessionDurationMinutes() {
                    return this.sessionDurationMinutes;
                }

                public int hashCode() {
                    int iH = ksb.h(ksb.h(this.code.hashCode() * 31, 31, this.organizationId), 31, this.emailAddress);
                    Locale locale = this.locale;
                    return Integer.hashCode(this.sessionDurationMinutes) + ((iH + (locale == null ? 0 : locale.hashCode())) * 31);
                }

                public String toString() {
                    String str = this.code;
                    String str2 = this.organizationId;
                    String str3 = this.emailAddress;
                    Locale locale = this.locale;
                    int i = this.sessionDurationMinutes;
                    StringBuilder sbO = ch0.o("AuthenticateRequest(code=", str, ", organizationId=", str2, ", emailAddress=");
                    sbO.append(str3);
                    sbO.append(", locale=");
                    sbO.append(locale);
                    sbO.append(", sessionDurationMinutes=");
                    return ch0.h(i, ")", sbO);
                }

                public /* synthetic */ AuthenticateRequest(String str, String str2, String str3, Locale locale, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, (i2 & 8) != 0 ? null : locale, i);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class LoginOrSignupRequest {
                public static final int $stable = 0;
                private final String emailAddress;
                private final Locale locale;
                private final String loginTemplateId;
                private final String organizationId;
                private final String signupTemplateId;

                public LoginOrSignupRequest(@zm6(name = "organization_id") String str, @zm6(name = "email_address") String str2, @zm6(name = "login_template_id") String str3, @zm6(name = "signup_template_id") String str4, Locale locale) {
                    str.getClass();
                    str2.getClass();
                    this.organizationId = str;
                    this.emailAddress = str2;
                    this.loginTemplateId = str3;
                    this.signupTemplateId = str4;
                    this.locale = locale;
                }

                public static /* synthetic */ LoginOrSignupRequest copy$default(LoginOrSignupRequest loginOrSignupRequest, String str, String str2, String str3, String str4, Locale locale, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = loginOrSignupRequest.organizationId;
                    }
                    if ((i & 2) != 0) {
                        str2 = loginOrSignupRequest.emailAddress;
                    }
                    if ((i & 4) != 0) {
                        str3 = loginOrSignupRequest.loginTemplateId;
                    }
                    if ((i & 8) != 0) {
                        str4 = loginOrSignupRequest.signupTemplateId;
                    }
                    if ((i & 16) != 0) {
                        locale = loginOrSignupRequest.locale;
                    }
                    Locale locale2 = locale;
                    String str5 = str3;
                    return loginOrSignupRequest.copy(str, str2, str5, str4, locale2);
                }

                public final String component1() {
                    return this.organizationId;
                }

                public final String component2() {
                    return this.emailAddress;
                }

                public final String component3() {
                    return this.loginTemplateId;
                }

                public final String component4() {
                    return this.signupTemplateId;
                }

                public final Locale component5() {
                    return this.locale;
                }

                public final LoginOrSignupRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "email_address") String str2, @zm6(name = "login_template_id") String str3, @zm6(name = "signup_template_id") String str4, Locale locale) {
                    str.getClass();
                    str2.getClass();
                    return new LoginOrSignupRequest(str, str2, str3, str4, locale);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof LoginOrSignupRequest)) {
                        return false;
                    }
                    LoginOrSignupRequest loginOrSignupRequest = (LoginOrSignupRequest) obj;
                    return rg6.d(this.organizationId, loginOrSignupRequest.organizationId) && rg6.d(this.emailAddress, loginOrSignupRequest.emailAddress) && rg6.d(this.loginTemplateId, loginOrSignupRequest.loginTemplateId) && rg6.d(this.signupTemplateId, loginOrSignupRequest.signupTemplateId) && this.locale == loginOrSignupRequest.locale;
                }

                public final String getEmailAddress() {
                    return this.emailAddress;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getLoginTemplateId() {
                    return this.loginTemplateId;
                }

                public final String getOrganizationId() {
                    return this.organizationId;
                }

                public final String getSignupTemplateId() {
                    return this.signupTemplateId;
                }

                public int hashCode() {
                    int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.emailAddress);
                    String str = this.loginTemplateId;
                    int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.signupTemplateId;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    Locale locale = this.locale;
                    return iHashCode2 + (locale != null ? locale.hashCode() : 0);
                }

                public String toString() {
                    String str = this.organizationId;
                    String str2 = this.emailAddress;
                    String str3 = this.loginTemplateId;
                    String str4 = this.signupTemplateId;
                    Locale locale = this.locale;
                    StringBuilder sbO = ch0.o("LoginOrSignupRequest(organizationId=", str, ", emailAddress=", str2, ", loginTemplateId=");
                    qq6.o(sbO, str3, ", signupTemplateId=", str4, ", locale=");
                    return ch0.k(sbO, locale, ")");
                }

                public /* synthetic */ LoginOrSignupRequest(String str, String str2, String str3, String str4, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : locale);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class SMS {
            public static final int $stable = 0;
            public static final SMS INSTANCE = new SMS();

            private SMS() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateRequest {
                public static final int $stable = 0;
                private final String code;
                private final String intermediateSessionToken;
                private final String memberId;
                private final String organizationId;
                private final int sessionDurationMinutes;
                private final SetMFAEnrollment setMFAEnrollment;

                public AuthenticateRequest(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, String str3, @zm6(name = "set_mfa_enrollment") SetMFAEnrollment setMFAEnrollment, @zm6(name = "session_duration_minutes") int i, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4) {
                    ih1.x(str, str2, str3);
                    this.organizationId = str;
                    this.memberId = str2;
                    this.code = str3;
                    this.setMFAEnrollment = setMFAEnrollment;
                    this.sessionDurationMinutes = i;
                    this.intermediateSessionToken = str4;
                }

                public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, int i, String str4, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        str = authenticateRequest.organizationId;
                    }
                    if ((i2 & 2) != 0) {
                        str2 = authenticateRequest.memberId;
                    }
                    if ((i2 & 4) != 0) {
                        str3 = authenticateRequest.code;
                    }
                    if ((i2 & 8) != 0) {
                        setMFAEnrollment = authenticateRequest.setMFAEnrollment;
                    }
                    if ((i2 & 16) != 0) {
                        i = authenticateRequest.sessionDurationMinutes;
                    }
                    if ((i2 & 32) != 0) {
                        str4 = authenticateRequest.intermediateSessionToken;
                    }
                    int i3 = i;
                    String str5 = str4;
                    return authenticateRequest.copy(str, str2, str3, setMFAEnrollment, i3, str5);
                }

                public final String component1() {
                    return this.organizationId;
                }

                public final String component2() {
                    return this.memberId;
                }

                public final String component3() {
                    return this.code;
                }

                public final SetMFAEnrollment component4() {
                    return this.setMFAEnrollment;
                }

                public final int component5() {
                    return this.sessionDurationMinutes;
                }

                public final String component6() {
                    return this.intermediateSessionToken;
                }

                public final AuthenticateRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, String str3, @zm6(name = "set_mfa_enrollment") SetMFAEnrollment setMFAEnrollment, @zm6(name = "session_duration_minutes") int i, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4) {
                    str.getClass();
                    str2.getClass();
                    str3.getClass();
                    return new AuthenticateRequest(str, str2, str3, setMFAEnrollment, i, str4);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof AuthenticateRequest)) {
                        return false;
                    }
                    AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                    return rg6.d(this.organizationId, authenticateRequest.organizationId) && rg6.d(this.memberId, authenticateRequest.memberId) && rg6.d(this.code, authenticateRequest.code) && this.setMFAEnrollment == authenticateRequest.setMFAEnrollment && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.intermediateSessionToken, authenticateRequest.intermediateSessionToken);
                }

                public final String getCode() {
                    return this.code;
                }

                public final String getIntermediateSessionToken() {
                    return this.intermediateSessionToken;
                }

                public final String getMemberId() {
                    return this.memberId;
                }

                public final String getOrganizationId() {
                    return this.organizationId;
                }

                public final int getSessionDurationMinutes() {
                    return this.sessionDurationMinutes;
                }

                public final SetMFAEnrollment getSetMFAEnrollment() {
                    return this.setMFAEnrollment;
                }

                public int hashCode() {
                    int iH = ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId), 31, this.code);
                    SetMFAEnrollment setMFAEnrollment = this.setMFAEnrollment;
                    int iC = px3.c(this.sessionDurationMinutes, (iH + (setMFAEnrollment == null ? 0 : setMFAEnrollment.hashCode())) * 31, 31);
                    String str = this.intermediateSessionToken;
                    return iC + (str != null ? str.hashCode() : 0);
                }

                public String toString() {
                    String str = this.organizationId;
                    String str2 = this.memberId;
                    String str3 = this.code;
                    SetMFAEnrollment setMFAEnrollment = this.setMFAEnrollment;
                    int i = this.sessionDurationMinutes;
                    String str4 = this.intermediateSessionToken;
                    StringBuilder sbO = ch0.o("AuthenticateRequest(organizationId=", str, ", memberId=", str2, ", code=");
                    sbO.append(str3);
                    sbO.append(", setMFAEnrollment=");
                    sbO.append(setMFAEnrollment);
                    sbO.append(", sessionDurationMinutes=");
                    sbO.append(i);
                    sbO.append(", intermediateSessionToken=");
                    sbO.append(str4);
                    sbO.append(")");
                    return sbO.toString();
                }

                public /* synthetic */ AuthenticateRequest(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, int i, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, (i2 & 8) != 0 ? null : setMFAEnrollment, i, (i2 & 32) != 0 ? null : str4);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class SendRequest {
                public static final int $stable = 0;
                private final boolean enableAutofill;
                private final String intermediateSessionToken;
                private final Locale locale;
                private final String memberId;
                private final String mfaPhoneNumber;
                private final String organizationId;

                public /* synthetic */ SendRequest(String str, String str2, String str3, Locale locale, String str4, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : locale, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? false : z);
                }

                public static /* synthetic */ SendRequest copy$default(SendRequest sendRequest, String str, String str2, String str3, Locale locale, String str4, boolean z, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = sendRequest.organizationId;
                    }
                    if ((i & 2) != 0) {
                        str2 = sendRequest.memberId;
                    }
                    if ((i & 4) != 0) {
                        str3 = sendRequest.mfaPhoneNumber;
                    }
                    if ((i & 8) != 0) {
                        locale = sendRequest.locale;
                    }
                    if ((i & 16) != 0) {
                        str4 = sendRequest.intermediateSessionToken;
                    }
                    if ((i & 32) != 0) {
                        z = sendRequest.enableAutofill;
                    }
                    String str5 = str4;
                    boolean z2 = z;
                    return sendRequest.copy(str, str2, str3, locale, str5, z2);
                }

                public final String component1() {
                    return this.organizationId;
                }

                public final String component2() {
                    return this.memberId;
                }

                public final String component3() {
                    return this.mfaPhoneNumber;
                }

                public final Locale component4() {
                    return this.locale;
                }

                public final String component5() {
                    return this.intermediateSessionToken;
                }

                public final boolean component6() {
                    return this.enableAutofill;
                }

                public final SendRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "mfa_phone_number") String str3, Locale locale, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4, @zm6(name = "enable_autofill") boolean z) {
                    str.getClass();
                    str2.getClass();
                    return new SendRequest(str, str2, str3, locale, str4, z);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof SendRequest)) {
                        return false;
                    }
                    SendRequest sendRequest = (SendRequest) obj;
                    return rg6.d(this.organizationId, sendRequest.organizationId) && rg6.d(this.memberId, sendRequest.memberId) && rg6.d(this.mfaPhoneNumber, sendRequest.mfaPhoneNumber) && this.locale == sendRequest.locale && rg6.d(this.intermediateSessionToken, sendRequest.intermediateSessionToken) && this.enableAutofill == sendRequest.enableAutofill;
                }

                public final boolean getEnableAutofill() {
                    return this.enableAutofill;
                }

                public final String getIntermediateSessionToken() {
                    return this.intermediateSessionToken;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getMemberId() {
                    return this.memberId;
                }

                public final String getMfaPhoneNumber() {
                    return this.mfaPhoneNumber;
                }

                public final String getOrganizationId() {
                    return this.organizationId;
                }

                public int hashCode() {
                    int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId);
                    String str = this.mfaPhoneNumber;
                    int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                    Locale locale = this.locale;
                    int iHashCode2 = (iHashCode + (locale == null ? 0 : locale.hashCode())) * 31;
                    String str2 = this.intermediateSessionToken;
                    return Boolean.hashCode(this.enableAutofill) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
                }

                public String toString() {
                    String str = this.organizationId;
                    String str2 = this.memberId;
                    String str3 = this.mfaPhoneNumber;
                    Locale locale = this.locale;
                    String str4 = this.intermediateSessionToken;
                    boolean z = this.enableAutofill;
                    StringBuilder sbO = ch0.o("SendRequest(organizationId=", str, ", memberId=", str2, ", mfaPhoneNumber=");
                    sbO.append(str3);
                    sbO.append(", locale=");
                    sbO.append(locale);
                    sbO.append(", intermediateSessionToken=");
                    sbO.append(str4);
                    sbO.append(", enableAutofill=");
                    sbO.append(z);
                    sbO.append(")");
                    return sbO.toString();
                }

                public SendRequest(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "mfa_phone_number") String str3, Locale locale, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4, @zm6(name = "enable_autofill") boolean z) {
                    str.getClass();
                    str2.getClass();
                    this.organizationId = str;
                    this.memberId = str2;
                    this.mfaPhoneNumber = str3;
                    this.locale = locale;
                    this.intermediateSessionToken = str4;
                    this.enableAutofill = z;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class MagicLinks {
        public static final int $stable = 0;
        public static final MagicLinks INSTANCE = new MagicLinks();

        private MagicLinks() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final String codeVerifier;
            private final String intermediateSessionToken;
            private final int sessionDurationMinutes;
            private final String token;

            public AuthenticateRequest(@zm6(name = "magic_links_token") String str, @zm6(name = "pkce_code_verifier") String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3) {
                str.getClass();
                this.token = str;
                this.codeVerifier = str2;
                this.sessionDurationMinutes = i;
                this.intermediateSessionToken = str3;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, int i, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.token;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticateRequest.codeVerifier;
                }
                if ((i2 & 4) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                if ((i2 & 8) != 0) {
                    str3 = authenticateRequest.intermediateSessionToken;
                }
                return authenticateRequest.copy(str, str2, i, str3);
            }

            public final String component1() {
                return this.token;
            }

            public final String component2() {
                return this.codeVerifier;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final String component4() {
                return this.intermediateSessionToken;
            }

            public final AuthenticateRequest copy(@zm6(name = "magic_links_token") String str, @zm6(name = "pkce_code_verifier") String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3) {
                str.getClass();
                return new AuthenticateRequest(str, str2, i, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.token, authenticateRequest.token) && rg6.d(this.codeVerifier, authenticateRequest.codeVerifier) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.intermediateSessionToken, authenticateRequest.intermediateSessionToken);
            }

            public final String getCodeVerifier() {
                return this.codeVerifier;
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final String getToken() {
                return this.token;
            }

            public int hashCode() {
                int iHashCode = this.token.hashCode() * 31;
                String str = this.codeVerifier;
                int iC = px3.c(this.sessionDurationMinutes, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
                String str2 = this.intermediateSessionToken;
                return iC + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                String str = this.token;
                String str2 = this.codeVerifier;
                int i = this.sessionDurationMinutes;
                String str3 = this.intermediateSessionToken;
                StringBuilder sbO = ch0.o("AuthenticateRequest(token=", str, ", codeVerifier=", str2, ", sessionDurationMinutes=");
                sbO.append(i);
                sbO.append(", intermediateSessionToken=");
                sbO.append(str3);
                sbO.append(")");
                return sbO.toString();
            }

            public /* synthetic */ AuthenticateRequest(String str, String str2, int i, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? null : str2, i, (i2 & 8) != 0 ? null : str3);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Discovery {
            public static final int $stable = 0;
            public static final Discovery INSTANCE = new Discovery();

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateRequest {
                public static final int $stable = 0;
                private final String codeVerifier;
                private final String token;

                public AuthenticateRequest(@zm6(name = "discovery_magic_links_token") String str, @zm6(name = "pkce_code_verifier") String str2) {
                    str.getClass();
                    str2.getClass();
                    this.token = str;
                    this.codeVerifier = str2;
                }

                public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = authenticateRequest.token;
                    }
                    if ((i & 2) != 0) {
                        str2 = authenticateRequest.codeVerifier;
                    }
                    return authenticateRequest.copy(str, str2);
                }

                public final String component1() {
                    return this.token;
                }

                public final String component2() {
                    return this.codeVerifier;
                }

                public final AuthenticateRequest copy(@zm6(name = "discovery_magic_links_token") String str, @zm6(name = "pkce_code_verifier") String str2) {
                    str.getClass();
                    str2.getClass();
                    return new AuthenticateRequest(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof AuthenticateRequest)) {
                        return false;
                    }
                    AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                    return rg6.d(this.token, authenticateRequest.token) && rg6.d(this.codeVerifier, authenticateRequest.codeVerifier);
                }

                public final String getCodeVerifier() {
                    return this.codeVerifier;
                }

                public final String getToken() {
                    return this.token;
                }

                public int hashCode() {
                    return this.codeVerifier.hashCode() + (this.token.hashCode() * 31);
                }

                public String toString() {
                    return px3.j("AuthenticateRequest(token=", this.token, ", codeVerifier=", this.codeVerifier, ")");
                }
            }

            private Discovery() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class SendRequest {
                public static final int $stable = 0;
                private final String codeChallenge;
                private final String discoveryRedirectUrl;
                private final String email;
                private final Locale locale;
                private final String loginTemplateId;

                public SendRequest(@zm6(name = "email_address") String str, @zm6(name = "discovery_redirect_url") String str2, @zm6(name = "pkce_code_challenge") String str3, @zm6(name = "login_template_id") String str4, Locale locale) {
                    str.getClass();
                    str3.getClass();
                    this.email = str;
                    this.discoveryRedirectUrl = str2;
                    this.codeChallenge = str3;
                    this.loginTemplateId = str4;
                    this.locale = locale;
                }

                public static /* synthetic */ SendRequest copy$default(SendRequest sendRequest, String str, String str2, String str3, String str4, Locale locale, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = sendRequest.email;
                    }
                    if ((i & 2) != 0) {
                        str2 = sendRequest.discoveryRedirectUrl;
                    }
                    if ((i & 4) != 0) {
                        str3 = sendRequest.codeChallenge;
                    }
                    if ((i & 8) != 0) {
                        str4 = sendRequest.loginTemplateId;
                    }
                    if ((i & 16) != 0) {
                        locale = sendRequest.locale;
                    }
                    Locale locale2 = locale;
                    String str5 = str3;
                    return sendRequest.copy(str, str2, str5, str4, locale2);
                }

                public final String component1() {
                    return this.email;
                }

                public final String component2() {
                    return this.discoveryRedirectUrl;
                }

                public final String component3() {
                    return this.codeChallenge;
                }

                public final String component4() {
                    return this.loginTemplateId;
                }

                public final Locale component5() {
                    return this.locale;
                }

                public final SendRequest copy(@zm6(name = "email_address") String str, @zm6(name = "discovery_redirect_url") String str2, @zm6(name = "pkce_code_challenge") String str3, @zm6(name = "login_template_id") String str4, Locale locale) {
                    str.getClass();
                    str3.getClass();
                    return new SendRequest(str, str2, str3, str4, locale);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof SendRequest)) {
                        return false;
                    }
                    SendRequest sendRequest = (SendRequest) obj;
                    return rg6.d(this.email, sendRequest.email) && rg6.d(this.discoveryRedirectUrl, sendRequest.discoveryRedirectUrl) && rg6.d(this.codeChallenge, sendRequest.codeChallenge) && rg6.d(this.loginTemplateId, sendRequest.loginTemplateId) && this.locale == sendRequest.locale;
                }

                public final String getCodeChallenge() {
                    return this.codeChallenge;
                }

                public final String getDiscoveryRedirectUrl() {
                    return this.discoveryRedirectUrl;
                }

                public final String getEmail() {
                    return this.email;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getLoginTemplateId() {
                    return this.loginTemplateId;
                }

                public int hashCode() {
                    int iHashCode = this.email.hashCode() * 31;
                    String str = this.discoveryRedirectUrl;
                    int iH = ksb.h((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.codeChallenge);
                    String str2 = this.loginTemplateId;
                    int iHashCode2 = (iH + (str2 == null ? 0 : str2.hashCode())) * 31;
                    Locale locale = this.locale;
                    return iHashCode2 + (locale != null ? locale.hashCode() : 0);
                }

                public String toString() {
                    String str = this.email;
                    String str2 = this.discoveryRedirectUrl;
                    String str3 = this.codeChallenge;
                    String str4 = this.loginTemplateId;
                    Locale locale = this.locale;
                    StringBuilder sbO = ch0.o("SendRequest(email=", str, ", discoveryRedirectUrl=", str2, ", codeChallenge=");
                    qq6.o(sbO, str3, ", loginTemplateId=", str4, ", locale=");
                    return ch0.k(sbO, locale, ")");
                }

                public /* synthetic */ SendRequest(String str, String str2, String str3, String str4, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, (i & 2) != 0 ? null : str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : locale);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Email {
            public static final int $stable = 0;
            public static final Email INSTANCE = new Email();

            private Email() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class LoginOrSignupRequest {
                public static final int $stable = 0;
                private final String codeChallenge;
                private final String email;
                private final Locale locale;
                private final String loginRedirectUrl;
                private final String loginTemplateId;
                private final String organizationId;
                private final String signupRedirectUrl;
                private final String signupTemplateId;

                public LoginOrSignupRequest(@zm6(name = "email_address") String str, @zm6(name = "organization_id") String str2, @zm6(name = "login_redirect_url") String str3, @zm6(name = "signup_redirect_url") String str4, @zm6(name = "pkce_code_challenge") String str5, @zm6(name = "login_template_id") String str6, @zm6(name = "signup_template_id") String str7, Locale locale) {
                    ih1.x(str, str2, str5);
                    this.email = str;
                    this.organizationId = str2;
                    this.loginRedirectUrl = str3;
                    this.signupRedirectUrl = str4;
                    this.codeChallenge = str5;
                    this.loginTemplateId = str6;
                    this.signupTemplateId = str7;
                    this.locale = locale;
                }

                public static /* synthetic */ LoginOrSignupRequest copy$default(LoginOrSignupRequest loginOrSignupRequest, String str, String str2, String str3, String str4, String str5, String str6, String str7, Locale locale, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = loginOrSignupRequest.email;
                    }
                    if ((i & 2) != 0) {
                        str2 = loginOrSignupRequest.organizationId;
                    }
                    if ((i & 4) != 0) {
                        str3 = loginOrSignupRequest.loginRedirectUrl;
                    }
                    if ((i & 8) != 0) {
                        str4 = loginOrSignupRequest.signupRedirectUrl;
                    }
                    if ((i & 16) != 0) {
                        str5 = loginOrSignupRequest.codeChallenge;
                    }
                    if ((i & 32) != 0) {
                        str6 = loginOrSignupRequest.loginTemplateId;
                    }
                    if ((i & 64) != 0) {
                        str7 = loginOrSignupRequest.signupTemplateId;
                    }
                    if ((i & 128) != 0) {
                        locale = loginOrSignupRequest.locale;
                    }
                    String str8 = str7;
                    Locale locale2 = locale;
                    String str9 = str5;
                    String str10 = str6;
                    return loginOrSignupRequest.copy(str, str2, str3, str4, str9, str10, str8, locale2);
                }

                public final String component1() {
                    return this.email;
                }

                public final String component2() {
                    return this.organizationId;
                }

                public final String component3() {
                    return this.loginRedirectUrl;
                }

                public final String component4() {
                    return this.signupRedirectUrl;
                }

                public final String component5() {
                    return this.codeChallenge;
                }

                public final String component6() {
                    return this.loginTemplateId;
                }

                public final String component7() {
                    return this.signupTemplateId;
                }

                public final Locale component8() {
                    return this.locale;
                }

                public final LoginOrSignupRequest copy(@zm6(name = "email_address") String str, @zm6(name = "organization_id") String str2, @zm6(name = "login_redirect_url") String str3, @zm6(name = "signup_redirect_url") String str4, @zm6(name = "pkce_code_challenge") String str5, @zm6(name = "login_template_id") String str6, @zm6(name = "signup_template_id") String str7, Locale locale) {
                    str.getClass();
                    str2.getClass();
                    str5.getClass();
                    return new LoginOrSignupRequest(str, str2, str3, str4, str5, str6, str7, locale);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof LoginOrSignupRequest)) {
                        return false;
                    }
                    LoginOrSignupRequest loginOrSignupRequest = (LoginOrSignupRequest) obj;
                    return rg6.d(this.email, loginOrSignupRequest.email) && rg6.d(this.organizationId, loginOrSignupRequest.organizationId) && rg6.d(this.loginRedirectUrl, loginOrSignupRequest.loginRedirectUrl) && rg6.d(this.signupRedirectUrl, loginOrSignupRequest.signupRedirectUrl) && rg6.d(this.codeChallenge, loginOrSignupRequest.codeChallenge) && rg6.d(this.loginTemplateId, loginOrSignupRequest.loginTemplateId) && rg6.d(this.signupTemplateId, loginOrSignupRequest.signupTemplateId) && this.locale == loginOrSignupRequest.locale;
                }

                public final String getCodeChallenge() {
                    return this.codeChallenge;
                }

                public final String getEmail() {
                    return this.email;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getLoginRedirectUrl() {
                    return this.loginRedirectUrl;
                }

                public final String getLoginTemplateId() {
                    return this.loginTemplateId;
                }

                public final String getOrganizationId() {
                    return this.organizationId;
                }

                public final String getSignupRedirectUrl() {
                    return this.signupRedirectUrl;
                }

                public final String getSignupTemplateId() {
                    return this.signupTemplateId;
                }

                public int hashCode() {
                    int iH = ksb.h(this.email.hashCode() * 31, 31, this.organizationId);
                    String str = this.loginRedirectUrl;
                    int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.signupRedirectUrl;
                    int iH2 = ksb.h((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.codeChallenge);
                    String str3 = this.loginTemplateId;
                    int iHashCode2 = (iH2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    String str4 = this.signupTemplateId;
                    int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
                    Locale locale = this.locale;
                    return iHashCode3 + (locale != null ? locale.hashCode() : 0);
                }

                public String toString() {
                    String str = this.email;
                    String str2 = this.organizationId;
                    String str3 = this.loginRedirectUrl;
                    String str4 = this.signupRedirectUrl;
                    String str5 = this.codeChallenge;
                    String str6 = this.loginTemplateId;
                    String str7 = this.signupTemplateId;
                    Locale locale = this.locale;
                    StringBuilder sbO = ch0.o("LoginOrSignupRequest(email=", str, ", organizationId=", str2, ", loginRedirectUrl=");
                    qq6.o(sbO, str3, ", signupRedirectUrl=", str4, ", codeChallenge=");
                    qq6.o(sbO, str5, ", loginTemplateId=", str6, ", signupTemplateId=");
                    sbO.append(str7);
                    sbO.append(", locale=");
                    sbO.append(locale);
                    sbO.append(")");
                    return sbO.toString();
                }

                public /* synthetic */ LoginOrSignupRequest(String str, String str2, String str3, String str4, String str5, String str6, String str7, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, str4, str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? null : locale);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Invite {
            public static final int $stable = 0;
            public static final Invite INSTANCE = new Invite();

            private Invite() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class InviteRequest {
                public static final int $stable = 8;
                private final String emailAddress;
                private final String inviteRedirectUrl;
                private final String inviteTemplateId;
                private final Locale locale;
                private final String name;
                private final List<String> roles;
                private final Map<String, Object> untrustedMetadata;

                public /* synthetic */ InviteRequest(String str, String str2, String str3, String str4, Map map, Locale locale, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : map, (i & 32) != 0 ? null : locale, (i & 64) != 0 ? null : list);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ InviteRequest copy$default(InviteRequest inviteRequest, String str, String str2, String str3, String str4, Map map, Locale locale, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = inviteRequest.emailAddress;
                    }
                    if ((i & 2) != 0) {
                        str2 = inviteRequest.inviteRedirectUrl;
                    }
                    if ((i & 4) != 0) {
                        str3 = inviteRequest.inviteTemplateId;
                    }
                    if ((i & 8) != 0) {
                        str4 = inviteRequest.name;
                    }
                    if ((i & 16) != 0) {
                        map = inviteRequest.untrustedMetadata;
                    }
                    if ((i & 32) != 0) {
                        locale = inviteRequest.locale;
                    }
                    if ((i & 64) != 0) {
                        list = inviteRequest.roles;
                    }
                    Locale locale2 = locale;
                    List list2 = list;
                    Map map2 = map;
                    String str5 = str3;
                    return inviteRequest.copy(str, str2, str5, str4, map2, locale2, list2);
                }

                public final String component1() {
                    return this.emailAddress;
                }

                public final String component2() {
                    return this.inviteRedirectUrl;
                }

                public final String component3() {
                    return this.inviteTemplateId;
                }

                public final String component4() {
                    return this.name;
                }

                public final Map<String, Object> component5() {
                    return this.untrustedMetadata;
                }

                public final Locale component6() {
                    return this.locale;
                }

                public final List<String> component7() {
                    return this.roles;
                }

                public final InviteRequest copy(@zm6(name = "email_address") String str, @zm6(name = "invite_redirect_url") String str2, @zm6(name = "invite_template_id") String str3, String str4, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map, Locale locale, List<String> list) {
                    str.getClass();
                    return new InviteRequest(str, str2, str3, str4, map, locale, list);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof InviteRequest)) {
                        return false;
                    }
                    InviteRequest inviteRequest = (InviteRequest) obj;
                    return rg6.d(this.emailAddress, inviteRequest.emailAddress) && rg6.d(this.inviteRedirectUrl, inviteRequest.inviteRedirectUrl) && rg6.d(this.inviteTemplateId, inviteRequest.inviteTemplateId) && rg6.d(this.name, inviteRequest.name) && rg6.d(this.untrustedMetadata, inviteRequest.untrustedMetadata) && this.locale == inviteRequest.locale && rg6.d(this.roles, inviteRequest.roles);
                }

                public final String getEmailAddress() {
                    return this.emailAddress;
                }

                public final String getInviteRedirectUrl() {
                    return this.inviteRedirectUrl;
                }

                public final String getInviteTemplateId() {
                    return this.inviteTemplateId;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getName() {
                    return this.name;
                }

                public final List<String> getRoles() {
                    return this.roles;
                }

                public final Map<String, Object> getUntrustedMetadata() {
                    return this.untrustedMetadata;
                }

                public int hashCode() {
                    int iHashCode = this.emailAddress.hashCode() * 31;
                    String str = this.inviteRedirectUrl;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.inviteTemplateId;
                    int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.name;
                    int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
                    Map<String, Object> map = this.untrustedMetadata;
                    int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
                    Locale locale = this.locale;
                    int iHashCode6 = (iHashCode5 + (locale == null ? 0 : locale.hashCode())) * 31;
                    List<String> list = this.roles;
                    return iHashCode6 + (list != null ? list.hashCode() : 0);
                }

                public String toString() {
                    String str = this.emailAddress;
                    String str2 = this.inviteRedirectUrl;
                    String str3 = this.inviteTemplateId;
                    String str4 = this.name;
                    Map<String, Object> map = this.untrustedMetadata;
                    Locale locale = this.locale;
                    List<String> list = this.roles;
                    StringBuilder sbO = ch0.o("InviteRequest(emailAddress=", str, ", inviteRedirectUrl=", str2, ", inviteTemplateId=");
                    qq6.o(sbO, str3, ", name=", str4, ", untrustedMetadata=");
                    sbO.append(map);
                    sbO.append(", locale=");
                    sbO.append(locale);
                    sbO.append(", roles=");
                    return ih1.k(sbO, list, ")");
                }

                public InviteRequest(@zm6(name = "email_address") String str, @zm6(name = "invite_redirect_url") String str2, @zm6(name = "invite_template_id") String str3, String str4, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map, Locale locale, List<String> list) {
                    str.getClass();
                    this.emailAddress = str;
                    this.inviteRedirectUrl = str2;
                    this.inviteTemplateId = str3;
                    this.name = str4;
                    this.untrustedMetadata = map;
                    this.locale = locale;
                    this.roles = list;
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Session {
        public static final int $stable = 0;
        public static final Session INSTANCE = new Session();

        private Session() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ExchangeRequest {
            public static final int $stable = 0;
            private final Locale locale;
            private final String organizationId;
            private final Integer sessionDurationMinutes;

            public /* synthetic */ ExchangeRequest(String str, Locale locale, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : locale, (i & 4) != 0 ? null : num);
            }

            public static /* synthetic */ ExchangeRequest copy$default(ExchangeRequest exchangeRequest, String str, Locale locale, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = exchangeRequest.organizationId;
                }
                if ((i & 2) != 0) {
                    locale = exchangeRequest.locale;
                }
                if ((i & 4) != 0) {
                    num = exchangeRequest.sessionDurationMinutes;
                }
                return exchangeRequest.copy(str, locale, num);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final Locale component2() {
                return this.locale;
            }

            public final Integer component3() {
                return this.sessionDurationMinutes;
            }

            public final ExchangeRequest copy(@zm6(name = "organization_id") String str, Locale locale, @zm6(name = "session_duration_minutes") Integer num) {
                str.getClass();
                return new ExchangeRequest(str, locale, num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ExchangeRequest)) {
                    return false;
                }
                ExchangeRequest exchangeRequest = (ExchangeRequest) obj;
                return rg6.d(this.organizationId, exchangeRequest.organizationId) && this.locale == exchangeRequest.locale && rg6.d(this.sessionDurationMinutes, exchangeRequest.sessionDurationMinutes);
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final Integer getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                int iHashCode = this.organizationId.hashCode() * 31;
                Locale locale = this.locale;
                int iHashCode2 = (iHashCode + (locale == null ? 0 : locale.hashCode())) * 31;
                Integer num = this.sessionDurationMinutes;
                return iHashCode2 + (num != null ? num.hashCode() : 0);
            }

            public String toString() {
                return "ExchangeRequest(organizationId=" + this.organizationId + ", locale=" + this.locale + ", sessionDurationMinutes=" + this.sessionDurationMinutes + ")";
            }

            public ExchangeRequest(@zm6(name = "organization_id") String str, Locale locale, @zm6(name = "session_duration_minutes") Integer num) {
                str.getClass();
                this.organizationId = str;
                this.locale = locale;
                this.sessionDurationMinutes = num;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SessionAttestRequest {
            public static final int $stable = 0;
            private final String organizationId;
            private final String profileId;
            private final String sessionJwt;
            private final String sessionToken;
            private final String token;

            public SessionAttestRequest(@zm6(name = "profile_id") String str, String str2, @zm6(name = "organization_id") String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str5) {
                str.getClass();
                str2.getClass();
                this.profileId = str;
                this.token = str2;
                this.organizationId = str3;
                this.sessionJwt = str4;
                this.sessionToken = str5;
            }

            public static /* synthetic */ SessionAttestRequest copy$default(SessionAttestRequest sessionAttestRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = sessionAttestRequest.profileId;
                }
                if ((i & 2) != 0) {
                    str2 = sessionAttestRequest.token;
                }
                if ((i & 4) != 0) {
                    str3 = sessionAttestRequest.organizationId;
                }
                if ((i & 8) != 0) {
                    str4 = sessionAttestRequest.sessionJwt;
                }
                if ((i & 16) != 0) {
                    str5 = sessionAttestRequest.sessionToken;
                }
                String str6 = str5;
                String str7 = str3;
                return sessionAttestRequest.copy(str, str2, str7, str4, str6);
            }

            public final String component1() {
                return this.profileId;
            }

            public final String component2() {
                return this.token;
            }

            public final String component3() {
                return this.organizationId;
            }

            public final String component4() {
                return this.sessionJwt;
            }

            public final String component5() {
                return this.sessionToken;
            }

            public final SessionAttestRequest copy(@zm6(name = "profile_id") String str, String str2, @zm6(name = "organization_id") String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_JWT) String str4, @zm6(name = ConstantsKt.PREFERENCES_NAME_SESSION_TOKEN) String str5) {
                str.getClass();
                str2.getClass();
                return new SessionAttestRequest(str, str2, str3, str4, str5);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SessionAttestRequest)) {
                    return false;
                }
                SessionAttestRequest sessionAttestRequest = (SessionAttestRequest) obj;
                return rg6.d(this.profileId, sessionAttestRequest.profileId) && rg6.d(this.token, sessionAttestRequest.token) && rg6.d(this.organizationId, sessionAttestRequest.organizationId) && rg6.d(this.sessionJwt, sessionAttestRequest.sessionJwt) && rg6.d(this.sessionToken, sessionAttestRequest.sessionToken);
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final String getProfileId() {
                return this.profileId;
            }

            public final String getSessionJwt() {
                return this.sessionJwt;
            }

            public final String getSessionToken() {
                return this.sessionToken;
            }

            public final String getToken() {
                return this.token;
            }

            public int hashCode() {
                int iH = ksb.h(this.profileId.hashCode() * 31, 31, this.token);
                String str = this.organizationId;
                int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.sessionJwt;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.sessionToken;
                return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
            }

            public String toString() {
                String str = this.profileId;
                String str2 = this.token;
                String str3 = this.organizationId;
                String str4 = this.sessionJwt;
                String str5 = this.sessionToken;
                StringBuilder sbO = ch0.o("SessionAttestRequest(profileId=", str, ", token=", str2, ", organizationId=");
                qq6.o(sbO, str3, ", sessionJwt=", str4, ", sessionToken=");
                return ch0.l(sbO, str5, ")");
            }

            public /* synthetic */ SessionAttestRequest(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Passwords {
        public static final int $stable = 0;
        public static final Passwords INSTANCE = new Passwords();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class StrengthCheckRequest {
            public static final int $stable = 0;
            private final String email;
            private final String password;

            public StrengthCheckRequest(@zm6(name = "email_address") String str, String str2) {
                str2.getClass();
                this.email = str;
                this.password = str2;
            }

            public static /* synthetic */ StrengthCheckRequest copy$default(StrengthCheckRequest strengthCheckRequest, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = strengthCheckRequest.email;
                }
                if ((i & 2) != 0) {
                    str2 = strengthCheckRequest.password;
                }
                return strengthCheckRequest.copy(str, str2);
            }

            public final String component1() {
                return this.email;
            }

            public final String component2() {
                return this.password;
            }

            public final StrengthCheckRequest copy(@zm6(name = "email_address") String str, String str2) {
                str2.getClass();
                return new StrengthCheckRequest(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof StrengthCheckRequest)) {
                    return false;
                }
                StrengthCheckRequest strengthCheckRequest = (StrengthCheckRequest) obj;
                return rg6.d(this.email, strengthCheckRequest.email) && rg6.d(this.password, strengthCheckRequest.password);
            }

            public final String getEmail() {
                return this.email;
            }

            public final String getPassword() {
                return this.password;
            }

            public int hashCode() {
                String str = this.email;
                return this.password.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
            }

            public String toString() {
                return px3.j("StrengthCheckRequest(email=", this.email, ", password=", this.password, ")");
            }
        }

        private Passwords() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetBySessionRequest {
            public static final int $stable = 0;
            private final Locale locale;
            private final String organizationId;
            private final String password;

            public ResetBySessionRequest(@zm6(name = "organization_id") String str, String str2, Locale locale) {
                str.getClass();
                str2.getClass();
                this.organizationId = str;
                this.password = str2;
                this.locale = locale;
            }

            public static /* synthetic */ ResetBySessionRequest copy$default(ResetBySessionRequest resetBySessionRequest, String str, String str2, Locale locale, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resetBySessionRequest.organizationId;
                }
                if ((i & 2) != 0) {
                    str2 = resetBySessionRequest.password;
                }
                if ((i & 4) != 0) {
                    locale = resetBySessionRequest.locale;
                }
                return resetBySessionRequest.copy(str, str2, locale);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.password;
            }

            public final Locale component3() {
                return this.locale;
            }

            public final ResetBySessionRequest copy(@zm6(name = "organization_id") String str, String str2, Locale locale) {
                str.getClass();
                str2.getClass();
                return new ResetBySessionRequest(str, str2, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetBySessionRequest)) {
                    return false;
                }
                ResetBySessionRequest resetBySessionRequest = (ResetBySessionRequest) obj;
                return rg6.d(this.organizationId, resetBySessionRequest.organizationId) && rg6.d(this.password, resetBySessionRequest.password) && this.locale == resetBySessionRequest.locale;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final String getPassword() {
                return this.password;
            }

            public int hashCode() {
                int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.password);
                Locale locale = this.locale;
                return iH + (locale == null ? 0 : locale.hashCode());
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.password;
                return ch0.k(ch0.o("ResetBySessionRequest(organizationId=", str, ", password=", str2, ", locale="), this.locale, ")");
            }

            public /* synthetic */ ResetBySessionRequest(String str, String str2, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final String emailAddress;
            private final String intermediateSessionToken;
            private final Locale locale;
            private final String organizationId;
            private final String password;
            private final int sessionDurationMinutes;

            public AuthenticateRequest(@zm6(name = "organization_id") String str, @zm6(name = "email_address") String str2, String str3, @zm6(name = "session_duration_minutes") int i, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4, Locale locale) {
                ih1.x(str, str2, str3);
                this.organizationId = str;
                this.emailAddress = str2;
                this.password = str3;
                this.sessionDurationMinutes = i;
                this.intermediateSessionToken = str4;
                this.locale = locale;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, String str3, int i, String str4, Locale locale, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.organizationId;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticateRequest.emailAddress;
                }
                if ((i2 & 4) != 0) {
                    str3 = authenticateRequest.password;
                }
                if ((i2 & 8) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                if ((i2 & 16) != 0) {
                    str4 = authenticateRequest.intermediateSessionToken;
                }
                if ((i2 & 32) != 0) {
                    locale = authenticateRequest.locale;
                }
                String str5 = str4;
                Locale locale2 = locale;
                return authenticateRequest.copy(str, str2, str3, i, str5, locale2);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.emailAddress;
            }

            public final String component3() {
                return this.password;
            }

            public final int component4() {
                return this.sessionDurationMinutes;
            }

            public final String component5() {
                return this.intermediateSessionToken;
            }

            public final Locale component6() {
                return this.locale;
            }

            public final AuthenticateRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "email_address") String str2, String str3, @zm6(name = "session_duration_minutes") int i, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4, Locale locale) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                return new AuthenticateRequest(str, str2, str3, i, str4, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.organizationId, authenticateRequest.organizationId) && rg6.d(this.emailAddress, authenticateRequest.emailAddress) && rg6.d(this.password, authenticateRequest.password) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.intermediateSessionToken, authenticateRequest.intermediateSessionToken) && this.locale == authenticateRequest.locale;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final String getPassword() {
                return this.password;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                int iC = px3.c(this.sessionDurationMinutes, ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.emailAddress), 31, this.password), 31);
                String str = this.intermediateSessionToken;
                int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.emailAddress;
                String str3 = this.password;
                int i = this.sessionDurationMinutes;
                String str4 = this.intermediateSessionToken;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("AuthenticateRequest(organizationId=", str, ", emailAddress=", str2, ", password=");
                sbO.append(str3);
                sbO.append(", sessionDurationMinutes=");
                sbO.append(i);
                sbO.append(", intermediateSessionToken=");
                sbO.append(str4);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(")");
                return sbO.toString();
            }

            public /* synthetic */ AuthenticateRequest(String str, String str2, String str3, int i, String str4, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, i, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Discovery {
            public static final int $stable = 0;
            public static final Discovery INSTANCE = new Discovery();

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class AuthenticateRequest {
                public static final int $stable = 0;
                private final String emailAddress;
                private final String password;

                public AuthenticateRequest(@zm6(name = "email_address") String str, String str2) {
                    str.getClass();
                    str2.getClass();
                    this.emailAddress = str;
                    this.password = str2;
                }

                public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = authenticateRequest.emailAddress;
                    }
                    if ((i & 2) != 0) {
                        str2 = authenticateRequest.password;
                    }
                    return authenticateRequest.copy(str, str2);
                }

                public final String component1() {
                    return this.emailAddress;
                }

                public final String component2() {
                    return this.password;
                }

                public final AuthenticateRequest copy(@zm6(name = "email_address") String str, String str2) {
                    str.getClass();
                    str2.getClass();
                    return new AuthenticateRequest(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof AuthenticateRequest)) {
                        return false;
                    }
                    AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                    return rg6.d(this.emailAddress, authenticateRequest.emailAddress) && rg6.d(this.password, authenticateRequest.password);
                }

                public final String getEmailAddress() {
                    return this.emailAddress;
                }

                public final String getPassword() {
                    return this.password;
                }

                public int hashCode() {
                    return this.password.hashCode() + (this.emailAddress.hashCode() * 31);
                }

                public String toString() {
                    return px3.j("AuthenticateRequest(emailAddress=", this.emailAddress, ", password=", this.password, ")");
                }
            }

            private Discovery() {
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class ResetByEmailRequest {
                public static final int $stable = 0;
                private final String codeVerifier;
                private final String intermediateSessionToken;
                private final Locale locale;
                private final String password;
                private final String passwordResetToken;

                public ResetByEmailRequest(@zm6(name = "password_reset_token") String str, String str2, @zm6(name = "pkce_code_verifier") String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4, Locale locale) {
                    str.getClass();
                    str2.getClass();
                    this.passwordResetToken = str;
                    this.password = str2;
                    this.codeVerifier = str3;
                    this.intermediateSessionToken = str4;
                    this.locale = locale;
                }

                public static /* synthetic */ ResetByEmailRequest copy$default(ResetByEmailRequest resetByEmailRequest, String str, String str2, String str3, String str4, Locale locale, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = resetByEmailRequest.passwordResetToken;
                    }
                    if ((i & 2) != 0) {
                        str2 = resetByEmailRequest.password;
                    }
                    if ((i & 4) != 0) {
                        str3 = resetByEmailRequest.codeVerifier;
                    }
                    if ((i & 8) != 0) {
                        str4 = resetByEmailRequest.intermediateSessionToken;
                    }
                    if ((i & 16) != 0) {
                        locale = resetByEmailRequest.locale;
                    }
                    Locale locale2 = locale;
                    String str5 = str3;
                    return resetByEmailRequest.copy(str, str2, str5, str4, locale2);
                }

                public final String component1() {
                    return this.passwordResetToken;
                }

                public final String component2() {
                    return this.password;
                }

                public final String component3() {
                    return this.codeVerifier;
                }

                public final String component4() {
                    return this.intermediateSessionToken;
                }

                public final Locale component5() {
                    return this.locale;
                }

                public final ResetByEmailRequest copy(@zm6(name = "password_reset_token") String str, String str2, @zm6(name = "pkce_code_verifier") String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4, Locale locale) {
                    str.getClass();
                    str2.getClass();
                    return new ResetByEmailRequest(str, str2, str3, str4, locale);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof ResetByEmailRequest)) {
                        return false;
                    }
                    ResetByEmailRequest resetByEmailRequest = (ResetByEmailRequest) obj;
                    return rg6.d(this.passwordResetToken, resetByEmailRequest.passwordResetToken) && rg6.d(this.password, resetByEmailRequest.password) && rg6.d(this.codeVerifier, resetByEmailRequest.codeVerifier) && rg6.d(this.intermediateSessionToken, resetByEmailRequest.intermediateSessionToken) && this.locale == resetByEmailRequest.locale;
                }

                public final String getCodeVerifier() {
                    return this.codeVerifier;
                }

                public final String getIntermediateSessionToken() {
                    return this.intermediateSessionToken;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final String getPassword() {
                    return this.password;
                }

                public final String getPasswordResetToken() {
                    return this.passwordResetToken;
                }

                public int hashCode() {
                    int iH = ksb.h(this.passwordResetToken.hashCode() * 31, 31, this.password);
                    String str = this.codeVerifier;
                    int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.intermediateSessionToken;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    Locale locale = this.locale;
                    return iHashCode2 + (locale != null ? locale.hashCode() : 0);
                }

                public String toString() {
                    String str = this.passwordResetToken;
                    String str2 = this.password;
                    String str3 = this.codeVerifier;
                    String str4 = this.intermediateSessionToken;
                    Locale locale = this.locale;
                    StringBuilder sbO = ch0.o("ResetByEmailRequest(passwordResetToken=", str, ", password=", str2, ", codeVerifier=");
                    qq6.o(sbO, str3, ", intermediateSessionToken=", str4, ", locale=");
                    return ch0.k(sbO, locale, ")");
                }

                public /* synthetic */ ResetByEmailRequest(String str, String str2, String str3, String str4, Locale locale, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, str4, (i & 16) != 0 ? null : locale);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @in6(generateAdapter = true)
            public static final class ResetByEmailStartRequest {
                public static final int $stable = 0;
                private final String codeChallenge;
                private final String discoveryRedirectUrl;
                private final String emailAddress;
                private final Locale locale;
                private final Integer resetPasswordExpirationMinutes;
                private final String resetPasswordRedirectUrl;
                private final String resetPasswordTemplateId;
                private final String verifyEmailTemplateId;

                public ResetByEmailStartRequest(@zm6(name = "email_address") String str, @zm6(name = "discovery_redirect_url") String str2, @zm6(name = "reset_password_redirect_url") String str3, @zm6(name = "reset_password_expiration_minutes") Integer num, @zm6(name = "reset_password_template_id") String str4, @zm6(name = "pkce_code_challenge") String str5, Locale locale, @zm6(name = "verify_email_template_id") String str6) {
                    str.getClass();
                    str5.getClass();
                    this.emailAddress = str;
                    this.discoveryRedirectUrl = str2;
                    this.resetPasswordRedirectUrl = str3;
                    this.resetPasswordExpirationMinutes = num;
                    this.resetPasswordTemplateId = str4;
                    this.codeChallenge = str5;
                    this.locale = locale;
                    this.verifyEmailTemplateId = str6;
                }

                public static /* synthetic */ ResetByEmailStartRequest copy$default(ResetByEmailStartRequest resetByEmailStartRequest, String str, String str2, String str3, Integer num, String str4, String str5, Locale locale, String str6, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = resetByEmailStartRequest.emailAddress;
                    }
                    if ((i & 2) != 0) {
                        str2 = resetByEmailStartRequest.discoveryRedirectUrl;
                    }
                    if ((i & 4) != 0) {
                        str3 = resetByEmailStartRequest.resetPasswordRedirectUrl;
                    }
                    if ((i & 8) != 0) {
                        num = resetByEmailStartRequest.resetPasswordExpirationMinutes;
                    }
                    if ((i & 16) != 0) {
                        str4 = resetByEmailStartRequest.resetPasswordTemplateId;
                    }
                    if ((i & 32) != 0) {
                        str5 = resetByEmailStartRequest.codeChallenge;
                    }
                    if ((i & 64) != 0) {
                        locale = resetByEmailStartRequest.locale;
                    }
                    if ((i & 128) != 0) {
                        str6 = resetByEmailStartRequest.verifyEmailTemplateId;
                    }
                    Locale locale2 = locale;
                    String str7 = str6;
                    String str8 = str4;
                    String str9 = str5;
                    return resetByEmailStartRequest.copy(str, str2, str3, num, str8, str9, locale2, str7);
                }

                public final String component1() {
                    return this.emailAddress;
                }

                public final String component2() {
                    return this.discoveryRedirectUrl;
                }

                public final String component3() {
                    return this.resetPasswordRedirectUrl;
                }

                public final Integer component4() {
                    return this.resetPasswordExpirationMinutes;
                }

                public final String component5() {
                    return this.resetPasswordTemplateId;
                }

                public final String component6() {
                    return this.codeChallenge;
                }

                public final Locale component7() {
                    return this.locale;
                }

                public final String component8() {
                    return this.verifyEmailTemplateId;
                }

                public final ResetByEmailStartRequest copy(@zm6(name = "email_address") String str, @zm6(name = "discovery_redirect_url") String str2, @zm6(name = "reset_password_redirect_url") String str3, @zm6(name = "reset_password_expiration_minutes") Integer num, @zm6(name = "reset_password_template_id") String str4, @zm6(name = "pkce_code_challenge") String str5, Locale locale, @zm6(name = "verify_email_template_id") String str6) {
                    str.getClass();
                    str5.getClass();
                    return new ResetByEmailStartRequest(str, str2, str3, num, str4, str5, locale, str6);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof ResetByEmailStartRequest)) {
                        return false;
                    }
                    ResetByEmailStartRequest resetByEmailStartRequest = (ResetByEmailStartRequest) obj;
                    return rg6.d(this.emailAddress, resetByEmailStartRequest.emailAddress) && rg6.d(this.discoveryRedirectUrl, resetByEmailStartRequest.discoveryRedirectUrl) && rg6.d(this.resetPasswordRedirectUrl, resetByEmailStartRequest.resetPasswordRedirectUrl) && rg6.d(this.resetPasswordExpirationMinutes, resetByEmailStartRequest.resetPasswordExpirationMinutes) && rg6.d(this.resetPasswordTemplateId, resetByEmailStartRequest.resetPasswordTemplateId) && rg6.d(this.codeChallenge, resetByEmailStartRequest.codeChallenge) && this.locale == resetByEmailStartRequest.locale && rg6.d(this.verifyEmailTemplateId, resetByEmailStartRequest.verifyEmailTemplateId);
                }

                public final String getCodeChallenge() {
                    return this.codeChallenge;
                }

                public final String getDiscoveryRedirectUrl() {
                    return this.discoveryRedirectUrl;
                }

                public final String getEmailAddress() {
                    return this.emailAddress;
                }

                public final Locale getLocale() {
                    return this.locale;
                }

                public final Integer getResetPasswordExpirationMinutes() {
                    return this.resetPasswordExpirationMinutes;
                }

                public final String getResetPasswordRedirectUrl() {
                    return this.resetPasswordRedirectUrl;
                }

                public final String getResetPasswordTemplateId() {
                    return this.resetPasswordTemplateId;
                }

                public final String getVerifyEmailTemplateId() {
                    return this.verifyEmailTemplateId;
                }

                public int hashCode() {
                    int iHashCode = this.emailAddress.hashCode() * 31;
                    String str = this.discoveryRedirectUrl;
                    int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                    String str2 = this.resetPasswordRedirectUrl;
                    int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                    Integer num = this.resetPasswordExpirationMinutes;
                    int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
                    String str3 = this.resetPasswordTemplateId;
                    int iH = ksb.h((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.codeChallenge);
                    Locale locale = this.locale;
                    int iHashCode5 = (iH + (locale == null ? 0 : locale.hashCode())) * 31;
                    String str4 = this.verifyEmailTemplateId;
                    return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
                }

                public String toString() {
                    String str = this.emailAddress;
                    String str2 = this.discoveryRedirectUrl;
                    String str3 = this.resetPasswordRedirectUrl;
                    Integer num = this.resetPasswordExpirationMinutes;
                    String str4 = this.resetPasswordTemplateId;
                    String str5 = this.codeChallenge;
                    Locale locale = this.locale;
                    String str6 = this.verifyEmailTemplateId;
                    StringBuilder sbO = ch0.o("ResetByEmailStartRequest(emailAddress=", str, ", discoveryRedirectUrl=", str2, ", resetPasswordRedirectUrl=");
                    sbO.append(str3);
                    sbO.append(", resetPasswordExpirationMinutes=");
                    sbO.append(num);
                    sbO.append(", resetPasswordTemplateId=");
                    qq6.o(sbO, str4, ", codeChallenge=", str5, ", locale=");
                    sbO.append(locale);
                    sbO.append(", verifyEmailTemplateId=");
                    sbO.append(str6);
                    sbO.append(")");
                    return sbO.toString();
                }

                public /* synthetic */ ResetByEmailStartRequest(String str, String str2, String str3, Integer num, String str4, String str5, Locale locale, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, num, str4, str5, (i & 64) != 0 ? null : locale, str6);
                }
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetByEmailRequest {
            public static final int $stable = 0;
            private final String codeVerifier;
            private final String intermediateSessionToken;
            private final Locale locale;
            private final String password;
            private final String passwordResetToken;
            private final int sessionDurationMinutes;

            public ResetByEmailRequest(@zm6(name = "password_reset_token") String str, String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4, Locale locale) {
                ih1.x(str, str2, str3);
                this.passwordResetToken = str;
                this.password = str2;
                this.sessionDurationMinutes = i;
                this.codeVerifier = str3;
                this.intermediateSessionToken = str4;
                this.locale = locale;
            }

            public static /* synthetic */ ResetByEmailRequest copy$default(ResetByEmailRequest resetByEmailRequest, String str, String str2, int i, String str3, String str4, Locale locale, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = resetByEmailRequest.passwordResetToken;
                }
                if ((i2 & 2) != 0) {
                    str2 = resetByEmailRequest.password;
                }
                if ((i2 & 4) != 0) {
                    i = resetByEmailRequest.sessionDurationMinutes;
                }
                if ((i2 & 8) != 0) {
                    str3 = resetByEmailRequest.codeVerifier;
                }
                if ((i2 & 16) != 0) {
                    str4 = resetByEmailRequest.intermediateSessionToken;
                }
                if ((i2 & 32) != 0) {
                    locale = resetByEmailRequest.locale;
                }
                String str5 = str4;
                Locale locale2 = locale;
                return resetByEmailRequest.copy(str, str2, i, str3, str5, locale2);
            }

            public final String component1() {
                return this.passwordResetToken;
            }

            public final String component2() {
                return this.password;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final String component4() {
                return this.codeVerifier;
            }

            public final String component5() {
                return this.intermediateSessionToken;
            }

            public final Locale component6() {
                return this.locale;
            }

            public final ResetByEmailRequest copy(@zm6(name = "password_reset_token") String str, String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER) String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4, Locale locale) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                return new ResetByEmailRequest(str, str2, i, str3, str4, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetByEmailRequest)) {
                    return false;
                }
                ResetByEmailRequest resetByEmailRequest = (ResetByEmailRequest) obj;
                return rg6.d(this.passwordResetToken, resetByEmailRequest.passwordResetToken) && rg6.d(this.password, resetByEmailRequest.password) && this.sessionDurationMinutes == resetByEmailRequest.sessionDurationMinutes && rg6.d(this.codeVerifier, resetByEmailRequest.codeVerifier) && rg6.d(this.intermediateSessionToken, resetByEmailRequest.intermediateSessionToken) && this.locale == resetByEmailRequest.locale;
            }

            public final String getCodeVerifier() {
                return this.codeVerifier;
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getPassword() {
                return this.password;
            }

            public final String getPasswordResetToken() {
                return this.passwordResetToken;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                int iH = ksb.h(px3.c(this.sessionDurationMinutes, ksb.h(this.passwordResetToken.hashCode() * 31, 31, this.password), 31), 31, this.codeVerifier);
                String str = this.intermediateSessionToken;
                int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                Locale locale = this.locale;
                return iHashCode + (locale != null ? locale.hashCode() : 0);
            }

            public String toString() {
                String str = this.passwordResetToken;
                String str2 = this.password;
                int i = this.sessionDurationMinutes;
                String str3 = this.codeVerifier;
                String str4 = this.intermediateSessionToken;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("ResetByEmailRequest(passwordResetToken=", str, ", password=", str2, ", sessionDurationMinutes=");
                sbO.append(i);
                sbO.append(", codeVerifier=");
                sbO.append(str3);
                sbO.append(", intermediateSessionToken=");
                sbO.append(str4);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(")");
                return sbO.toString();
            }

            public /* synthetic */ ResetByEmailRequest(String str, String str2, int i, String str3, String str4, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, i, str3, (i2 & 16) != 0 ? null : str4, (i2 & 32) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetByExistingPasswordRequest {
            public static final int $stable = 0;
            private final String emailAddress;
            private final String existingPassword;
            private final Locale locale;
            private final String newPassword;
            private final String organizationId;
            private final int sessionDurationMinutes;

            public ResetByExistingPasswordRequest(@zm6(name = "organization_id") String str, @zm6(name = "email_address") String str2, @zm6(name = "existing_password") String str3, @zm6(name = "new_password") String str4, @zm6(name = "session_duration_minutes") int i, Locale locale) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                str4.getClass();
                this.organizationId = str;
                this.emailAddress = str2;
                this.existingPassword = str3;
                this.newPassword = str4;
                this.sessionDurationMinutes = i;
                this.locale = locale;
            }

            public static /* synthetic */ ResetByExistingPasswordRequest copy$default(ResetByExistingPasswordRequest resetByExistingPasswordRequest, String str, String str2, String str3, String str4, int i, Locale locale, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = resetByExistingPasswordRequest.organizationId;
                }
                if ((i2 & 2) != 0) {
                    str2 = resetByExistingPasswordRequest.emailAddress;
                }
                if ((i2 & 4) != 0) {
                    str3 = resetByExistingPasswordRequest.existingPassword;
                }
                if ((i2 & 8) != 0) {
                    str4 = resetByExistingPasswordRequest.newPassword;
                }
                if ((i2 & 16) != 0) {
                    i = resetByExistingPasswordRequest.sessionDurationMinutes;
                }
                if ((i2 & 32) != 0) {
                    locale = resetByExistingPasswordRequest.locale;
                }
                int i3 = i;
                Locale locale2 = locale;
                return resetByExistingPasswordRequest.copy(str, str2, str3, str4, i3, locale2);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.emailAddress;
            }

            public final String component3() {
                return this.existingPassword;
            }

            public final String component4() {
                return this.newPassword;
            }

            public final int component5() {
                return this.sessionDurationMinutes;
            }

            public final Locale component6() {
                return this.locale;
            }

            public final ResetByExistingPasswordRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "email_address") String str2, @zm6(name = "existing_password") String str3, @zm6(name = "new_password") String str4, @zm6(name = "session_duration_minutes") int i, Locale locale) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                str4.getClass();
                return new ResetByExistingPasswordRequest(str, str2, str3, str4, i, locale);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetByExistingPasswordRequest)) {
                    return false;
                }
                ResetByExistingPasswordRequest resetByExistingPasswordRequest = (ResetByExistingPasswordRequest) obj;
                return rg6.d(this.organizationId, resetByExistingPasswordRequest.organizationId) && rg6.d(this.emailAddress, resetByExistingPasswordRequest.emailAddress) && rg6.d(this.existingPassword, resetByExistingPasswordRequest.existingPassword) && rg6.d(this.newPassword, resetByExistingPasswordRequest.newPassword) && this.sessionDurationMinutes == resetByExistingPasswordRequest.sessionDurationMinutes && this.locale == resetByExistingPasswordRequest.locale;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final String getExistingPassword() {
                return this.existingPassword;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getNewPassword() {
                return this.newPassword;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                int iC = px3.c(this.sessionDurationMinutes, ksb.h(ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.emailAddress), 31, this.existingPassword), 31, this.newPassword), 31);
                Locale locale = this.locale;
                return iC + (locale == null ? 0 : locale.hashCode());
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.emailAddress;
                String str3 = this.existingPassword;
                String str4 = this.newPassword;
                int i = this.sessionDurationMinutes;
                Locale locale = this.locale;
                StringBuilder sbO = ch0.o("ResetByExistingPasswordRequest(organizationId=", str, ", emailAddress=", str2, ", existingPassword=");
                qq6.o(sbO, str3, ", newPassword=", str4, ", sessionDurationMinutes=");
                sbO.append(i);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(")");
                return sbO.toString();
            }

            public /* synthetic */ ResetByExistingPasswordRequest(String str, String str2, String str3, String str4, int i, Locale locale, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, i, (i2 & 32) != 0 ? null : locale);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class ResetByEmailStartRequest {
            public static final int $stable = 0;
            private final String codeChallenge;
            private final String emailAddress;
            private final Locale locale;
            private final String loginRedirectUrl;
            private final String organizationId;
            private final Integer resetPasswordExpirationMinutes;
            private final String resetPasswordRedirectUrl;
            private final String resetPasswordTemplateId;
            private final String verifyEmailTemplateId;

            public /* synthetic */ ResetByEmailStartRequest(String str, String str2, String str3, String str4, Integer num, String str5, String str6, Locale locale, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, num, str5, str6, (i & 128) != 0 ? null : locale, str7);
            }

            public static /* synthetic */ ResetByEmailStartRequest copy$default(ResetByEmailStartRequest resetByEmailStartRequest, String str, String str2, String str3, String str4, Integer num, String str5, String str6, Locale locale, String str7, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = resetByEmailStartRequest.organizationId;
                }
                if ((i & 2) != 0) {
                    str2 = resetByEmailStartRequest.emailAddress;
                }
                if ((i & 4) != 0) {
                    str3 = resetByEmailStartRequest.loginRedirectUrl;
                }
                if ((i & 8) != 0) {
                    str4 = resetByEmailStartRequest.resetPasswordRedirectUrl;
                }
                if ((i & 16) != 0) {
                    num = resetByEmailStartRequest.resetPasswordExpirationMinutes;
                }
                if ((i & 32) != 0) {
                    str5 = resetByEmailStartRequest.resetPasswordTemplateId;
                }
                if ((i & 64) != 0) {
                    str6 = resetByEmailStartRequest.codeChallenge;
                }
                if ((i & 128) != 0) {
                    locale = resetByEmailStartRequest.locale;
                }
                if ((i & 256) != 0) {
                    str7 = resetByEmailStartRequest.verifyEmailTemplateId;
                }
                Locale locale2 = locale;
                String str8 = str7;
                String str9 = str5;
                String str10 = str6;
                Integer num2 = num;
                String str11 = str3;
                return resetByEmailStartRequest.copy(str, str2, str11, str4, num2, str9, str10, locale2, str8);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.emailAddress;
            }

            public final String component3() {
                return this.loginRedirectUrl;
            }

            public final String component4() {
                return this.resetPasswordRedirectUrl;
            }

            public final Integer component5() {
                return this.resetPasswordExpirationMinutes;
            }

            public final String component6() {
                return this.resetPasswordTemplateId;
            }

            public final String component7() {
                return this.codeChallenge;
            }

            public final Locale component8() {
                return this.locale;
            }

            public final String component9() {
                return this.verifyEmailTemplateId;
            }

            public final ResetByEmailStartRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "email_address") String str2, @zm6(name = "login_redirect_url") String str3, @zm6(name = "reset_password_redirect_url") String str4, @zm6(name = "reset_password_expiration_minutes") Integer num, @zm6(name = "reset_password_template_id") String str5, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE) String str6, Locale locale, @zm6(name = "verify_email_template_id") String str7) {
                str.getClass();
                str2.getClass();
                str6.getClass();
                return new ResetByEmailStartRequest(str, str2, str3, str4, num, str5, str6, locale, str7);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResetByEmailStartRequest)) {
                    return false;
                }
                ResetByEmailStartRequest resetByEmailStartRequest = (ResetByEmailStartRequest) obj;
                return rg6.d(this.organizationId, resetByEmailStartRequest.organizationId) && rg6.d(this.emailAddress, resetByEmailStartRequest.emailAddress) && rg6.d(this.loginRedirectUrl, resetByEmailStartRequest.loginRedirectUrl) && rg6.d(this.resetPasswordRedirectUrl, resetByEmailStartRequest.resetPasswordRedirectUrl) && rg6.d(this.resetPasswordExpirationMinutes, resetByEmailStartRequest.resetPasswordExpirationMinutes) && rg6.d(this.resetPasswordTemplateId, resetByEmailStartRequest.resetPasswordTemplateId) && rg6.d(this.codeChallenge, resetByEmailStartRequest.codeChallenge) && this.locale == resetByEmailStartRequest.locale && rg6.d(this.verifyEmailTemplateId, resetByEmailStartRequest.verifyEmailTemplateId);
            }

            public final String getCodeChallenge() {
                return this.codeChallenge;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getLoginRedirectUrl() {
                return this.loginRedirectUrl;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final Integer getResetPasswordExpirationMinutes() {
                return this.resetPasswordExpirationMinutes;
            }

            public final String getResetPasswordRedirectUrl() {
                return this.resetPasswordRedirectUrl;
            }

            public final String getResetPasswordTemplateId() {
                return this.resetPasswordTemplateId;
            }

            public final String getVerifyEmailTemplateId() {
                return this.verifyEmailTemplateId;
            }

            public int hashCode() {
                int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.emailAddress);
                String str = this.loginRedirectUrl;
                int iHashCode = (iH + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.resetPasswordRedirectUrl;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Integer num = this.resetPasswordExpirationMinutes;
                int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
                String str3 = this.resetPasswordTemplateId;
                int iH2 = ksb.h((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.codeChallenge);
                Locale locale = this.locale;
                int iHashCode4 = (iH2 + (locale == null ? 0 : locale.hashCode())) * 31;
                String str4 = this.verifyEmailTemplateId;
                return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.emailAddress;
                String str3 = this.loginRedirectUrl;
                String str4 = this.resetPasswordRedirectUrl;
                Integer num = this.resetPasswordExpirationMinutes;
                String str5 = this.resetPasswordTemplateId;
                String str6 = this.codeChallenge;
                Locale locale = this.locale;
                String str7 = this.verifyEmailTemplateId;
                StringBuilder sbO = ch0.o("ResetByEmailStartRequest(organizationId=", str, ", emailAddress=", str2, ", loginRedirectUrl=");
                qq6.o(sbO, str3, ", resetPasswordRedirectUrl=", str4, ", resetPasswordExpirationMinutes=");
                sbO.append(num);
                sbO.append(", resetPasswordTemplateId=");
                sbO.append(str5);
                sbO.append(", codeChallenge=");
                sbO.append(str6);
                sbO.append(", locale=");
                sbO.append(locale);
                sbO.append(", verifyEmailTemplateId=");
                return ch0.l(sbO, str7, ")");
            }

            public ResetByEmailStartRequest(@zm6(name = "organization_id") String str, @zm6(name = "email_address") String str2, @zm6(name = "login_redirect_url") String str3, @zm6(name = "reset_password_redirect_url") String str4, @zm6(name = "reset_password_expiration_minutes") Integer num, @zm6(name = "reset_password_template_id") String str5, @zm6(name = PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE) String str6, Locale locale, @zm6(name = "verify_email_template_id") String str7) {
                ih1.x(str, str2, str6);
                this.organizationId = str;
                this.emailAddress = str2;
                this.loginRedirectUrl = str3;
                this.resetPasswordRedirectUrl = str4;
                this.resetPasswordExpirationMinutes = num;
                this.resetPasswordTemplateId = str5;
                this.codeChallenge = str6;
                this.locale = locale;
                this.verifyEmailTemplateId = str7;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class RecoveryCodes {
        public static final int $stable = 0;
        public static final RecoveryCodes INSTANCE = new RecoveryCodes();

        private RecoveryCodes() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class RecoverRequest {
            public static final int $stable = 0;
            private final String intermediateSessionToken;
            private final String memberId;
            private final String organizationId;
            private final String recoveryCode;
            private final int sessionDurationMinutes;

            public RecoverRequest(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = "recovery_code") String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4) {
                ih1.x(str, str2, str3);
                this.organizationId = str;
                this.memberId = str2;
                this.sessionDurationMinutes = i;
                this.recoveryCode = str3;
                this.intermediateSessionToken = str4;
            }

            public static /* synthetic */ RecoverRequest copy$default(RecoverRequest recoverRequest, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = recoverRequest.organizationId;
                }
                if ((i2 & 2) != 0) {
                    str2 = recoverRequest.memberId;
                }
                if ((i2 & 4) != 0) {
                    i = recoverRequest.sessionDurationMinutes;
                }
                if ((i2 & 8) != 0) {
                    str3 = recoverRequest.recoveryCode;
                }
                if ((i2 & 16) != 0) {
                    str4 = recoverRequest.intermediateSessionToken;
                }
                String str5 = str4;
                int i3 = i;
                return recoverRequest.copy(str, str2, i3, str3, str5);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.memberId;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final String component4() {
                return this.recoveryCode;
            }

            public final String component5() {
                return this.intermediateSessionToken;
            }

            public final RecoverRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "session_duration_minutes") int i, @zm6(name = "recovery_code") String str3, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                return new RecoverRequest(str, str2, i, str3, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof RecoverRequest)) {
                    return false;
                }
                RecoverRequest recoverRequest = (RecoverRequest) obj;
                return rg6.d(this.organizationId, recoverRequest.organizationId) && rg6.d(this.memberId, recoverRequest.memberId) && this.sessionDurationMinutes == recoverRequest.sessionDurationMinutes && rg6.d(this.recoveryCode, recoverRequest.recoveryCode) && rg6.d(this.intermediateSessionToken, recoverRequest.intermediateSessionToken);
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final String getMemberId() {
                return this.memberId;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final String getRecoveryCode() {
                return this.recoveryCode;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                int iH = ksb.h(px3.c(this.sessionDurationMinutes, ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId), 31), 31, this.recoveryCode);
                String str = this.intermediateSessionToken;
                return iH + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.memberId;
                int i = this.sessionDurationMinutes;
                String str3 = this.recoveryCode;
                String str4 = this.intermediateSessionToken;
                StringBuilder sbO = ch0.o("RecoverRequest(organizationId=", str, ", memberId=", str2, ", sessionDurationMinutes=");
                sbO.append(i);
                sbO.append(", recoveryCode=");
                sbO.append(str3);
                sbO.append(", intermediateSessionToken=");
                return ch0.l(sbO, str4, ")");
            }

            public /* synthetic */ RecoverRequest(String str, String str2, int i, String str3, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, i, str3, (i2 & 16) != 0 ? null : str4);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class TOTP {
        public static final int $stable = 0;
        public static final TOTP INSTANCE = new TOTP();

        private TOTP() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CreateRequest {
            public static final int $stable = 0;
            private final Integer expirationMinutes;
            private final String intermediateSessionToken;
            private final String memberId;
            private final String organizationId;

            public CreateRequest(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "expiration_minutes") Integer num, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3) {
                str.getClass();
                str2.getClass();
                this.organizationId = str;
                this.memberId = str2;
                this.expirationMinutes = num;
                this.intermediateSessionToken = str3;
            }

            public static /* synthetic */ CreateRequest copy$default(CreateRequest createRequest, String str, String str2, Integer num, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = createRequest.organizationId;
                }
                if ((i & 2) != 0) {
                    str2 = createRequest.memberId;
                }
                if ((i & 4) != 0) {
                    num = createRequest.expirationMinutes;
                }
                if ((i & 8) != 0) {
                    str3 = createRequest.intermediateSessionToken;
                }
                return createRequest.copy(str, str2, num, str3);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.memberId;
            }

            public final Integer component3() {
                return this.expirationMinutes;
            }

            public final String component4() {
                return this.intermediateSessionToken;
            }

            public final CreateRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, @zm6(name = "expiration_minutes") Integer num, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3) {
                str.getClass();
                str2.getClass();
                return new CreateRequest(str, str2, num, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CreateRequest)) {
                    return false;
                }
                CreateRequest createRequest = (CreateRequest) obj;
                return rg6.d(this.organizationId, createRequest.organizationId) && rg6.d(this.memberId, createRequest.memberId) && rg6.d(this.expirationMinutes, createRequest.expirationMinutes) && rg6.d(this.intermediateSessionToken, createRequest.intermediateSessionToken);
            }

            public final Integer getExpirationMinutes() {
                return this.expirationMinutes;
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final String getMemberId() {
                return this.memberId;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public int hashCode() {
                int iH = ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId);
                Integer num = this.expirationMinutes;
                int iHashCode = (iH + (num == null ? 0 : num.hashCode())) * 31;
                String str = this.intermediateSessionToken;
                return iHashCode + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.memberId;
                Integer num = this.expirationMinutes;
                String str3 = this.intermediateSessionToken;
                StringBuilder sbO = ch0.o("CreateRequest(organizationId=", str, ", memberId=", str2, ", expirationMinutes=");
                sbO.append(num);
                sbO.append(", intermediateSessionToken=");
                sbO.append(str3);
                sbO.append(")");
                return sbO.toString();
            }

            public /* synthetic */ CreateRequest(String str, String str2, Integer num, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final String code;
            private final String intermediateSessionToken;
            private final String memberId;
            private final String organizationId;
            private final int sessionDurationMinutes;
            private final Boolean setDefaultMfaMethod;
            private final SetMFAEnrollment setMFAEnrollment;

            public AuthenticateRequest(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, String str3, @zm6(name = "set_mfa_enrollment") SetMFAEnrollment setMFAEnrollment, @zm6(name = "set_default_mfa") Boolean bool, @zm6(name = "session_duration_minutes") int i, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4) {
                ih1.x(str, str2, str3);
                this.organizationId = str;
                this.memberId = str2;
                this.code = str3;
                this.setMFAEnrollment = setMFAEnrollment;
                this.setDefaultMfaMethod = bool;
                this.sessionDurationMinutes = i;
                this.intermediateSessionToken = str4;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool, int i, String str4, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.organizationId;
                }
                if ((i2 & 2) != 0) {
                    str2 = authenticateRequest.memberId;
                }
                if ((i2 & 4) != 0) {
                    str3 = authenticateRequest.code;
                }
                if ((i2 & 8) != 0) {
                    setMFAEnrollment = authenticateRequest.setMFAEnrollment;
                }
                if ((i2 & 16) != 0) {
                    bool = authenticateRequest.setDefaultMfaMethod;
                }
                if ((i2 & 32) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                if ((i2 & 64) != 0) {
                    str4 = authenticateRequest.intermediateSessionToken;
                }
                int i3 = i;
                String str5 = str4;
                Boolean bool2 = bool;
                String str6 = str3;
                return authenticateRequest.copy(str, str2, str6, setMFAEnrollment, bool2, i3, str5);
            }

            public final String component1() {
                return this.organizationId;
            }

            public final String component2() {
                return this.memberId;
            }

            public final String component3() {
                return this.code;
            }

            public final SetMFAEnrollment component4() {
                return this.setMFAEnrollment;
            }

            public final Boolean component5() {
                return this.setDefaultMfaMethod;
            }

            public final int component6() {
                return this.sessionDurationMinutes;
            }

            public final String component7() {
                return this.intermediateSessionToken;
            }

            public final AuthenticateRequest copy(@zm6(name = "organization_id") String str, @zm6(name = "member_id") String str2, String str3, @zm6(name = "set_mfa_enrollment") SetMFAEnrollment setMFAEnrollment, @zm6(name = "set_default_mfa") Boolean bool, @zm6(name = "session_duration_minutes") int i, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str4) {
                str.getClass();
                str2.getClass();
                str3.getClass();
                return new AuthenticateRequest(str, str2, str3, setMFAEnrollment, bool, i, str4);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.organizationId, authenticateRequest.organizationId) && rg6.d(this.memberId, authenticateRequest.memberId) && rg6.d(this.code, authenticateRequest.code) && this.setMFAEnrollment == authenticateRequest.setMFAEnrollment && rg6.d(this.setDefaultMfaMethod, authenticateRequest.setDefaultMfaMethod) && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.intermediateSessionToken, authenticateRequest.intermediateSessionToken);
            }

            public final String getCode() {
                return this.code;
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final String getMemberId() {
                return this.memberId;
            }

            public final String getOrganizationId() {
                return this.organizationId;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public final Boolean getSetDefaultMfaMethod() {
                return this.setDefaultMfaMethod;
            }

            public final SetMFAEnrollment getSetMFAEnrollment() {
                return this.setMFAEnrollment;
            }

            public int hashCode() {
                int iH = ksb.h(ksb.h(this.organizationId.hashCode() * 31, 31, this.memberId), 31, this.code);
                SetMFAEnrollment setMFAEnrollment = this.setMFAEnrollment;
                int iHashCode = (iH + (setMFAEnrollment == null ? 0 : setMFAEnrollment.hashCode())) * 31;
                Boolean bool = this.setDefaultMfaMethod;
                int iC = px3.c(this.sessionDurationMinutes, (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31, 31);
                String str = this.intermediateSessionToken;
                return iC + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                String str = this.organizationId;
                String str2 = this.memberId;
                String str3 = this.code;
                SetMFAEnrollment setMFAEnrollment = this.setMFAEnrollment;
                Boolean bool = this.setDefaultMfaMethod;
                int i = this.sessionDurationMinutes;
                String str4 = this.intermediateSessionToken;
                StringBuilder sbO = ch0.o("AuthenticateRequest(organizationId=", str, ", memberId=", str2, ", code=");
                sbO.append(str3);
                sbO.append(", setMFAEnrollment=");
                sbO.append(setMFAEnrollment);
                sbO.append(", setDefaultMfaMethod=");
                sbO.append(bool);
                sbO.append(", sessionDurationMinutes=");
                sbO.append(i);
                sbO.append(", intermediateSessionToken=");
                return ch0.l(sbO, str4, ")");
            }

            public /* synthetic */ AuthenticateRequest(String str, String str2, String str3, SetMFAEnrollment setMFAEnrollment, Boolean bool, int i, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, (i2 & 8) != 0 ? null : setMFAEnrollment, (i2 & 16) != 0 ? null : bool, i, (i2 & 64) != 0 ? null : str4);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class OAuth {
        public static final int $stable = 0;
        public static final OAuth INSTANCE = new OAuth();

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class DiscoveryAuthenticateRequest {
            public static final int $stable = 0;
            private final String discoveryOauthToken;
            private final String pkceCodeVerifier;

            public DiscoveryAuthenticateRequest(@zm6(name = "discovery_oauth_token") String str, @zm6(name = "pkce_code_verifier") String str2) {
                str.getClass();
                str2.getClass();
                this.discoveryOauthToken = str;
                this.pkceCodeVerifier = str2;
            }

            public static /* synthetic */ DiscoveryAuthenticateRequest copy$default(DiscoveryAuthenticateRequest discoveryAuthenticateRequest, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = discoveryAuthenticateRequest.discoveryOauthToken;
                }
                if ((i & 2) != 0) {
                    str2 = discoveryAuthenticateRequest.pkceCodeVerifier;
                }
                return discoveryAuthenticateRequest.copy(str, str2);
            }

            public final String component1() {
                return this.discoveryOauthToken;
            }

            public final String component2() {
                return this.pkceCodeVerifier;
            }

            public final DiscoveryAuthenticateRequest copy(@zm6(name = "discovery_oauth_token") String str, @zm6(name = "pkce_code_verifier") String str2) {
                str.getClass();
                str2.getClass();
                return new DiscoveryAuthenticateRequest(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof DiscoveryAuthenticateRequest)) {
                    return false;
                }
                DiscoveryAuthenticateRequest discoveryAuthenticateRequest = (DiscoveryAuthenticateRequest) obj;
                return rg6.d(this.discoveryOauthToken, discoveryAuthenticateRequest.discoveryOauthToken) && rg6.d(this.pkceCodeVerifier, discoveryAuthenticateRequest.pkceCodeVerifier);
            }

            public final String getDiscoveryOauthToken() {
                return this.discoveryOauthToken;
            }

            public final String getPkceCodeVerifier() {
                return this.pkceCodeVerifier;
            }

            public int hashCode() {
                return this.pkceCodeVerifier.hashCode() + (this.discoveryOauthToken.hashCode() * 31);
            }

            public String toString() {
                return px3.j("DiscoveryAuthenticateRequest(discoveryOauthToken=", this.discoveryOauthToken, ", pkceCodeVerifier=", this.pkceCodeVerifier, ")");
            }
        }

        private OAuth() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class AuthenticateRequest {
            public static final int $stable = 0;
            private final String intermediateSessionToken;
            private final Locale locale;
            private final String oauthToken;
            private final String pkceCodeVerifier;
            private final int sessionDurationMinutes;

            public AuthenticateRequest(@zm6(name = "oauth_token") String str, Locale locale, @zm6(name = "session_duration_minutes") int i, @zm6(name = "pkce_code_verifier") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3) {
                str.getClass();
                str2.getClass();
                this.oauthToken = str;
                this.locale = locale;
                this.sessionDurationMinutes = i;
                this.pkceCodeVerifier = str2;
                this.intermediateSessionToken = str3;
            }

            public static /* synthetic */ AuthenticateRequest copy$default(AuthenticateRequest authenticateRequest, String str, Locale locale, int i, String str2, String str3, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = authenticateRequest.oauthToken;
                }
                if ((i2 & 2) != 0) {
                    locale = authenticateRequest.locale;
                }
                if ((i2 & 4) != 0) {
                    i = authenticateRequest.sessionDurationMinutes;
                }
                if ((i2 & 8) != 0) {
                    str2 = authenticateRequest.pkceCodeVerifier;
                }
                if ((i2 & 16) != 0) {
                    str3 = authenticateRequest.intermediateSessionToken;
                }
                String str4 = str3;
                int i3 = i;
                return authenticateRequest.copy(str, locale, i3, str2, str4);
            }

            public final String component1() {
                return this.oauthToken;
            }

            public final Locale component2() {
                return this.locale;
            }

            public final int component3() {
                return this.sessionDurationMinutes;
            }

            public final String component4() {
                return this.pkceCodeVerifier;
            }

            public final String component5() {
                return this.intermediateSessionToken;
            }

            public final AuthenticateRequest copy(@zm6(name = "oauth_token") String str, Locale locale, @zm6(name = "session_duration_minutes") int i, @zm6(name = "pkce_code_verifier") String str2, @zm6(name = ConstantsKt.PREFERENCES_NAME_IST) String str3) {
                str.getClass();
                str2.getClass();
                return new AuthenticateRequest(str, locale, i, str2, str3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof AuthenticateRequest)) {
                    return false;
                }
                AuthenticateRequest authenticateRequest = (AuthenticateRequest) obj;
                return rg6.d(this.oauthToken, authenticateRequest.oauthToken) && this.locale == authenticateRequest.locale && this.sessionDurationMinutes == authenticateRequest.sessionDurationMinutes && rg6.d(this.pkceCodeVerifier, authenticateRequest.pkceCodeVerifier) && rg6.d(this.intermediateSessionToken, authenticateRequest.intermediateSessionToken);
            }

            public final String getIntermediateSessionToken() {
                return this.intermediateSessionToken;
            }

            public final Locale getLocale() {
                return this.locale;
            }

            public final String getOauthToken() {
                return this.oauthToken;
            }

            public final String getPkceCodeVerifier() {
                return this.pkceCodeVerifier;
            }

            public final int getSessionDurationMinutes() {
                return this.sessionDurationMinutes;
            }

            public int hashCode() {
                int iHashCode = this.oauthToken.hashCode() * 31;
                Locale locale = this.locale;
                int iH = ksb.h(px3.c(this.sessionDurationMinutes, (iHashCode + (locale == null ? 0 : locale.hashCode())) * 31, 31), 31, this.pkceCodeVerifier);
                String str = this.intermediateSessionToken;
                return iH + (str != null ? str.hashCode() : 0);
            }

            public String toString() {
                String str = this.oauthToken;
                Locale locale = this.locale;
                int i = this.sessionDurationMinutes;
                String str2 = this.pkceCodeVerifier;
                String str3 = this.intermediateSessionToken;
                StringBuilder sb = new StringBuilder("AuthenticateRequest(oauthToken=");
                sb.append(str);
                sb.append(", locale=");
                sb.append(locale);
                sb.append(", sessionDurationMinutes=");
                sb.append(i);
                sb.append(", pkceCodeVerifier=");
                sb.append(str2);
                sb.append(", intermediateSessionToken=");
                return ch0.l(sb, str3, ")");
            }

            public /* synthetic */ AuthenticateRequest(String str, Locale locale, int i, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i2 & 2) != 0 ? null : locale, i, str2, (i2 & 16) != 0 ? null : str3);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Organization {
        public static final int $stable = 0;
        public static final Organization INSTANCE = new Organization();

        private Organization() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class SearchMembersRequest {
            public static final int $stable = 8;
            private final String cursor;
            private final Integer limit;
            private final SearchQuery query;

            public /* synthetic */ SearchMembersRequest(String str, Integer num, SearchQuery searchQuery, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : searchQuery);
            }

            public static /* synthetic */ SearchMembersRequest copy$default(SearchMembersRequest searchMembersRequest, String str, Integer num, SearchQuery searchQuery, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = searchMembersRequest.cursor;
                }
                if ((i & 2) != 0) {
                    num = searchMembersRequest.limit;
                }
                if ((i & 4) != 0) {
                    searchQuery = searchMembersRequest.query;
                }
                return searchMembersRequest.copy(str, num, searchQuery);
            }

            public final String component1() {
                return this.cursor;
            }

            public final Integer component2() {
                return this.limit;
            }

            public final SearchQuery component3() {
                return this.query;
            }

            public final SearchMembersRequest copy(String str, Integer num, SearchQuery searchQuery) {
                return new SearchMembersRequest(str, num, searchQuery);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SearchMembersRequest)) {
                    return false;
                }
                SearchMembersRequest searchMembersRequest = (SearchMembersRequest) obj;
                return rg6.d(this.cursor, searchMembersRequest.cursor) && rg6.d(this.limit, searchMembersRequest.limit) && rg6.d(this.query, searchMembersRequest.query);
            }

            public final String getCursor() {
                return this.cursor;
            }

            public final Integer getLimit() {
                return this.limit;
            }

            public final SearchQuery getQuery() {
                return this.query;
            }

            public int hashCode() {
                String str = this.cursor;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Integer num = this.limit;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                SearchQuery searchQuery = this.query;
                return iHashCode2 + (searchQuery != null ? searchQuery.hashCode() : 0);
            }

            public String toString() {
                return "SearchMembersRequest(cursor=" + this.cursor + ", limit=" + this.limit + ", query=" + this.query + ")";
            }

            public SearchMembersRequest(String str, Integer num, SearchQuery searchQuery) {
                this.cursor = str;
                this.limit = num;
                this.query = searchQuery;
            }

            public SearchMembersRequest() {
                this(null, null, null, 7, null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class CreateMemberRequest {
            public static final int $stable = 8;
            private final Boolean createMemberAsPending;
            private final String emailAddress;
            private final Boolean isBreakGlass;
            private final Boolean mfaEnrolled;
            private final String mfaPhoneNumber;
            private final String name;
            private final List<String> roles;
            private final Map<String, Object> untrustedMetadata;

            public /* synthetic */ CreateMemberRequest(String str, String str2, Boolean bool, Boolean bool2, String str3, Map map, Boolean bool3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : bool3, (i & 128) != 0 ? null : list);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CreateMemberRequest copy$default(CreateMemberRequest createMemberRequest, String str, String str2, Boolean bool, Boolean bool2, String str3, Map map, Boolean bool3, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = createMemberRequest.emailAddress;
                }
                if ((i & 2) != 0) {
                    str2 = createMemberRequest.name;
                }
                if ((i & 4) != 0) {
                    bool = createMemberRequest.isBreakGlass;
                }
                if ((i & 8) != 0) {
                    bool2 = createMemberRequest.mfaEnrolled;
                }
                if ((i & 16) != 0) {
                    str3 = createMemberRequest.mfaPhoneNumber;
                }
                if ((i & 32) != 0) {
                    map = createMemberRequest.untrustedMetadata;
                }
                if ((i & 64) != 0) {
                    bool3 = createMemberRequest.createMemberAsPending;
                }
                if ((i & 128) != 0) {
                    list = createMemberRequest.roles;
                }
                Boolean bool4 = bool3;
                List list2 = list;
                String str4 = str3;
                Map map2 = map;
                return createMemberRequest.copy(str, str2, bool, bool2, str4, map2, bool4, list2);
            }

            public final String component1() {
                return this.emailAddress;
            }

            public final String component2() {
                return this.name;
            }

            public final Boolean component3() {
                return this.isBreakGlass;
            }

            public final Boolean component4() {
                return this.mfaEnrolled;
            }

            public final String component5() {
                return this.mfaPhoneNumber;
            }

            public final Map<String, Object> component6() {
                return this.untrustedMetadata;
            }

            public final Boolean component7() {
                return this.createMemberAsPending;
            }

            public final List<String> component8() {
                return this.roles;
            }

            public final CreateMemberRequest copy(@zm6(name = "email_address") String str, @zm6(name = "name") String str2, @zm6(name = "is_breakglass") Boolean bool, @zm6(name = "mfa_enrolled") Boolean bool2, @zm6(name = "mfa_phone_number") String str3, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map, @zm6(name = "create_member_as_pending") Boolean bool3, @zm6(name = "roles") List<String> list) {
                str.getClass();
                return new CreateMemberRequest(str, str2, bool, bool2, str3, map, bool3, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CreateMemberRequest)) {
                    return false;
                }
                CreateMemberRequest createMemberRequest = (CreateMemberRequest) obj;
                return rg6.d(this.emailAddress, createMemberRequest.emailAddress) && rg6.d(this.name, createMemberRequest.name) && rg6.d(this.isBreakGlass, createMemberRequest.isBreakGlass) && rg6.d(this.mfaEnrolled, createMemberRequest.mfaEnrolled) && rg6.d(this.mfaPhoneNumber, createMemberRequest.mfaPhoneNumber) && rg6.d(this.untrustedMetadata, createMemberRequest.untrustedMetadata) && rg6.d(this.createMemberAsPending, createMemberRequest.createMemberAsPending) && rg6.d(this.roles, createMemberRequest.roles);
            }

            public final Boolean getCreateMemberAsPending() {
                return this.createMemberAsPending;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final Boolean getMfaEnrolled() {
                return this.mfaEnrolled;
            }

            public final String getMfaPhoneNumber() {
                return this.mfaPhoneNumber;
            }

            public final String getName() {
                return this.name;
            }

            public final List<String> getRoles() {
                return this.roles;
            }

            public final Map<String, Object> getUntrustedMetadata() {
                return this.untrustedMetadata;
            }

            public int hashCode() {
                int iHashCode = this.emailAddress.hashCode() * 31;
                String str = this.name;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Boolean bool = this.isBreakGlass;
                int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
                Boolean bool2 = this.mfaEnrolled;
                int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
                String str2 = this.mfaPhoneNumber;
                int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Map<String, Object> map = this.untrustedMetadata;
                int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
                Boolean bool3 = this.createMemberAsPending;
                int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
                List<String> list = this.roles;
                return iHashCode7 + (list != null ? list.hashCode() : 0);
            }

            public final Boolean isBreakGlass() {
                return this.isBreakGlass;
            }

            public String toString() {
                String str = this.emailAddress;
                String str2 = this.name;
                Boolean bool = this.isBreakGlass;
                Boolean bool2 = this.mfaEnrolled;
                String str3 = this.mfaPhoneNumber;
                Map<String, Object> map = this.untrustedMetadata;
                Boolean bool3 = this.createMemberAsPending;
                List<String> list = this.roles;
                StringBuilder sbO = ch0.o("CreateMemberRequest(emailAddress=", str, ", name=", str2, ", isBreakGlass=");
                sbO.append(bool);
                sbO.append(", mfaEnrolled=");
                sbO.append(bool2);
                sbO.append(", mfaPhoneNumber=");
                sbO.append(str3);
                sbO.append(", untrustedMetadata=");
                sbO.append(map);
                sbO.append(", createMemberAsPending=");
                sbO.append(bool3);
                sbO.append(", roles=");
                sbO.append(list);
                sbO.append(")");
                return sbO.toString();
            }

            public CreateMemberRequest(@zm6(name = "email_address") String str, @zm6(name = "name") String str2, @zm6(name = "is_breakglass") Boolean bool, @zm6(name = "mfa_enrolled") Boolean bool2, @zm6(name = "mfa_phone_number") String str3, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map, @zm6(name = "create_member_as_pending") Boolean bool3, @zm6(name = "roles") List<String> list) {
                str.getClass();
                this.emailAddress = str;
                this.name = str2;
                this.isBreakGlass = bool;
                this.mfaEnrolled = bool2;
                this.mfaPhoneNumber = str3;
                this.untrustedMetadata = map;
                this.createMemberAsPending = bool3;
                this.roles = list;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateMemberRequest {
            public static final int $stable = 8;
            private final MfaMethod defaultMfaMethod;
            private final String emailAddress;
            private final Boolean isBreakGlass;
            private final Boolean mfaEnrolled;
            private final String mfaPhoneNumber;
            private final String name;
            private final Boolean preserveExistingSessions;
            private final List<String> roles;
            private final Map<String, Object> untrustedMetadata;

            public /* synthetic */ UpdateMemberRequest(String str, String str2, Boolean bool, Boolean bool2, String str3, Map map, List list, Boolean bool3, MfaMethod mfaMethod, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : list, (i & 128) != 0 ? null : bool3, (i & 256) != 0 ? null : mfaMethod);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UpdateMemberRequest copy$default(UpdateMemberRequest updateMemberRequest, String str, String str2, Boolean bool, Boolean bool2, String str3, Map map, List list, Boolean bool3, MfaMethod mfaMethod, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateMemberRequest.emailAddress;
                }
                if ((i & 2) != 0) {
                    str2 = updateMemberRequest.name;
                }
                if ((i & 4) != 0) {
                    bool = updateMemberRequest.isBreakGlass;
                }
                if ((i & 8) != 0) {
                    bool2 = updateMemberRequest.mfaEnrolled;
                }
                if ((i & 16) != 0) {
                    str3 = updateMemberRequest.mfaPhoneNumber;
                }
                if ((i & 32) != 0) {
                    map = updateMemberRequest.untrustedMetadata;
                }
                if ((i & 64) != 0) {
                    list = updateMemberRequest.roles;
                }
                if ((i & 128) != 0) {
                    bool3 = updateMemberRequest.preserveExistingSessions;
                }
                if ((i & 256) != 0) {
                    mfaMethod = updateMemberRequest.defaultMfaMethod;
                }
                Boolean bool4 = bool3;
                MfaMethod mfaMethod2 = mfaMethod;
                Map map2 = map;
                List list2 = list;
                String str4 = str3;
                Boolean bool5 = bool;
                return updateMemberRequest.copy(str, str2, bool5, bool2, str4, map2, list2, bool4, mfaMethod2);
            }

            public final String component1() {
                return this.emailAddress;
            }

            public final String component2() {
                return this.name;
            }

            public final Boolean component3() {
                return this.isBreakGlass;
            }

            public final Boolean component4() {
                return this.mfaEnrolled;
            }

            public final String component5() {
                return this.mfaPhoneNumber;
            }

            public final Map<String, Object> component6() {
                return this.untrustedMetadata;
            }

            public final List<String> component7() {
                return this.roles;
            }

            public final Boolean component8() {
                return this.preserveExistingSessions;
            }

            public final MfaMethod component9() {
                return this.defaultMfaMethod;
            }

            public final UpdateMemberRequest copy(@zm6(name = "email_address") String str, @zm6(name = "name") String str2, @zm6(name = "is_breakglass") Boolean bool, @zm6(name = "mfa_enrolled") Boolean bool2, @zm6(name = "mfa_phone_number") String str3, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map, @zm6(name = "roles") List<String> list, @zm6(name = "preserve_existing_sessions") Boolean bool3, @zm6(name = "default_mfa_method") MfaMethod mfaMethod) {
                return new UpdateMemberRequest(str, str2, bool, bool2, str3, map, list, bool3, mfaMethod);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdateMemberRequest)) {
                    return false;
                }
                UpdateMemberRequest updateMemberRequest = (UpdateMemberRequest) obj;
                return rg6.d(this.emailAddress, updateMemberRequest.emailAddress) && rg6.d(this.name, updateMemberRequest.name) && rg6.d(this.isBreakGlass, updateMemberRequest.isBreakGlass) && rg6.d(this.mfaEnrolled, updateMemberRequest.mfaEnrolled) && rg6.d(this.mfaPhoneNumber, updateMemberRequest.mfaPhoneNumber) && rg6.d(this.untrustedMetadata, updateMemberRequest.untrustedMetadata) && rg6.d(this.roles, updateMemberRequest.roles) && rg6.d(this.preserveExistingSessions, updateMemberRequest.preserveExistingSessions) && this.defaultMfaMethod == updateMemberRequest.defaultMfaMethod;
            }

            public final MfaMethod getDefaultMfaMethod() {
                return this.defaultMfaMethod;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final Boolean getMfaEnrolled() {
                return this.mfaEnrolled;
            }

            public final String getMfaPhoneNumber() {
                return this.mfaPhoneNumber;
            }

            public final String getName() {
                return this.name;
            }

            public final Boolean getPreserveExistingSessions() {
                return this.preserveExistingSessions;
            }

            public final List<String> getRoles() {
                return this.roles;
            }

            public final Map<String, Object> getUntrustedMetadata() {
                return this.untrustedMetadata;
            }

            public int hashCode() {
                String str = this.emailAddress;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.name;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                Boolean bool = this.isBreakGlass;
                int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
                Boolean bool2 = this.mfaEnrolled;
                int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
                String str3 = this.mfaPhoneNumber;
                int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Map<String, Object> map = this.untrustedMetadata;
                int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
                List<String> list = this.roles;
                int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
                Boolean bool3 = this.preserveExistingSessions;
                int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
                MfaMethod mfaMethod = this.defaultMfaMethod;
                return iHashCode8 + (mfaMethod != null ? mfaMethod.hashCode() : 0);
            }

            public final Boolean isBreakGlass() {
                return this.isBreakGlass;
            }

            public String toString() {
                String str = this.emailAddress;
                String str2 = this.name;
                Boolean bool = this.isBreakGlass;
                Boolean bool2 = this.mfaEnrolled;
                String str3 = this.mfaPhoneNumber;
                Map<String, Object> map = this.untrustedMetadata;
                List<String> list = this.roles;
                Boolean bool3 = this.preserveExistingSessions;
                MfaMethod mfaMethod = this.defaultMfaMethod;
                StringBuilder sbO = ch0.o("UpdateMemberRequest(emailAddress=", str, ", name=", str2, ", isBreakGlass=");
                sbO.append(bool);
                sbO.append(", mfaEnrolled=");
                sbO.append(bool2);
                sbO.append(", mfaPhoneNumber=");
                sbO.append(str3);
                sbO.append(", untrustedMetadata=");
                sbO.append(map);
                sbO.append(", roles=");
                sbO.append(list);
                sbO.append(", preserveExistingSessions=");
                sbO.append(bool3);
                sbO.append(", defaultMfaMethod=");
                sbO.append(mfaMethod);
                sbO.append(")");
                return sbO.toString();
            }

            public UpdateMemberRequest(@zm6(name = "email_address") String str, @zm6(name = "name") String str2, @zm6(name = "is_breakglass") Boolean bool, @zm6(name = "mfa_enrolled") Boolean bool2, @zm6(name = "mfa_phone_number") String str3, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map, @zm6(name = "roles") List<String> list, @zm6(name = "preserve_existing_sessions") Boolean bool3, @zm6(name = "default_mfa_method") MfaMethod mfaMethod) {
                this.emailAddress = str;
                this.name = str2;
                this.isBreakGlass = bool;
                this.mfaEnrolled = bool2;
                this.mfaPhoneNumber = str3;
                this.untrustedMetadata = map;
                this.roles = list;
                this.preserveExistingSessions = bool3;
                this.defaultMfaMethod = mfaMethod;
            }

            public UpdateMemberRequest() {
                this(null, null, null, null, null, null, null, null, null, 511, null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateRequest {
            public static final int $stable = 8;
            private final List<AllowedAuthMethods> allowedAuthMethods;
            private final List<MfaMethod> allowedMfaMethods;
            private final AuthMethods authMethods;
            private final MfaMethod defaultMfaMethod;
            private final List<String> emailAllowedDomains;
            private final EmailInvites emailInvites;
            private final EmailJitProvisioning emailJitProvisioning;
            private final MfaMethods mfaMethods;
            private final MfaPolicy mfaPolicy;
            private final String organizationLogoUrl;
            private final String organizationName;
            private final String organizationSlug;
            private final List<String> rbacEmailImplicitRoleAssignments;
            private final String ssoDefaultConnectionId;
            private final SsoJitProvisioning ssoJitProvisioning;
            private final List<String> ssoJitProvisioningAllowedConnections;

            public /* synthetic */ UpdateRequest(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List list, List list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List list3, MfaMethods mfaMethods, List list4, MfaPolicy mfaPolicy, List list5, MfaMethod mfaMethod, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : ssoJitProvisioning, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : list2, (i & 128) != 0 ? null : emailJitProvisioning, (i & 256) != 0 ? null : emailInvites, (i & 512) != 0 ? null : authMethods, (i & 1024) != 0 ? null : list3, (i & 2048) != 0 ? null : mfaMethods, (i & 4096) != 0 ? null : list4, (i & 8192) != 0 ? null : mfaPolicy, (i & 16384) != 0 ? null : list5, (i & 32768) != 0 ? null : mfaMethod);
            }

            public final String component1() {
                return this.organizationName;
            }

            public final AuthMethods component10() {
                return this.authMethods;
            }

            public final List<AllowedAuthMethods> component11() {
                return this.allowedAuthMethods;
            }

            public final MfaMethods component12() {
                return this.mfaMethods;
            }

            public final List<MfaMethod> component13() {
                return this.allowedMfaMethods;
            }

            public final MfaPolicy component14() {
                return this.mfaPolicy;
            }

            public final List<String> component15() {
                return this.rbacEmailImplicitRoleAssignments;
            }

            public final MfaMethod component16() {
                return this.defaultMfaMethod;
            }

            public final String component2() {
                return this.organizationSlug;
            }

            public final String component3() {
                return this.organizationLogoUrl;
            }

            public final String component4() {
                return this.ssoDefaultConnectionId;
            }

            public final SsoJitProvisioning component5() {
                return this.ssoJitProvisioning;
            }

            public final List<String> component6() {
                return this.ssoJitProvisioningAllowedConnections;
            }

            public final List<String> component7() {
                return this.emailAllowedDomains;
            }

            public final EmailJitProvisioning component8() {
                return this.emailJitProvisioning;
            }

            public final EmailInvites component9() {
                return this.emailInvites;
            }

            public final UpdateRequest copy(@zm6(name = "organization_name") String str, @zm6(name = "organization_slug") String str2, @zm6(name = "organization_logo_url") String str3, @zm6(name = "sso_default_connection_id") String str4, @zm6(name = "sso_jit_provisioning") SsoJitProvisioning ssoJitProvisioning, @zm6(name = "sso_jit_provisioning_allowed_connections") List<String> list, @zm6(name = "email_allowed_domains") List<String> list2, @zm6(name = "email_jit_provisioning") EmailJitProvisioning emailJitProvisioning, @zm6(name = "email_invites") EmailInvites emailInvites, @zm6(name = "auth_methods") AuthMethods authMethods, @zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list3, @zm6(name = "mfa_methods") MfaMethods mfaMethods, @zm6(name = "allowed_mfa_methods") List<? extends MfaMethod> list4, @zm6(name = "mfa_policy") MfaPolicy mfaPolicy, @zm6(name = "rbac_email_implicit_role_assignments") List<String> list5, MfaMethod mfaMethod) {
                return new UpdateRequest(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, authMethods, list3, mfaMethods, list4, mfaPolicy, list5, mfaMethod);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdateRequest)) {
                    return false;
                }
                UpdateRequest updateRequest = (UpdateRequest) obj;
                return rg6.d(this.organizationName, updateRequest.organizationName) && rg6.d(this.organizationSlug, updateRequest.organizationSlug) && rg6.d(this.organizationLogoUrl, updateRequest.organizationLogoUrl) && rg6.d(this.ssoDefaultConnectionId, updateRequest.ssoDefaultConnectionId) && this.ssoJitProvisioning == updateRequest.ssoJitProvisioning && rg6.d(this.ssoJitProvisioningAllowedConnections, updateRequest.ssoJitProvisioningAllowedConnections) && rg6.d(this.emailAllowedDomains, updateRequest.emailAllowedDomains) && this.emailJitProvisioning == updateRequest.emailJitProvisioning && this.emailInvites == updateRequest.emailInvites && this.authMethods == updateRequest.authMethods && rg6.d(this.allowedAuthMethods, updateRequest.allowedAuthMethods) && this.mfaMethods == updateRequest.mfaMethods && rg6.d(this.allowedMfaMethods, updateRequest.allowedMfaMethods) && this.mfaPolicy == updateRequest.mfaPolicy && rg6.d(this.rbacEmailImplicitRoleAssignments, updateRequest.rbacEmailImplicitRoleAssignments) && this.defaultMfaMethod == updateRequest.defaultMfaMethod;
            }

            public final List<AllowedAuthMethods> getAllowedAuthMethods() {
                return this.allowedAuthMethods;
            }

            public final List<MfaMethod> getAllowedMfaMethods() {
                return this.allowedMfaMethods;
            }

            public final AuthMethods getAuthMethods() {
                return this.authMethods;
            }

            public final MfaMethod getDefaultMfaMethod() {
                return this.defaultMfaMethod;
            }

            public final List<String> getEmailAllowedDomains() {
                return this.emailAllowedDomains;
            }

            public final EmailInvites getEmailInvites() {
                return this.emailInvites;
            }

            public final EmailJitProvisioning getEmailJitProvisioning() {
                return this.emailJitProvisioning;
            }

            public final MfaMethods getMfaMethods() {
                return this.mfaMethods;
            }

            public final MfaPolicy getMfaPolicy() {
                return this.mfaPolicy;
            }

            public final String getOrganizationLogoUrl() {
                return this.organizationLogoUrl;
            }

            public final String getOrganizationName() {
                return this.organizationName;
            }

            public final String getOrganizationSlug() {
                return this.organizationSlug;
            }

            public final List<String> getRbacEmailImplicitRoleAssignments() {
                return this.rbacEmailImplicitRoleAssignments;
            }

            public final String getSsoDefaultConnectionId() {
                return this.ssoDefaultConnectionId;
            }

            public final SsoJitProvisioning getSsoJitProvisioning() {
                return this.ssoJitProvisioning;
            }

            public final List<String> getSsoJitProvisioningAllowedConnections() {
                return this.ssoJitProvisioningAllowedConnections;
            }

            public int hashCode() {
                String str = this.organizationName;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.organizationSlug;
                int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                String str3 = this.organizationLogoUrl;
                int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
                String str4 = this.ssoDefaultConnectionId;
                int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
                SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
                int iHashCode5 = (iHashCode4 + (ssoJitProvisioning == null ? 0 : ssoJitProvisioning.hashCode())) * 31;
                List<String> list = this.ssoJitProvisioningAllowedConnections;
                int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
                List<String> list2 = this.emailAllowedDomains;
                int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
                EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
                int iHashCode8 = (iHashCode7 + (emailJitProvisioning == null ? 0 : emailJitProvisioning.hashCode())) * 31;
                EmailInvites emailInvites = this.emailInvites;
                int iHashCode9 = (iHashCode8 + (emailInvites == null ? 0 : emailInvites.hashCode())) * 31;
                AuthMethods authMethods = this.authMethods;
                int iHashCode10 = (iHashCode9 + (authMethods == null ? 0 : authMethods.hashCode())) * 31;
                List<AllowedAuthMethods> list3 = this.allowedAuthMethods;
                int iHashCode11 = (iHashCode10 + (list3 == null ? 0 : list3.hashCode())) * 31;
                MfaMethods mfaMethods = this.mfaMethods;
                int iHashCode12 = (iHashCode11 + (mfaMethods == null ? 0 : mfaMethods.hashCode())) * 31;
                List<MfaMethod> list4 = this.allowedMfaMethods;
                int iHashCode13 = (iHashCode12 + (list4 == null ? 0 : list4.hashCode())) * 31;
                MfaPolicy mfaPolicy = this.mfaPolicy;
                int iHashCode14 = (iHashCode13 + (mfaPolicy == null ? 0 : mfaPolicy.hashCode())) * 31;
                List<String> list5 = this.rbacEmailImplicitRoleAssignments;
                int iHashCode15 = (iHashCode14 + (list5 == null ? 0 : list5.hashCode())) * 31;
                MfaMethod mfaMethod = this.defaultMfaMethod;
                return iHashCode15 + (mfaMethod != null ? mfaMethod.hashCode() : 0);
            }

            public String toString() {
                String str = this.organizationName;
                String str2 = this.organizationSlug;
                String str3 = this.organizationLogoUrl;
                String str4 = this.ssoDefaultConnectionId;
                SsoJitProvisioning ssoJitProvisioning = this.ssoJitProvisioning;
                List<String> list = this.ssoJitProvisioningAllowedConnections;
                List<String> list2 = this.emailAllowedDomains;
                EmailJitProvisioning emailJitProvisioning = this.emailJitProvisioning;
                EmailInvites emailInvites = this.emailInvites;
                AuthMethods authMethods = this.authMethods;
                List<AllowedAuthMethods> list3 = this.allowedAuthMethods;
                MfaMethods mfaMethods = this.mfaMethods;
                List<MfaMethod> list4 = this.allowedMfaMethods;
                MfaPolicy mfaPolicy = this.mfaPolicy;
                List<String> list5 = this.rbacEmailImplicitRoleAssignments;
                MfaMethod mfaMethod = this.defaultMfaMethod;
                StringBuilder sbO = ch0.o("UpdateRequest(organizationName=", str, ", organizationSlug=", str2, ", organizationLogoUrl=");
                qq6.o(sbO, str3, ", ssoDefaultConnectionId=", str4, ", ssoJitProvisioning=");
                sbO.append(ssoJitProvisioning);
                sbO.append(", ssoJitProvisioningAllowedConnections=");
                sbO.append(list);
                sbO.append(", emailAllowedDomains=");
                sbO.append(list2);
                sbO.append(", emailJitProvisioning=");
                sbO.append(emailJitProvisioning);
                sbO.append(", emailInvites=");
                sbO.append(emailInvites);
                sbO.append(", authMethods=");
                sbO.append(authMethods);
                sbO.append(", allowedAuthMethods=");
                sbO.append(list3);
                sbO.append(", mfaMethods=");
                sbO.append(mfaMethods);
                sbO.append(", allowedMfaMethods=");
                sbO.append(list4);
                sbO.append(", mfaPolicy=");
                sbO.append(mfaPolicy);
                sbO.append(", rbacEmailImplicitRoleAssignments=");
                sbO.append(list5);
                sbO.append(", defaultMfaMethod=");
                sbO.append(mfaMethod);
                sbO.append(")");
                return sbO.toString();
            }

            /* JADX WARN: Multi-variable type inference failed */
            public UpdateRequest(@zm6(name = "organization_name") String str, @zm6(name = "organization_slug") String str2, @zm6(name = "organization_logo_url") String str3, @zm6(name = "sso_default_connection_id") String str4, @zm6(name = "sso_jit_provisioning") SsoJitProvisioning ssoJitProvisioning, @zm6(name = "sso_jit_provisioning_allowed_connections") List<String> list, @zm6(name = "email_allowed_domains") List<String> list2, @zm6(name = "email_jit_provisioning") EmailJitProvisioning emailJitProvisioning, @zm6(name = "email_invites") EmailInvites emailInvites, @zm6(name = "auth_methods") AuthMethods authMethods, @zm6(name = "allowed_auth_methods") List<? extends AllowedAuthMethods> list3, @zm6(name = "mfa_methods") MfaMethods mfaMethods, @zm6(name = "allowed_mfa_methods") List<? extends MfaMethod> list4, @zm6(name = "mfa_policy") MfaPolicy mfaPolicy, @zm6(name = "rbac_email_implicit_role_assignments") List<String> list5, MfaMethod mfaMethod) {
                this.organizationName = str;
                this.organizationSlug = str2;
                this.organizationLogoUrl = str3;
                this.ssoDefaultConnectionId = str4;
                this.ssoJitProvisioning = ssoJitProvisioning;
                this.ssoJitProvisioningAllowedConnections = list;
                this.emailAllowedDomains = list2;
                this.emailJitProvisioning = emailJitProvisioning;
                this.emailInvites = emailInvites;
                this.authMethods = authMethods;
                this.allowedAuthMethods = list3;
                this.mfaMethods = mfaMethods;
                this.allowedMfaMethods = list4;
                this.mfaPolicy = mfaPolicy;
                this.rbacEmailImplicitRoleAssignments = list5;
                this.defaultMfaMethod = mfaMethod;
            }

            public UpdateRequest() {
                this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Member {
        public static final int $stable = 0;
        public static final Member INSTANCE = new Member();

        private Member() {
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @in6(generateAdapter = true)
        public static final class UpdateRequest {
            public static final int $stable = 8;
            private final MfaMethod defaultMfaMethod;
            private final Boolean mfaEnrolled;
            private final String mfaPhoneNumber;
            private final String name;
            private final Map<String, Object> untrustedMetadata;

            public /* synthetic */ UpdateRequest(String str, Map map, Boolean bool, String str2, MfaMethod mfaMethod, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : map, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : mfaMethod);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UpdateRequest copy$default(UpdateRequest updateRequest, String str, Map map, Boolean bool, String str2, MfaMethod mfaMethod, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateRequest.name;
                }
                if ((i & 2) != 0) {
                    map = updateRequest.untrustedMetadata;
                }
                if ((i & 4) != 0) {
                    bool = updateRequest.mfaEnrolled;
                }
                if ((i & 8) != 0) {
                    str2 = updateRequest.mfaPhoneNumber;
                }
                if ((i & 16) != 0) {
                    mfaMethod = updateRequest.defaultMfaMethod;
                }
                MfaMethod mfaMethod2 = mfaMethod;
                Boolean bool2 = bool;
                return updateRequest.copy(str, map, bool2, str2, mfaMethod2);
            }

            public final String component1() {
                return this.name;
            }

            public final Map<String, Object> component2() {
                return this.untrustedMetadata;
            }

            public final Boolean component3() {
                return this.mfaEnrolled;
            }

            public final String component4() {
                return this.mfaPhoneNumber;
            }

            public final MfaMethod component5() {
                return this.defaultMfaMethod;
            }

            public final UpdateRequest copy(String str, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map, @zm6(name = "mfa_enrolled") Boolean bool, @zm6(name = "mfa_phone_number") String str2, @zm6(name = "default_mfa_method") MfaMethod mfaMethod) {
                return new UpdateRequest(str, map, bool, str2, mfaMethod);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdateRequest)) {
                    return false;
                }
                UpdateRequest updateRequest = (UpdateRequest) obj;
                return rg6.d(this.name, updateRequest.name) && rg6.d(this.untrustedMetadata, updateRequest.untrustedMetadata) && rg6.d(this.mfaEnrolled, updateRequest.mfaEnrolled) && rg6.d(this.mfaPhoneNumber, updateRequest.mfaPhoneNumber) && this.defaultMfaMethod == updateRequest.defaultMfaMethod;
            }

            public final MfaMethod getDefaultMfaMethod() {
                return this.defaultMfaMethod;
            }

            public final Boolean getMfaEnrolled() {
                return this.mfaEnrolled;
            }

            public final String getMfaPhoneNumber() {
                return this.mfaPhoneNumber;
            }

            public final String getName() {
                return this.name;
            }

            public final Map<String, Object> getUntrustedMetadata() {
                return this.untrustedMetadata;
            }

            public int hashCode() {
                String str = this.name;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                Map<String, Object> map = this.untrustedMetadata;
                int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
                Boolean bool = this.mfaEnrolled;
                int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
                String str2 = this.mfaPhoneNumber;
                int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
                MfaMethod mfaMethod = this.defaultMfaMethod;
                return iHashCode4 + (mfaMethod != null ? mfaMethod.hashCode() : 0);
            }

            public String toString() {
                return "UpdateRequest(name=" + this.name + ", untrustedMetadata=" + this.untrustedMetadata + ", mfaEnrolled=" + this.mfaEnrolled + ", mfaPhoneNumber=" + this.mfaPhoneNumber + ", defaultMfaMethod=" + this.defaultMfaMethod + ")";
            }

            public UpdateRequest(String str, @zm6(name = "untrusted_metadata") Map<String, ? extends Object> map, @zm6(name = "mfa_enrolled") Boolean bool, @zm6(name = "mfa_phone_number") String str2, @zm6(name = "default_mfa_method") MfaMethod mfaMethod) {
                this.name = str;
                this.untrustedMetadata = map;
                this.mfaEnrolled = bool;
                this.mfaPhoneNumber = str2;
                this.defaultMfaMethod = mfaMethod;
            }

            public UpdateRequest() {
                this(null, null, null, null, null, 31, null);
            }
        }
    }
}
