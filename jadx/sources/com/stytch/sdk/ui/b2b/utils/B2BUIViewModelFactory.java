package com.stytch.sdk.ui.b2b.utils;

import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import defpackage.bb5;
import defpackage.etc;
import defpackage.jtc;
import defpackage.zkb;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BUIViewModelFactory extends jtc {
    public static final int $stable = 8;
    private final bb5 dispatchAction;
    private final Class<bb5> dispatchType;
    private final StytchB2BProductConfig productConfig;
    private final Class<StytchB2BProductConfig> productConfigType;
    private final zkb state;
    private final Class<zkb> stateFlowType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2BUIViewModelFactory(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(null);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.dispatchAction = bb5Var;
        this.productConfig = stytchB2BProductConfig;
        this.stateFlowType = zkb.class;
        this.dispatchType = bb5.class;
        this.productConfigType = StytchB2BProductConfig.class;
    }

    @Override // defpackage.jtc, defpackage.mtc, defpackage.ktc
    public <T extends etc> T create(Class<T> cls) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        cls.getClass();
        try {
            T tNewInstance = cls.getConstructor(this.stateFlowType, this.dispatchType, this.productConfigType).newInstance(this.state, this.dispatchAction, this.productConfig);
            tNewInstance.getClass();
            return tNewInstance;
        } catch (NoSuchMethodException unused) {
            T tNewInstance2 = cls.getConstructor(this.stateFlowType, this.dispatchType).newInstance(this.state, this.dispatchAction);
            tNewInstance2.getClass();
            return tNewInstance2;
        }
    }
}
