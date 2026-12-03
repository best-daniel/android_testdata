package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzmy implements zzor {
    static final zzor zza = new zzmy();

    private zzmy() {
    }

    @Override // com.google.android.recaptcha.internal.zzor
    public final boolean zza(int i) {
        zzmz zzmzVar;
        zzmz zzmzVar2 = zzmz.EDITION_UNKNOWN;
        if (i == 0) {
            zzmzVar = zzmz.EDITION_UNKNOWN;
        } else if (i == 1) {
            zzmzVar = zzmz.EDITION_1_TEST_ONLY;
        } else if (i == 2) {
            zzmzVar = zzmz.EDITION_2_TEST_ONLY;
        } else if (i == 900) {
            zzmzVar = zzmz.EDITION_LEGACY;
        } else if (i != Integer.MAX_VALUE) {
            switch (i) {
                case 998:
                    zzmzVar = zzmz.EDITION_PROTO2;
                    break;
                case 999:
                    zzmzVar = zzmz.EDITION_PROTO3;
                    break;
                case 1000:
                    zzmzVar = zzmz.EDITION_2023;
                    break;
                case 1001:
                    zzmzVar = zzmz.EDITION_2024;
                    break;
                default:
                    switch (i) {
                        case 99997:
                            zzmzVar = zzmz.EDITION_99997_TEST_ONLY;
                            break;
                        case 99998:
                            zzmzVar = zzmz.EDITION_99998_TEST_ONLY;
                            break;
                        case 99999:
                            zzmzVar = zzmz.EDITION_99999_TEST_ONLY;
                            break;
                        default:
                            zzmzVar = null;
                            break;
                    }
                    break;
            }
        } else {
            zzmzVar = zzmz.EDITION_MAX;
        }
        return zzmzVar != null;
    }
}
