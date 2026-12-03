package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ccb extends mv6 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ v7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ccb(v7 v7Var, int i) {
        super(0);
        this.a = i;
        this.b = v7Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        v7 v7Var = this.b;
        switch (i) {
            case 0:
                return Boolean.valueOf(((SnapshotStateList) v7Var.b).size() > 1);
            case 1:
                return Boolean.valueOf(((SnapshotStateList) v7Var.b).isEmpty());
            case 2:
                return jv2.v0((SnapshotStateList) v7Var.b);
            case 3:
                return jv2.X((SnapshotStateList) v7Var.b);
            case 4:
                return ((c34) v7Var.e).getValue();
            default:
                return Integer.valueOf(((SnapshotStateList) v7Var.b).size());
        }
    }
}
