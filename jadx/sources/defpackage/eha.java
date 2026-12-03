package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public enum eha implements zqc {
    H360_FPS3(new mpc(640, 360, 3, true), new vpc(200000, 3)),
    /* JADX INFO: Fake field, exist only in values array */
    H360_FPS15(new mpc(640, 360, 15, true), new vpc(400000, 15)),
    H720_FPS5(new mpc(1280, 720, 5, true), new vpc(800000, 5)),
    H720_FPS15(new mpc(1280, 720, 15, true), new vpc(1500000, 15)),
    /* JADX INFO: Fake field, exist only in values array */
    H720_FPS30(new mpc(1280, 720, 30, true), new vpc(2000000, 30)),
    H1080_FPS15(new mpc(1920, 1080, 15, true), new vpc(2500000, 15)),
    H1080_FPS30(new mpc(1920, 1080, 30, true), new vpc(5000000, 30)),
    ORIGINAL(new mpc(0, 0, 30, false), new vpc(7000000, 30));

    public final mpc a;
    public final vpc b;

    eha(mpc mpcVar, vpc vpcVar) {
        this.a = mpcVar;
        this.b = vpcVar;
    }

    @Override // defpackage.zqc
    public final mpc a() {
        return this.a;
    }

    @Override // defpackage.zqc
    public final vpc b() {
        return this.b;
    }
}
