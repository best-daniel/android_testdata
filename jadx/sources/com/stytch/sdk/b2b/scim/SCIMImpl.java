package com.stytch.sdk.b2b.scim;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.B2BSCIMCreateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMDeleteConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMGetConnectionGroupsResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMGetConnectionResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateCancelResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateCompleteResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMRotateStartResponseData;
import com.stytch.sdk.b2b.network.models.B2BSCIMUpdateConnectionResponseData;
import com.stytch.sdk.b2b.network.models.SCIMGroupImplicitRoleAssignment;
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
import java.util.List;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SCIMImpl implements SCIM {
    public static final int $stable = 8;
    private final StytchB2BApi.SCIM api;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$createConnection$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$createConnection$2", f = "SCIMImpl.kt", l = {hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ SCIM.CreateConnectionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(SCIM.CreateConnectionParameters createConnectionParameters, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createConnectionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new AnonymousClass2(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMCreateConnectionResponseData>> jf3Var) {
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
            StytchB2BApi.SCIM scim = SCIMImpl.this.api;
            String displayName = this.$parameters.getDisplayName();
            String identityProvider = this.$parameters.getIdentityProvider();
            this.label = 1;
            Object objCreateConnection = scim.createConnection(displayName, identityProvider, this);
            zh3 zh3Var = zh3.a;
            return objCreateConnection == zh3Var ? zh3Var : objCreateConnection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$createConnection$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$createConnection$3", f = "SCIMImpl.kt", l = {38}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ SCIM.CreateConnectionParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ SCIMImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, SCIMImpl sCIMImpl, SCIM.CreateConnectionParameters createConnectionParameters, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sCIMImpl;
            this.$parameters = createConnectionParameters;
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
                SCIMImpl sCIMImpl = this.this$0;
                SCIM.CreateConnectionParameters createConnectionParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objCreateConnection = sCIMImpl.createConnection(createConnectionParameters, this);
                zh3 zh3Var = zh3.a;
                if (objCreateConnection == zh3Var) {
                    return zh3Var;
                }
                obj = objCreateConnection;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$createConnectionCompletable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$createConnectionCompletable$1", f = "SCIMImpl.kt", l = {47}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ SCIM.CreateConnectionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SCIM.CreateConnectionParameters createConnectionParameters, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$parameters = createConnectionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new AnonymousClass1(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMCreateConnectionResponseData>> jf3Var) {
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
            SCIMImpl sCIMImpl = SCIMImpl.this;
            SCIM.CreateConnectionParameters createConnectionParameters = this.$parameters;
            this.label = 1;
            Object objCreateConnection = sCIMImpl.createConnection(createConnectionParameters, this);
            zh3 zh3Var = zh3.a;
            return objCreateConnection == zh3Var ? zh3Var : objCreateConnection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$deleteConnection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$deleteConnection$2", f = "SCIMImpl.kt", l = {79}, m = "invokeSuspend")
    public static final class C00882 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00882(String str, jf3<? super C00882> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C00882(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMDeleteConnectionResponseData>> jf3Var) {
            return ((C00882) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SCIM scim = SCIMImpl.this.api;
            String str = this.$connectionId;
            this.label = 1;
            Object objDeleteConection = scim.deleteConection(str, this);
            zh3 zh3Var = zh3.a;
            return objDeleteConection == zh3Var ? zh3Var : objDeleteConection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$deleteConnection$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$deleteConnection$3", f = "SCIMImpl.kt", l = {87}, m = "invokeSuspend")
    public static final class C00893 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $connectionId;
        Object L$0;
        int label;
        final /* synthetic */ SCIMImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00893(Function1 function1, SCIMImpl sCIMImpl, String str, jf3<? super C00893> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sCIMImpl;
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C00893(this.$callback, this.this$0, this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00893) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SCIMImpl sCIMImpl = this.this$0;
                String str = this.$connectionId;
                this.L$0 = function2;
                this.label = 1;
                Object objDeleteConnection = sCIMImpl.deleteConnection(str, this);
                zh3 zh3Var = zh3.a;
                if (objDeleteConnection == zh3Var) {
                    return zh3Var;
                }
                obj = objDeleteConnection;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$deleteConnectionCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$deleteConnectionCompletable$1", f = "SCIMImpl.kt", l = {94}, m = "invokeSuspend")
    public static final class C00901 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00901(String str, jf3<? super C00901> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C00901(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMDeleteConnectionResponseData>> jf3Var) {
            return ((C00901) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SCIMImpl sCIMImpl = SCIMImpl.this;
            String str = this.$connectionId;
            this.label = 1;
            Object objDeleteConnection = sCIMImpl.deleteConnection(str, this);
            zh3 zh3Var = zh3.a;
            return objDeleteConnection == zh3Var ? zh3Var : objDeleteConnection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$getConnection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$getConnection$2", f = "SCIMImpl.kt", l = {99}, m = "invokeSuspend")
    public static final class C00912 extends utb implements bb5 {
        int label;

        public C00912(jf3<? super C00912> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C00912(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMGetConnectionResponseData>> jf3Var) {
            return ((C00912) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SCIM scim = SCIMImpl.this.api;
            this.label = 1;
            Object connection = scim.getConnection(this);
            zh3 zh3Var = zh3.a;
            return connection == zh3Var ? zh3Var : connection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$getConnection$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$getConnection$3", f = "SCIMImpl.kt", l = {104}, m = "invokeSuspend")
    public static final class C00923 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        Object L$0;
        int label;
        final /* synthetic */ SCIMImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00923(Function1 function1, SCIMImpl sCIMImpl, jf3<? super C00923> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sCIMImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C00923(this.$callback, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00923) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SCIMImpl sCIMImpl = this.this$0;
                this.L$0 = function2;
                this.label = 1;
                Object connection = sCIMImpl.getConnection(this);
                zh3 zh3Var = zh3.a;
                if (connection == zh3Var) {
                    return zh3Var;
                }
                obj = connection;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$getConnectionCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$getConnectionCompletable$1", f = "SCIMImpl.kt", l = {111}, m = "invokeSuspend")
    public static final class C00931 extends utb implements bb5 {
        int label;

        public C00931(jf3<? super C00931> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C00931(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMGetConnectionResponseData>> jf3Var) {
            return ((C00931) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SCIMImpl sCIMImpl = SCIMImpl.this;
            this.label = 1;
            Object connection = sCIMImpl.getConnection(this);
            zh3 zh3Var = zh3.a;
            return connection == zh3Var ? zh3Var : connection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$getConnectionGroups$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$getConnectionGroups$2", f = "SCIMImpl.kt", l = {118}, m = "invokeSuspend")
    public static final class C00942 extends utb implements bb5 {
        final /* synthetic */ SCIM.GetConnectionGroupsParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00942(SCIM.GetConnectionGroupsParameters getConnectionGroupsParameters, jf3<? super C00942> jf3Var) {
            super(2, jf3Var);
            this.$parameters = getConnectionGroupsParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C00942(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMGetConnectionGroupsResponseData>> jf3Var) {
            return ((C00942) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SCIM scim = SCIMImpl.this.api;
            Integer limit = this.$parameters.getLimit();
            String cursor = this.$parameters.getCursor();
            this.label = 1;
            Object connectionGroups = scim.getConnectionGroups(cursor, limit, this);
            zh3 zh3Var = zh3.a;
            return connectionGroups == zh3Var ? zh3Var : connectionGroups;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$getConnectionGroups$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$getConnectionGroups$3", f = "SCIMImpl.kt", l = {129}, m = "invokeSuspend")
    public static final class C00953 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ SCIM.GetConnectionGroupsParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ SCIMImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00953(Function1 function1, SCIMImpl sCIMImpl, SCIM.GetConnectionGroupsParameters getConnectionGroupsParameters, jf3<? super C00953> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sCIMImpl;
            this.$parameters = getConnectionGroupsParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C00953(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00953) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SCIMImpl sCIMImpl = this.this$0;
                SCIM.GetConnectionGroupsParameters getConnectionGroupsParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object connectionGroups = sCIMImpl.getConnectionGroups(getConnectionGroupsParameters, this);
                zh3 zh3Var = zh3.a;
                if (connectionGroups == zh3Var) {
                    return zh3Var;
                }
                obj = connectionGroups;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$getConnectionGroupsCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$getConnectionGroupsCompletable$1", f = "SCIMImpl.kt", l = {138}, m = "invokeSuspend")
    public static final class C00961 extends utb implements bb5 {
        final /* synthetic */ SCIM.GetConnectionGroupsParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00961(SCIM.GetConnectionGroupsParameters getConnectionGroupsParameters, jf3<? super C00961> jf3Var) {
            super(2, jf3Var);
            this.$parameters = getConnectionGroupsParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C00961(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMGetConnectionGroupsResponseData>> jf3Var) {
            return ((C00961) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SCIMImpl sCIMImpl = SCIMImpl.this;
            SCIM.GetConnectionGroupsParameters getConnectionGroupsParameters = this.$parameters;
            this.label = 1;
            Object connectionGroups = sCIMImpl.getConnectionGroups(getConnectionGroupsParameters, this);
            zh3 zh3Var = zh3.a;
            return connectionGroups == zh3Var ? zh3Var : connectionGroups;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateCancel$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateCancel$2", f = "SCIMImpl.kt", l = {183}, m = "invokeSuspend")
    public static final class C00972 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00972(String str, jf3<? super C00972> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C00972(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMRotateCancelResponseData>> jf3Var) {
            return ((C00972) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SCIM scim = SCIMImpl.this.api;
            String str = this.$connectionId;
            this.label = 1;
            Object objRotateCancel = scim.rotateCancel(str, this);
            zh3 zh3Var = zh3.a;
            return objRotateCancel == zh3Var ? zh3Var : objRotateCancel;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateCancel$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateCancel$3", f = "SCIMImpl.kt", l = {191}, m = "invokeSuspend")
    public static final class C00983 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $connectionId;
        Object L$0;
        int label;
        final /* synthetic */ SCIMImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00983(Function1 function1, SCIMImpl sCIMImpl, String str, jf3<? super C00983> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sCIMImpl;
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C00983(this.$callback, this.this$0, this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00983) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SCIMImpl sCIMImpl = this.this$0;
                String str = this.$connectionId;
                this.L$0 = function2;
                this.label = 1;
                Object objRotateCancel = sCIMImpl.rotateCancel(str, this);
                zh3 zh3Var = zh3.a;
                if (objRotateCancel == zh3Var) {
                    return zh3Var;
                }
                obj = objRotateCancel;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateCancelCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateCancelCompletable$1", f = "SCIMImpl.kt", l = {198}, m = "invokeSuspend")
    public static final class C00991 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00991(String str, jf3<? super C00991> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C00991(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMRotateCancelResponseData>> jf3Var) {
            return ((C00991) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SCIMImpl sCIMImpl = SCIMImpl.this;
            String str = this.$connectionId;
            this.label = 1;
            Object objRotateCancel = sCIMImpl.rotateCancel(str, this);
            zh3 zh3Var = zh3.a;
            return objRotateCancel == zh3Var ? zh3Var : objRotateCancel;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateComplete$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateComplete$2", f = "SCIMImpl.kt", l = {163}, m = "invokeSuspend")
    public static final class C01002 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01002(String str, jf3<? super C01002> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C01002(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMRotateCompleteResponseData>> jf3Var) {
            return ((C01002) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SCIM scim = SCIMImpl.this.api;
            String str = this.$connectionId;
            this.label = 1;
            Object objRotateComplete = scim.rotateComplete(str, this);
            zh3 zh3Var = zh3.a;
            return objRotateComplete == zh3Var ? zh3Var : objRotateComplete;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateComplete$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateComplete$3", f = "SCIMImpl.kt", l = {171}, m = "invokeSuspend")
    public static final class C01013 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $connectionId;
        Object L$0;
        int label;
        final /* synthetic */ SCIMImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01013(Function1 function1, SCIMImpl sCIMImpl, String str, jf3<? super C01013> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sCIMImpl;
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01013(this.$callback, this.this$0, this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01013) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SCIMImpl sCIMImpl = this.this$0;
                String str = this.$connectionId;
                this.L$0 = function2;
                this.label = 1;
                Object objRotateComplete = sCIMImpl.rotateComplete(str, this);
                zh3 zh3Var = zh3.a;
                if (objRotateComplete == zh3Var) {
                    return zh3Var;
                }
                obj = objRotateComplete;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateCompleteCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateCompleteCompletable$1", f = "SCIMImpl.kt", l = {178}, m = "invokeSuspend")
    public static final class C01021 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01021(String str, jf3<? super C01021> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C01021(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMRotateCompleteResponseData>> jf3Var) {
            return ((C01021) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SCIMImpl sCIMImpl = SCIMImpl.this;
            String str = this.$connectionId;
            this.label = 1;
            Object objRotateComplete = sCIMImpl.rotateComplete(str, this);
            zh3 zh3Var = zh3.a;
            return objRotateComplete == zh3Var ? zh3Var : objRotateComplete;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateStart$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateStart$2", f = "SCIMImpl.kt", l = {143}, m = "invokeSuspend")
    public static final class C01032 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01032(String str, jf3<? super C01032> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C01032(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMRotateStartResponseData>> jf3Var) {
            return ((C01032) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SCIM scim = SCIMImpl.this.api;
            String str = this.$connectionId;
            this.label = 1;
            Object objRotateStart = scim.rotateStart(str, this);
            zh3 zh3Var = zh3.a;
            return objRotateStart == zh3Var ? zh3Var : objRotateStart;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateStart$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateStart$3", f = "SCIMImpl.kt", l = {151}, m = "invokeSuspend")
    public static final class C01043 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $connectionId;
        Object L$0;
        int label;
        final /* synthetic */ SCIMImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01043(Function1 function1, SCIMImpl sCIMImpl, String str, jf3<? super C01043> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sCIMImpl;
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01043(this.$callback, this.this$0, this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01043) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SCIMImpl sCIMImpl = this.this$0;
                String str = this.$connectionId;
                this.L$0 = function2;
                this.label = 1;
                Object objRotateStart = sCIMImpl.rotateStart(str, this);
                zh3 zh3Var = zh3.a;
                if (objRotateStart == zh3Var) {
                    return zh3Var;
                }
                obj = objRotateStart;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$rotateStartCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$rotateStartCompletable$1", f = "SCIMImpl.kt", l = {158}, m = "invokeSuspend")
    public static final class C01051 extends utb implements bb5 {
        final /* synthetic */ String $connectionId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01051(String str, jf3<? super C01051> jf3Var) {
            super(2, jf3Var);
            this.$connectionId = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C01051(this.$connectionId, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMRotateStartResponseData>> jf3Var) {
            return ((C01051) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SCIMImpl sCIMImpl = SCIMImpl.this;
            String str = this.$connectionId;
            this.label = 1;
            Object objRotateStart = sCIMImpl.rotateStart(str, this);
            zh3 zh3Var = zh3.a;
            return objRotateStart == zh3Var ? zh3Var : objRotateStart;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$updateConnection$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$updateConnection$2", f = "SCIMImpl.kt", l = {52}, m = "invokeSuspend")
    public static final class C01062 extends utb implements bb5 {
        final /* synthetic */ SCIM.UpdateConnectionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01062(SCIM.UpdateConnectionParameters updateConnectionParameters, jf3<? super C01062> jf3Var) {
            super(2, jf3Var);
            this.$parameters = updateConnectionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C01062(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMUpdateConnectionResponseData>> jf3Var) {
            return ((C01062) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.SCIM scim = SCIMImpl.this.api;
            String connectionId = this.$parameters.getConnectionId();
            String displayName = this.$parameters.getDisplayName();
            String identityProvider = this.$parameters.getIdentityProvider();
            List<SCIMGroupImplicitRoleAssignment> scimGroupImplicitRoleAssignments = this.$parameters.getScimGroupImplicitRoleAssignments();
            this.label = 1;
            Object objUpdateConnection = scim.updateConnection(connectionId, displayName, identityProvider, scimGroupImplicitRoleAssignments, this);
            zh3 zh3Var = zh3.a;
            return objUpdateConnection == zh3Var ? zh3Var : objUpdateConnection;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$updateConnection$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$updateConnection$3", f = "SCIMImpl.kt", l = {65}, m = "invokeSuspend")
    public static final class C01073 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ SCIM.UpdateConnectionParameters $parameters;
        Object L$0;
        int label;
        final /* synthetic */ SCIMImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01073(Function1 function1, SCIMImpl sCIMImpl, SCIM.UpdateConnectionParameters updateConnectionParameters, jf3<? super C01073> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = sCIMImpl;
            this.$parameters = updateConnectionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01073(this.$callback, this.this$0, this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C01073) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                SCIMImpl sCIMImpl = this.this$0;
                SCIM.UpdateConnectionParameters updateConnectionParameters = this.$parameters;
                this.L$0 = function2;
                this.label = 1;
                Object objUpdateConnection = sCIMImpl.updateConnection(updateConnectionParameters, this);
                zh3 zh3Var = zh3.a;
                if (objUpdateConnection == zh3Var) {
                    return zh3Var;
                }
                obj = objUpdateConnection;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.scim.SCIMImpl$updateConnectionCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.scim.SCIMImpl$updateConnectionCompletable$1", f = "SCIMImpl.kt", l = {74}, m = "invokeSuspend")
    public static final class C01081 extends utb implements bb5 {
        final /* synthetic */ SCIM.UpdateConnectionParameters $parameters;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01081(SCIM.UpdateConnectionParameters updateConnectionParameters, jf3<? super C01081> jf3Var) {
            super(2, jf3Var);
            this.$parameters = updateConnectionParameters;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return SCIMImpl.this.new C01081(this.$parameters, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<B2BSCIMUpdateConnectionResponseData>> jf3Var) {
            return ((C01081) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            SCIMImpl sCIMImpl = SCIMImpl.this;
            SCIM.UpdateConnectionParameters updateConnectionParameters = this.$parameters;
            this.label = 1;
            Object objUpdateConnection = sCIMImpl.updateConnection(updateConnectionParameters, this);
            zh3 zh3Var = zh3.a;
            return objUpdateConnection == zh3Var ? zh3Var : objUpdateConnection;
        }
    }

    public SCIMImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, StytchB2BApi.SCIM scim) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        scim.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.api = scim;
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public void createConnection(SCIM.CreateConnectionParameters createConnectionParameters, Function1 function1) {
        createConnectionParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(function1, this, createConnectionParameters, null), 2);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public CompletableFuture<StytchResult<B2BSCIMCreateConnectionResponseData>> createConnectionCompletable(SCIM.CreateConnectionParameters createConnectionParameters) {
        createConnectionParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new AnonymousClass1(createConnectionParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public void deleteConnection(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00893(function1, this, str, null), 2);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public CompletableFuture<StytchResult<B2BSCIMDeleteConnectionResponseData>> deleteConnectionCompletable(String str) {
        str.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00901(str, null), 3));
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public void getConnection(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00923(function1, this, null), 2);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public CompletableFuture<StytchResult<B2BSCIMGetConnectionResponseData>> getConnectionCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C00931(null), 3));
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public void getConnectionGroups(SCIM.GetConnectionGroupsParameters getConnectionGroupsParameters, Function1 function1) {
        getConnectionGroupsParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00953(function1, this, getConnectionGroupsParameters, null), 2);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public CompletableFuture<StytchResult<B2BSCIMGetConnectionGroupsResponseData>> getConnectionGroupsCompletable(SCIM.GetConnectionGroupsParameters getConnectionGroupsParameters) {
        getConnectionGroupsParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00961(getConnectionGroupsParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public void rotateCancel(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00983(function1, this, str, null), 2);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public CompletableFuture<StytchResult<B2BSCIMRotateCancelResponseData>> rotateCancelCompletable(String str) {
        str.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00991(str, null), 3));
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public void rotateComplete(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01013(function1, this, str, null), 2);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public CompletableFuture<StytchResult<B2BSCIMRotateCompleteResponseData>> rotateCompleteCompletable(String str) {
        str.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01021(str, null), 3));
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public void rotateStart(String str, Function1 function1) {
        str.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01043(function1, this, str, null), 2);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public CompletableFuture<StytchResult<B2BSCIMRotateStartResponseData>> rotateStartCompletable(String str) {
        str.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01051(str, null), 3));
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public void updateConnection(SCIM.UpdateConnectionParameters updateConnectionParameters, Function1 function1) {
        updateConnectionParameters.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C01073(function1, this, updateConnectionParameters, null), 2);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public CompletableFuture<StytchResult<B2BSCIMUpdateConnectionResponseData>> updateConnectionCompletable(SCIM.UpdateConnectionParameters updateConnectionParameters) {
        updateConnectionParameters.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C01081(updateConnectionParameters, null), 3));
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public Object getConnection(jf3<? super StytchResult<B2BSCIMGetConnectionResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00912(null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public Object createConnection(SCIM.CreateConnectionParameters createConnectionParameters, jf3<? super StytchResult<B2BSCIMCreateConnectionResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(createConnectionParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public Object deleteConnection(String str, jf3<? super StytchResult<B2BSCIMDeleteConnectionResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00882(str, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public Object getConnectionGroups(SCIM.GetConnectionGroupsParameters getConnectionGroupsParameters, jf3<? super StytchResult<B2BSCIMGetConnectionGroupsResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00942(getConnectionGroupsParameters, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public Object rotateCancel(String str, jf3<? super StytchResult<B2BSCIMRotateCancelResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00972(str, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public Object rotateComplete(String str, jf3<? super StytchResult<B2BSCIMRotateCompleteResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01002(str, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public Object rotateStart(String str, jf3<? super StytchResult<B2BSCIMRotateStartResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01032(str, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.scim.SCIM
    public Object updateConnection(SCIM.UpdateConnectionParameters updateConnectionParameters, jf3<? super StytchResult<B2BSCIMUpdateConnectionResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C01062(updateConnectionParameters, null), jf3Var);
    }
}
