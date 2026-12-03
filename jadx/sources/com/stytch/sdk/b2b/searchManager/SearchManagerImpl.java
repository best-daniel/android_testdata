package com.stytch.sdk.b2b.searchManager;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BSearchMemberResponseData;
import com.stytch.sdk.b2b.network.models.B2BSearchOrganizationResponseData;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchResult;
import defpackage.bb5;
import defpackage.hc7;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.xh3;
import defpackage.zh3;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SearchManagerImpl implements SearchManager {
    public static final int $stable = 8;
    private final StytchB2BApi.SearchManager api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchMember$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchMember$2", f = "SearchManagerImpl.kt", l = {47}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ SearchManager.SearchMemberParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SearchManager.SearchMemberParameters searchMemberParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = searchMemberParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SearchManagerImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSearchMemberResponseData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            StytchB2BApi.SearchManager searchManager = SearchManagerImpl.this.api;
            String emailAddress = this.$parameters.getEmailAddress();
            String organizationId = this.$parameters.getOrganizationId();
            this.label = 1;
            Object objSearchMembers = searchManager.searchMembers(emailAddress, organizationId, this);
            zh3 zh3Var = zh3.a;
            return objSearchMembers == zh3Var ? zh3Var : objSearchMembers;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchMember$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchMember$3", f = "SearchManagerImpl.kt", l = {58}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ SearchManager.SearchMemberParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ SearchManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, SearchManagerImpl searchManagerImpl, SearchManager.SearchMemberParameters searchMemberParameters, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = searchManagerImpl;
            this.$parameters = searchMemberParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass3(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SearchManagerImpl searchManagerImpl = this.this$0;
                SearchManager.SearchMemberParameters searchMemberParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objSearchMember = searchManagerImpl.searchMember(searchMemberParameters, this);
                zh3 zh3Var = zh3.a;
                if (objSearchMember == zh3Var) {
                    return zh3Var;
                }
                obj = objSearchMember;
                function1 = function2;
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function1 = (Function1) this.L$0;
                mwc.g(obj);
            }
            function1.invoke(obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchMemberCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchMemberCompletable$1", f = "SearchManagerImpl.kt", l = {67}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ SearchManager.SearchMemberParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SearchManager.SearchMemberParameters searchMemberParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = searchMemberParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SearchManagerImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSearchMemberResponseData>> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            SearchManagerImpl searchManagerImpl = SearchManagerImpl.this;
            SearchManager.SearchMemberParameters searchMemberParameters = this.$parameters;
            this.label = 1;
            Object objSearchMember = searchManagerImpl.searchMember(searchMemberParameters, this);
            zh3 zh3Var = zh3.a;
            return objSearchMember == zh3Var ? zh3Var : objSearchMember;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchOrganization$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchOrganization$2", f = "SearchManagerImpl.kt", l = {hc7.TRACK_SUBSCRIBED_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class C01092 extends utb implements bb5 {
        final /* synthetic */ SearchManager.SearchOrganizationParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01092(SearchManager.SearchOrganizationParameters searchOrganizationParameters, jf3<? super C01092> jf3Var) {
            super(2, jf3Var);
            this.$parameters = searchOrganizationParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SearchManagerImpl.this.new C01092(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSearchOrganizationResponseData>> jf3Var) {
            return ((C01092) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            StytchB2BApi.SearchManager searchManager = SearchManagerImpl.this.api;
            String organizationSlug = this.$parameters.getOrganizationSlug();
            this.label = 1;
            Object objSearchOrganizations = searchManager.searchOrganizations(organizationSlug, this);
            zh3 zh3Var = zh3.a;
            return objSearchOrganizations == zh3Var ? zh3Var : objSearchOrganizations;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchOrganization$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchOrganization$3", f = "SearchManagerImpl.kt", l = {33}, m = "invokeSuspend")
    public static final class C01103 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ SearchManager.SearchOrganizationParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ SearchManagerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01103(Function1 function1, SearchManagerImpl searchManagerImpl, SearchManager.SearchOrganizationParameters searchOrganizationParameters, jf3<? super C01103> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = searchManagerImpl;
            this.$parameters = searchOrganizationParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01103(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01103) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SearchManagerImpl searchManagerImpl = this.this$0;
                SearchManager.SearchOrganizationParameters searchOrganizationParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objSearchOrganization = searchManagerImpl.searchOrganization(searchOrganizationParameters, this);
                zh3 zh3Var = zh3.a;
                if (objSearchOrganization == zh3Var) {
                    return zh3Var;
                }
                obj = objSearchOrganization;
                function1 = function2;
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                function1 = (Function1) this.L$0;
                mwc.g(obj);
            }
            function1.invoke(obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchOrganizationCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.searchManager.SearchManagerImpl$searchOrganizationCompletable$1", f = "SearchManagerImpl.kt", l = {42}, m = "invokeSuspend")
    public static final class C01111 extends utb implements bb5 {
        final /* synthetic */ SearchManager.SearchOrganizationParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01111(SearchManager.SearchOrganizationParameters searchOrganizationParameters, jf3<? super C01111> jf3Var) {
            super(2, jf3Var);
            this.$parameters = searchOrganizationParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SearchManagerImpl.this.new C01111(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSearchOrganizationResponseData>> jf3Var) {
            return ((C01111) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            SearchManagerImpl searchManagerImpl = SearchManagerImpl.this;
            SearchManager.SearchOrganizationParameters searchOrganizationParameters = this.$parameters;
            this.label = 1;
            Object objSearchOrganization = searchManagerImpl.searchOrganization(searchOrganizationParameters, this);
            zh3 zh3Var = zh3.a;
            return objSearchOrganization == zh3Var ? zh3Var : objSearchOrganization;
        }
    }

    public SearchManagerImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, StytchB2BApi.SearchManager searchManager) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        searchManager.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.api = searchManager;
    }

    @Override // com.stytch.sdk.b2b.searchManager.SearchManager
    public void searchMember(SearchManager.SearchMemberParameters searchMemberParameters, Function1 function1) {
        searchMemberParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, searchMemberParameters, null), 2);
    }

    @Override // com.stytch.sdk.b2b.searchManager.SearchManager
    public CompletableFuture<StytchResult<B2BSearchMemberResponseData>> searchMemberCompletable(SearchManager.SearchMemberParameters searchMemberParameters) {
        searchMemberParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(searchMemberParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.searchManager.SearchManager
    public void searchOrganization(SearchManager.SearchOrganizationParameters searchOrganizationParameters, Function1 function1) {
        searchOrganizationParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01103(function1, this, searchOrganizationParameters, null), 2);
    }

    @Override // com.stytch.sdk.b2b.searchManager.SearchManager
    public CompletableFuture<StytchResult<B2BSearchOrganizationResponseData>> searchOrganizationCompletable(SearchManager.SearchOrganizationParameters searchOrganizationParameters) {
        searchOrganizationParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01111(searchOrganizationParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.searchManager.SearchManager
    public Object searchMember(SearchManager.SearchMemberParameters searchMemberParameters, jf3<? super StytchResult<B2BSearchMemberResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(searchMemberParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.searchManager.SearchManager
    public Object searchOrganization(SearchManager.SearchOrganizationParameters searchOrganizationParameters, jf3<? super StytchResult<B2BSearchOrganizationResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01092(searchOrganizationParameters, null), jf3Var);
    }
}
