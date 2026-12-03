package defpackage;

import com.stytch.sdk.ui.b2b.data.B2BUIState;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b45 {
    private final ma5 initialStateSupplier;
    private u25 outputState;
    private final wo1 inputActions = a4f.a(0, null, null, 7);
    private final e90 activeFlowCounter = new e90();

    public b45(B2BUIState b2BUIState) {
        this.initialStateSupplier = new wi2(b2BUIState, 17);
    }

    public static <S, A> Object dispatch$suspendImpl(b45 b45Var, A a, jf3<? super iic> jf3Var) {
        if (b45Var.outputState == null) {
            oq3.j("No state machine specs are defined. Did you call spec { ... } in init {...}?\nExample usage:\n\nclass MyStateMachine : FlowReduxStateMachine<State, Action>(InitialState) {\n\n    init{\n        spec {\n            inState<FooState> {\n                on<BarAction> { ... }\n            }\n            ...\n        }\n    }\n}");
            return null;
        }
        if (b45Var.activeFlowCounter.a.get() > 0) {
            Object objD = b45Var.inputActions.d(jf3Var, a);
            return objD == zh3.a ? objD : iic.a;
        }
        ms4.j("Cannot dispatch action ", a, " because state Flow of this FlowReduxStateMachine is not collected yet. Start collecting the state Flow before dispatching any action.");
        return null;
    }

    public Object dispatch(Object obj, jf3<? super iic> jf3Var) {
        return dispatch$suspendImpl(this, obj, jf3Var);
    }

    public u25 getState() {
        u25 u25Var = this.outputState;
        if (u25Var == null) {
            oq3.j("No state machine specs are defined. Did you call spec { ... } in init {...}?\nExample usage:\n\nclass MyStateMachine : FlowReduxStateMachine<State, Action>(InitialState) {\n\n    init{\n        spec {\n            inState<FooState> {\n                on<BarAction> { ... }\n            }\n            ...\n        }\n    }\n}");
            return null;
        }
        if (u25Var != null) {
            return u25Var;
        }
        rg6.l("outputState");
        throw null;
    }

    public final void spec(Function1 function1) {
        function1.getClass();
        if (this.outputState != null) {
            oq3.j("State machine spec has already been set. It's only allowed to call spec {...} once.");
            return;
        }
        c45 c45Var = new c45();
        function1.invoke(c45Var);
        yo1 yo1VarI = ro0.i(this.inputActions);
        ma5 ma5Var = this.initialStateSupplier;
        ma5Var.getClass();
        ArrayList arrayList = c45Var.a;
        jf3 jf3Var = null;
        this.outputState = new r60(2, new f35(new g6(this, jf3Var, 18), new ap1(new ah1(ma5Var, arrayList, yo1VarI, jf3Var, 1), ym4.a, -2, d21.a, 0)), new b43(this, jf3Var, 1));
    }
}
