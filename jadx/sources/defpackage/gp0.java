package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzer;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzgr;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gp0 extends gpe implements yse {
    private static final gp0 zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private ype zze = xte.d;
    private String zzg = "";
    private eme zzh = eme.b;

    static {
        gp0 gp0Var = new gp0();
        zzb = gp0Var;
        gpe.g(gp0.class, gp0Var);
    }

    public static gp0 m(byte[] bArr, one oneVar) throws zzer {
        gpe gpeVar = zzb;
        int length = bArr.length;
        if (length != 0) {
            gpe gpeVar2 = (gpe) gpeVar.l(4, null);
            try {
                pve pveVarA = wte.c.a(gpeVar2.getClass());
                tpa tpaVar = new tpa();
                oneVar.getClass();
                tpaVar.e = oneVar;
                pveVarA.d(gpeVar2, bArr, 0, length, tpaVar);
                pveVarA.zzf(gpeVar2);
                gpeVar = gpeVar2;
            } catch (zzer e) {
                throw e;
            } catch (zzgr e2) {
                omc.n(e2.getMessage());
                return null;
            } catch (IOException e3) {
                if (e3.getCause() instanceof zzer) {
                    throw ((zzer) e3.getCause());
                }
                throw new zzer(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                omc.n("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        if (gpeVar == null || gpe.i(gpeVar, true)) {
            return (gp0) gpeVar;
        }
        omc.n(new zzgr().getMessage());
        return null;
    }

    @Override // defpackage.gpe
    public final Object l(int i, gpe gpeVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return new cue(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", g4e.class, "zzf", zbd.c, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new gp0();
        }
        if (i2 == 4) {
            return new q7f(14, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = gpeVar == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final ype n() {
        return this.zze;
    }
}
