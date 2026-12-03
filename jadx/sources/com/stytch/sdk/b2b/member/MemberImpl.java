package com.stytch.sdk.b2b.member;

import com.stytch.sdk.b2b.network.StytchB2BApi;
import com.stytch.sdk.b2b.network.models.MemberData;
import com.stytch.sdk.b2b.network.models.MemberDeleteAuthenticationFactorData;
import com.stytch.sdk.b2b.network.models.MemberResponseData;
import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.b2b.network.models.UpdateMemberResponseData;
import com.stytch.sdk.b2b.sessions.B2BSessionStorage;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.common.StytchObjectInfo;
import com.stytch.sdk.common.StytchResult;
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
public final class MemberImpl implements Member {
    public static final int $stable = 8;
    private final StytchB2BApi.Member api;
    private final List<Function1> callbacks;
    private final StytchDispatchers dispatchers;
    private final xh3 externalScope;
    private final zkb onChange;
    private final B2BSessionStorage sessionStorage;

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$1", f = "MemberImpl.kt", l = {42}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        int label;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new AnonymousClass1(jf3Var);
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
                zkb onChange = MemberImpl.this.getOnChange();
                final MemberImpl memberImpl = MemberImpl.this;
                x25 x25Var = new x25() { // from class: com.stytch.sdk.b2b.member.MemberImpl.1.1
                    public final Object emit(StytchObjectInfo<MemberData> stytchObjectInfo, jf3<? super iic> jf3Var) {
                        Iterator<T> it = memberImpl.callbacks.iterator();
                        while (it.hasNext()) {
                            ((Function1) it.next()).invoke(stytchObjectInfo);
                        }
                        return iic.a;
                    }

                    @Override // defpackage.x25
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, jf3 jf3Var) {
                        return emit((StytchObjectInfo<MemberData>) obj2, (jf3<? super iic>) jf3Var);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$deleteFactor$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$deleteFactor$2", f = "MemberImpl.kt", l = {108, 109, 110}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ MemberAuthenticationFactor $factor;
        int label;
        final /* synthetic */ MemberImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MemberAuthenticationFactor memberAuthenticationFactor, MemberImpl memberImpl, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$factor = memberAuthenticationFactor;
            this.this$0 = memberImpl;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass2(this.$factor, this.this$0, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberDeleteAuthenticationFactorData>> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
        
            if (r7 == r5) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
        
            if (r7 == r5) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
        
            if (r7 == r5) goto L28;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                int r0 = r6.label
                r1 = 0
                r2 = 3
                r3 = 2
                r4 = 1
                if (r0 == 0) goto L20
                if (r0 == r4) goto L1c
                if (r0 == r3) goto L18
                if (r0 != r2) goto L12
                defpackage.mwc.g(r7)
                goto L6e
            L12:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r6)
                return r1
            L18:
                defpackage.mwc.g(r7)
                goto L50
            L1c:
                defpackage.mwc.g(r7)
                goto L3a
            L20:
                defpackage.mwc.g(r7)
                com.stytch.sdk.b2b.member.MemberAuthenticationFactor r7 = r6.$factor
                boolean r0 = r7 instanceof com.stytch.sdk.b2b.member.MemberAuthenticationFactor.MfaPhoneNumber
                zh3 r5 = defpackage.zh3.a
                if (r0 == 0) goto L3d
                com.stytch.sdk.b2b.member.MemberImpl r7 = r6.this$0
                com.stytch.sdk.b2b.network.StytchB2BApi$Member r7 = com.stytch.sdk.b2b.member.MemberImpl.access$getApi$p(r7)
                r6.label = r4
                java.lang.Object r7 = r7.deleteMFAPhoneNumber(r6)
                if (r7 != r5) goto L3a
                goto L6d
            L3a:
                com.stytch.sdk.common.StytchResult r7 = (com.stytch.sdk.common.StytchResult) r7
                goto L70
            L3d:
                boolean r0 = r7 instanceof com.stytch.sdk.b2b.member.MemberAuthenticationFactor.MfaTOTP
                if (r0 == 0) goto L53
                com.stytch.sdk.b2b.member.MemberImpl r7 = r6.this$0
                com.stytch.sdk.b2b.network.StytchB2BApi$Member r7 = com.stytch.sdk.b2b.member.MemberImpl.access$getApi$p(r7)
                r6.label = r3
                java.lang.Object r7 = r7.deleteMFATOTP(r6)
                if (r7 != r5) goto L50
                goto L6d
            L50:
                com.stytch.sdk.common.StytchResult r7 = (com.stytch.sdk.common.StytchResult) r7
                goto L70
            L53:
                boolean r7 = r7 instanceof com.stytch.sdk.b2b.member.MemberAuthenticationFactor.Password
                if (r7 == 0) goto L8b
                com.stytch.sdk.b2b.member.MemberImpl r7 = r6.this$0
                com.stytch.sdk.b2b.network.StytchB2BApi$Member r7 = com.stytch.sdk.b2b.member.MemberImpl.access$getApi$p(r7)
                com.stytch.sdk.b2b.member.MemberAuthenticationFactor r0 = r6.$factor
                com.stytch.sdk.b2b.member.MemberAuthenticationFactor$Password r0 = (com.stytch.sdk.b2b.member.MemberAuthenticationFactor.Password) r0
                java.lang.String r0 = r0.getId()
                r6.label = r2
                java.lang.Object r7 = r7.deletePassword(r0, r6)
                if (r7 != r5) goto L6e
            L6d:
                return r5
            L6e:
                com.stytch.sdk.common.StytchResult r7 = (com.stytch.sdk.common.StytchResult) r7
            L70:
                com.stytch.sdk.b2b.member.MemberImpl r6 = r6.this$0
                boolean r0 = r7 instanceof com.stytch.sdk.common.StytchResult.Success
                if (r0 == 0) goto L8a
                com.stytch.sdk.b2b.sessions.B2BSessionStorage r6 = com.stytch.sdk.b2b.member.MemberImpl.access$getSessionStorage$p(r6)
                r0 = r7
                com.stytch.sdk.common.StytchResult$Success r0 = (com.stytch.sdk.common.StytchResult.Success) r0
                java.lang.Object r0 = r0.getValue()
                com.stytch.sdk.b2b.network.models.MemberDeleteAuthenticationFactorData r0 = (com.stytch.sdk.b2b.network.models.MemberDeleteAuthenticationFactorData) r0
                com.stytch.sdk.b2b.network.models.MemberData r0 = r0.getMember()
                r6.setMember$sdk_release(r0)
            L8a:
                return r7
            L8b:
                defpackage.x21.d()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.b2b.member.MemberImpl.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$deleteFactor$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$deleteFactor$3", f = "MemberImpl.kt", l = {123}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ MemberAuthenticationFactor $factor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(MemberAuthenticationFactor memberAuthenticationFactor, Function1 function1, jf3<? super AnonymousClass3> jf3Var) {
            super(2, jf3Var);
            this.$factor = memberAuthenticationFactor;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new AnonymousClass3(this.$factor, this.$callback, jf3Var);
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
                MemberImpl memberImpl = MemberImpl.this;
                MemberAuthenticationFactor memberAuthenticationFactor = this.$factor;
                this.label = 1;
                obj = memberImpl.deleteFactor(memberAuthenticationFactor, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$deleteFactorCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$deleteFactorCompletable$1", f = "MemberImpl.kt", l = {133}, m = "invokeSuspend")
    public static final class C00461 extends utb implements bb5 {
        final /* synthetic */ MemberAuthenticationFactor $factor;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00461(MemberAuthenticationFactor memberAuthenticationFactor, jf3<? super C00461> jf3Var) {
            super(2, jf3Var);
            this.$factor = memberAuthenticationFactor;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new C00461(this.$factor, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberDeleteAuthenticationFactorData>> jf3Var) {
            return ((C00461) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            MemberImpl memberImpl = MemberImpl.this;
            MemberAuthenticationFactor memberAuthenticationFactor = this.$factor;
            this.label = 1;
            Object objDeleteFactor = memberImpl.deleteFactor(memberAuthenticationFactor, this);
            zh3 zh3Var = zh3.a;
            return objDeleteFactor == zh3Var ? zh3Var : objDeleteFactor;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$get$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$get$2", f = "MemberImpl.kt", l = {56}, m = "invokeSuspend")
    public static final class C00472 extends utb implements bb5 {
        int label;

        public C00472(jf3<? super C00472> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new C00472(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberResponseData>> jf3Var) {
            return ((C00472) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                StytchB2BApi.Member member = MemberImpl.this.api;
                this.label = 1;
                obj = member.getMember(this);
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
            MemberImpl memberImpl = MemberImpl.this;
            StytchResult stytchResult = (StytchResult) obj;
            if (stytchResult instanceof StytchResult.Success) {
                memberImpl.sessionStorage.setMember$sdk_release(((MemberResponseData) ((StytchResult.Success) stytchResult).getValue()).getMember());
            }
            return obj;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$get$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$get$3", f = "MemberImpl.kt", l = {65}, m = "invokeSuspend")
    public static final class C00483 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00483(Function1 function1, jf3<? super C00483> jf3Var) {
            super(2, jf3Var);
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new C00483(this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00483) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                MemberImpl memberImpl = MemberImpl.this;
                this.label = 1;
                obj = memberImpl.get(this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$getCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$getCompletable$1", f = "MemberImpl.kt", l = {73}, m = "invokeSuspend")
    public static final class C00491 extends utb implements bb5 {
        int label;

        public C00491(jf3<? super C00491> jf3Var) {
            super(2, jf3Var);
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new C00491(jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<MemberResponseData>> jf3Var) {
            return ((C00491) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            MemberImpl memberImpl = MemberImpl.this;
            this.label = 1;
            Object obj2 = memberImpl.get(this);
            zh3 zh3Var = zh3.a;
            return obj2 == zh3Var ? zh3Var : obj2;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$update$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$update$2", f = "MemberImpl.kt", l = {80}, m = "invokeSuspend")
    public static final class C00512 extends utb implements bb5 {
        final /* synthetic */ Member.UpdateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00512(Member.UpdateParams updateParams, jf3<? super C00512> jf3Var) {
            super(2, jf3Var);
            this.$params = updateParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new C00512(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<UpdateMemberResponseData>> jf3Var) {
            return ((C00512) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            StytchB2BApi.Member member = MemberImpl.this.api;
            String name = this.$params.getName();
            Map<String, Object> untrustedMetadata = this.$params.getUntrustedMetadata();
            Boolean mfaEnrolled = this.$params.getMfaEnrolled();
            String mfaPhoneNumber = this.$params.getMfaPhoneNumber();
            MfaMethod defaultMfaMethod = this.$params.getDefaultMfaMethod();
            this.label = 1;
            Object objUpdateMember = member.updateMember(name, untrustedMetadata, mfaEnrolled, mfaPhoneNumber, defaultMfaMethod, this);
            zh3 zh3Var = zh3.a;
            return objUpdateMember == zh3Var ? zh3Var : objUpdateMember;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$update$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$update$3", f = "MemberImpl.kt", l = {94}, m = "invokeSuspend")
    public static final class C00523 extends utb implements bb5 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ Member.UpdateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00523(Member.UpdateParams updateParams, Function1 function1, jf3<? super C00523> jf3Var) {
            super(2, jf3Var);
            this.$params = updateParams;
            this.$callback = function1;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new C00523(this.$params, this.$callback, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C00523) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                MemberImpl memberImpl = MemberImpl.this;
                Member.UpdateParams updateParams = this.$params;
                this.label = 1;
                obj = memberImpl.update(updateParams, this);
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

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$updateCompletable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.b2b.member.MemberImpl$updateCompletable$1", f = "MemberImpl.kt", l = {102}, m = "invokeSuspend")
    public static final class C00531 extends utb implements bb5 {
        final /* synthetic */ Member.UpdateParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00531(Member.UpdateParams updateParams, jf3<? super C00531> jf3Var) {
            super(2, jf3Var);
            this.$params = updateParams;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MemberImpl.this.new C00531(this.$params, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super StytchResult<UpdateMemberResponseData>> jf3Var) {
            return ((C00531) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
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
            MemberImpl memberImpl = MemberImpl.this;
            Member.UpdateParams updateParams = this.$params;
            this.label = 1;
            Object objUpdate = memberImpl.update(updateParams, this);
            zh3 zh3Var = zh3.a;
            return objUpdate == zh3Var ? zh3Var : objUpdate;
        }
    }

    public MemberImpl(xh3 xh3Var, StytchDispatchers stytchDispatchers, B2BSessionStorage b2BSessionStorage, StytchB2BApi.Member member) {
        xh3Var.getClass();
        stytchDispatchers.getClass();
        b2BSessionStorage.getClass();
        member.getClass();
        this.externalScope = xh3Var;
        this.dispatchers = stytchDispatchers;
        this.sessionStorage = b2BSessionStorage;
        this.api = member;
        this.callbacks = new ArrayList();
        this.onChange = qj1.h(new p93(b2BSessionStorage.getMemberFlow(), b2BSessionStorage.getLastValidatedAtFlow(), C00501.INSTANCE, 1), xh3Var, new qkb(Long.MAX_VALUE), StytchObjectInfo.Loading.INSTANCE);
        wye.e(xh3Var, null, null, new AnonymousClass1(null), 3);
    }

    private static final /* synthetic */ Object onChange$stytchObjectMapper(MemberData memberData, Date date, jf3<? super StytchObjectInfo<MemberData>> jf3Var) {
        return memberData != null ? new StytchObjectInfo.Available(date, memberData) : StytchObjectInfo.Unavailable.INSTANCE;
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public void deleteFactor(MemberAuthenticationFactor memberAuthenticationFactor, Function1 function1) {
        memberAuthenticationFactor.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new AnonymousClass3(memberAuthenticationFactor, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public CompletableFuture<StytchResult<MemberDeleteAuthenticationFactorData>> deleteFactorCompletable(MemberAuthenticationFactor memberAuthenticationFactor) {
        memberAuthenticationFactor.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00461(memberAuthenticationFactor, null), 3));
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public void get(Function1 function1) {
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00483(function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public CompletableFuture<StytchResult<MemberResponseData>> getCompletable() {
        return x09.a(wye.a(this.externalScope, null, null, new C00491(null), 3));
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public zkb getOnChange() {
        return this.onChange;
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public MemberData getSync() {
        return this.sessionStorage.getMember();
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public void onChange(Function1 function1) {
        function1.getClass();
        this.callbacks.add(function1);
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public void update(Member.UpdateParams updateParams, Function1 function1) {
        updateParams.getClass();
        function1.getClass();
        wye.e(this.externalScope, this.dispatchers.getUi(), null, new C00523(updateParams, function1, null), 2);
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public CompletableFuture<StytchResult<UpdateMemberResponseData>> updateCompletable(Member.UpdateParams updateParams) {
        updateParams.getClass();
        return x09.a(wye.a(this.externalScope, null, null, new C00531(updateParams, null), 3));
    }

    /* JADX INFO: renamed from: com.stytch.sdk.b2b.member.MemberImpl$onChange$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class C00501 extends lc implements Function3 {
        public static final C00501 INSTANCE = new C00501();

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(MemberData memberData, Date date, jf3<? super StytchObjectInfo<MemberData>> jf3Var) {
            if (memberData != null) {
                return new StytchObjectInfo.Available(date, memberData);
            }
            return StytchObjectInfo.Unavailable.INSTANCE;
        }
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public Object get(jf3<? super StytchResult<MemberResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00472(null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public Object deleteFactor(MemberAuthenticationFactor memberAuthenticationFactor, jf3<? super StytchResult<MemberDeleteAuthenticationFactorData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new AnonymousClass2(memberAuthenticationFactor, this, null), jf3Var);
    }

    @Override // com.stytch.sdk.b2b.member.Member
    public Object update(Member.UpdateParams updateParams, jf3<? super StytchResult<UpdateMemberResponseData>> jf3Var) {
        return wye.g(this.dispatchers.getIo(), new C00512(updateParams, null), jf3Var);
    }
}
