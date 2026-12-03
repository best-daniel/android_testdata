package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ia2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ tb2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ uo2 d;

    public /* synthetic */ ia2(tb2 tb2Var, String str, uo2 uo2Var, int i) {
        this.a = i;
        this.b = tb2Var;
        this.c = str;
        this.d = uo2Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        uo2 uo2Var = this.d;
        String str = this.c;
        tb2 tb2Var = this.b;
        ybc ybcVar = (ybc) obj;
        switch (i) {
            case 0:
                ybcVar.getClass();
                tb2Var.I(ybcVar, str, uo2Var);
                break;
            default:
                ybcVar.getClass();
                tb2Var.A(ybcVar, str, uo2Var, false);
                ybcVar.a("rooms", str, "UPDATE rooms SET read_seq = min(read_seq, cursor_seq), read_acked_seq = min(read_acked_seq, cursor_seq),\n    last_seq = cursor_seq\nWHERE room_id = ?", str);
                ybcVar.a("messages", str, "UPDATE messages SET send_after_seq = min(send_after_seq, (SELECT cursor_seq FROM rooms WHERE room_id = ?))\nWHERE room_id = ? AND seq IS NULL", str, str);
                ybcVar.a("pushed_messages", str, "DELETE FROM pushed_messages WHERE room_id = ? AND seq > (SELECT cursor_seq FROM rooms WHERE room_id = ?)", str, str);
                tb2Var.y(ybcVar, str);
                break;
        }
        return iicVar;
    }
}
