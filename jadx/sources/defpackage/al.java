package defpackage;

import android.content.ClipDescription;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.pickle.client.R;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class al extends yn7 {
    public final /* synthetic */ fl e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public al(fl flVar) {
        super(2);
        this.e = flVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:161:0x0274  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:283:0x0451  */
    /* JADX WARN: Code duplicated, block: B:284:0x0453  */
    /* JADX WARN: Code duplicated, block: B:287:0x0458  */
    /* JADX WARN: Code duplicated, block: B:288:0x045a  */
    /* JADX WARN: Code duplicated, block: B:291:0x0460  */
    /* JADX WARN: Code duplicated, block: B:292:0x0462  */
    /* JADX WARN: Code duplicated, block: B:295:0x0468  */
    /* JADX WARN: Code duplicated, block: B:296:0x046a  */
    /* JADX WARN: Code duplicated, block: B:299:0x0470  */
    /* JADX WARN: Code duplicated, block: B:300:0x0472  */
    /* JADX WARN: Code duplicated, block: B:303:0x0478  */
    /* JADX WARN: Code duplicated, block: B:304:0x047a  */
    /* JADX WARN: Code duplicated, block: B:311:0x0486  */
    /* JADX WARN: Code duplicated, block: B:320:0x0495  */
    /* JADX WARN: Code duplicated, block: B:322:0x049d  */
    /* JADX WARN: Code duplicated, block: B:325:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:328:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:330:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:332:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:335:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:338:0x04db  */
    /* JADX WARN: Code duplicated, block: B:341:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:343:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:345:0x050f  */
    /* JADX WARN: Code duplicated, block: B:348:0x0514  */
    /* JADX WARN: Code duplicated, block: B:353:0x052e  */
    /* JADX WARN: Code duplicated, block: B:356:0x0537  */
    /* JADX WARN: Code duplicated, block: B:360:0x053e  */
    /* JADX WARN: Code duplicated, block: B:362:0x0548  */
    /* JADX WARN: Code duplicated, block: B:365:0x054d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:408:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:411:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:414:0x05dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:416:0x05e1  */
    /* JADX WARN: Code duplicated, block: B:417:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:419:0x05ef A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:420:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:423:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:426:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:428:0x0605  */
    /* JADX WARN: Code duplicated, block: B:435:0x0621  */
    /* JADX WARN: Code duplicated, block: B:437:0x0625  */
    /* JADX WARN: Code duplicated, block: B:439:0x062d  */
    /* JADX WARN: Code duplicated, block: B:440:0x062f  */
    /* JADX WARN: Code duplicated, block: B:442:0x0633  */
    /* JADX WARN: Code duplicated, block: B:444:0x0639  */
    /* JADX WARN: Code duplicated, block: B:445:0x063b  */
    /* JADX WARN: Code duplicated, block: B:448:0x0640  */
    /* JADX WARN: Code duplicated, block: B:515:0x0726 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:516:0x0728  */
    /* JADX WARN: Code duplicated, block: B:518:0x0736  */
    /* JADX WARN: Code duplicated, block: B:519:0x0738  */
    /* JADX WARN: Code duplicated, block: B:523:0x073e  */
    /* JADX WARN: Code duplicated, block: B:525:0x0744  */
    /* JADX WARN: Code duplicated, block: B:528:0x0752  */
    /* JADX WARN: Code duplicated, block: B:533:0x0760  */
    /* JADX WARN: Code duplicated, block: B:545:0x0777  */
    /* JADX WARN: Code duplicated, block: B:550:0x078a  */
    /* JADX WARN: Code duplicated, block: B:557:0x079c  */
    /* JADX WARN: Code duplicated, block: B:559:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:561:0x07ad  */
    /* JADX WARN: Code duplicated, block: B:563:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:576:0x0811  */
    /* JADX WARN: Code duplicated, block: B:578:0x0817 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:579:0x0819  */
    /* JADX WARN: Code duplicated, block: B:580:0x081b  */
    /* JADX WARN: Code duplicated, block: B:583:0x0822  */
    /* JADX WARN: Code duplicated, block: B:584:0x0827  */
    /* JADX WARN: Code duplicated, block: B:587:0x082f  */
    /* JADX WARN: Code duplicated, block: B:589:0x0837  */
    /* JADX WARN: Code duplicated, block: B:601:0x0858 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:602:0x085a  */
    /* JADX WARN: Code duplicated, block: B:603:0x085c  */
    /* JADX WARN: Code duplicated, block: B:606:0x0860  */
    /* JADX WARN: Code duplicated, block: B:607:0x0862  */
    /* JADX WARN: Code duplicated, block: B:610:0x0876  */
    /* JADX WARN: Code duplicated, block: B:612:0x087b  */
    /* JADX WARN: Code duplicated, block: B:614:0x088b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:616:0x088e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0150  */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x01c4, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x005c, please report this as an issue */
    @Override // defpackage.yn7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean G(int r23, int r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instruction units count: 2314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.al.G(int, int, android.os.Bundle):boolean");
    }

    @Override // defpackage.yn7
    public final void l(int i, n5 n5Var, String str, Bundle bundle) {
        this.e.j(i, n5Var, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x021f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0224  */
    /* JADX WARN: Code duplicated, block: B:112:0x0239  */
    /* JADX WARN: Code duplicated, block: B:113:0x0243  */
    /* JADX WARN: Code duplicated, block: B:116:0x0252  */
    /* JADX WARN: Code duplicated, block: B:118:0x0270  */
    /* JADX WARN: Code duplicated, block: B:120:0x0279  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:123:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:125:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:135:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:137:0x0300  */
    /* JADX WARN: Code duplicated, block: B:138:0x0303  */
    /* JADX WARN: Code duplicated, block: B:141:0x030e  */
    /* JADX WARN: Code duplicated, block: B:143:0x0311  */
    /* JADX WARN: Code duplicated, block: B:145:0x0315  */
    /* JADX WARN: Code duplicated, block: B:146:0x0317  */
    /* JADX WARN: Code duplicated, block: B:148:0x031a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:150:0x031e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x0320  */
    /* JADX WARN: Code duplicated, block: B:152:0x0322 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x0324  */
    /* JADX WARN: Code duplicated, block: B:154:0x0326  */
    /* JADX WARN: Code duplicated, block: B:157:0x0331  */
    /* JADX WARN: Code duplicated, block: B:159:0x0337  */
    /* JADX WARN: Code duplicated, block: B:162:0x0343  */
    /* JADX WARN: Code duplicated, block: B:164:0x034d  */
    /* JADX WARN: Code duplicated, block: B:167:0x035e  */
    /* JADX WARN: Code duplicated, block: B:170:0x0391  */
    /* JADX WARN: Code duplicated, block: B:173:0x039c  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:181:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:184:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:186:0x03e4 A[LOOP:3: B:183:0x03d0->B:186:0x03e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x0401  */
    /* JADX WARN: Code duplicated, block: B:193:0x0411  */
    /* JADX WARN: Code duplicated, block: B:201:0x0436  */
    /* JADX WARN: Code duplicated, block: B:203:0x044e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0471  */
    /* JADX WARN: Code duplicated, block: B:209:0x047f  */
    /* JADX WARN: Code duplicated, block: B:217:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:219:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:221:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:224:0x04db  */
    /* JADX WARN: Code duplicated, block: B:227:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:229:0x0505  */
    /* JADX WARN: Code duplicated, block: B:233:0x051a  */
    /* JADX WARN: Code duplicated, block: B:234:0x051e  */
    /* JADX WARN: Code duplicated, block: B:237:0x0536  */
    /* JADX WARN: Code duplicated, block: B:240:0x053c  */
    /* JADX WARN: Code duplicated, block: B:242:0x0540  */
    /* JADX WARN: Code duplicated, block: B:243:0x0545  */
    /* JADX WARN: Code duplicated, block: B:245:0x0549  */
    /* JADX WARN: Code duplicated, block: B:248:0x0555  */
    /* JADX WARN: Code duplicated, block: B:251:0x055b  */
    /* JADX WARN: Code duplicated, block: B:253:0x0561  */
    /* JADX WARN: Code duplicated, block: B:254:0x0565  */
    /* JADX WARN: Code duplicated, block: B:256:0x056c  */
    /* JADX WARN: Code duplicated, block: B:259:0x0576  */
    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
    /* JADX WARN: Code duplicated, block: B:264:0x0588  */
    /* JADX WARN: Code duplicated, block: B:266:0x0592  */
    /* JADX WARN: Code duplicated, block: B:267:0x0599  */
    /* JADX WARN: Code duplicated, block: B:271:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:273:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:276:0x05c2 A[LOOP:7: B:272:0x05a9->B:276:0x05c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:279:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:27:0x0090  */
    /* JADX WARN: Code duplicated, block: B:282:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:285:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:288:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:290:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:291:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:294:0x0624  */
    /* JADX WARN: Code duplicated, block: B:295:0x0629  */
    /* JADX WARN: Code duplicated, block: B:298:0x0643  */
    /* JADX WARN: Code duplicated, block: B:300:0x0656  */
    /* JADX WARN: Code duplicated, block: B:301:0x0662  */
    /* JADX WARN: Code duplicated, block: B:302:0x066c  */
    /* JADX WARN: Code duplicated, block: B:305:0x0680  */
    /* JADX WARN: Code duplicated, block: B:306:0x0688  */
    /* JADX WARN: Code duplicated, block: B:309:0x0693  */
    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:312:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:314:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:320:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:337:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:345:0x070c  */
    /* JADX WARN: Code duplicated, block: B:347:0x0716  */
    /* JADX WARN: Code duplicated, block: B:350:0x072c  */
    /* JADX WARN: Code duplicated, block: B:353:0x073e  */
    /* JADX WARN: Code duplicated, block: B:355:0x0748  */
    /* JADX WARN: Code duplicated, block: B:358:0x075e  */
    /* JADX WARN: Code duplicated, block: B:361:0x0775  */
    /* JADX WARN: Code duplicated, block: B:368:0x079f  */
    /* JADX WARN: Code duplicated, block: B:369:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:371:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:379:0x07db  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:380:0x07de  */
    /* JADX WARN: Code duplicated, block: B:394:0x0828  */
    /* JADX WARN: Code duplicated, block: B:396:0x082e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:404:0x0847  */
    /* JADX WARN: Code duplicated, block: B:406:0x084d  */
    /* JADX WARN: Code duplicated, block: B:408:0x0855  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:410:0x085c  */
    /* JADX WARN: Code duplicated, block: B:413:0x0860  */
    /* JADX WARN: Code duplicated, block: B:424:0x0895  */
    /* JADX WARN: Code duplicated, block: B:427:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:430:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:432:0x08cf  */
    /* JADX WARN: Code duplicated, block: B:433:0x08d5  */
    /* JADX WARN: Code duplicated, block: B:436:0x08de  */
    /* JADX WARN: Code duplicated, block: B:443:0x0912  */
    /* JADX WARN: Code duplicated, block: B:446:0x0917  */
    /* JADX WARN: Code duplicated, block: B:449:0x092e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:452:0x0933  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:460:0x0963  */
    /* JADX WARN: Code duplicated, block: B:463:0x0969  */
    /* JADX WARN: Code duplicated, block: B:464:0x0976  */
    /* JADX WARN: Code duplicated, block: B:466:0x0989  */
    /* JADX WARN: Code duplicated, block: B:468:0x098d  */
    /* JADX WARN: Code duplicated, block: B:470:0x0999  */
    /* JADX WARN: Code duplicated, block: B:472:0x09ad  */
    /* JADX WARN: Code duplicated, block: B:476:0x09b9  */
    /* JADX WARN: Code duplicated, block: B:478:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:479:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:481:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:483:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:490:0x09fb  */
    /* JADX WARN: Code duplicated, block: B:492:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:494:0x0a0d  */
    /* JADX WARN: Code duplicated, block: B:497:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:500:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:503:0x0a31  */
    /* JADX WARN: Code duplicated, block: B:505:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:508:0x0a47  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:513:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:515:0x0a5e  */
    /* JADX WARN: Code duplicated, block: B:516:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:523:0x0a80  */
    /* JADX WARN: Code duplicated, block: B:525:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:527:0x0a92  */
    /* JADX WARN: Code duplicated, block: B:530:0x0a97  */
    /* JADX WARN: Code duplicated, block: B:533:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:536:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:538:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:541:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:544:0x0aea  */
    /* JADX WARN: Code duplicated, block: B:546:0x0af4  */
    /* JADX WARN: Code duplicated, block: B:549:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:552:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:555:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:557:0x0b44  */
    /* JADX WARN: Code duplicated, block: B:559:0x0b54  */
    /* JADX WARN: Code duplicated, block: B:562:0x0b61  */
    /* JADX WARN: Code duplicated, block: B:564:0x0b72 A[LOOP:9: B:563:0x0b70->B:564:0x0b72, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:567:0x0b8a  */
    /* JADX WARN: Code duplicated, block: B:569:0x0ba1  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code duplicated, block: B:571:0x0ba7  */
    /* JADX WARN: Code duplicated, block: B:573:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:576:0x0bc9 A[LOOP:11: B:572:0x0bbe->B:576:0x0bc9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:579:0x0bcf  */
    /* JADX WARN: Code duplicated, block: B:583:0x0bf4  */
    /* JADX WARN: Code duplicated, block: B:587:0x0c0d A[LOOP:12: B:586:0x0c0b->B:587:0x0c0d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:588:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:590:0x0c33 A[LOOP:13: B:589:0x0c31->B:590:0x0c33, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:592:0x0c59  */
    /* JADX WARN: Code duplicated, block: B:594:0x0c6c  */
    /* JADX WARN: Code duplicated, block: B:597:0x0c7e  */
    /* JADX WARN: Code duplicated, block: B:599:0x0c88  */
    /* JADX WARN: Code duplicated, block: B:59:0x0135  */
    /* JADX WARN: Code duplicated, block: B:600:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:602:0x0c9b  */
    /* JADX WARN: Code duplicated, block: B:610:0x0cc6  */
    /* JADX WARN: Code duplicated, block: B:620:0x0cda  */
    /* JADX WARN: Code duplicated, block: B:624:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:628:0x036a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x013d  */
    /* JADX WARN: Code duplicated, block: B:634:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x0458 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:0x05c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x05b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:648:0x0843 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0145  */
    /* JADX WARN: Code duplicated, block: B:650:0x083e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0bdb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:658:0x0bcc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:659:0x0bc6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:664:0x09b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0155  */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:71:0x016d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0170  */
    /* JADX WARN: Code duplicated, block: B:74:0x017f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0031  */
    /* JADX WARN: Code duplicated, block: B:80:0x0190  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01de  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f8  */
    /* JADX WARN: Instruction removed from duplicated block: B:620:0x0cda, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r1v13, types: [bn4] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [android.view.accessibility.AccessibilityNodeInfo] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r3v17, types: [android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r4v105 */
    /* JADX WARN: Type inference failed for: r4v106, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v118, types: [lw6] */
    /* JADX WARN: Type inference failed for: r4v119 */
    /* JADX WARN: Type inference failed for: r4v120, types: [lw6] */
    /* JADX WARN: Type inference failed for: r4v211 */
    /* JADX WARN: Type inference failed for: r4v212 */
    /* JADX WARN: Type inference failed for: r4v213 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19, types: [fl] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v52 */
    /* JADX WARN: Type inference failed for: r9v53, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r9v55 */
    /* JADX WARN: Type inference failed for: r9v57, types: [fl] */
    /* JADX WARN: Type inference failed for: r9v58 */
    /* JADX WARN: Type inference failed for: r9v59 */
    /* JADX WARN: Type inference failed for: r9v60 */
    /* JADX WARN: Type inference failed for: r9v61 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.yn7
    public final n5 s(int i) {
        ?? Obtain;
        n5 n5Var;
        int i2;
        n5 n5Var2;
        Bundle extras;
        int i3;
        vta vtaVarL;
        ?? r9;
        int iIntValue;
        Integer numValueOf;
        n58 n58Var;
        m58 m58Var;
        qhb qhbVar;
        Resources resources;
        qta qtaVar;
        q68 q68Var;
        Object objG;
        ex9 ex9Var;
        n58 n58Var2;
        qhb qhbVar2;
        boolean zL;
        List listJ;
        int size;
        boolean z;
        int i4;
        int i5;
        int i6;
        AccessibilityNodeInfo accessibilityNodeInfo;
        su suVarH;
        Resources resources2;
        ex9 ex9Var2;
        vta vtaVar;
        qta qtaVar2;
        m58 m58Var2;
        ?? r0;
        ?? r1;
        dua duaVar;
        vta vtaVar2;
        String strG;
        Object objG2;
        w8c w8cVar;
        Object objG3;
        Boolean bool;
        ex9 ex9Var3;
        int i7;
        qta qtaVar3;
        List list;
        ?? r5;
        String str;
        int i8;
        Boolean bool2;
        Integer num;
        int iIntValue2;
        dua duaVar2;
        ?? r10;
        n5 n5Var3;
        boolean z2;
        int i9;
        vta vtaVarL2;
        j77 j77Var;
        v4 v4Var;
        v4 v4Var2;
        v4 v4Var3;
        String strT;
        ArrayList arrayList;
        CharSequence charSequenceF;
        pc9 pc9Var;
        Object objG4;
        av2 av2Var;
        ArrayList arrayList2;
        Object objG5;
        boolean zA;
        int size2;
        int size3;
        List listJ2;
        int size4;
        int i10;
        vta vtaVar3;
        gia giaVar;
        gia giaVar2;
        qta qtaVar4;
        int iD;
        ?? r3;
        zk zkVar;
        int iD2;
        String str2;
        kr krVarD;
        kr krVarD2;
        v4 v4Var4;
        v4 v4Var5;
        v4 v4Var6;
        dua duaVar3;
        List list2;
        n58 n58Var3;
        qhb qhbVar3;
        int i11;
        c68 c68VarA;
        qhb qhbVar4;
        int size5;
        int i12;
        c68 c68Var;
        n58 n58Var4;
        int[] iArr;
        int i13;
        ArrayList arrayList3;
        int size6;
        int i14;
        int size7;
        int i15;
        ml3 ml3Var;
        String str3;
        int iD3;
        int i16;
        int[] iArr2;
        int i17;
        int i18;
        int i19;
        int i20;
        Object objG6;
        Object objG7;
        Object objG8;
        boolean z3;
        vv6 vv6Var;
        lw6 lw6Var;
        i5 i5Var;
        i5 i5Var2;
        Object objG9;
        v4 v4Var7;
        float f;
        vt2 vt2Var;
        dua duaVar4;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float fFloatValue4;
        v4 v4Var8;
        ?? r4;
        List list3;
        ?? W;
        qta qtaVarY;
        boolean zD;
        Object objG10;
        qta qtaVarY2;
        v4 v4Var9;
        v4 v4Var10;
        v4 v4Var11;
        v4 v4Var12;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        boolean z4;
        boolean z5;
        int i21;
        int iD4;
        vta vtaVarL3;
        boolean zBooleanValue;
        qta qtaVar5;
        dua duaVar5;
        boolean zBooleanValue2;
        Object objG11;
        p24 density;
        yaa yaaVar;
        SpannableString spannableString;
        List list4;
        ArrayList arrayList4;
        SpannableString spannableString2;
        ?? arrayList5;
        ?? arrayList6;
        int size8;
        int i22;
        int size9;
        int i23;
        List listA;
        int size10;
        int i24;
        ru ruVar;
        int i25;
        Object obj;
        int i26;
        x47 x47Var;
        WeakHashMap weakHashMap;
        Object s33Var;
        wjc wjcVar;
        WeakHashMap weakHashMap2;
        Object uRLSpan;
        int size11;
        int i27;
        ru ruVar2;
        zoc zocVar;
        int i28;
        int i29;
        int size12;
        int i30;
        ru ruVar3;
        int size13;
        int i31;
        int i32;
        int i33;
        long jA;
        w65 w65Var;
        s65 s65Var;
        w3c w3cVar;
        long j;
        g2c g2cVar;
        v3c v3cVar;
        long jA2;
        v3c fw2Var;
        v3c v3cVar2;
        SpannableString spannableString3;
        w65 w65Var2;
        int i34;
        boolean z6;
        boolean z7;
        int i35;
        int i36;
        int i37;
        vta vtaVar4;
        na6 na6VarS;
        int i38;
        kr krVar;
        xta xtaVar;
        boolean zD2;
        vta vtaVar5;
        int i39;
        int i40;
        String strE;
        Object parentForAccessibility;
        ?? r11;
        ?? r12;
        Float fValueOf = Float.valueOf(0.0f);
        fl flVar = this.e;
        AccessibilityManager accessibilityManager = flVar.g;
        zk zkVar2 = flVar.d;
        if (((c37) zkVar2.getComposeViewContext().c.getLifecycle()).d == h27.a) {
            if (accessibilityManager.isEnabled()) {
                n5Var3 = null;
            } else {
                n5Var3 = new n5(AccessibilityNodeInfo.obtain());
            }
            i8 = i;
            r12 = flVar;
        } else {
            xta xtaVar2 = (xta) flVar.s().b(i);
            if (xtaVar2 == null) {
                if (accessibilityManager.isEnabled()) {
                    n5Var3 = null;
                } else {
                    n5Var3 = new n5(AccessibilityNodeInfo.obtain());
                }
                i8 = i;
                r12 = flVar;
            } else {
                vta vtaVar6 = xtaVar2.a;
                qta qtaVarK = vtaVar6.k();
                lw6 lw6Var2 = vtaVar6.c;
                Object objG12 = qtaVarK.a.g(aua.o);
                if (objG12 == null) {
                    objG12 = null;
                }
                boolean zD3 = rg6.d(objG12, Boolean.TRUE);
                if (!zD3) {
                    Obtain = AccessibilityNodeInfo.obtain();
                    n5Var = new n5(Obtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        z4.n(Obtain, zD3);
                        n5Var2 = null;
                    } else {
                        n5Var2 = null;
                        extras = Obtain.getExtras();
                        if (extras != null) {
                            int i41 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65);
                            if (zD3) {
                                i3 = 64;
                            } else {
                                i3 = 0;
                            }
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i41 | i3);
                        }
                    }
                    if (i == -1) {
                        parentForAccessibility = zkVar2.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            r11 = (View) parentForAccessibility;
                        } else {
                            r11 = n5Var2;
                        }
                        n5Var.b = -1;
                        Obtain.setParent(r11);
                    } else {
                        vtaVarL = vtaVar6.l();
                        if (vtaVarL != null) {
                            numValueOf = Integer.valueOf(vtaVarL.f);
                        } else {
                            r9 = n5Var2;
                        }
                        if (r9 != 0) {
                            r9 = numValueOf;
                            o86.c("semanticsNode " + i + " has null parent");
                            rr3.d();
                            return null;
                        }
                        iIntValue = r9.intValue();
                        if (iIntValue == zkVar2.getSemanticsOwner().a().f) {
                            r9 = numValueOf;
                            iIntValue = -1;
                        }
                        r9 = numValueOf;
                        n5Var.b = iIntValue;
                        Obtain.setParent(zkVar2, iIntValue);
                    }
                    n5Var.c = i;
                    Obtain.setSource(zkVar2, i);
                    Obtain.setBoundsInScreen(flVar.k(xtaVar2));
                    n58Var = fl.b2;
                    m58Var = flVar.X1;
                    qhbVar = flVar.G1;
                    resources = zkVar2.getContext().getResources();
                    n5Var.g("android.view.View");
                    qtaVar = vtaVar6.d;
                    q68Var = qtaVar.a;
                    if (q68Var.c(aua.G)) {
                        n5Var.g("android.widget.EditText");
                    }
                    if (q68Var.c(aua.C)) {
                        n5Var.g("android.widget.TextView");
                    }
                    objG = q68Var.g(aua.z);
                    if (objG == null) {
                        objG = n5Var2;
                    }
                    ex9Var = (ex9) objG;
                    if (ex9Var != null) {
                        i39 = ex9Var.a;
                        if (vtaVar6.n()) {
                            qhbVar2 = qhbVar;
                            i40 = 4;
                            n58Var2 = n58Var;
                            if (vta.j(4, vtaVar6).isEmpty()) {
                            }
                        } else {
                            qhbVar2 = qhbVar;
                            i40 = 4;
                            n58Var2 = n58Var;
                        }
                        if (i39 == i40) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                        } else if (i39 == 2) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                        } else {
                            strE = jwe.e(i39);
                            if (i39 == 5 || vtaVar6.p() || qtaVar.c) {
                                n5Var.g(strE);
                            }
                        }
                    } else {
                        n58Var2 = n58Var;
                        qhbVar2 = qhbVar;
                    }
                    Obtain.setPackageName(zkVar2.getContext().getPackageName());
                    Obtain.setImportantForAccessibility(amf.i(vtaVar6));
                    if (i2 >= 34) {
                        zL = z4.l(accessibilityManager);
                    } else {
                        zL = true;
                    }
                    listJ = vta.j(4, vtaVar6);
                    size = listJ.size();
                    z = zL;
                    i4 = 0;
                    i5 = 0;
                    while (i5 < size) {
                        List list5 = listJ;
                        vtaVar4 = (vta) listJ.get(i5);
                        int i42 = size;
                        na6VarS = flVar.s();
                        int i43 = i5;
                        i38 = vtaVar4.f;
                        if (na6VarS.a(i38)) {
                            krVar = zkVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(vtaVar4.c);
                            if (i38 != -1) {
                                if (krVar != null) {
                                    Obtain.addChild(krVar);
                                } else {
                                    xtaVar = (xta) flVar.s().b(i38);
                                    if (xtaVar != null || (vtaVar5 = xtaVar.a) == null) {
                                        zD2 = false;
                                    } else {
                                        Object objG13 = vtaVar5.k().a.g(aua.o);
                                        if (objG13 == null) {
                                            objG13 = n5Var2;
                                        }
                                        zD2 = rg6.d(objG13, Boolean.TRUE);
                                    }
                                    if (z || !zD2) {
                                        Obtain.addChild(zkVar2, i38);
                                    }
                                }
                                m58Var.f(i38, i4);
                                i4++;
                            }
                        }
                        i5 = i43 + 1;
                        size = i42;
                        listJ = list5;
                    }
                    i6 = flVar.y1;
                    accessibilityNodeInfo = n5Var.a;
                    if (i == i6) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        n5Var.b(i5.f);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        n5Var.b(i5.e);
                    }
                    suVarH = qr7.h(vtaVar6);
                    if (suVarH != null) {
                        zkVar2.getFontFamilyResolver();
                        density = zkVar2.getDensity();
                        yaaVar = flVar.T1;
                        String str4 = suVarH.b;
                        list4 = suVarH.a;
                        spannableString = new SpannableString(str4);
                        arrayList4 = suVarH.c;
                        if (arrayList4 != null) {
                            size13 = arrayList4.size();
                            i31 = 0;
                            while (i31 < size13) {
                                int i44 = size13;
                                ru ruVar4 = (ru) arrayList4.get(i31);
                                ArrayList arrayList7 = arrayList4;
                                jhb jhbVar = (jhb) ruVar4.a;
                                int i45 = i31;
                                i32 = ruVar4.b;
                                i33 = ruVar4.c;
                                m58 m58Var3 = m58Var;
                                qta qtaVar6 = qtaVar;
                                jA = jhbVar.a.a();
                                Resources resources3 = resources;
                                long j2 = jhbVar.b;
                                w65Var = jhbVar.c;
                                s65Var = jhbVar.d;
                                w3cVar = jhbVar.j;
                                ex9 ex9Var4 = ex9Var;
                                qg7 qg7Var = jhbVar.k;
                                AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfo;
                                vta vtaVar7 = vtaVar6;
                                j = jhbVar.l;
                                g2cVar = jhbVar.m;
                                v3cVar = jhbVar.a;
                                su suVar = suVarH;
                                jA2 = v3cVar.a();
                                int i46 = qv2.k;
                                if (ngc.a(jA, jA2)) {
                                    v3cVar2 = v3cVar;
                                } else {
                                    if (jA != 16) {
                                        fw2Var = new fw2(jA);
                                    } else {
                                        fw2Var = u3c.a;
                                    }
                                    v3cVar2 = fw2Var;
                                }
                                n1f.h(spannableString, v3cVar2.a(), i32, i33);
                                spannableString3 = spannableString;
                                n1f.i(spannableString3, j2, density, i32, i33);
                                if (w65Var == null || s65Var != null) {
                                    if (w65Var == null) {
                                        w65Var2 = w65.f;
                                    } else {
                                        w65Var2 = w65Var;
                                    }
                                    if (s65Var != null) {
                                        i34 = s65Var.a;
                                    } else {
                                        i34 = 0;
                                    }
                                    if (w65Var2.compareTo(w65.d) >= 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (i34 == 1) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z7 && z6) {
                                        i35 = 3;
                                    } else if (z6) {
                                        i35 = 1;
                                    } else if (z7) {
                                        i35 = 2;
                                    } else {
                                        i35 = 0;
                                    }
                                    StyleSpan styleSpan = new StyleSpan(i35);
                                    i36 = 33;
                                    spannableString3.setSpan(styleSpan, i32, i33, 33);
                                } else {
                                    i36 = 33;
                                }
                                if (g2cVar != null) {
                                    i37 = g2cVar.a;
                                    if ((i37 | 1) == i37) {
                                        spannableString3.setSpan(new UnderlineSpan(), i32, i33, i36);
                                    }
                                    if ((i37 | 2) == i37) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i32, i33, i36);
                                    }
                                }
                                if (w3cVar != null) {
                                    spannableString3.setSpan(new ScaleXSpan(w3cVar.a), i32, i33, i36);
                                }
                                n1f.j(spannableString3, qg7Var, i32, i33);
                                if (j != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(tcf.n(j)), i32, i33, i36);
                                }
                                i31 = i45 + 1;
                                spannableString = spannableString3;
                                suVarH = suVar;
                                size13 = i44;
                                arrayList4 = arrayList7;
                                m58Var = m58Var3;
                                qtaVar = qtaVar6;
                                resources = resources3;
                                ex9Var = ex9Var4;
                                vtaVar6 = vtaVar7;
                                accessibilityNodeInfo = accessibilityNodeInfo2;
                            }
                        }
                        resources2 = resources;
                        ex9Var2 = ex9Var;
                        AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfo;
                        vtaVar = vtaVar6;
                        qtaVar2 = qtaVar;
                        m58Var2 = m58Var;
                        spannableString2 = spannableString;
                        su suVar2 = suVarH;
                        int length = str4.length();
                        arrayList5 = bn4.a;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size12 = list4.size();
                            while (i30 < size12) {
                                Object obj2 = list4.get(i30);
                                ruVar3 = (ru) obj2;
                                if (!(ruVar3.a instanceof zoc) && tu.c(0, length, ruVar3.b, ruVar3.c)) {
                                    arrayList6.add(obj2);
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size8 = arrayList6.size();
                        while (i22 < size8) {
                            ru ruVar5 = (ru) arrayList6.get(i22);
                            zocVar = (zoc) ruVar5.a;
                            i28 = ruVar5.b;
                            i29 = ruVar5.c;
                            if (zocVar instanceof zoc) {
                                x21.d();
                                return n5Var2;
                            }
                            spannableString2.setSpan(new TtsSpan.VerbatimBuilder(zocVar.a).build(), i28, i29, 33);
                        }
                        int length2 = str4.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size11 = list4.size();
                            while (i27 < size11) {
                                Object obj3 = list4.get(i27);
                                ruVar2 = (ru) obj3;
                                if (!(ruVar2.a instanceof wjc) && tu.c(0, length2, ruVar2.b, ruVar2.c)) {
                                    arrayList5.add(obj3);
                                }
                            }
                        }
                        size9 = arrayList5.size();
                        while (i23 < size9) {
                            ru ruVar6 = (ru) arrayList5.get(i23);
                            wjcVar = (wjc) ruVar6.a;
                            int i47 = ruVar6.b;
                            int i48 = ruVar6.c;
                            weakHashMap2 = (WeakHashMap) yaaVar.b;
                            uRLSpan = weakHashMap2.get(wjcVar);
                            if (uRLSpan == null) {
                                uRLSpan = new URLSpan(wjcVar.a);
                                weakHashMap2.put(wjcVar, uRLSpan);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan, i47, i48, 33);
                        }
                        listA = suVar2.a(str4.length());
                        size10 = listA.size();
                        while (i24 < size10) {
                            ruVar = (ru) listA.get(i24);
                            i25 = ruVar.b;
                            obj = ruVar.a;
                            i26 = ruVar.c;
                            if (i25 != i26) {
                                x47Var = (x47) obj;
                                if ((x47Var instanceof w47) || ((w47) x47Var).c != null) {
                                    weakHashMap = (WeakHashMap) yaaVar.d;
                                    s33Var = weakHashMap.get(ruVar);
                                    if (s33Var == null) {
                                        s33Var = new s33(x47Var);
                                        weakHashMap.put(ruVar, s33Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) s33Var, i25, i26, 33);
                                } else {
                                    obj.getClass();
                                    w47 w47Var = (w47) obj;
                                    ru ruVar7 = new ru(w47Var, i25, i26);
                                    WeakHashMap weakHashMap3 = (WeakHashMap) yaaVar.c;
                                    Object uRLSpan2 = weakHashMap3.get(ruVar7);
                                    if (uRLSpan2 == null) {
                                        uRLSpan2 = new URLSpan(w47Var.a);
                                        weakHashMap3.put(ruVar7, uRLSpan2);
                                    }
                                    spannableString2.setSpan((URLSpan) uRLSpan2, i25, i26, 33);
                                }
                            }
                        }
                        r1 = accessibilityNodeInfo3;
                        r0 = (SpannableString) fl.P(spannableString2);
                    } else {
                        resources2 = resources;
                        ex9Var2 = ex9Var;
                        vtaVar = vtaVar6;
                        qtaVar2 = qtaVar;
                        m58Var2 = m58Var;
                        n5Var = n5Var;
                        r0 = n5Var2;
                        r1 = accessibilityNodeInfo;
                    }
                    r1.setText(r0);
                    duaVar = aua.M;
                    if (q68Var.c(duaVar)) {
                        Obtain.setContentInvalid(true);
                        objG11 = q68Var.g(duaVar);
                        if (objG11 == null) {
                            objG11 = n5Var2;
                        }
                        Obtain.setError((CharSequence) objG11);
                    }
                    Resources resources4 = resources2;
                    vtaVar2 = vtaVar;
                    strG = qr7.g(vtaVar2, resources4);
                    if (Build.VERSION.SDK_INT >= 30) {
                        j5.l(r1, strG);
                    } else {
                        r1.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strG);
                    }
                    Obtain.setCheckable(qr7.f(vtaVar2));
                    objG2 = q68Var.g(aua.K);
                    if (objG2 == null) {
                        objG2 = n5Var2;
                    }
                    w8cVar = (w8c) objG2;
                    if (w8cVar != null) {
                        if (w8cVar == w8c.a) {
                            r1.setChecked(true);
                        } else if (w8cVar == w8c.b) {
                            r1.setChecked(false);
                        }
                    }
                    objG3 = q68Var.g(aua.J);
                    if (objG3 == null) {
                        objG3 = n5Var2;
                    }
                    bool = (Boolean) objG3;
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        if (ex9Var2 == null) {
                            ex9Var3 = ex9Var2;
                            i7 = 4;
                        } else {
                            ex9Var3 = ex9Var2;
                            i7 = 4;
                            if (ex9Var3.a == 4) {
                                Obtain.setSelected(zBooleanValue2);
                            }
                        }
                        r1.setChecked(zBooleanValue2);
                    } else {
                        ex9Var3 = ex9Var2;
                        i7 = 4;
                    }
                    qtaVar3 = qtaVar2;
                    if (qtaVar3.c || vta.j(i7, vtaVar2).isEmpty()) {
                        list = (List) zve.h(qtaVar3, aua.a);
                        if (list != null) {
                            r5 = (String) jv2.P(list);
                        } else {
                            r5 = n5Var2;
                        }
                        Obtain.setContentDescription(r5);
                    }
                    str = (String) zve.h(qtaVar3, aua.A);
                    if (str != null) {
                        vtaVarL3 = vtaVar2;
                        while (true) {
                            if (vtaVarL3 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            qtaVar5 = vtaVarL3.d;
                            duaVar5 = bua.a;
                            if (qtaVar5.a.c(duaVar5)) {
                                zBooleanValue = ((Boolean) qtaVar5.f(duaVar5)).booleanValue();
                                break;
                            }
                            vtaVarL3 = vtaVarL3.l();
                        }
                        if (zBooleanValue) {
                            Obtain.setViewIdResourceName(str);
                        }
                    }
                    if (((iic) zve.h(qtaVar3, aua.h)) != null) {
                        r1.setHeading(true);
                    }
                    if (((iic) zve.h(qtaVar3, aua.i)) != null) {
                        Obtain.setTextEntryKey(true);
                    }
                    i8 = i;
                    if (i8 != -1) {
                        iD4 = m58Var2.d(vtaVar2.f);
                        if (iD4 != -1) {
                            Obtain.setDrawingOrder(iD4);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    Obtain.setPassword(q68Var.c(aua.L));
                    Object objH = zve.h(qtaVar3, aua.O);
                    bool2 = Boolean.TRUE;
                    Obtain.setEditable(rg6.d(objH, bool2));
                    num = (Integer) zve.h(qtaVar3, aua.P);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    Obtain.setMaxTextLength(iIntValue2);
                    Obtain.setEnabled(qr7.d(vtaVar2));
                    duaVar2 = aua.l;
                    Obtain.setFocusable(q68Var.c(duaVar2));
                    if (Obtain.isFocusable()) {
                        Obtain.setFocused(((Boolean) qtaVar3.f(duaVar2)).booleanValue());
                        if (Obtain.isFocused()) {
                            n5Var3 = n5Var;
                            i9 = 2;
                            n5Var3.a(2);
                            fl flVar2 = flVar;
                            flVar2.z1 = i8;
                            z2 = true;
                            r10 = flVar2;
                        } else {
                            r10 = flVar;
                            n5Var3 = n5Var;
                            z2 = true;
                            i9 = 2;
                            n5Var3.a(1);
                        }
                    } else {
                        r10 = flVar;
                        n5Var3 = n5Var;
                        z2 = true;
                        i9 = 2;
                    }
                    r1.setVisibleToUser(amf.g(vtaVar2) ^ z2);
                    if (vtaVar2.n()) {
                        vtaVarL2 = vtaVar2.l();
                        vtaVarL2.getClass();
                    } else {
                        vtaVarL2 = vtaVar2;
                    }
                    if (vtaVarL2.m().h()) {
                        r1.setVisibleToUser(false);
                    }
                    j77Var = (j77) zve.h(qtaVar3, aua.k);
                    if (j77Var != null) {
                        i21 = j77Var.a;
                        if (i21 != 0 || i21 != 1) {
                            i9 = 1;
                        }
                        Obtain.setLiveRegion(i9);
                    }
                    r1.setClickable(false);
                    v4Var = (v4) zve.h(qtaVar3, pta.b);
                    if (v4Var != null) {
                        boolean zD4 = rg6.d(zve.h(qtaVar3, aua.J), bool2);
                        z4 = (ex9Var3 == null && ex9Var3.a == 4) || (ex9Var3 != null && ex9Var3.a == 3);
                        if (z4 || (z4 && !zD4)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        r1.setClickable(z5);
                        if (qr7.d(vtaVar2) && Obtain.isClickable()) {
                            n5Var3.b(new i5(16, v4Var.a));
                        }
                    }
                    r1.setLongClickable(false);
                    v4Var2 = (v4) zve.h(qtaVar3, pta.c);
                    if (v4Var2 != null) {
                        r1.setLongClickable(true);
                        if (qr7.d(vtaVar2)) {
                            n5Var3.b(new i5(32, v4Var2.a));
                        }
                    }
                    v4Var3 = (v4) zve.h(qtaVar3, pta.q);
                    if (v4Var3 != null) {
                        n5Var3.b(new i5(16384, v4Var3.a));
                    }
                    if (qr7.d(vtaVar2)) {
                        v4Var9 = (v4) zve.h(qtaVar3, pta.k);
                        if (v4Var9 != null) {
                            n5Var3.b(new i5(2097152, v4Var9.a));
                        }
                        v4Var10 = (v4) zve.h(qtaVar3, pta.p);
                        if (v4Var10 != null) {
                            n5Var3.b(new i5(android.R.id.accessibilityActionImeEnter, v4Var10.a));
                        }
                        v4Var11 = (v4) zve.h(qtaVar3, pta.r);
                        if (v4Var11 != null) {
                            n5Var3.b(new i5(65536, v4Var11.a));
                        }
                        v4Var12 = (v4) zve.h(qtaVar3, pta.s);
                        if (v4Var12 != null && Obtain.isFocused()) {
                            primaryClipDescription = zkVar2.getClipboardManager().a().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                n5Var3.b(new i5(32768, v4Var12.a));
                            }
                        }
                    }
                    strT = fl.t(vtaVar2);
                    if (strT != null && strT.length() != 0) {
                        Obtain.setTextSelection(r10.r(vtaVar2), r10.q(vtaVar2));
                        v4Var8 = (v4) zve.h(qtaVar3, pta.j);
                        if (v4Var8 != null) {
                            r4 = v4Var8.a;
                        } else {
                            r4 = n5Var2;
                        }
                        n5Var3.b(new i5(131072, (String) r4));
                        n5Var3.a(256);
                        n5Var3.a(512);
                        r1.setMovementGranularities(11);
                        list3 = (List) zve.h(qtaVar3, aua.a);
                        if ((list3 != null || list3.isEmpty()) && q68Var.c(pta.a) && (!q68Var.c(aua.G) || rg6.d(zve.h(qtaVar3, duaVar2), bool2))) {
                            W = lw6Var2.w();
                            while (true) {
                                if (W == 0) {
                                    W = n5Var2;
                                    break;
                                }
                                qtaVarY2 = W.y();
                                if (qtaVarY2 == null && qtaVarY2.c) {
                                    if (qtaVarY2.a.c(aua.G)) {
                                        break;
                                    }
                                }
                                W = W.w();
                            }
                            if (W == 0) {
                                r1.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                            } else {
                                qtaVarY = W.y();
                                if (qtaVarY != null) {
                                    objG10 = qtaVarY.a.g(duaVar2);
                                    if (objG10 == null) {
                                        objG10 = n5Var2;
                                    }
                                    zD = rg6.d(objG10, bool2);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    r1.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceF = n5Var3.f();
                    if (charSequenceF != null && charSequenceF.length() != 0 && q68Var.c(pta.a)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (q68Var.c(aua.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (q68Var.c(aua.Q)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    Obtain.setAvailableExtraData(arrayList);
                    pc9Var = (pc9) zve.h(qtaVar3, aua.c);
                    if (pc9Var != null) {
                        f = pc9Var.a;
                        vt2Var = pc9Var.b;
                        duaVar4 = pta.i;
                        if (q68Var.c(duaVar4)) {
                            n5Var3.g("android.widget.SeekBar");
                        } else {
                            n5Var3.g("android.widget.ProgressBar");
                        }
                        if (pc9Var != pc9.c) {
                            Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, fValueOf.floatValue(), ((Number) vt2Var.a()).floatValue(), f));
                        }
                        if (q68Var.c(duaVar4) && qr7.d(vtaVar2)) {
                            fFloatValue = ((Number) vt2Var.a()).floatValue();
                            fFloatValue2 = fValueOf.floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f < fFloatValue) {
                                n5Var3.b(i5.g);
                            }
                            fFloatValue3 = fValueOf.floatValue();
                            fFloatValue4 = ((Number) vt2Var.a()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f > fFloatValue3) {
                                n5Var3.b(i5.h);
                            }
                        }
                    }
                    if (qr7.d(vtaVar2) && (v4Var7 = (v4) zve.h(qtaVar3, pta.i)) != null) {
                        n5Var3.b(new i5(android.R.id.accessibilityActionSetProgress, v4Var7.a));
                    }
                    objG4 = vtaVar2.k().a.g(aua.f);
                    if (objG4 == null) {
                        objG4 = n5Var2;
                    }
                    av2Var = (av2) objG4;
                    if (av2Var != null) {
                        r1.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(av2Var.a, av2Var.b, false, 0));
                    } else {
                        arrayList2 = new ArrayList();
                        objG5 = vtaVar2.k().a.g(aua.e);
                        if (objG5 == null) {
                            objG5 = n5Var2;
                        }
                        if (objG5 != null) {
                            listJ2 = vta.j(4, vtaVar2);
                            size4 = listJ2.size();
                            while (i10 < size4) {
                                vtaVar3 = (vta) listJ2.get(i10);
                                if (vtaVar3.k().a.c(aua.J)) {
                                    arrayList2.add(vtaVar3);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            zA = mcf.a(arrayList2);
                            if (zA) {
                                size2 = 1;
                            } else {
                                size2 = arrayList2.size();
                            }
                            if (zA) {
                                size3 = arrayList2.size();
                            } else {
                                size3 = 1;
                            }
                            r1.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                        }
                    }
                    mcf.f(n5Var3, vtaVar2);
                    giaVar = (gia) zve.h(qtaVar3, aua.v);
                    v4 v4Var13 = (v4) zve.h(qtaVar3, pta.d);
                    if (giaVar != null && v4Var13 != null) {
                        objG8 = vtaVar2.k().a.g(aua.f);
                        if (objG8 == null) {
                            objG8 = n5Var2;
                        }
                        if (objG8 == null) {
                            objG9 = vtaVar2.k().a.g(aua.e);
                            if (objG9 == null) {
                                objG9 = n5Var2;
                            }
                            if (objG9 == null) {
                                n5Var3.g("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) giaVar.b.invoke()).floatValue() > 0.0f) {
                            n5Var3.h(true);
                        }
                        if (qr7.d(vtaVar2)) {
                            z3 = fl.z(giaVar);
                            vv6Var = vv6.b;
                            if (z3) {
                                n5Var3.b(i5.g);
                                lw6Var = lw6Var2;
                                if (lw6Var.N1 == vv6Var) {
                                    i5Var2 = i5.m;
                                } else {
                                    i5Var2 = i5.o;
                                }
                                n5Var3.b(i5Var2);
                            } else {
                                lw6Var = lw6Var2;
                            }
                            if (fl.y(giaVar)) {
                                n5Var3.b(i5.h);
                                if (lw6Var.N1 == vv6Var) {
                                    i5Var = i5.o;
                                } else {
                                    i5Var = i5.m;
                                }
                                n5Var3.b(i5Var);
                            }
                        }
                    }
                    giaVar2 = (gia) zve.h(qtaVar3, aua.w);
                    if (giaVar2 != null && v4Var13 != null) {
                        objG6 = vtaVar2.k().a.g(aua.f);
                        if (objG6 == null) {
                            objG6 = n5Var2;
                        }
                        if (objG6 == null) {
                            objG7 = vtaVar2.k().a.g(aua.e);
                            if (objG7 == null) {
                                objG7 = n5Var2;
                            }
                            if (objG7 == null) {
                                n5Var3.g("android.widget.ScrollView");
                            }
                        }
                        if (((Number) giaVar2.b.invoke()).floatValue() > 0.0f) {
                            n5Var3.h(true);
                        }
                        if (qr7.d(vtaVar2)) {
                            if (fl.z(giaVar2)) {
                                n5Var3.b(i5.g);
                                n5Var3.b(i5.n);
                            }
                            if (fl.y(giaVar2)) {
                                n5Var3.b(i5.h);
                                n5Var3.b(i5.l);
                            }
                        }
                    }
                    iq7.e(n5Var3, vtaVar2);
                    r1.setPaneTitle((CharSequence) zve.h(qtaVar3, aua.d));
                    if (qr7.d(vtaVar2)) {
                        qtaVar4 = qtaVar3;
                    } else {
                        v4Var4 = (v4) zve.h(qtaVar3, pta.t);
                        if (v4Var4 != null) {
                            n5Var3.b(new i5(262144, v4Var4.a));
                        }
                        v4Var5 = (v4) zve.h(qtaVar3, pta.u);
                        if (v4Var5 != null) {
                            n5Var3.b(new i5(524288, v4Var5.a));
                        }
                        v4Var6 = (v4) zve.h(qtaVar3, pta.v);
                        if (v4Var6 != null) {
                            n5Var3.b(new i5(1048576, v4Var6.a));
                        }
                        duaVar3 = pta.x;
                        if (q68Var.c(duaVar3)) {
                            list2 = (List) qtaVar3.f(duaVar3);
                            n58Var3 = n58Var2;
                            if (list2.size() < n58Var3.b) {
                                oq3.j(ch0.h(n58Var3.b, " custom actions for one widget", new StringBuilder("Can't have more than ")));
                                return n5Var2;
                            }
                            i11 = 0;
                            qhbVar3 = new qhb(0);
                            c68VarA = yg8.a();
                            qhbVar4 = qhbVar2;
                            if (qhbVar4.a) {
                                ymf.g(qhbVar4);
                            }
                            if (jwe.a(qhbVar4.d, i8, qhbVar4.b) >= 0) {
                                c68Var = (c68) ymf.e(qhbVar4, i8);
                                n58Var4 = new n58();
                                iArr = n58Var3.a;
                                while (i11 < i13) {
                                    n58Var4.a(iArr[i11]);
                                    i11++;
                                }
                                arrayList3 = new ArrayList();
                                size6 = list2.size();
                                i14 = 0;
                                while (i14 < size6) {
                                    int i49 = size6;
                                    ml3Var = (ml3) list2.get(i14);
                                    c68Var.getClass();
                                    int i50 = i14;
                                    str3 = ml3Var.a;
                                    if (c68Var.d(str3) >= 0) {
                                        iD3 = c68Var.d(str3);
                                        if (iD3 >= 0) {
                                            throw new NoSuchElementException("There is no key " + ((Object) str3) + " in the map");
                                        }
                                        i16 = c68Var.c[iD3];
                                        qhbVar3.e(i16, str3);
                                        c68VarA.h(i16, str3);
                                        iArr2 = n58Var4.a;
                                        i17 = n58Var4.b;
                                        i18 = 0;
                                        while (true) {
                                            if (i18 < i17) {
                                                i19 = -1;
                                                break;
                                            }
                                            i20 = i18;
                                            if (i16 == iArr2[i20]) {
                                                i19 = i20;
                                                break;
                                            }
                                            i18 = i20 + 1;
                                        }
                                        if (i19 >= 0) {
                                            n58Var4.d(i19);
                                        }
                                        n5Var3.b(new i5(i16, str3));
                                    } else {
                                        arrayList3.add(ml3Var);
                                    }
                                    i14 = i50 + 1;
                                    size6 = i49;
                                    c68Var = c68Var;
                                    qtaVar3 = qtaVar3;
                                }
                                qtaVar4 = qtaVar3;
                                size7 = arrayList3.size();
                                while (i15 < size7) {
                                    ml3 ml3Var2 = (ml3) arrayList3.get(i15);
                                    int iC = n58Var4.c(i15);
                                    String str5 = ml3Var2.a;
                                    qhbVar3.e(iC, str5);
                                    c68VarA.h(iC, str5);
                                    n5Var3.b(new i5(iC, str5));
                                }
                            } else {
                                qtaVar4 = qtaVar3;
                                size5 = list2.size();
                                while (i12 < size5) {
                                    ml3 ml3Var3 = (ml3) list2.get(i12);
                                    int iC2 = n58Var3.c(i12);
                                    String str6 = ml3Var3.a;
                                    qhbVar3.e(iC2, str6);
                                    c68VarA.h(iC2, str6);
                                    n5Var3.b(new i5(iC2, str6));
                                }
                            }
                            r10.F1.e(i8, qhbVar3);
                            qhbVar4.e(i8, c68VarA);
                        } else {
                            qtaVar4 = qtaVar3;
                        }
                    }
                    r1.setScreenReaderFocusable(qr7.i(vtaVar2, resources4));
                    iD = r10.P1.d(i8);
                    if (iD != -1) {
                        krVarD2 = jwe.d(zkVar2.getAndroidViewsHandler$ui(), iD);
                        if (krVarD2 != null) {
                            r1.setTraversalBefore(krVarD2);
                            zkVar = zkVar2;
                        } else {
                            zkVar = zkVar2;
                            r1.setTraversalBefore(zkVar, iD);
                        }
                        ?? r6 = n5Var2;
                        r10.j(i8, n5Var3, r10.R1, r6);
                        r3 = r6;
                    } else {
                        r3 = n5Var2;
                        zkVar = zkVar2;
                    }
                    iD2 = r10.Q1.d(i8);
                    if (iD2 != -1 && (krVarD = jwe.d(zkVar.getAndroidViewsHandler$ui(), iD2)) != null) {
                        r1.setTraversalAfter(krVarD);
                        r10.j(i8, n5Var3, r10.S1, r3);
                    }
                    str2 = (String) zve.h(qtaVar4, bua.b);
                    r12 = r10;
                    if (str2 != null) {
                        n5Var3.g(str2);
                        r12 = r10;
                    }
                } else if (Build.VERSION.SDK_INT >= 34 ? z4.l(accessibilityManager) : true) {
                    Obtain = AccessibilityNodeInfo.obtain();
                    n5Var = new n5(Obtain);
                    i2 = Build.VERSION.SDK_INT;
                    if (i2 >= 34) {
                        z4.n(Obtain, zD3);
                        n5Var2 = null;
                    } else {
                        n5Var2 = null;
                        extras = Obtain.getExtras();
                        if (extras != null) {
                            int i410 = extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-65);
                            if (zD3) {
                                i3 = 64;
                            } else {
                                i3 = 0;
                            }
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i410 | i3);
                        }
                    }
                    if (i == -1) {
                        parentForAccessibility = zkVar2.getParentForAccessibility();
                        if (parentForAccessibility instanceof View) {
                            r11 = (View) parentForAccessibility;
                        } else {
                            r11 = n5Var2;
                        }
                        n5Var.b = -1;
                        Obtain.setParent(r11);
                    } else {
                        vtaVarL = vtaVar6.l();
                        if (vtaVarL != null) {
                            numValueOf = Integer.valueOf(vtaVarL.f);
                        } else {
                            r9 = n5Var2;
                        }
                        if (r9 != 0) {
                            r9 = numValueOf;
                            o86.c("semanticsNode " + i + " has null parent");
                            rr3.d();
                            return null;
                        }
                        iIntValue = r9.intValue();
                        if (iIntValue == zkVar2.getSemanticsOwner().a().f) {
                            r9 = numValueOf;
                            iIntValue = -1;
                        }
                        r9 = numValueOf;
                        n5Var.b = iIntValue;
                        Obtain.setParent(zkVar2, iIntValue);
                    }
                    n5Var.c = i;
                    Obtain.setSource(zkVar2, i);
                    Obtain.setBoundsInScreen(flVar.k(xtaVar2));
                    n58Var = fl.b2;
                    m58Var = flVar.X1;
                    qhbVar = flVar.G1;
                    resources = zkVar2.getContext().getResources();
                    n5Var.g("android.view.View");
                    qtaVar = vtaVar6.d;
                    q68Var = qtaVar.a;
                    if (q68Var.c(aua.G)) {
                        n5Var.g("android.widget.EditText");
                    }
                    if (q68Var.c(aua.C)) {
                        n5Var.g("android.widget.TextView");
                    }
                    objG = q68Var.g(aua.z);
                    if (objG == null) {
                        objG = n5Var2;
                    }
                    ex9Var = (ex9) objG;
                    if (ex9Var != null) {
                        i39 = ex9Var.a;
                        if (vtaVar6.n()) {
                            qhbVar2 = qhbVar;
                            i40 = 4;
                            n58Var2 = n58Var;
                        } else {
                            qhbVar2 = qhbVar;
                            i40 = 4;
                            n58Var2 = n58Var;
                            if (vta.j(4, vtaVar6).isEmpty()) {
                            }
                        }
                        if (i39 == i40) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.tab));
                        } else if (i39 == 2) {
                            Obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", resources.getString(R.string.switch_role));
                        } else {
                            strE = jwe.e(i39);
                            if (i39 == 5) {
                                n5Var.g(strE);
                            } else {
                                n5Var.g(strE);
                            }
                        }
                    } else {
                        n58Var2 = n58Var;
                        qhbVar2 = qhbVar;
                    }
                    Obtain.setPackageName(zkVar2.getContext().getPackageName());
                    Obtain.setImportantForAccessibility(amf.i(vtaVar6));
                    if (i2 >= 34) {
                        zL = z4.l(accessibilityManager);
                    } else {
                        zL = true;
                    }
                    listJ = vta.j(4, vtaVar6);
                    size = listJ.size();
                    z = zL;
                    i4 = 0;
                    i5 = 0;
                    while (i5 < size) {
                        List list6 = listJ;
                        vtaVar4 = (vta) listJ.get(i5);
                        int i411 = size;
                        na6VarS = flVar.s();
                        int i412 = i5;
                        i38 = vtaVar4.f;
                        if (na6VarS.a(i38)) {
                            krVar = zkVar2.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(vtaVar4.c);
                            if (i38 != -1) {
                                if (krVar != null) {
                                    Obtain.addChild(krVar);
                                } else {
                                    xtaVar = (xta) flVar.s().b(i38);
                                    if (xtaVar != null) {
                                        zD2 = false;
                                    } else {
                                        zD2 = false;
                                    }
                                    if (z) {
                                        Obtain.addChild(zkVar2, i38);
                                    } else {
                                        Obtain.addChild(zkVar2, i38);
                                    }
                                }
                                m58Var.f(i38, i4);
                                i4++;
                            }
                        }
                        i5 = i412 + 1;
                        size = i411;
                        listJ = list6;
                    }
                    i6 = flVar.y1;
                    accessibilityNodeInfo = n5Var.a;
                    if (i == i6) {
                        accessibilityNodeInfo.setAccessibilityFocused(true);
                        n5Var.b(i5.f);
                    } else {
                        accessibilityNodeInfo.setAccessibilityFocused(false);
                        n5Var.b(i5.e);
                    }
                    suVarH = qr7.h(vtaVar6);
                    if (suVarH != null) {
                        zkVar2.getFontFamilyResolver();
                        density = zkVar2.getDensity();
                        yaaVar = flVar.T1;
                        String str7 = suVarH.b;
                        list4 = suVarH.a;
                        spannableString = new SpannableString(str7);
                        arrayList4 = suVarH.c;
                        if (arrayList4 != null) {
                            size13 = arrayList4.size();
                            i31 = 0;
                            while (i31 < size13) {
                                int i413 = size13;
                                ru ruVar8 = (ru) arrayList4.get(i31);
                                ArrayList arrayList8 = arrayList4;
                                jhb jhbVar2 = (jhb) ruVar8.a;
                                int i414 = i31;
                                i32 = ruVar8.b;
                                i33 = ruVar8.c;
                                m58 m58Var4 = m58Var;
                                qta qtaVar7 = qtaVar;
                                jA = jhbVar2.a.a();
                                Resources resources5 = resources;
                                long j3 = jhbVar2.b;
                                w65Var = jhbVar2.c;
                                s65Var = jhbVar2.d;
                                w3cVar = jhbVar2.j;
                                ex9 ex9Var5 = ex9Var;
                                qg7 qg7Var2 = jhbVar2.k;
                                AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo;
                                vta vtaVar8 = vtaVar6;
                                j = jhbVar2.l;
                                g2cVar = jhbVar2.m;
                                v3cVar = jhbVar2.a;
                                su suVar3 = suVarH;
                                jA2 = v3cVar.a();
                                int i415 = qv2.k;
                                if (ngc.a(jA, jA2)) {
                                    v3cVar2 = v3cVar;
                                } else {
                                    if (jA != 16) {
                                        fw2Var = new fw2(jA);
                                    } else {
                                        fw2Var = u3c.a;
                                    }
                                    v3cVar2 = fw2Var;
                                }
                                n1f.h(spannableString, v3cVar2.a(), i32, i33);
                                spannableString3 = spannableString;
                                n1f.i(spannableString3, j3, density, i32, i33);
                                if (w65Var == null) {
                                    if (w65Var == null) {
                                        w65Var2 = w65.f;
                                    } else {
                                        w65Var2 = w65Var;
                                    }
                                    if (s65Var != null) {
                                        i34 = s65Var.a;
                                    } else {
                                        i34 = 0;
                                    }
                                    if (w65Var2.compareTo(w65.d) >= 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (i34 == 1) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z7) {
                                        if (z6) {
                                            i35 = 1;
                                        } else if (z7) {
                                            i35 = 2;
                                        } else {
                                            i35 = 0;
                                        }
                                    } else if (z6) {
                                        i35 = 1;
                                    } else if (z7) {
                                        i35 = 2;
                                    } else {
                                        i35 = 0;
                                    }
                                    StyleSpan styleSpan2 = new StyleSpan(i35);
                                    i36 = 33;
                                    spannableString3.setSpan(styleSpan2, i32, i33, 33);
                                } else {
                                    if (w65Var == null) {
                                        w65Var2 = w65.f;
                                    } else {
                                        w65Var2 = w65Var;
                                    }
                                    if (s65Var != null) {
                                        i34 = s65Var.a;
                                    } else {
                                        i34 = 0;
                                    }
                                    if (w65Var2.compareTo(w65.d) >= 0) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    if (i34 == 1) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (!z7) {
                                        if (z6) {
                                            i35 = 1;
                                        } else if (z7) {
                                            i35 = 2;
                                        } else {
                                            i35 = 0;
                                        }
                                    } else if (z6) {
                                        i35 = 1;
                                    } else if (z7) {
                                        i35 = 2;
                                    } else {
                                        i35 = 0;
                                    }
                                    StyleSpan styleSpan3 = new StyleSpan(i35);
                                    i36 = 33;
                                    spannableString3.setSpan(styleSpan3, i32, i33, 33);
                                }
                                if (g2cVar != null) {
                                    i37 = g2cVar.a;
                                    if ((i37 | 1) == i37) {
                                        spannableString3.setSpan(new UnderlineSpan(), i32, i33, i36);
                                    }
                                    if ((i37 | 2) == i37) {
                                        spannableString3.setSpan(new StrikethroughSpan(), i32, i33, i36);
                                    }
                                }
                                if (w3cVar != null) {
                                    spannableString3.setSpan(new ScaleXSpan(w3cVar.a), i32, i33, i36);
                                }
                                n1f.j(spannableString3, qg7Var2, i32, i33);
                                if (j != 16) {
                                    spannableString3.setSpan(new BackgroundColorSpan(tcf.n(j)), i32, i33, i36);
                                }
                                i31 = i414 + 1;
                                spannableString = spannableString3;
                                suVarH = suVar3;
                                size13 = i413;
                                arrayList4 = arrayList8;
                                m58Var = m58Var4;
                                qtaVar = qtaVar7;
                                resources = resources5;
                                ex9Var = ex9Var5;
                                vtaVar6 = vtaVar8;
                                accessibilityNodeInfo = accessibilityNodeInfo4;
                            }
                        }
                        resources2 = resources;
                        ex9Var2 = ex9Var;
                        AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfo;
                        vtaVar = vtaVar6;
                        qtaVar2 = qtaVar;
                        m58Var2 = m58Var;
                        spannableString2 = spannableString;
                        su suVar4 = suVarH;
                        int length3 = str7.length();
                        arrayList5 = bn4.a;
                        if (list4 != null) {
                            arrayList6 = new ArrayList(list4.size());
                            size12 = list4.size();
                            for (i30 = 0; i30 < size12; i30++) {
                                Object obj4 = list4.get(i30);
                                ruVar3 = (ru) obj4;
                                if (!(ruVar3.a instanceof zoc)) {
                                }
                            }
                        } else {
                            arrayList6 = arrayList5;
                        }
                        size8 = arrayList6.size();
                        for (i22 = 0; i22 < size8; i22++) {
                            ru ruVar9 = (ru) arrayList6.get(i22);
                            zocVar = (zoc) ruVar9.a;
                            i28 = ruVar9.b;
                            i29 = ruVar9.c;
                            if (zocVar instanceof zoc) {
                                x21.d();
                                return n5Var2;
                            }
                            spannableString2.setSpan(new TtsSpan.VerbatimBuilder(zocVar.a).build(), i28, i29, 33);
                        }
                        int length4 = str7.length();
                        if (list4 != null) {
                            arrayList5 = new ArrayList(list4.size());
                            size11 = list4.size();
                            for (i27 = 0; i27 < size11; i27++) {
                                Object obj5 = list4.get(i27);
                                ruVar2 = (ru) obj5;
                                if (!(ruVar2.a instanceof wjc)) {
                                }
                            }
                        }
                        size9 = arrayList5.size();
                        for (i23 = 0; i23 < size9; i23++) {
                            ru ruVar10 = (ru) arrayList5.get(i23);
                            wjcVar = (wjc) ruVar10.a;
                            int i416 = ruVar10.b;
                            int i417 = ruVar10.c;
                            weakHashMap2 = (WeakHashMap) yaaVar.b;
                            uRLSpan = weakHashMap2.get(wjcVar);
                            if (uRLSpan == null) {
                                uRLSpan = new URLSpan(wjcVar.a);
                                weakHashMap2.put(wjcVar, uRLSpan);
                            }
                            spannableString2.setSpan((URLSpan) uRLSpan, i416, i417, 33);
                        }
                        listA = suVar4.a(str7.length());
                        size10 = listA.size();
                        for (i24 = 0; i24 < size10; i24++) {
                            ruVar = (ru) listA.get(i24);
                            i25 = ruVar.b;
                            obj = ruVar.a;
                            i26 = ruVar.c;
                            if (i25 != i26) {
                                x47Var = (x47) obj;
                                if (x47Var instanceof w47) {
                                    weakHashMap = (WeakHashMap) yaaVar.d;
                                    s33Var = weakHashMap.get(ruVar);
                                    if (s33Var == null) {
                                        s33Var = new s33(x47Var);
                                        weakHashMap.put(ruVar, s33Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) s33Var, i25, i26, 33);
                                } else {
                                    weakHashMap = (WeakHashMap) yaaVar.d;
                                    s33Var = weakHashMap.get(ruVar);
                                    if (s33Var == null) {
                                        s33Var = new s33(x47Var);
                                        weakHashMap.put(ruVar, s33Var);
                                    }
                                    spannableString2.setSpan((ClickableSpan) s33Var, i25, i26, 33);
                                }
                            }
                        }
                        r1 = accessibilityNodeInfo5;
                        r0 = (SpannableString) fl.P(spannableString2);
                    } else {
                        resources2 = resources;
                        ex9Var2 = ex9Var;
                        vtaVar = vtaVar6;
                        qtaVar2 = qtaVar;
                        m58Var2 = m58Var;
                        n5Var = n5Var;
                        r0 = n5Var2;
                        r1 = accessibilityNodeInfo;
                    }
                    r1.setText(r0);
                    duaVar = aua.M;
                    if (q68Var.c(duaVar)) {
                        Obtain.setContentInvalid(true);
                        objG11 = q68Var.g(duaVar);
                        if (objG11 == null) {
                            objG11 = n5Var2;
                        }
                        Obtain.setError((CharSequence) objG11);
                    }
                    Resources resources6 = resources2;
                    vtaVar2 = vtaVar;
                    strG = qr7.g(vtaVar2, resources6);
                    if (Build.VERSION.SDK_INT >= 30) {
                        j5.l(r1, strG);
                    } else {
                        r1.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strG);
                    }
                    Obtain.setCheckable(qr7.f(vtaVar2));
                    objG2 = q68Var.g(aua.K);
                    if (objG2 == null) {
                        objG2 = n5Var2;
                    }
                    w8cVar = (w8c) objG2;
                    if (w8cVar != null) {
                        if (w8cVar == w8c.a) {
                            r1.setChecked(true);
                        } else if (w8cVar == w8c.b) {
                            r1.setChecked(false);
                        }
                    }
                    objG3 = q68Var.g(aua.J);
                    if (objG3 == null) {
                        objG3 = n5Var2;
                    }
                    bool = (Boolean) objG3;
                    if (bool != null) {
                        zBooleanValue2 = bool.booleanValue();
                        if (ex9Var2 == null) {
                            ex9Var3 = ex9Var2;
                            i7 = 4;
                        } else {
                            ex9Var3 = ex9Var2;
                            i7 = 4;
                            if (ex9Var3.a == 4) {
                                Obtain.setSelected(zBooleanValue2);
                            }
                        }
                        r1.setChecked(zBooleanValue2);
                    } else {
                        ex9Var3 = ex9Var2;
                        i7 = 4;
                    }
                    qtaVar3 = qtaVar2;
                    if (qtaVar3.c) {
                        list = (List) zve.h(qtaVar3, aua.a);
                        if (list != null) {
                            r5 = (String) jv2.P(list);
                        } else {
                            r5 = n5Var2;
                        }
                        Obtain.setContentDescription(r5);
                    } else {
                        list = (List) zve.h(qtaVar3, aua.a);
                        if (list != null) {
                            r5 = (String) jv2.P(list);
                        } else {
                            r5 = n5Var2;
                        }
                        Obtain.setContentDescription(r5);
                    }
                    str = (String) zve.h(qtaVar3, aua.A);
                    if (str != null) {
                        vtaVarL3 = vtaVar2;
                        while (true) {
                            if (vtaVarL3 != null) {
                                zBooleanValue = false;
                                break;
                            }
                            qtaVar5 = vtaVarL3.d;
                            duaVar5 = bua.a;
                            if (qtaVar5.a.c(duaVar5)) {
                                zBooleanValue = ((Boolean) qtaVar5.f(duaVar5)).booleanValue();
                                break;
                            }
                            vtaVarL3 = vtaVarL3.l();
                        }
                        if (zBooleanValue) {
                            Obtain.setViewIdResourceName(str);
                        }
                    }
                    if (((iic) zve.h(qtaVar3, aua.h)) != null) {
                        r1.setHeading(true);
                    }
                    if (((iic) zve.h(qtaVar3, aua.i)) != null) {
                        Obtain.setTextEntryKey(true);
                    }
                    i8 = i;
                    if (i8 != -1) {
                        iD4 = m58Var2.d(vtaVar2.f);
                        if (iD4 != -1) {
                            Obtain.setDrawingOrder(iD4);
                        } else {
                            Log.w("AccessibilityDelegate", "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?");
                        }
                    }
                    Obtain.setPassword(q68Var.c(aua.L));
                    Object objH2 = zve.h(qtaVar3, aua.O);
                    bool2 = Boolean.TRUE;
                    Obtain.setEditable(rg6.d(objH2, bool2));
                    num = (Integer) zve.h(qtaVar3, aua.P);
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    Obtain.setMaxTextLength(iIntValue2);
                    Obtain.setEnabled(qr7.d(vtaVar2));
                    duaVar2 = aua.l;
                    Obtain.setFocusable(q68Var.c(duaVar2));
                    if (Obtain.isFocusable()) {
                        Obtain.setFocused(((Boolean) qtaVar3.f(duaVar2)).booleanValue());
                        if (Obtain.isFocused()) {
                            n5Var3 = n5Var;
                            i9 = 2;
                            n5Var3.a(2);
                            fl flVar3 = flVar;
                            flVar3.z1 = i8;
                            z2 = true;
                            r10 = flVar3;
                        } else {
                            r10 = flVar;
                            n5Var3 = n5Var;
                            z2 = true;
                            i9 = 2;
                            n5Var3.a(1);
                        }
                    } else {
                        r10 = flVar;
                        n5Var3 = n5Var;
                        z2 = true;
                        i9 = 2;
                    }
                    r1.setVisibleToUser(amf.g(vtaVar2) ^ z2);
                    if (vtaVar2.n()) {
                        vtaVarL2 = vtaVar2.l();
                        vtaVarL2.getClass();
                    } else {
                        vtaVarL2 = vtaVar2;
                    }
                    if (vtaVarL2.m().h()) {
                        r1.setVisibleToUser(false);
                    }
                    j77Var = (j77) zve.h(qtaVar3, aua.k);
                    if (j77Var != null) {
                        i21 = j77Var.a;
                        if (i21 != 0) {
                            i9 = 1;
                        } else {
                            i9 = 1;
                        }
                        Obtain.setLiveRegion(i9);
                    }
                    r1.setClickable(false);
                    v4Var = (v4) zve.h(qtaVar3, pta.b);
                    if (v4Var != null) {
                        boolean zD5 = rg6.d(zve.h(qtaVar3, aua.J), bool2);
                        if (ex9Var3 == null) {
                        }
                        if (z4) {
                            z5 = true;
                        } else {
                            z5 = true;
                        }
                        r1.setClickable(z5);
                        if (qr7.d(vtaVar2)) {
                            n5Var3.b(new i5(16, v4Var.a));
                        }
                    }
                    r1.setLongClickable(false);
                    v4Var2 = (v4) zve.h(qtaVar3, pta.c);
                    if (v4Var2 != null) {
                        r1.setLongClickable(true);
                        if (qr7.d(vtaVar2)) {
                            n5Var3.b(new i5(32, v4Var2.a));
                        }
                    }
                    v4Var3 = (v4) zve.h(qtaVar3, pta.q);
                    if (v4Var3 != null) {
                        n5Var3.b(new i5(16384, v4Var3.a));
                    }
                    if (qr7.d(vtaVar2)) {
                        v4Var9 = (v4) zve.h(qtaVar3, pta.k);
                        if (v4Var9 != null) {
                            n5Var3.b(new i5(2097152, v4Var9.a));
                        }
                        v4Var10 = (v4) zve.h(qtaVar3, pta.p);
                        if (v4Var10 != null) {
                            n5Var3.b(new i5(android.R.id.accessibilityActionImeEnter, v4Var10.a));
                        }
                        v4Var11 = (v4) zve.h(qtaVar3, pta.r);
                        if (v4Var11 != null) {
                            n5Var3.b(new i5(65536, v4Var11.a));
                        }
                        v4Var12 = (v4) zve.h(qtaVar3, pta.s);
                        if (v4Var12 != null) {
                            primaryClipDescription = zkVar2.getClipboardManager().a().getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                n5Var3.b(new i5(32768, v4Var12.a));
                            }
                        }
                    }
                    strT = fl.t(vtaVar2);
                    if (strT != null) {
                        Obtain.setTextSelection(r10.r(vtaVar2), r10.q(vtaVar2));
                        v4Var8 = (v4) zve.h(qtaVar3, pta.j);
                        if (v4Var8 != null) {
                            r4 = v4Var8.a;
                        } else {
                            r4 = n5Var2;
                        }
                        n5Var3.b(new i5(131072, (String) r4));
                        n5Var3.a(256);
                        n5Var3.a(512);
                        r1.setMovementGranularities(11);
                        list3 = (List) zve.h(qtaVar3, aua.a);
                        if (list3 != null) {
                            W = lw6Var2.w();
                            while (true) {
                                if (W == 0) {
                                    W = n5Var2;
                                    break;
                                }
                                qtaVarY2 = W.y();
                                if (qtaVarY2 == null) {
                                }
                                W = W.w();
                            }
                            if (W == 0) {
                                r1.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                            } else {
                                qtaVarY = W.y();
                                if (qtaVarY != null) {
                                    objG10 = qtaVarY.a.g(duaVar2);
                                    if (objG10 == null) {
                                        objG10 = n5Var2;
                                    }
                                    zD = rg6.d(objG10, bool2);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    r1.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                }
                            }
                        } else {
                            W = lw6Var2.w();
                            while (true) {
                                if (W == 0) {
                                    W = n5Var2;
                                    break;
                                }
                                qtaVarY2 = W.y();
                                if (qtaVarY2 == null) {
                                }
                                W = W.w();
                            }
                            if (W == 0) {
                                r1.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                            } else {
                                qtaVarY = W.y();
                                if (qtaVarY != null) {
                                    objG10 = qtaVarY.a.g(duaVar2);
                                    if (objG10 == null) {
                                        objG10 = n5Var2;
                                    }
                                    zD = rg6.d(objG10, bool2);
                                } else {
                                    zD = false;
                                }
                                if (zD) {
                                    r1.setMovementGranularities(Obtain.getMovementGranularities() | 20);
                                }
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceF = n5Var3.f();
                    if (charSequenceF != null) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (q68Var.c(aua.A)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    if (q68Var.c(aua.Q)) {
                        arrayList.add("androidx.compose.ui.semantics.shapeType");
                        arrayList.add("androidx.compose.ui.semantics.shapeRect");
                        arrayList.add("androidx.compose.ui.semantics.shapeCorners");
                        arrayList.add("androidx.compose.ui.semantics.shapeRegion");
                    }
                    Obtain.setAvailableExtraData(arrayList);
                    pc9Var = (pc9) zve.h(qtaVar3, aua.c);
                    if (pc9Var != null) {
                        f = pc9Var.a;
                        vt2Var = pc9Var.b;
                        duaVar4 = pta.i;
                        if (q68Var.c(duaVar4)) {
                            n5Var3.g("android.widget.SeekBar");
                        } else {
                            n5Var3.g("android.widget.ProgressBar");
                        }
                        if (pc9Var != pc9.c) {
                            Obtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, fValueOf.floatValue(), ((Number) vt2Var.a()).floatValue(), f));
                        }
                        if (q68Var.c(duaVar4)) {
                            fFloatValue = ((Number) vt2Var.a()).floatValue();
                            fFloatValue2 = fValueOf.floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f < fFloatValue) {
                                n5Var3.b(i5.g);
                            }
                            fFloatValue3 = fValueOf.floatValue();
                            fFloatValue4 = ((Number) vt2Var.a()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f > fFloatValue3) {
                                n5Var3.b(i5.h);
                            }
                        }
                    }
                    if (qr7.d(vtaVar2)) {
                        n5Var3.b(new i5(android.R.id.accessibilityActionSetProgress, v4Var7.a));
                    }
                    objG4 = vtaVar2.k().a.g(aua.f);
                    if (objG4 == null) {
                        objG4 = n5Var2;
                    }
                    av2Var = (av2) objG4;
                    if (av2Var != null) {
                        r1.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(av2Var.a, av2Var.b, false, 0));
                    } else {
                        arrayList2 = new ArrayList();
                        objG5 = vtaVar2.k().a.g(aua.e);
                        if (objG5 == null) {
                            objG5 = n5Var2;
                        }
                        if (objG5 != null) {
                            listJ2 = vta.j(4, vtaVar2);
                            size4 = listJ2.size();
                            for (i10 = 0; i10 < size4; i10++) {
                                vtaVar3 = (vta) listJ2.get(i10);
                                if (vtaVar3.k().a.c(aua.J)) {
                                    arrayList2.add(vtaVar3);
                                }
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            zA = mcf.a(arrayList2);
                            if (zA) {
                                size2 = 1;
                            } else {
                                size2 = arrayList2.size();
                            }
                            if (zA) {
                                size3 = arrayList2.size();
                            } else {
                                size3 = 1;
                            }
                            r1.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size2, size3, false, 0));
                        }
                    }
                    mcf.f(n5Var3, vtaVar2);
                    giaVar = (gia) zve.h(qtaVar3, aua.v);
                    v4 v4Var14 = (v4) zve.h(qtaVar3, pta.d);
                    if (giaVar != null) {
                        objG8 = vtaVar2.k().a.g(aua.f);
                        if (objG8 == null) {
                            objG8 = n5Var2;
                        }
                        if (objG8 == null) {
                            objG9 = vtaVar2.k().a.g(aua.e);
                            if (objG9 == null) {
                                objG9 = n5Var2;
                            }
                            if (objG9 == null) {
                                n5Var3.g("android.widget.HorizontalScrollView");
                            }
                        }
                        if (((Number) giaVar.b.invoke()).floatValue() > 0.0f) {
                            n5Var3.h(true);
                        }
                        if (qr7.d(vtaVar2)) {
                            z3 = fl.z(giaVar);
                            vv6Var = vv6.b;
                            if (z3) {
                                n5Var3.b(i5.g);
                                lw6Var = lw6Var2;
                                if (lw6Var.N1 == vv6Var) {
                                    i5Var2 = i5.m;
                                } else {
                                    i5Var2 = i5.o;
                                }
                                n5Var3.b(i5Var2);
                            } else {
                                lw6Var = lw6Var2;
                            }
                            if (fl.y(giaVar)) {
                                n5Var3.b(i5.h);
                                if (lw6Var.N1 == vv6Var) {
                                    i5Var = i5.o;
                                } else {
                                    i5Var = i5.m;
                                }
                                n5Var3.b(i5Var);
                            }
                        }
                    }
                    giaVar2 = (gia) zve.h(qtaVar3, aua.w);
                    if (giaVar2 != null) {
                        objG6 = vtaVar2.k().a.g(aua.f);
                        if (objG6 == null) {
                            objG6 = n5Var2;
                        }
                        if (objG6 == null) {
                            objG7 = vtaVar2.k().a.g(aua.e);
                            if (objG7 == null) {
                                objG7 = n5Var2;
                            }
                            if (objG7 == null) {
                                n5Var3.g("android.widget.ScrollView");
                            }
                        }
                        if (((Number) giaVar2.b.invoke()).floatValue() > 0.0f) {
                            n5Var3.h(true);
                        }
                        if (qr7.d(vtaVar2)) {
                            if (fl.z(giaVar2)) {
                                n5Var3.b(i5.g);
                                n5Var3.b(i5.n);
                            }
                            if (fl.y(giaVar2)) {
                                n5Var3.b(i5.h);
                                n5Var3.b(i5.l);
                            }
                        }
                    }
                    iq7.e(n5Var3, vtaVar2);
                    r1.setPaneTitle((CharSequence) zve.h(qtaVar3, aua.d));
                    if (qr7.d(vtaVar2)) {
                        v4Var4 = (v4) zve.h(qtaVar3, pta.t);
                        if (v4Var4 != null) {
                            n5Var3.b(new i5(262144, v4Var4.a));
                        }
                        v4Var5 = (v4) zve.h(qtaVar3, pta.u);
                        if (v4Var5 != null) {
                            n5Var3.b(new i5(524288, v4Var5.a));
                        }
                        v4Var6 = (v4) zve.h(qtaVar3, pta.v);
                        if (v4Var6 != null) {
                            n5Var3.b(new i5(1048576, v4Var6.a));
                        }
                        duaVar3 = pta.x;
                        if (q68Var.c(duaVar3)) {
                            list2 = (List) qtaVar3.f(duaVar3);
                            n58Var3 = n58Var2;
                            if (list2.size() < n58Var3.b) {
                                oq3.j(ch0.h(n58Var3.b, " custom actions for one widget", new StringBuilder("Can't have more than ")));
                                return n5Var2;
                            }
                            i11 = 0;
                            qhbVar3 = new qhb(0);
                            c68VarA = yg8.a();
                            qhbVar4 = qhbVar2;
                            if (qhbVar4.a) {
                                ymf.g(qhbVar4);
                            }
                            if (jwe.a(qhbVar4.d, i8, qhbVar4.b) >= 0) {
                                c68Var = (c68) ymf.e(qhbVar4, i8);
                                n58Var4 = new n58();
                                iArr = n58Var3.a;
                                for (i13 = n58Var3.b; i11 < i13; i13 = i13) {
                                    n58Var4.a(iArr[i11]);
                                    i11++;
                                }
                                arrayList3 = new ArrayList();
                                size6 = list2.size();
                                i14 = 0;
                                while (i14 < size6) {
                                    int i418 = size6;
                                    ml3Var = (ml3) list2.get(i14);
                                    c68Var.getClass();
                                    int i51 = i14;
                                    str3 = ml3Var.a;
                                    if (c68Var.d(str3) >= 0) {
                                        iD3 = c68Var.d(str3);
                                        if (iD3 >= 0) {
                                            throw new NoSuchElementException("There is no key " + ((Object) str3) + " in the map");
                                        }
                                        i16 = c68Var.c[iD3];
                                        qhbVar3.e(i16, str3);
                                        c68VarA.h(i16, str3);
                                        iArr2 = n58Var4.a;
                                        i17 = n58Var4.b;
                                        i18 = 0;
                                        while (true) {
                                            if (i18 < i17) {
                                                i19 = -1;
                                                break;
                                            }
                                            i20 = i18;
                                            if (i16 == iArr2[i20]) {
                                                i19 = i20;
                                                break;
                                            }
                                            i18 = i20 + 1;
                                        }
                                        if (i19 >= 0) {
                                            n58Var4.d(i19);
                                        }
                                        n5Var3.b(new i5(i16, str3));
                                    } else {
                                        arrayList3.add(ml3Var);
                                    }
                                    i14 = i51 + 1;
                                    size6 = i418;
                                    c68Var = c68Var;
                                    qtaVar3 = qtaVar3;
                                }
                                qtaVar4 = qtaVar3;
                                size7 = arrayList3.size();
                                for (i15 = 0; i15 < size7; i15++) {
                                    ml3 ml3Var4 = (ml3) arrayList3.get(i15);
                                    int iC3 = n58Var4.c(i15);
                                    String str8 = ml3Var4.a;
                                    qhbVar3.e(iC3, str8);
                                    c68VarA.h(iC3, str8);
                                    n5Var3.b(new i5(iC3, str8));
                                }
                            } else {
                                qtaVar4 = qtaVar3;
                                size5 = list2.size();
                                for (i12 = 0; i12 < size5; i12++) {
                                    ml3 ml3Var5 = (ml3) list2.get(i12);
                                    int iC4 = n58Var3.c(i12);
                                    String str9 = ml3Var5.a;
                                    qhbVar3.e(iC4, str9);
                                    c68VarA.h(iC4, str9);
                                    n5Var3.b(new i5(iC4, str9));
                                }
                            }
                            r10.F1.e(i8, qhbVar3);
                            qhbVar4.e(i8, c68VarA);
                        } else {
                            qtaVar4 = qtaVar3;
                        }
                    } else {
                        qtaVar4 = qtaVar3;
                    }
                    r1.setScreenReaderFocusable(qr7.i(vtaVar2, resources6));
                    iD = r10.P1.d(i8);
                    if (iD != -1) {
                        krVarD2 = jwe.d(zkVar2.getAndroidViewsHandler$ui(), iD);
                        if (krVarD2 != null) {
                            r1.setTraversalBefore(krVarD2);
                            zkVar = zkVar2;
                        } else {
                            zkVar = zkVar2;
                            r1.setTraversalBefore(zkVar, iD);
                        }
                        ?? r7 = n5Var2;
                        r10.j(i8, n5Var3, r10.R1, r7);
                        r3 = r7;
                    } else {
                        r3 = n5Var2;
                        zkVar = zkVar2;
                    }
                    iD2 = r10.Q1.d(i8);
                    if (iD2 != -1) {
                        r1.setTraversalAfter(krVarD);
                        r10.j(i8, n5Var3, r10.S1, r3);
                    }
                    str2 = (String) zve.h(qtaVar4, bua.b);
                    r12 = r10;
                    if (str2 != null) {
                        n5Var3.g(str2);
                        r12 = r10;
                    }
                } else {
                    i8 = i;
                    r12 = flVar;
                    n5Var3 = null;
                }
            }
        }
        if (r12.C1) {
            if (i8 == r12.y1) {
                r12.A1 = n5Var3;
            }
            if (i8 == r12.z1) {
                r12.B1 = n5Var3;
            }
        }
        return n5Var3;
    }

    @Override // defpackage.yn7
    public final n5 u(int i) {
        fl flVar = this.e;
        if (i != 1) {
            if (i == 2) {
                return s(flVar.y1);
            }
            oq3.n(oe9.j(i, "Unknown focus type: "));
            return null;
        }
        int i2 = flVar.z1;
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return s(i2);
    }
}
