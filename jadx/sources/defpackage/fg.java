package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fg implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z80 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fg(z80 z80Var, int i, int i2) {
        this.a = i2;
        this.b = z80Var;
        this.c = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.c;
        z80 z80Var = this.b;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                nf5.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 1:
                nf5.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 2:
                ood.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 3:
                dxd.b(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 4:
                fld.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 5:
                ind.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 6:
                oye.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 7:
                oye.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 8:
                qye.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 9:
                l31.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 10:
                m2f.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 11:
                m2f.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 12:
                c3f.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 13:
                jm1.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 14:
                jm1.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 15:
                tob.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 16:
                tob.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 17:
                tob.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 18:
                vh2.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 19:
                vh2.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 20:
                x9f.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case 21:
                x9f.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                x9f.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                u0e.c(z80Var, composer, bc3.h(i2 | 1));
                break;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                kq7.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                rye.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                qpf.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                qpf.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                cqf.a(z80Var, composer, bc3.h(i2 | 1));
                break;
            default:
                imc.a(z80Var, composer, bc3.h(i2 | 1));
                break;
        }
        return iicVar;
    }
}
