package com.stytch.sdk.ui.b2b.components;

import defpackage.bb5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.y58;
import defpackage.y68;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.components.ResendableOTPKt$ResendableOTP$1$1", f = "ResendableOTP.kt", l = {}, m = "invokeSuspend")
public final class ResendableOTPKt$ResendableOTP$1$1 extends utb implements bb5 {
    final /* synthetic */ xh3 $coroutineScope;
    final /* synthetic */ y58 $countdownSeconds$delegate;
    final /* synthetic */ y68 $expirationTimeFormatted$delegate;
    int label;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2b.components.ResendableOTPKt$ResendableOTP$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2b.components.ResendableOTPKt$ResendableOTP$1$1$1", f = "ResendableOTP.kt", l = {58}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ y58 $countdownSeconds$delegate;
        final /* synthetic */ y68 $expirationTimeFormatted$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(y58 y58Var, y68 y68Var, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$countdownSeconds$delegate = y58Var;
            this.$expirationTimeFormatted$delegate = y68Var;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass1(this.$countdownSeconds$delegate, this.$expirationTimeFormatted$delegate, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0021  */
        /* JADX WARN: Code duplicated, block: B:13:0x002d A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002b -> B:14:0x002e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.rp0
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                int r0 = r6.label
                r1 = 1
                if (r0 == 0) goto L12
                if (r0 != r1) goto Lb
                defpackage.mwc.g(r7)
                goto L2e
            Lb:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r6)
                r6 = 0
                return r6
            L12:
                defpackage.mwc.g(r7)
            L15:
                y58 r7 = r6.$countdownSeconds$delegate
                long r2 = com.stytch.sdk.ui.b2b.components.ResendableOTPKt.access$ResendableOTP$lambda$4(r7)
                r4 = 0
                int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r7 <= 0) goto L4a
                r6.label = r1
                r2 = 1000(0x3e8, double:4.94E-321)
                java.lang.Object r7 = defpackage.zmf.d(r2, r6)
                zh3 r0 = defpackage.zh3.a
                if (r7 != r0) goto L2e
                return r0
            L2e:
                y58 r7 = r6.$countdownSeconds$delegate
                long r2 = com.stytch.sdk.ui.b2b.components.ResendableOTPKt.access$ResendableOTP$lambda$4(r7)
                r4 = 1
                long r2 = r2 - r4
                com.stytch.sdk.ui.b2b.components.ResendableOTPKt.access$ResendableOTP$lambda$5(r7, r2)
                y68 r7 = r6.$expirationTimeFormatted$delegate
                y58 r0 = r6.$countdownSeconds$delegate
                long r2 = com.stytch.sdk.ui.b2b.components.ResendableOTPKt.access$ResendableOTP$lambda$4(r0)
                java.lang.String r0 = android.text.format.DateUtils.formatElapsedTime(r2)
                com.stytch.sdk.ui.b2b.components.ResendableOTPKt.access$ResendableOTP$lambda$8(r7, r0)
                goto L15
            L4a:
                iic r6 = defpackage.iic.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2b.components.ResendableOTPKt$ResendableOTP$1$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResendableOTPKt$ResendableOTP$1$1(xh3 xh3Var, y58 y58Var, y68 y68Var, jf3<? super ResendableOTPKt$ResendableOTP$1$1> jf3Var) {
        super(2, jf3Var);
        this.$coroutineScope = xh3Var;
        this.$countdownSeconds$delegate = y58Var;
        this.$expirationTimeFormatted$delegate = y68Var;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new ResendableOTPKt$ResendableOTP$1$1(this.$coroutineScope, this.$countdownSeconds$delegate, this.$expirationTimeFormatted$delegate, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((ResendableOTPKt$ResendableOTP$1$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        wye.e(this.$coroutineScope, null, null, new AnonymousClass1(this.$countdownSeconds$delegate, this.$expirationTimeFormatted$delegate, null), 3);
        return iic.a;
    }
}
