package com.stytch.sdk.b2b.organization;

import com.stytch.sdk.b2b.member.MemberAuthenticationFactor;
import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.AuthMethods;
import com.stytch.sdk.b2b.network.models.EmailInvites;
import com.stytch.sdk.b2b.network.models.EmailJitProvisioning;
import com.stytch.sdk.b2b.network.models.MemberResponseCommonData;
import com.stytch.sdk.b2b.network.models.MemberSearchResponseData;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.b2b.network.models.MfaMethods;
import com.stytch.sdk.b2b.network.models.MfaPolicy;
import com.stytch.sdk.b2b.network.models.OrganizationData;
import com.stytch.sdk.b2b.network.models.OrganizationDeleteResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationMemberDeleteResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationResponseData;
import com.stytch.sdk.b2b.network.models.OrganizationUpdateResponseData;
import com.stytch.sdk.b2b.network.models.SearchOperator;
import com.stytch.sdk.b2b.network.models.SsoJitProvisioning;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.jf3;
import defpackage.oe9;
import defpackage.qq6;
import defpackage.rg6;
import defpackage.zkb;
import defpackage.zm6;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public interface Organization {
    Object delete(jf3<? super StytchResult<OrganizationDeleteResponseData>> jf3Var);

    void delete(Function1 function1);

    CompletableFuture<StytchResult<OrganizationDeleteResponseData>> deleteCompletable();

    Object get(jf3<? super StytchResult<OrganizationResponseData>> jf3Var);

    void get(Function1 function1);

    CompletableFuture<StytchResult<OrganizationResponseData>> getCompletable();

    OrganizationMembers getMembers();

    zkb getOnChange();

    OrganizationData getSync();

    void onChange(Function1 function1);

    Object update(UpdateOrganizationParameters updateOrganizationParameters, jf3<? super StytchResult<OrganizationUpdateResponseData>> jf3Var);

    void update(UpdateOrganizationParameters updateOrganizationParameters, Function1 function1);

    CompletableFuture<StytchResult<OrganizationUpdateResponseData>> updateCompletable(UpdateOrganizationParameters updateOrganizationParameters);

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public interface OrganizationMembers {

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class SearchQuery {
            public static final int $stable = 8;
            private final List<SearchQueryOperand> operands;
            private final SearchOperator operator;

            /* JADX WARN: Multi-variable type inference failed */
            public SearchQuery(SearchOperator searchOperator, List<? extends SearchQueryOperand> list) {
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

            public final SearchQuery copy(SearchOperator searchOperator, List<? extends SearchQueryOperand> list) {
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

        Object create(CreateMemberParameters createMemberParameters, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var);

        void create(CreateMemberParameters createMemberParameters, Function1 function1);

        CompletableFuture<StytchResult<MemberResponseCommonData>> createCompletable(CreateMemberParameters createMemberParameters);

        Object delete(String str, jf3<? super StytchResult<OrganizationMemberDeleteResponseData>> jf3Var);

        void delete(String str, Function1 function1);

        CompletableFuture<StytchResult<OrganizationMemberDeleteResponseData>> deleteCompletable(String str);

        Object deleteMemberAuthenticationFactor(String str, MemberAuthenticationFactor memberAuthenticationFactor, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var);

        void deleteMemberAuthenticationFactor(String str, MemberAuthenticationFactor memberAuthenticationFactor, Function1 function1);

        CompletableFuture<StytchResult<MemberResponseCommonData>> deleteMemberAuthenticationFactorCompletable(String str, MemberAuthenticationFactor memberAuthenticationFactor);

        Object reactivate(String str, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var);

        void reactivate(String str, Function1 function1);

        CompletableFuture<StytchResult<MemberResponseCommonData>> reactivateCompletable(String str);

        Object search(SearchParameters searchParameters, jf3<? super StytchResult<MemberSearchResponseData>> jf3Var);

        void search(SearchParameters searchParameters, Function1 function1);

        CompletableFuture<StytchResult<MemberSearchResponseData>> searchCompletable(SearchParameters searchParameters);

        Object update(UpdateMemberParameters updateMemberParameters, jf3<? super StytchResult<MemberResponseCommonData>> jf3Var);

        void update(UpdateMemberParameters updateMemberParameters, Function1 function1);

        CompletableFuture<StytchResult<MemberResponseCommonData>> updateCompletable(UpdateMemberParameters updateMemberParameters);

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static abstract class SearchQueryOperand {
            public static final int $stable = 8;
            private final String filterName;
            private final Object filterValue;

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class Custom extends SearchQueryOperand {
                public static final int $stable = 8;
                private final String name;
                private final Object value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Custom(String str, Object obj) {
                    super(str, obj, null);
                    str.getClass();
                    obj.getClass();
                    this.name = str;
                    this.value = obj;
                }

                public static /* synthetic */ Custom copy$default(Custom custom, String str, Object obj, int i, Object obj2) {
                    if ((i & 1) != 0) {
                        str = custom.name;
                    }
                    if ((i & 2) != 0) {
                        obj = custom.value;
                    }
                    return custom.copy(str, obj);
                }

                public final String component1() {
                    return this.name;
                }

                public final Object component2() {
                    return this.value;
                }

                public final Custom copy(String str, Object obj) {
                    str.getClass();
                    obj.getClass();
                    return new Custom(str, obj);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Custom)) {
                        return false;
                    }
                    Custom custom = (Custom) obj;
                    return rg6.d(this.name, custom.name) && rg6.d(this.value, custom.value);
                }

                public final String getName() {
                    return this.name;
                }

                public final Object getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return this.value.hashCode() + (this.name.hashCode() * 31);
                }

                public String toString() {
                    return "Custom(name=" + this.name + ", value=" + this.value + ")";
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class MemberEmailFuzzy extends SearchQueryOperand {
                public static final int $stable = 0;
                private final String value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MemberEmailFuzzy(String str) {
                    super("member_email_fuzzy", str, null);
                    str.getClass();
                    this.value = str;
                }

                public static /* synthetic */ MemberEmailFuzzy copy$default(MemberEmailFuzzy memberEmailFuzzy, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = memberEmailFuzzy.value;
                    }
                    return memberEmailFuzzy.copy(str);
                }

                public final String component1() {
                    return this.value;
                }

                public final MemberEmailFuzzy copy(String str) {
                    str.getClass();
                    return new MemberEmailFuzzy(str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MemberEmailFuzzy) && rg6.d(this.value, ((MemberEmailFuzzy) obj).value);
                }

                public final String getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return this.value.hashCode();
                }

                public String toString() {
                    return oe9.m("MemberEmailFuzzy(value=", this.value, ")");
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class MemberEmails extends SearchQueryOperand {
                public static final int $stable = 8;
                private final List<String> value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MemberEmails(List<String> list) {
                    super("member_emails", list, null);
                    list.getClass();
                    this.value = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ MemberEmails copy$default(MemberEmails memberEmails, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = memberEmails.value;
                    }
                    return memberEmails.copy(list);
                }

                public final List<String> component1() {
                    return this.value;
                }

                public final MemberEmails copy(List<String> list) {
                    list.getClass();
                    return new MemberEmails(list);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MemberEmails) && rg6.d(this.value, ((MemberEmails) obj).value);
                }

                public final List<String> getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return this.value.hashCode();
                }

                public String toString() {
                    return ih1.i("MemberEmails(value=", ")", this.value);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class MemberIds extends SearchQueryOperand {
                public static final int $stable = 8;
                private final List<String> value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MemberIds(List<String> list) {
                    super("member_ids", list, null);
                    list.getClass();
                    this.value = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ MemberIds copy$default(MemberIds memberIds, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = memberIds.value;
                    }
                    return memberIds.copy(list);
                }

                public final List<String> component1() {
                    return this.value;
                }

                public final MemberIds copy(List<String> list) {
                    list.getClass();
                    return new MemberIds(list);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MemberIds) && rg6.d(this.value, ((MemberIds) obj).value);
                }

                public final List<String> getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return this.value.hashCode();
                }

                public String toString() {
                    return ih1.i("MemberIds(value=", ")", this.value);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class MemberIsBreakingGlass extends SearchQueryOperand {
                public static final int $stable = 0;
                private final boolean value;

                public MemberIsBreakingGlass(boolean z) {
                    super("member_is_breakglass", Boolean.valueOf(z), null);
                    this.value = z;
                }

                public static /* synthetic */ MemberIsBreakingGlass copy$default(MemberIsBreakingGlass memberIsBreakingGlass, boolean z, int i, Object obj) {
                    if ((i & 1) != 0) {
                        z = memberIsBreakingGlass.value;
                    }
                    return memberIsBreakingGlass.copy(z);
                }

                public final boolean component1() {
                    return this.value;
                }

                public final MemberIsBreakingGlass copy(boolean z) {
                    return new MemberIsBreakingGlass(z);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MemberIsBreakingGlass) && this.value == ((MemberIsBreakingGlass) obj).value;
                }

                public final boolean getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return Boolean.hashCode(this.value);
                }

                public String toString() {
                    return ih1.j("MemberIsBreakingGlass(value=", ")", this.value);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class MemberMFAPhoneNumberFuzzy extends SearchQueryOperand {
                public static final int $stable = 0;
                private final String value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MemberMFAPhoneNumberFuzzy(String str) {
                    super("member_mfa_phone_number_fuzzy", str, null);
                    str.getClass();
                    this.value = str;
                }

                public static /* synthetic */ MemberMFAPhoneNumberFuzzy copy$default(MemberMFAPhoneNumberFuzzy memberMFAPhoneNumberFuzzy, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = memberMFAPhoneNumberFuzzy.value;
                    }
                    return memberMFAPhoneNumberFuzzy.copy(str);
                }

                public final String component1() {
                    return this.value;
                }

                public final MemberMFAPhoneNumberFuzzy copy(String str) {
                    str.getClass();
                    return new MemberMFAPhoneNumberFuzzy(str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MemberMFAPhoneNumberFuzzy) && rg6.d(this.value, ((MemberMFAPhoneNumberFuzzy) obj).value);
                }

                public final String getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return this.value.hashCode();
                }

                public String toString() {
                    return oe9.m("MemberMFAPhoneNumberFuzzy(value=", this.value, ")");
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class MemberMFAPhoneNumbers extends SearchQueryOperand {
                public static final int $stable = 8;
                private final List<String> value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MemberMFAPhoneNumbers(List<String> list) {
                    super("member_mfa_phone_numbers", list, null);
                    list.getClass();
                    this.value = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ MemberMFAPhoneNumbers copy$default(MemberMFAPhoneNumbers memberMFAPhoneNumbers, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = memberMFAPhoneNumbers.value;
                    }
                    return memberMFAPhoneNumbers.copy(list);
                }

                public final List<String> component1() {
                    return this.value;
                }

                public final MemberMFAPhoneNumbers copy(List<String> list) {
                    list.getClass();
                    return new MemberMFAPhoneNumbers(list);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MemberMFAPhoneNumbers) && rg6.d(this.value, ((MemberMFAPhoneNumbers) obj).value);
                }

                public final List<String> getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return this.value.hashCode();
                }

                public String toString() {
                    return ih1.i("MemberMFAPhoneNumbers(value=", ")", this.value);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class MemberPasswordExists extends SearchQueryOperand {
                public static final int $stable = 0;
                private final boolean value;

                public MemberPasswordExists(boolean z) {
                    super("member_password_exists", Boolean.valueOf(z), null);
                    this.value = z;
                }

                public static /* synthetic */ MemberPasswordExists copy$default(MemberPasswordExists memberPasswordExists, boolean z, int i, Object obj) {
                    if ((i & 1) != 0) {
                        z = memberPasswordExists.value;
                    }
                    return memberPasswordExists.copy(z);
                }

                public final boolean component1() {
                    return this.value;
                }

                public final MemberPasswordExists copy(boolean z) {
                    return new MemberPasswordExists(z);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MemberPasswordExists) && this.value == ((MemberPasswordExists) obj).value;
                }

                public final boolean getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return Boolean.hashCode(this.value);
                }

                public String toString() {
                    return ih1.j("MemberPasswordExists(value=", ")", this.value);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class MemberRoles extends SearchQueryOperand {
                public static final int $stable = 8;
                private final List<String> value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public MemberRoles(List<String> list) {
                    super("member_roles", list, null);
                    list.getClass();
                    this.value = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ MemberRoles copy$default(MemberRoles memberRoles, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = memberRoles.value;
                    }
                    return memberRoles.copy(list);
                }

                public final List<String> component1() {
                    return this.value;
                }

                public final MemberRoles copy(List<String> list) {
                    list.getClass();
                    return new MemberRoles(list);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MemberRoles) && rg6.d(this.value, ((MemberRoles) obj).value);
                }

                public final List<String> getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return this.value.hashCode();
                }

                public String toString() {
                    return ih1.i("MemberRoles(value=", ")", this.value);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
            @JacocoExcludeGenerated
            public static final class Statuses extends SearchQueryOperand {
                public static final int $stable = 8;
                private final List<String> value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Statuses(List<String> list) {
                    super("statuses", list, null);
                    list.getClass();
                    this.value = list;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Statuses copy$default(Statuses statuses, List list, int i, Object obj) {
                    if ((i & 1) != 0) {
                        list = statuses.value;
                    }
                    return statuses.copy(list);
                }

                public final List<String> component1() {
                    return this.value;
                }

                public final Statuses copy(List<String> list) {
                    list.getClass();
                    return new Statuses(list);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof Statuses) && rg6.d(this.value, ((Statuses) obj).value);
                }

                public final List<String> getValue() {
                    return this.value;
                }

                public int hashCode() {
                    return this.value.hashCode();
                }

                public String toString() {
                    return ih1.i("Statuses(value=", ")", this.value);
                }
            }

            private SearchQueryOperand(@zm6(name = "filter_name") String str, @zm6(name = "filter_value") Object obj) {
                this.filterName = str;
                this.filterValue = obj;
            }

            public final String getFilterName() {
                return this.filterName;
            }

            public final Object getFilterValue() {
                return this.filterValue;
            }

            public /* synthetic */ SearchQueryOperand(String str, Object obj, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, obj);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class SearchParameters {
            public static final int $stable = 8;
            private final String cursor;
            private final Integer limit;
            private final SearchQuery query;

            public /* synthetic */ SearchParameters(String str, Integer num, SearchQuery searchQuery, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : searchQuery);
            }

            public static /* synthetic */ SearchParameters copy$default(SearchParameters searchParameters, String str, Integer num, SearchQuery searchQuery, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = searchParameters.cursor;
                }
                if ((i & 2) != 0) {
                    num = searchParameters.limit;
                }
                if ((i & 4) != 0) {
                    searchQuery = searchParameters.query;
                }
                return searchParameters.copy(str, num, searchQuery);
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

            public final SearchParameters copy(String str, Integer num, SearchQuery searchQuery) {
                return new SearchParameters(str, num, searchQuery);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SearchParameters)) {
                    return false;
                }
                SearchParameters searchParameters = (SearchParameters) obj;
                return rg6.d(this.cursor, searchParameters.cursor) && rg6.d(this.limit, searchParameters.limit) && rg6.d(this.query, searchParameters.query);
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
                return "SearchParameters(cursor=" + this.cursor + ", limit=" + this.limit + ", query=" + this.query + ")";
            }

            public SearchParameters(String str) {
                this(str, null, null, 6, null);
            }

            public SearchParameters(String str, Integer num) {
                this(str, num, null, 4, null);
            }

            public SearchParameters(String str, Integer num, SearchQuery searchQuery) {
                this.cursor = str;
                this.limit = num;
                this.query = searchQuery;
            }

            public SearchParameters() {
                this(null, null, null, 7, null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class CreateMemberParameters {
            public static final int $stable = 8;
            private final Boolean createMemberAsPending;
            private final String emailAddress;
            private final Boolean isBreakGlass;
            private final Boolean mfaEnrolled;
            private final String mfaPhoneNumber;
            private final String name;
            private final List<String> roles;
            private final Map<String, Object> untrustedMetadata;

            public /* synthetic */ CreateMemberParameters(String str, String str2, Boolean bool, Boolean bool2, String str3, Map map, Boolean bool3, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : map, (i & 64) != 0 ? null : bool3, (i & 128) != 0 ? null : list);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CreateMemberParameters copy$default(CreateMemberParameters createMemberParameters, String str, String str2, Boolean bool, Boolean bool2, String str3, Map map, Boolean bool3, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = createMemberParameters.emailAddress;
                }
                if ((i & 2) != 0) {
                    str2 = createMemberParameters.name;
                }
                if ((i & 4) != 0) {
                    bool = createMemberParameters.isBreakGlass;
                }
                if ((i & 8) != 0) {
                    bool2 = createMemberParameters.mfaEnrolled;
                }
                if ((i & 16) != 0) {
                    str3 = createMemberParameters.mfaPhoneNumber;
                }
                if ((i & 32) != 0) {
                    map = createMemberParameters.untrustedMetadata;
                }
                if ((i & 64) != 0) {
                    bool3 = createMemberParameters.createMemberAsPending;
                }
                if ((i & 128) != 0) {
                    list = createMemberParameters.roles;
                }
                Boolean bool4 = bool3;
                List list2 = list;
                String str4 = str3;
                Map map2 = map;
                return createMemberParameters.copy(str, str2, bool, bool2, str4, map2, bool4, list2);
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

            public final CreateMemberParameters copy(String str, String str2, Boolean bool, Boolean bool2, String str3, Map<String, ? extends Object> map, Boolean bool3, List<String> list) {
                str.getClass();
                return new CreateMemberParameters(str, str2, bool, bool2, str3, map, bool3, list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CreateMemberParameters)) {
                    return false;
                }
                CreateMemberParameters createMemberParameters = (CreateMemberParameters) obj;
                return rg6.d(this.emailAddress, createMemberParameters.emailAddress) && rg6.d(this.name, createMemberParameters.name) && rg6.d(this.isBreakGlass, createMemberParameters.isBreakGlass) && rg6.d(this.mfaEnrolled, createMemberParameters.mfaEnrolled) && rg6.d(this.mfaPhoneNumber, createMemberParameters.mfaPhoneNumber) && rg6.d(this.untrustedMetadata, createMemberParameters.untrustedMetadata) && rg6.d(this.createMemberAsPending, createMemberParameters.createMemberAsPending) && rg6.d(this.roles, createMemberParameters.roles);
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
                StringBuilder sbO = ch0.o("CreateMemberParameters(emailAddress=", str, ", name=", str2, ", isBreakGlass=");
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public CreateMemberParameters(String str, String str2) {
                this(str, str2, null, null, null, null, null, null, 252, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public CreateMemberParameters(String str, String str2, Boolean bool) {
                this(str, str2, bool, null, null, null, null, null, 248, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public CreateMemberParameters(String str, String str2, Boolean bool, Boolean bool2) {
                this(str, str2, bool, bool2, null, null, null, null, 240, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public CreateMemberParameters(String str, String str2, Boolean bool, Boolean bool2, String str3) {
                this(str, str2, bool, bool2, str3, null, null, null, 224, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public CreateMemberParameters(String str, String str2, Boolean bool, Boolean bool2, String str3, Map<String, ? extends Object> map) {
                this(str, str2, bool, bool2, str3, map, null, null, 192, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public CreateMemberParameters(String str, String str2, Boolean bool, Boolean bool2, String str3, Map<String, ? extends Object> map, Boolean bool3) {
                this(str, str2, bool, bool2, str3, map, bool3, null, 128, null);
                str.getClass();
            }

            public CreateMemberParameters(String str, String str2, Boolean bool, Boolean bool2, String str3, Map<String, ? extends Object> map, Boolean bool3, List<String> list) {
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public CreateMemberParameters(String str) {
                this(str, null, null, null, null, null, null, null, 254, null);
                str.getClass();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        @JacocoExcludeGenerated
        public static final class UpdateMemberParameters {
            public static final int $stable = 8;
            private final MfaMethod defaultMfaMethod;
            private final String emailAddress;
            private final Boolean isBreakGlass;
            private final String memberId;
            private final Boolean mfaEnrolled;
            private final String mfaPhoneNumber;
            private final String name;
            private final Boolean preserveExistingSessions;
            private final List<String> roles;
            private final Map<String, Object> untrustedMetadata;

            public /* synthetic */ UpdateMemberParameters(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map map, List list, Boolean bool3, MfaMethod mfaMethod, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : bool, (i & 16) != 0 ? null : bool2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : map, (i & 128) != 0 ? null : list, (i & 256) != 0 ? null : bool3, (i & 512) != 0 ? null : mfaMethod);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ UpdateMemberParameters copy$default(UpdateMemberParameters updateMemberParameters, String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map map, List list, Boolean bool3, MfaMethod mfaMethod, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = updateMemberParameters.memberId;
                }
                if ((i & 2) != 0) {
                    str2 = updateMemberParameters.emailAddress;
                }
                if ((i & 4) != 0) {
                    str3 = updateMemberParameters.name;
                }
                if ((i & 8) != 0) {
                    bool = updateMemberParameters.isBreakGlass;
                }
                if ((i & 16) != 0) {
                    bool2 = updateMemberParameters.mfaEnrolled;
                }
                if ((i & 32) != 0) {
                    str4 = updateMemberParameters.mfaPhoneNumber;
                }
                if ((i & 64) != 0) {
                    map = updateMemberParameters.untrustedMetadata;
                }
                if ((i & 128) != 0) {
                    list = updateMemberParameters.roles;
                }
                if ((i & 256) != 0) {
                    bool3 = updateMemberParameters.preserveExistingSessions;
                }
                if ((i & 512) != 0) {
                    mfaMethod = updateMemberParameters.defaultMfaMethod;
                }
                Boolean bool4 = bool3;
                MfaMethod mfaMethod2 = mfaMethod;
                Map map2 = map;
                List list2 = list;
                Boolean bool5 = bool2;
                String str5 = str4;
                return updateMemberParameters.copy(str, str2, str3, bool, bool5, str5, map2, list2, bool4, mfaMethod2);
            }

            public final String component1() {
                return this.memberId;
            }

            public final MfaMethod component10() {
                return this.defaultMfaMethod;
            }

            public final String component2() {
                return this.emailAddress;
            }

            public final String component3() {
                return this.name;
            }

            public final Boolean component4() {
                return this.isBreakGlass;
            }

            public final Boolean component5() {
                return this.mfaEnrolled;
            }

            public final String component6() {
                return this.mfaPhoneNumber;
            }

            public final Map<String, Object> component7() {
                return this.untrustedMetadata;
            }

            public final List<String> component8() {
                return this.roles;
            }

            public final Boolean component9() {
                return this.preserveExistingSessions;
            }

            public final UpdateMemberParameters copy(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map<String, ? extends Object> map, List<String> list, Boolean bool3, MfaMethod mfaMethod) {
                str.getClass();
                return new UpdateMemberParameters(str, str2, str3, bool, bool2, str4, map, list, bool3, mfaMethod);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof UpdateMemberParameters)) {
                    return false;
                }
                UpdateMemberParameters updateMemberParameters = (UpdateMemberParameters) obj;
                return rg6.d(this.memberId, updateMemberParameters.memberId) && rg6.d(this.emailAddress, updateMemberParameters.emailAddress) && rg6.d(this.name, updateMemberParameters.name) && rg6.d(this.isBreakGlass, updateMemberParameters.isBreakGlass) && rg6.d(this.mfaEnrolled, updateMemberParameters.mfaEnrolled) && rg6.d(this.mfaPhoneNumber, updateMemberParameters.mfaPhoneNumber) && rg6.d(this.untrustedMetadata, updateMemberParameters.untrustedMetadata) && rg6.d(this.roles, updateMemberParameters.roles) && rg6.d(this.preserveExistingSessions, updateMemberParameters.preserveExistingSessions) && this.defaultMfaMethod == updateMemberParameters.defaultMfaMethod;
            }

            public final MfaMethod getDefaultMfaMethod() {
                return this.defaultMfaMethod;
            }

            public final String getEmailAddress() {
                return this.emailAddress;
            }

            public final String getMemberId() {
                return this.memberId;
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
                int iHashCode = this.memberId.hashCode() * 31;
                String str = this.emailAddress;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.name;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                Boolean bool = this.isBreakGlass;
                int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
                Boolean bool2 = this.mfaEnrolled;
                int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
                String str3 = this.mfaPhoneNumber;
                int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
                Map<String, Object> map = this.untrustedMetadata;
                int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
                List<String> list = this.roles;
                int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
                Boolean bool3 = this.preserveExistingSessions;
                int iHashCode9 = (iHashCode8 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
                MfaMethod mfaMethod = this.defaultMfaMethod;
                return iHashCode9 + (mfaMethod != null ? mfaMethod.hashCode() : 0);
            }

            public final Boolean isBreakGlass() {
                return this.isBreakGlass;
            }

            public String toString() {
                String str = this.memberId;
                String str2 = this.emailAddress;
                String str3 = this.name;
                Boolean bool = this.isBreakGlass;
                Boolean bool2 = this.mfaEnrolled;
                String str4 = this.mfaPhoneNumber;
                Map<String, Object> map = this.untrustedMetadata;
                List<String> list = this.roles;
                Boolean bool3 = this.preserveExistingSessions;
                MfaMethod mfaMethod = this.defaultMfaMethod;
                StringBuilder sbO = ch0.o("UpdateMemberParameters(memberId=", str, ", emailAddress=", str2, ", name=");
                sbO.append(str3);
                sbO.append(", isBreakGlass=");
                sbO.append(bool);
                sbO.append(", mfaEnrolled=");
                sbO.append(bool2);
                sbO.append(", mfaPhoneNumber=");
                sbO.append(str4);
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

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str, String str2) {
                this(str, str2, null, null, null, null, null, null, null, null, 1020, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str, String str2, String str3) {
                this(str, str2, str3, null, null, null, null, null, null, null, 1016, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str, String str2, String str3, Boolean bool) {
                this(str, str2, str3, bool, null, null, null, null, null, null, 1008, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str, String str2, String str3, Boolean bool, Boolean bool2) {
                this(str, str2, str3, bool, bool2, null, null, null, null, null, 992, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4) {
                this(str, str2, str3, bool, bool2, str4, null, null, null, null, 960, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map<String, ? extends Object> map) {
                this(str, str2, str3, bool, bool2, str4, map, null, null, null, 896, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map<String, ? extends Object> map, List<String> list) {
                this(str, str2, str3, bool, bool2, str4, map, list, null, null, 768, null);
                str.getClass();
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map<String, ? extends Object> map, List<String> list, Boolean bool3) {
                this(str, str2, str3, bool, bool2, str4, map, list, bool3, null, 512, null);
                str.getClass();
            }

            public UpdateMemberParameters(String str, String str2, String str3, Boolean bool, Boolean bool2, String str4, Map<String, ? extends Object> map, List<String> list, Boolean bool3, MfaMethod mfaMethod) {
                str.getClass();
                this.memberId = str;
                this.emailAddress = str2;
                this.name = str3;
                this.isBreakGlass = bool;
                this.mfaEnrolled = bool2;
                this.mfaPhoneNumber = str4;
                this.untrustedMetadata = map;
                this.roles = list;
                this.preserveExistingSessions = bool3;
                this.defaultMfaMethod = mfaMethod;
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public UpdateMemberParameters(String str) {
                this(str, null, null, null, null, null, null, null, null, null, 1022, null);
                str.getClass();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @JacocoExcludeGenerated
    public static final class UpdateOrganizationParameters {
        public static final int $stable = 8;
        private final List<AllowedAuthMethods> allowedAuthMethods;
        private final List<MfaMethod> allowedMfaMethods;
        private final AuthMethods authMethods;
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

        public /* synthetic */ UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List list, List list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List list3, MfaMethods mfaMethods, List list4, MfaPolicy mfaPolicy, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : ssoJitProvisioning, (i & 32) != 0 ? null : list, (i & 64) != 0 ? null : list2, (i & 128) != 0 ? null : emailJitProvisioning, (i & 256) != 0 ? null : emailInvites, (i & 512) != 0 ? null : authMethods, (i & 1024) != 0 ? null : list3, (i & 2048) != 0 ? null : mfaMethods, (i & 4096) != 0 ? null : list4, (i & 8192) != 0 ? null : mfaPolicy, (i & 16384) != 0 ? null : list5);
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

        public final UpdateOrganizationParameters copy(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list3, MfaMethods mfaMethods, List<? extends MfaMethod> list4, MfaPolicy mfaPolicy, List<String> list5) {
            return new UpdateOrganizationParameters(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, authMethods, list3, mfaMethods, list4, mfaPolicy, list5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateOrganizationParameters)) {
                return false;
            }
            UpdateOrganizationParameters updateOrganizationParameters = (UpdateOrganizationParameters) obj;
            return rg6.d(this.organizationName, updateOrganizationParameters.organizationName) && rg6.d(this.organizationSlug, updateOrganizationParameters.organizationSlug) && rg6.d(this.organizationLogoUrl, updateOrganizationParameters.organizationLogoUrl) && rg6.d(this.ssoDefaultConnectionId, updateOrganizationParameters.ssoDefaultConnectionId) && this.ssoJitProvisioning == updateOrganizationParameters.ssoJitProvisioning && rg6.d(this.ssoJitProvisioningAllowedConnections, updateOrganizationParameters.ssoJitProvisioningAllowedConnections) && rg6.d(this.emailAllowedDomains, updateOrganizationParameters.emailAllowedDomains) && this.emailJitProvisioning == updateOrganizationParameters.emailJitProvisioning && this.emailInvites == updateOrganizationParameters.emailInvites && this.authMethods == updateOrganizationParameters.authMethods && rg6.d(this.allowedAuthMethods, updateOrganizationParameters.allowedAuthMethods) && this.mfaMethods == updateOrganizationParameters.mfaMethods && rg6.d(this.allowedMfaMethods, updateOrganizationParameters.allowedMfaMethods) && this.mfaPolicy == updateOrganizationParameters.mfaPolicy && rg6.d(this.rbacEmailImplicitRoleAssignments, updateOrganizationParameters.rbacEmailImplicitRoleAssignments);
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
            return iHashCode14 + (list5 != null ? list5.hashCode() : 0);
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
            StringBuilder sbO = ch0.o("UpdateOrganizationParameters(organizationName=", str, ", organizationSlug=", str2, ", organizationLogoUrl=");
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
            return ih1.k(sbO, list5, ")");
        }

        public UpdateOrganizationParameters(String str) {
            this(str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32766, null);
        }

        public UpdateOrganizationParameters(String str, String str2) {
            this(str, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, 32764, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3) {
            this(str, str2, str3, null, null, null, null, null, null, null, null, null, null, null, null, 32760, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4) {
            this(str, str2, str3, str4, null, null, null, null, null, null, null, null, null, null, null, 32752, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning) {
            this(str, str2, str3, str4, ssoJitProvisioning, null, null, null, null, null, null, null, null, null, null, 32736, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, null, null, null, null, null, null, null, null, null, 32704, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, list2, null, null, null, null, null, null, null, null, 32640, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, null, null, null, null, null, null, null, 32512, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, null, null, null, null, null, null, 32256, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, authMethods, null, null, null, null, null, 31744, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list3) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, authMethods, list3, null, null, null, null, 30720, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list3, MfaMethods mfaMethods) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, authMethods, list3, mfaMethods, null, null, null, 28672, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list3, MfaMethods mfaMethods, List<? extends MfaMethod> list4) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, authMethods, list3, mfaMethods, list4, null, null, 24576, null);
        }

        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list3, MfaMethods mfaMethods, List<? extends MfaMethod> list4, MfaPolicy mfaPolicy) {
            this(str, str2, str3, str4, ssoJitProvisioning, list, list2, emailJitProvisioning, emailInvites, authMethods, list3, mfaMethods, list4, mfaPolicy, null, 16384, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UpdateOrganizationParameters(String str, String str2, String str3, String str4, SsoJitProvisioning ssoJitProvisioning, List<String> list, List<String> list2, EmailJitProvisioning emailJitProvisioning, EmailInvites emailInvites, AuthMethods authMethods, List<? extends AllowedAuthMethods> list3, MfaMethods mfaMethods, List<? extends MfaMethod> list4, MfaPolicy mfaPolicy, List<String> list5) {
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
        }

        public UpdateOrganizationParameters() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        }
    }
}
