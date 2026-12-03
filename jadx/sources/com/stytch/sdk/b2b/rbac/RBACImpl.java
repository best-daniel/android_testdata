package com.stytch.sdk.b2b.rbac;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.B2BSessionData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.ConfigurationManager;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.network.models.RBACPolicy;
import defpackage.bb5;
import defpackage.bn4;
import defpackage.cn4;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.x09;
import defpackage.xh3;
import defpackage.zh3;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class RBACImpl implements RBAC {
    public static final int $stable = 8;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.rbac.RBACImpl$allPermissions$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.rbac.RBACImpl", f = "RBACImpl.kt", l = {57}, m = "allPermissions")
    public static final class AnonymousClass1 extends kf3 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RBACImpl.this.allPermissions(this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.rbac.RBACImpl$allPermissions$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.rbac.RBACImpl$allPermissions$2", f = "RBACImpl.kt", l = {65}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        Object L$0;
        int label;
        final /* synthetic */ RBACImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, RBACImpl rBACImpl, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = rBACImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass2(this.$callback, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                RBACImpl rBACImpl = this.this$0;
                this.L$0 = function2;
                this.label = 1;
                Object objAllPermissions = rBACImpl.allPermissions(this);
                zh3 zh3Var = zh3.a;
                if (objAllPermissions == zh3Var) {
                    return zh3Var;
                }
                obj = objAllPermissions;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.rbac.RBACImpl$allPermissionsCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.rbac.RBACImpl$allPermissionsCompletable$1", f = "RBACImpl.kt", l = {72}, m = "invokeSuspend")
    public static final class C00781 extends utb implements bb5 {
        int label;

        public C00781(jf3<? super C00781> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return RBACImpl.this.new C00781(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super Map<String, ? extends Map<String, Boolean>>> jf3Var) {
            return ((C00781) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            RBACImpl rBACImpl = RBACImpl.this;
            this.label = 1;
            Object objAllPermissions = rBACImpl.allPermissions(this);
            zh3 zh3Var = zh3.a;
            return objAllPermissions == zh3Var ? zh3Var : objAllPermissions;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.rbac.RBACImpl$isAuthorized$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.rbac.RBACImpl", f = "RBACImpl.kt", l = {33}, m = "isAuthorized")
    public static final class C00791 extends kf3 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C00791(jf3<? super C00791> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RBACImpl.this.isAuthorized((String) null, (String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.rbac.RBACImpl$isAuthorized$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.rbac.RBACImpl$isAuthorized$2", f = "RBACImpl.kt", l = {43}, m = "invokeSuspend")
    public static final class C00802 extends utb implements bb5 {
        final /* synthetic */ String $action;
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $resourceId;
        Object L$0;
        int label;
        final /* synthetic */ RBACImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00802(Function1 function1, RBACImpl rBACImpl, String str, String str2, jf3<? super C00802> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
            this.this$0 = rBACImpl;
            this.$resourceId = str;
            this.$action = str2;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C00802(this.$callback, this.this$0, this.$resourceId, this.$action, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00802) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            Function1 function1;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                Function1 function2 = this.$callback;
                RBACImpl rBACImpl = this.this$0;
                String str = this.$resourceId;
                String str2 = this.$action;
                this.L$0 = function2;
                this.label = 1;
                Object objIsAuthorized = rBACImpl.isAuthorized(str, str2, this);
                zh3 zh3Var = zh3.a;
                if (objIsAuthorized == zh3Var) {
                    return zh3Var;
                }
                obj = objIsAuthorized;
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.rbac.RBACImpl$isAuthorizedCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.rbac.RBACImpl$isAuthorizedCompletable$1", f = "RBACImpl.kt", l = {53}, m = "invokeSuspend")
    public static final class C00811 extends utb implements bb5 {
        final /* synthetic */ String $action;
        final /* synthetic */ String $resourceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00811(String str, String str2, jf3<? super C00811> jf3Var) {
            super(2, jf3Var);
            this.$resourceId = str;
            this.$action = str2;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return RBACImpl.this.new C00811(this.$resourceId, this.$action, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super Boolean> jf3Var) {
            return ((C00811) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            RBACImpl rBACImpl = RBACImpl.this;
            String str = this.$resourceId;
            String str2 = this.$action;
            this.label = 1;
            Object objIsAuthorized = rBACImpl.isAuthorized(str, str2, this);
            zh3 zh3Var = zh3.a;
            return objIsAuthorized == zh3Var ? zh3Var : objIsAuthorized;
        }
    }

    public RBACImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
    }

    private final List<String> getRoleIds() {
        List<String> roles;
        B2BSessionData memberSession = this.sessionStorage.getMemberSession();
        return (memberSession == null || (roles = memberSession.getRoles()) == null) ? bn4.a : roles;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.b2b.rbac.RBAC
    public Object allPermissions(jf3<? super Map<String, ? extends Map<String, Boolean>>> jf3Var) {
        AnonymousClass1 anonymousClass1;
        Map<String, Map<String, Boolean>> mapAllPermissionsForCaller;
        if (jf3Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) jf3Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(jf3Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(jf3Var);
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            mwc.g(obj);
            ConfigurationManager configurationManager$sdk_release = StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release();
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            Object objRefreshBootstrapData = configurationManager$sdk_release.refreshBootstrapData(anonymousClass1);
            zh3 zh3Var = zh3.a;
            if (objRefreshBootstrapData == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (RBACImpl) anonymousClass1.L$0;
            mwc.g(obj);
        }
        RBACPolicy rbacPolicy = StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getRbacPolicy();
        return (rbacPolicy == null || (mapAllPermissionsForCaller = rbacPolicy.allPermissionsForCaller(this.getRoleIds())) == null) ? cn4.a : mapAllPermissionsForCaller;
    }

    @Override // com.stytch.sdk.b2b.rbac.RBAC
    public CompletableFuture<Map<String, Map<String, Boolean>>> allPermissionsCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C00781(null), 3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.b2b.rbac.RBAC
    public Object isAuthorized(String str, String str2, jf3<? super Boolean> jf3Var) {
        C00791 c00791;
        if (jf3Var instanceof C00791) {
            c00791 = (C00791) jf3Var;
            int i = c00791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00791.label = i - Integer.MIN_VALUE;
            } else {
                c00791 = new C00791(jf3Var);
            }
        } else {
            c00791 = new C00791(jf3Var);
        }
        Object obj = c00791.result;
        int i2 = c00791.label;
        if (i2 == 0) {
            mwc.g(obj);
            ConfigurationManager configurationManager$sdk_release = StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release();
            c00791.L$0 = this;
            c00791.L$1 = str;
            c00791.L$2 = str2;
            c00791.label = 1;
            Object objRefreshBootstrapData = configurationManager$sdk_release.refreshBootstrapData(c00791);
            zh3 zh3Var = zh3.a;
            if (objRefreshBootstrapData == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = (String) c00791.L$2;
            str = (String) c00791.L$1;
            this = (RBACImpl) c00791.L$0;
            mwc.g(obj);
        }
        return Boolean.valueOf(this.isAuthorizedSync(str, str2));
    }

    @Override // com.stytch.sdk.b2b.rbac.RBAC
    public CompletableFuture<Boolean> isAuthorizedCompletable(String str, String str2) {
        str.getClass();
        str2.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00811(str, str2, null), 3));
    }

    @Override // com.stytch.sdk.b2b.rbac.RBAC
    public boolean isAuthorizedSync(String str, String str2) {
        str.getClass();
        str2.getClass();
        RBACPolicy rbacPolicy = StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getBootstrapData$sdk_release().getRbacPolicy();
        if (rbacPolicy != null) {
            return rbacPolicy.callerIsAuthorized(getRoleIds(), str, str2);
        }
        return false;
    }

    @Override // com.stytch.sdk.b2b.rbac.RBAC
    public void isAuthorized(String str, String str2, Function1 function1) {
        str.getClass();
        str2.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00802(function1, this, str, str2, null), 2);
    }

    @Override // com.stytch.sdk.b2b.rbac.RBAC
    public void allPermissions(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass2(function1, this, null), 2);
    }
}
