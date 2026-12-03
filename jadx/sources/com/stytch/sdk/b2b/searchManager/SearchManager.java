package com.stytch.sdk.b2b.searchManager;

import com.stytch.sdk.b2b.network.models.B2BSearchMemberResponseData;
import com.stytch.sdk.b2b.network.models.B2BSearchOrganizationResponseData;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.jf3;
import defpackage.oe9;
import defpackage.px3;
import defpackage.rg6;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface SearchManager {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class SearchMemberParameters {
        public static final int $stable = 0;
        private final String emailAddress;
        private final String organizationId;

        public SearchMemberParameters(String str, String str2) {
            str.getClass();
            str2.getClass();
            this.emailAddress = str;
            this.organizationId = str2;
        }

        public static /* synthetic */ SearchMemberParameters copy$default(SearchMemberParameters searchMemberParameters, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = searchMemberParameters.emailAddress;
            }
            if ((i & 2) != 0) {
                str2 = searchMemberParameters.organizationId;
            }
            return searchMemberParameters.copy(str, str2);
        }

        public final String component1() {
            return this.emailAddress;
        }

        public final String component2() {
            return this.organizationId;
        }

        public final SearchMemberParameters copy(String str, String str2) {
            str.getClass();
            str2.getClass();
            return new SearchMemberParameters(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SearchMemberParameters)) {
                return false;
            }
            SearchMemberParameters searchMemberParameters = (SearchMemberParameters) obj;
            return rg6.d(this.emailAddress, searchMemberParameters.emailAddress) && rg6.d(this.organizationId, searchMemberParameters.organizationId);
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
            return px3.j("SearchMemberParameters(emailAddress=", this.emailAddress, ", organizationId=", this.organizationId, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class SearchOrganizationParameters {
        public static final int $stable = 0;
        private final String organizationSlug;

        public SearchOrganizationParameters(String str) {
            str.getClass();
            this.organizationSlug = str;
        }

        public static /* synthetic */ SearchOrganizationParameters copy$default(SearchOrganizationParameters searchOrganizationParameters, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = searchOrganizationParameters.organizationSlug;
            }
            return searchOrganizationParameters.copy(str);
        }

        public final String component1() {
            return this.organizationSlug;
        }

        public final SearchOrganizationParameters copy(String str) {
            str.getClass();
            return new SearchOrganizationParameters(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SearchOrganizationParameters) && rg6.d(this.organizationSlug, ((SearchOrganizationParameters) obj).organizationSlug);
        }

        public final String getOrganizationSlug() {
            return this.organizationSlug;
        }

        public int hashCode() {
            return this.organizationSlug.hashCode();
        }

        public String toString() {
            return oe9.m("SearchOrganizationParameters(organizationSlug=", this.organizationSlug, ")");
        }
    }

    Object searchMember(SearchMemberParameters searchMemberParameters, jf3<? super StytchResult<B2BSearchMemberResponseData>> jf3Var);

    void searchMember(SearchMemberParameters searchMemberParameters, Function1 function1);

    CompletableFuture<StytchResult<B2BSearchMemberResponseData>> searchMemberCompletable(SearchMemberParameters searchMemberParameters);

    Object searchOrganization(SearchOrganizationParameters searchOrganizationParameters, jf3<? super StytchResult<B2BSearchOrganizationResponseData>> jf3Var);

    void searchOrganization(SearchOrganizationParameters searchOrganizationParameters, Function1 function1);

    CompletableFuture<StytchResult<B2BSearchOrganizationResponseData>> searchOrganizationCompletable(SearchOrganizationParameters searchOrganizationParameters);
}
