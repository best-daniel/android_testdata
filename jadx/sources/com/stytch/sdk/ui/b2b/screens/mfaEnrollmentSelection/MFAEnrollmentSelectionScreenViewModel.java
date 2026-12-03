package com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection;

import com.stytch.sdk.b2b.network.models.MfaMethod;
import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.MFAPrimaryInfoState;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.domain.MFAReducersKt;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import defpackage.anf;
import defpackage.bb5;
import defpackage.bn4;
import defpackage.clb;
import defpackage.jv2;
import defpackage.qj1;
import defpackage.x21;
import defpackage.z68;
import defpackage.zkb;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MFAEnrollmentSelectionScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final z68 _sortedMfaMethods;
    private final zkb sortedMfaMethods;
    private final zkb state;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MfaMethod.values().length];
            try {
                iArr[MfaMethod.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MfaMethod.TOTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MfaMethod.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFAEnrollmentSelectionScreenViewModel(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        List<MfaMethod> organizationMfaOptionsSupported;
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        List<MfaMethod> list = bn4.a;
        clb clbVarA = anf.a(list);
        this._sortedMfaMethods = clbVarA;
        this.sortedMfaMethods = qj1.c(clbVarA);
        List<MfaMethod> mfaProductInclude = stytchB2BProductConfig.getMfaProductInclude();
        Set<MfaMethod> setA0 = jv2.A0(stytchB2BProductConfig.getMfaProductOrder());
        Set<MfaMethod> all_mfa_methods = setA0.isEmpty() ? MFAReducersKt.getALL_MFA_METHODS() : setA0;
        MFAPrimaryInfoState mfaPrimaryInfoState = ((B2BUIState) zkbVar.getValue()).getMfaPrimaryInfoState();
        if (mfaPrimaryInfoState != null && (organizationMfaOptionsSupported = mfaPrimaryInfoState.getOrganizationMfaOptionsSupported()) != null) {
            list = organizationMfaOptionsSupported;
        }
        clbVarA.setValue(sortMfaMethodsIntoCorrectOrder(MFAReducersKt.getEnabledMethods(list, mfaProductInclude), all_mfa_methods));
    }

    private final List<MfaMethod> sortMfaMethodsIntoCorrectOrder(Set<? extends MfaMethod> set, Set<? extends MfaMethod> set2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MfaMethod mfaMethod : set2) {
            if (set.contains(mfaMethod)) {
                linkedHashSet.add(mfaMethod);
            }
        }
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            linkedHashSet.add((MfaMethod) it.next());
        }
        return jv2.v0(linkedHashSet);
    }

    public final zkb getSortedMfaMethods() {
        return this.sortedMfaMethods;
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void selectMfaMethod(MfaMethod mfaMethod) {
        mfaMethod.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[mfaMethod.ordinal()];
        if (i == 1) {
            dispatch$sdk_release(new SetNextRoute(Routes.SMSOTPEnrollment.INSTANCE));
        } else if (i == 2) {
            dispatch$sdk_release(new SetNextRoute(Routes.TOTPEnrollment.INSTANCE));
        } else {
            if (i == 3) {
                return;
            }
            x21.d();
        }
    }
}
