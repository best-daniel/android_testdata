package com.stytch.sdk.consumer.userManagement;

import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchObjectInfo;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.NameData;
import com.stytch.sdk.consumer.network.StytchApi;
import com.stytch.sdk.consumer.network.models.DeleteAuthenticationFactorData;
import com.stytch.sdk.consumer.network.models.UpdateUserResponseData;
import com.stytch.sdk.consumer.network.models.UserData;
import com.stytch.sdk.consumer.network.models.UserSearchResponseData;
import com.stytch.sdk.consumer.sessions.ConsumerSessionStorage;
import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.lc;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.p93;
import defpackage.qj1;
import defpackage.qkb;
import defpackage.rr3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.x25;
import defpackage.xh3;
import defpackage.zh3;
import defpackage.zkb;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UserManagementImpl implements UserManagement {
    public static final int $stable = 8;
    private final StytchApi.UserManagement api;
    private final List<Function1> callbacks;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final zkb onChange;
    private final ConsumerSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$1", f = "UserManagementImpl.kt", l = {43}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new AnonymousClass1(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                zkb onChange = UserManagementImpl.this.getOnChange();
                final UserManagementImpl userManagementImpl = UserManagementImpl.this;
                x25 x25Var = new x25() { // from class: com.stytch.sdk.consumer.userManagement.UserManagementImpl.1.1
                    public final Object emit(StytchObjectInfo<UserData> stytchObjectInfo, jf3<? super iic> jf3Var) {
                        Iterator<T> it = userManagementImpl.callbacks.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(stytchObjectInfo);
                        }
                        return iic.a;
                    }

                    @Override // defpackage.x25
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, jf3 jf3Var) {
                        return emit((StytchObjectInfo<UserData>) obj2, (jf3<? super iic>) jf3Var);
                    }
                };
                this.label = 1;
                Object objCollect = onChange.collect(x25Var, this);
                zh3 zh3Var = zh3.a;
                if (objCollect == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            rr3.d();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$deleteFactor$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$deleteFactor$2", f = "UserManagementImpl.kt", l = {78, 79, 80, 81, 82, 83, 84}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ UserAuthenticationFactor $factor;
        int label;
        final /* synthetic */ UserManagementImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UserAuthenticationFactor userAuthenticationFactor, UserManagementImpl userManagementImpl, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$factor = userAuthenticationFactor;
            this.this$0 = userManagementImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass2(this.$factor, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:57:0x0118  */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
        
            if (r4 == r2) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
        
            if (r4 == r2) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
        
            if (r4 == r2) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00b0, code lost:
        
            if (r4 == r2) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cf, code lost:
        
            if (r4 == r2) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00ee, code lost:
        
            if (r4 == r2) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x010d, code lost:
        
            if (r4 == r2) goto L53;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                Method dump skipped, instruction units count: 326
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.consumer.userManagement.UserManagementImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$deleteFactor$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$deleteFactor$3", f = "UserManagementImpl.kt", l = {97}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ UserAuthenticationFactor $factor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UserAuthenticationFactor userAuthenticationFactor, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$factor = userAuthenticationFactor;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new AnonymousClass3(this.$factor, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass3) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                UserManagementImpl userManagementImpl = UserManagementImpl.this;
                UserAuthenticationFactor userAuthenticationFactor = this.$factor;
                this.label = 1;
                obj = userManagementImpl.deleteFactor(userAuthenticationFactor, this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$deleteFactorCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$deleteFactorCompletable$1", f = "UserManagementImpl.kt", l = {105}, m = "invokeSuspend")
    public static final class C02041 extends utb implements bb5 {
        final /* synthetic */ UserAuthenticationFactor $factor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02041(UserAuthenticationFactor userAuthenticationFactor, jf3<? super C02041> jf3Var) {
            super(2, jf3Var);
            this.$factor = userAuthenticationFactor;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02041(this.$factor, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
            return ((C02041) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            UserManagementImpl userManagementImpl = UserManagementImpl.this;
            UserAuthenticationFactor userAuthenticationFactor = this.$factor;
            this.label = 1;
            Object objDeleteFactor = userManagementImpl.deleteFactor(userAuthenticationFactor, this);
            zh3 zh3Var = zh3.a;
            return objDeleteFactor == zh3Var ? zh3Var : objDeleteFactor;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$getUser$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$getUser$2", f = "UserManagementImpl.kt", l = {57}, m = "invokeSuspend")
    public static final class C02052 extends utb implements bb5 {
        int label;

        public C02052(jf3<? super C02052> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02052(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<UserData>> jf3Var) {
            return ((C02052) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchApi.UserManagement userManagement = UserManagementImpl.this.api;
            this.label = 1;
            Object user = userManagement.getUser(this);
            zh3 zh3Var = zh3.a;
            return user == zh3Var ? zh3Var : user;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$getUser$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$getUser$3", f = "UserManagementImpl.kt", l = {62}, m = "invokeSuspend")
    public static final class C02063 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02063(Function1 function1, jf3<? super C02063> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02063(this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02063) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                UserManagementImpl userManagementImpl = UserManagementImpl.this;
                this.label = 1;
                obj = userManagementImpl.getUser(this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$getUserCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$getUserCompletable$1", f = "UserManagementImpl.kt", l = {70}, m = "invokeSuspend")
    public static final class C02071 extends utb implements bb5 {
        int label;

        public C02071(jf3<? super C02071> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02071(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<UserData>> jf3Var) {
            return ((C02071) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            UserManagementImpl userManagementImpl = UserManagementImpl.this;
            this.label = 1;
            Object user = userManagementImpl.getUser(this);
            zh3 zh3Var = zh3.a;
            return user == zh3Var ? zh3Var : user;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$search$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$search$2", f = "UserManagementImpl.kt", l = {134}, m = "invokeSuspend")
    public static final class C02092 extends utb implements bb5 {
        final /* synthetic */ UserManagement.SearchParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02092(UserManagement.SearchParams searchParams, jf3<? super C02092> jf3Var) {
            super(2, jf3Var);
            this.$params = searchParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02092(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<UserSearchResponseData>> jf3Var) {
            return ((C02092) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchApi.UserManagement userManagement = UserManagementImpl.this.api;
            String email = this.$params.getEmail();
            this.label = 1;
            Object objSearchUsers = userManagement.searchUsers(email, this);
            zh3 zh3Var = zh3.a;
            return objSearchUsers == zh3Var ? zh3Var : objSearchUsers;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$search$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$search$3", f = "UserManagementImpl.kt", l = {142}, m = "invokeSuspend")
    public static final class C02103 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ UserManagement.SearchParams $params;
        Object L$0;
        int label;
        final /* synthetic */ UserManagementImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02103(Function1 function1, UserManagementImpl userManagementImpl, UserManagement.SearchParams searchParams, jf3<? super C02103> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = userManagementImpl;
            this.$params = searchParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02103(this.$callback, this.this$0, this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02103) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                UserManagementImpl userManagementImpl = this.this$0;
                UserManagement.SearchParams searchParams = this.$params;
                this.L$0 = function2;
                this.label = 1;
                Object objSearch = userManagementImpl.search(searchParams, this);
                zh3 zh3Var = zh3.a;
                if (objSearch == zh3Var) {
                    return zh3Var;
                }
                obj = objSearch;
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

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$searchCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$searchCompletable$1", f = "UserManagementImpl.kt", l = {149}, m = "invokeSuspend")
    public static final class C02111 extends utb implements bb5 {
        final /* synthetic */ UserManagement.SearchParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02111(UserManagement.SearchParams searchParams, jf3<? super C02111> jf3Var) {
            super(2, jf3Var);
            this.$params = searchParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02111(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<UserSearchResponseData>> jf3Var) {
            return ((C02111) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            UserManagementImpl userManagementImpl = UserManagementImpl.this;
            UserManagement.SearchParams searchParams = this.$params;
            this.label = 1;
            Object objSearch = userManagementImpl.search(searchParams, this);
            zh3 zh3Var = zh3.a;
            return objSearch == zh3Var ? zh3Var : objSearch;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$update$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$update$2", f = "UserManagementImpl.kt", l = {110}, m = "invokeSuspend")
    public static final class C02122 extends utb implements bb5 {
        final /* synthetic */ UserManagement.UpdateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02122(UserManagement.UpdateParams updateParams, jf3<? super C02122> jf3Var) {
            super(2, jf3Var);
            this.$params = updateParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02122(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<UpdateUserResponseData>> jf3Var) {
            return ((C02122) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchApi.UserManagement userManagement = UserManagementImpl.this.api;
            NameData name = this.$params.getName();
            Map<String, Object> untrustedMetadata = this.$params.getUntrustedMetadata();
            this.label = 1;
            Object objUpdateUser = userManagement.updateUser(name, untrustedMetadata, this);
            zh3 zh3Var = zh3.a;
            return objUpdateUser == zh3Var ? zh3Var : objUpdateUser;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$update$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$update$3", f = "UserManagementImpl.kt", l = {121}, m = "invokeSuspend")
    public static final class C02133 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ UserManagement.UpdateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02133(UserManagement.UpdateParams updateParams, Function1 function1, jf3<? super C02133> jf3Var) {
            super(2, jf3Var);
            this.$params = updateParams;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02133(this.$params, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02133) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                UserManagementImpl userManagementImpl = UserManagementImpl.this;
                UserManagement.UpdateParams updateParams = this.$params;
                this.label = 1;
                obj = userManagementImpl.update(updateParams, this);
                zh3 zh3Var = zh3.a;
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
            }
            this.$callback.invoke((StytchResult) obj);
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$updateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.userManagement.UserManagementImpl$updateCompletable$1", f = "UserManagementImpl.kt", l = {129}, m = "invokeSuspend")
    public static final class C02141 extends utb implements bb5 {
        final /* synthetic */ UserManagement.UpdateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02141(UserManagement.UpdateParams updateParams, jf3<? super C02141> jf3Var) {
            super(2, jf3Var);
            this.$params = updateParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return UserManagementImpl.this.new C02141(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<UpdateUserResponseData>> jf3Var) {
            return ((C02141) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            UserManagementImpl userManagementImpl = UserManagementImpl.this;
            UserManagement.UpdateParams updateParams = this.$params;
            this.label = 1;
            Object objUpdate = userManagementImpl.update(updateParams, this);
            zh3 zh3Var = zh3.a;
            return objUpdate == zh3Var ? zh3Var : objUpdate;
        }
    }

    public UserManagementImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, ConsumerSessionStorage consumerSessionStorage, StytchApi.UserManagement userManagement) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        consumerSessionStorage.getClass();
        userManagement.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = consumerSessionStorage;
        this.api = userManagement;
        this.callbacks = new ArrayList();
        this.onChange = qj1.h(new p93(consumerSessionStorage.getUserFlow(), consumerSessionStorage.getLastValidatedAtFlow(), C02081.INSTANCE, 1), xh3Var, new qkb(Long.MAX_VALUE), StytchObjectInfo.Loading.INSTANCE);
        wye.e(xh3Var, null, null, new AnonymousClass1(null), 3);
    }

    private static final /* synthetic */ Object onChange$stytchObjectMapper(UserData userData, Date date, jf3<? super StytchObjectInfo<UserData>> jf3Var) {
        return userData != null ? new StytchObjectInfo.Available(date, userData) : StytchObjectInfo.Unavailable.INSTANCE;
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public void deleteFactor(UserAuthenticationFactor userAuthenticationFactor, Function1 function1) {
        userAuthenticationFactor.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(userAuthenticationFactor, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public CompletableFuture<StytchResult<DeleteAuthenticationFactorData>> deleteFactorCompletable(UserAuthenticationFactor userAuthenticationFactor) {
        userAuthenticationFactor.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C02041(userAuthenticationFactor, null), 3));
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public zkb getOnChange() {
        return this.onChange;
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public UserData getSyncUser() {
        return this.sessionStorage.getUser();
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public void getUser(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C02063(function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public CompletableFuture<StytchResult<UserData>> getUserCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C02071(null), 3));
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public void onChange(Function1 function1) {
        function1.getClass();
        this.callbacks.add(function1);
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public void search(UserManagement.SearchParams searchParams, Function1 function1) {
        searchParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C02103(function1, this, searchParams, null), 2);
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public CompletableFuture<StytchResult<UserSearchResponseData>> searchCompletable(UserManagement.SearchParams searchParams) {
        searchParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C02111(searchParams, null), 3));
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public void update(UserManagement.UpdateParams updateParams, Function1 function1) {
        updateParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C02133(updateParams, function1, null), 2);
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public CompletableFuture<StytchResult<UpdateUserResponseData>> updateCompletable(UserManagement.UpdateParams updateParams) {
        updateParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C02141(updateParams, null), 3));
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.userManagement.UserManagementImpl$onChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class C02081 extends lc implements Function3 {
        public static final C02081 INSTANCE = new C02081();

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(UserData userData, Date date, jf3<? super StytchObjectInfo<UserData>> jf3Var) {
            if (userData != null) {
                return new StytchObjectInfo.Available(date, userData);
            }
            return StytchObjectInfo.Unavailable.INSTANCE;
        }
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public Object getUser(jf3<? super StytchResult<UserData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C02052(null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public Object deleteFactor(UserAuthenticationFactor userAuthenticationFactor, jf3<? super StytchResult<DeleteAuthenticationFactorData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(userAuthenticationFactor, this, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public Object search(UserManagement.SearchParams searchParams, jf3<? super StytchResult<UserSearchResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C02092(searchParams, null), jf3Var);
    }

    @Override // com.stytch.sdk.consumer.userManagement.UserManagement
    public Object update(UserManagement.UpdateParams updateParams, jf3<? super StytchResult<UpdateUserResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C02122(updateParams, null), jf3Var);
    }
}
