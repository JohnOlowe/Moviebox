/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import androidx.room.util.k;
import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baselib.db.video.VideoDetailPlayDao$DefaultImpls;
import com.transsion.baselib.db.video.a1;
import com.transsion.baselib.db.video.b1;
import com.transsion.baselib.db.video.c1;
import com.transsion.baselib.db.video.d1$a;
import com.transsion.baselib.db.video.d1$b;
import com.transsion.baselib.db.video.d1$c;
import com.transsion.baselib.db.video.q0;
import com.transsion.baselib.db.video.r0;
import com.transsion.baselib.db.video.s0;
import com.transsion.baselib.db.video.t0;
import com.transsion.baselib.db.video.u0;
import com.transsion.baselib.db.video.v0;
import com.transsion.baselib.db.video.w0;
import com.transsion.baselib.db.video.x0;
import com.transsion.baselib.db.video.y0;
import com.transsion.baselib.db.video.z0;
import ij.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

public final class d1
implements VideoDetailPlayDao {
    private final RoomDatabase a;
    private final g b;
    private final b c;
    private final e d;
    private final e e;

    public d1(RoomDatabase object) {
        b b9;
        this.c = b9 = new b();
        this.a = object;
        this.b = object = new d1$a(this);
        this.d = object = new d1$b(this);
        this.e = object = new d1$c(this);
    }

    public static /* synthetic */ VideoDetailPlayBean A(d1 d12, String string2, z3.b b9) {
        return d12.L(string2, b9);
    }

    public static /* synthetic */ Unit B(d1 d12, VideoDetailPlayBean videoDetailPlayBean, z3.b b9) {
        return d12.P(videoDetailPlayBean, b9);
    }

    public static /* synthetic */ Long C(String string2, z3.b b9) {
        return d1.N(string2, b9);
    }

    static /* bridge */ /* synthetic */ b D(d1 d12) {
        return d12.c;
    }

    public static List E() {
        return Collections.emptyList();
    }

    private /* synthetic */ Unit F(VideoDetailPlayBean videoDetailPlayBean, z3.b b9) {
        this.d.c(b9, videoDetailPlayBean);
        return Unit.a;
    }

    private static /* synthetic */ Unit G(z3.b autoCloseable) {
        Object object = "DELETE FROM VIDEO_DETAIL_PLAY";
        autoCloseable = autoCloseable.D0((String)object);
        try {
            autoCloseable.A0();
            object = Unit.a;
            return object;
        }
        finally {
            autoCloseable.close();
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ VideoDetailPlayBean H(String string2, z3.b b9) {
        void var3_6;
        z3.e e9;
        block44: {
            Object object;
            block45: {
                int n8;
                Object object2;
                String string3;
                block43: {
                    string3 = string2;
                    object2 = b9;
                    e9 = b9.D0("SELECT * FROM VIDEO_DETAIL_PLAY WHERE subjectId = ? ORDER BY timeStamp DESC LIMIT 1");
                    n8 = 1;
                    if (string2 == null) {
                        try {
                            e9.g(n8);
                            break block43;
                        }
                        catch (Throwable throwable) {
                            d1 d12 = this;
                            break block44;
                        }
                    }
                    e9.j(n8, string2);
                }
                string3 = "subjectId";
                int n9 = k.d(e9, string3);
                String string4 = "id";
                int n10 = k.d(e9, string4);
                Object object3 = "ep";
                int n11 = k.d(e9, (String)object3);
                String string5 = "se";
                int n12 = k.d(e9, string5);
                Object object4 = "progress";
                int n13 = k.d(e9, (String)object4);
                Object object5 = "title";
                int n14 = k.d(e9, (String)object5);
                String string6 = "coverUrl";
                int n15 = k.d(e9, string6);
                String string7 = "thumbnail";
                int n16 = k.d(e9, string7);
                String string8 = "videoUrl";
                int n17 = k.d(e9, string8);
                String string9 = "timeStamp";
                int n18 = k.d(e9, string9);
                String string10 = "subtitleSelectId";
                int n19 = k.d(e9, string10);
                String string11 = "totalDuration";
                int n20 = k.d(e9, string11);
                String string12 = "subjectDurationSeconds";
                int n21 = k.d(e9, string12);
                String string13 = "averageHueLight";
                int n22 = k.d(e9, string13);
                object2 = "subjectType";
                int n23 = n8 = k.d(e9, (String)object2);
                object2 = "hasDelete";
                int n24 = n8 = k.d(e9, (String)object2);
                object2 = "playMode";
                int n25 = n8 = k.d(e9, (String)object2);
                object2 = "downloadUrl";
                int n26 = n8 = k.d(e9, (String)object2);
                object2 = "downloadFilePath";
                int n27 = n8 = k.d(e9, (String)object2);
                object2 = "downloadSize";
                int n28 = n8 = k.d(e9, (String)object2);
                object2 = "dubs";
                int n29 = n8 = k.d(e9, (String)object2);
                object2 = "lastAdStartTimeStamp";
                int n30 = n8 = k.d(e9, (String)object2);
                object2 = "lastAdEndTimeStamp";
                int n31 = n8 = k.d(e9, (String)object2);
                object2 = "rewardPlayed";
                int n32 = n8 = k.d(e9, (String)object2);
                object2 = "rewardUnlock";
                int n33 = n8 = k.d(e9, (String)object2);
                object2 = "rewardFree";
                int n34 = n8 = k.d(e9, (String)object2);
                object2 = "ops";
                n8 = k.d(e9, (String)object2);
                boolean bl = e9.A0();
                object = null;
                if (bl) {
                    Object object6;
                    Object object7;
                    Object object8;
                    boolean bl2;
                    Object object9;
                    Object object10;
                    Object object11;
                    long l8;
                    Object object12;
                    String string14;
                    String string15;
                    String string16;
                    String string17;
                    String string18;
                    bl = e9.isNull(n9);
                    String string19 = bl ? null : (string3 = e9.n0(n9));
                    n9 = e9.isNull(n10) ? 1 : 0;
                    String string20 = n9 != 0 ? null : (string3 = e9.n0(n10));
                    long l9 = e9.getLong(n11);
                    n9 = (int)l9;
                    l9 = e9.getLong(n12);
                    n10 = (int)l9;
                    long l10 = e9.getLong(n13);
                    n11 = e9.isNull(n14) ? 1 : 0;
                    if (n11 != 0) {
                        string18 = null;
                    } else {
                        object3 = e9.n0(n14);
                        string18 = object3;
                    }
                    n11 = e9.isNull(n15) ? 1 : 0;
                    if (n11 != 0) {
                        string17 = null;
                    } else {
                        object3 = e9.n0(n15);
                        string17 = object3;
                    }
                    n11 = e9.isNull(n16) ? 1 : 0;
                    if (n11 != 0) {
                        string16 = null;
                    } else {
                        object3 = e9.n0(n16);
                        string16 = object3;
                    }
                    n11 = e9.isNull(n17) ? 1 : 0;
                    if (n11 != 0) {
                        string15 = null;
                    } else {
                        object3 = e9.n0(n17);
                        string15 = object3;
                    }
                    long l11 = e9.getLong(n18);
                    n11 = e9.isNull(n19) ? 1 : 0;
                    if (n11 != 0) {
                        string14 = null;
                    } else {
                        object3 = e9.n0(n19);
                        string14 = object3;
                    }
                    n11 = e9.isNull(n20) ? 1 : 0;
                    if (n11 != 0) {
                        object12 = null;
                    } else {
                        l8 = e9.getLong(n20);
                        object12 = object3 = Long.valueOf(l8);
                    }
                    n11 = e9.isNull(n21) ? 1 : 0;
                    if (n11 != 0) {
                        object11 = null;
                    } else {
                        l8 = e9.getLong(n21);
                        object11 = object3 = Long.valueOf(l8);
                    }
                    n11 = e9.isNull(n22) ? 1 : 0;
                    if (n11 != 0) {
                        n11 = n23;
                        object10 = null;
                    } else {
                        object10 = object3 = e9.n0(n22);
                        n11 = n23;
                    }
                    n12 = e9.isNull(n11) ? 1 : 0;
                    if (n12 != 0) {
                        n11 = n24;
                        object9 = null;
                    } else {
                        l8 = e9.getLong(n11);
                        n11 = (int)l8;
                        object9 = object3 = Integer.valueOf(n11);
                        n11 = n24;
                    }
                    l8 = e9.getLong(n11);
                    n11 = (int)l8;
                    n12 = 0;
                    string5 = null;
                    if (n11 != 0) {
                        n11 = n25;
                        bl2 = true;
                    } else {
                        bl2 = false;
                        n11 = n25;
                    }
                    n13 = e9.isNull(n11) ? 1 : 0;
                    if (n13 != 0) {
                        n11 = n26;
                        object8 = null;
                    } else {
                        object8 = object3 = e9.n0(n11);
                        n11 = n26;
                    }
                    n13 = e9.isNull(n11) ? 1 : 0;
                    if (n13 != 0) {
                        n11 = n27;
                        object7 = null;
                    } else {
                        object7 = object3 = e9.n0(n11);
                        n11 = n27;
                    }
                    n13 = e9.isNull(n11) ? 1 : 0;
                    if (n13 != 0) {
                        n11 = n28;
                        object6 = null;
                    } else {
                        object6 = object3 = e9.n0(n11);
                        n11 = n28;
                    }
                    long l12 = e9.getLong(n11);
                    n11 = n29;
                    n13 = e9.isNull(n29) ? 1 : 0;
                    if (n13 != 0) {
                        object4 = this;
                        n11 = 0;
                        object3 = null;
                    } else {
                        object3 = e9.n0(n29);
                        object4 = this;
                    }
                    try {
                        boolean bl3;
                        boolean bl4;
                        Object object13;
                        long l13;
                        Object object14;
                        object5 = ((d1)object4).c;
                        ArrayList arrayList = ((b)object5).b((String)object3);
                        n11 = n30;
                        n14 = e9.isNull(n30) ? 1 : 0;
                        if (n14 != 0) {
                            n11 = n31;
                            object14 = null;
                        } else {
                            l13 = e9.getLong(n30);
                            object14 = object3 = Long.valueOf(l13);
                            n11 = n31;
                        }
                        n14 = e9.isNull(n11) ? 1 : 0;
                        if (n14 != 0) {
                            n11 = n32;
                            object13 = null;
                        } else {
                            l13 = e9.getLong(n11);
                            object13 = object3 = Long.valueOf(l13);
                            n11 = n32;
                        }
                        l13 = e9.getLong(n11);
                        n11 = (int)l13;
                        if (n11 != 0) {
                            n11 = n33;
                            bl4 = true;
                        } else {
                            bl4 = false;
                            n11 = n33;
                        }
                        l13 = e9.getLong(n11);
                        n11 = (int)l13;
                        if (n11 != 0) {
                            n11 = n34;
                            bl3 = true;
                        } else {
                            bl3 = false;
                            n11 = n34;
                        }
                        l13 = e9.getLong(n11);
                        n11 = (int)l13;
                        boolean bl5 = n11 != 0;
                        n11 = e9.isNull(n8) ? 1 : 0;
                        if (n11 == 0) {
                            object = e9.n0(n8);
                        }
                        String string21 = object;
                        object = new VideoDetailPlayBean(string19, string20, n9, n10, l10, string18, string17, string16, string15, l11, string14, (Long)object12, (Long)object11, (String)object10, (Integer)object9, bl2, (String)object8, (String)object7, (String)object6, l12, arrayList, (Long)object14, (Long)object13, bl4, bl3, bl5, string21);
                        break block45;
                    }
                    catch (Throwable throwable) {
                        break block44;
                    }
                }
                object4 = this;
            }
            e9.close();
            return object;
        }
        e9.close();
        throw var3_6;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ VideoDetailPlayBean I(int n8, int n9, String string2, z3.b b9) {
        void var5_8;
        z3.e e9;
        block44: {
            Object object;
            block45: {
                long l8;
                int n10;
                int n11;
                long l9;
                int n12;
                Object object2;
                String string3;
                block43: {
                    block42: {
                        string3 = string2;
                        object2 = b9;
                        e9 = b9.D0("SELECT * FROM VIDEO_DETAIL_PLAY WHERE se = ? AND ep = ? AND subjectId = ? ORDER BY timeStamp DESC LIMIT 1");
                        n12 = n8;
                        l9 = n8;
                        n11 = 1;
                        try {
                            e9.c(n11, l9);
                            n12 = 2;
                            n10 = n9;
                            l8 = n9;
                            e9.c(n12, l8);
                            n12 = 3;
                            if (string2 != null) break block42;
                            e9.g(n12);
                            break block43;
                        }
                        catch (Throwable throwable) {
                            d1 d12 = this;
                            break block44;
                        }
                    }
                    e9.j(n12, string2);
                }
                string3 = "subjectId";
                int n13 = k.d(e9, string3);
                object2 = "id";
                n12 = k.d(e9, (String)object2);
                Object object3 = "ep";
                n10 = k.d(e9, (String)object3);
                String string4 = "se";
                int n14 = k.d(e9, string4);
                Object object4 = "progress";
                int n15 = k.d(e9, (String)object4);
                Object object5 = "title";
                int n16 = k.d(e9, (String)object5);
                String string5 = "coverUrl";
                int n17 = k.d(e9, string5);
                String string6 = "thumbnail";
                int n18 = k.d(e9, string6);
                String string7 = "videoUrl";
                int n19 = k.d(e9, string7);
                String string8 = "timeStamp";
                int n20 = k.d(e9, string8);
                String string9 = "subtitleSelectId";
                int n21 = k.d(e9, string9);
                String string10 = "totalDuration";
                int n22 = k.d(e9, string10);
                String string11 = "subjectDurationSeconds";
                int n23 = k.d(e9, string11);
                String string12 = "averageHueLight";
                int n24 = k.d(e9, string12);
                String string13 = "subjectType";
                n9 = n11 = k.d(e9, string13);
                string13 = "hasDelete";
                int n25 = n11 = k.d(e9, string13);
                string13 = "playMode";
                int n26 = n11 = k.d(e9, string13);
                string13 = "downloadUrl";
                int n27 = n11 = k.d(e9, string13);
                string13 = "downloadFilePath";
                int n28 = n11 = k.d(e9, string13);
                string13 = "downloadSize";
                int n29 = n11 = k.d(e9, string13);
                string13 = "dubs";
                int n30 = n11 = k.d(e9, string13);
                string13 = "lastAdStartTimeStamp";
                int n31 = n11 = k.d(e9, string13);
                string13 = "lastAdEndTimeStamp";
                int n32 = n11 = k.d(e9, string13);
                string13 = "rewardPlayed";
                int n33 = n11 = k.d(e9, string13);
                string13 = "rewardUnlock";
                int n34 = n11 = k.d(e9, string13);
                string13 = "rewardFree";
                int n35 = n11 = k.d(e9, string13);
                string13 = "ops";
                n11 = k.d(e9, string13);
                boolean bl = e9.A0();
                object = null;
                if (bl) {
                    Object object6;
                    Object object7;
                    Object object8;
                    boolean bl2;
                    Object object9;
                    Object object10;
                    Object object11;
                    Object object12;
                    String string14;
                    String string15;
                    String string16;
                    String string17;
                    String string18;
                    bl = e9.isNull(n13);
                    String string19 = bl ? null : (string3 = e9.n0(n13));
                    n13 = e9.isNull(n12) ? 1 : 0;
                    String string20 = n13 != 0 ? null : (string3 = e9.n0(n12));
                    l9 = e9.getLong(n10);
                    n13 = (int)l9;
                    l9 = e9.getLong(n14);
                    n12 = (int)l9;
                    long l10 = e9.getLong(n15);
                    n10 = e9.isNull(n16) ? 1 : 0;
                    if (n10 != 0) {
                        string18 = null;
                    } else {
                        object3 = e9.n0(n16);
                        string18 = object3;
                    }
                    n10 = e9.isNull(n17) ? 1 : 0;
                    if (n10 != 0) {
                        string17 = null;
                    } else {
                        object3 = e9.n0(n17);
                        string17 = object3;
                    }
                    n10 = e9.isNull(n18) ? 1 : 0;
                    if (n10 != 0) {
                        string16 = null;
                    } else {
                        object3 = e9.n0(n18);
                        string16 = object3;
                    }
                    n10 = e9.isNull(n19) ? 1 : 0;
                    if (n10 != 0) {
                        string15 = null;
                    } else {
                        object3 = e9.n0(n19);
                        string15 = object3;
                    }
                    long l11 = e9.getLong(n20);
                    n10 = e9.isNull(n21) ? 1 : 0;
                    if (n10 != 0) {
                        string14 = null;
                    } else {
                        object3 = e9.n0(n21);
                        string14 = object3;
                    }
                    n10 = e9.isNull(n22) ? 1 : 0;
                    if (n10 != 0) {
                        object12 = null;
                    } else {
                        l8 = e9.getLong(n22);
                        object12 = object3 = Long.valueOf(l8);
                    }
                    n10 = e9.isNull(n23) ? 1 : 0;
                    if (n10 != 0) {
                        object11 = null;
                    } else {
                        l8 = e9.getLong(n23);
                        object11 = object3 = Long.valueOf(l8);
                    }
                    n10 = e9.isNull(n24) ? 1 : 0;
                    if (n10 != 0) {
                        n10 = n9;
                        object10 = null;
                    } else {
                        object10 = object3 = e9.n0(n24);
                        n10 = n9;
                    }
                    n14 = e9.isNull(n10) ? 1 : 0;
                    if (n14 != 0) {
                        n10 = n25;
                        object9 = null;
                    } else {
                        l8 = e9.getLong(n10);
                        n10 = (int)l8;
                        object9 = object3 = Integer.valueOf(n10);
                        n10 = n25;
                    }
                    l8 = e9.getLong(n10);
                    n10 = (int)l8;
                    n14 = 0;
                    string4 = null;
                    if (n10 != 0) {
                        n10 = n26;
                        bl2 = true;
                    } else {
                        n10 = n26;
                        bl2 = false;
                    }
                    n15 = e9.isNull(n10) ? 1 : 0;
                    if (n15 != 0) {
                        n10 = n27;
                        object8 = null;
                    } else {
                        object8 = object3 = e9.n0(n10);
                        n10 = n27;
                    }
                    n15 = e9.isNull(n10) ? 1 : 0;
                    if (n15 != 0) {
                        n10 = n28;
                        object7 = null;
                    } else {
                        object7 = object3 = e9.n0(n10);
                        n10 = n28;
                    }
                    n15 = e9.isNull(n10) ? 1 : 0;
                    if (n15 != 0) {
                        n10 = n29;
                        object6 = null;
                    } else {
                        object6 = object3 = e9.n0(n10);
                        n10 = n29;
                    }
                    long l12 = e9.getLong(n10);
                    n10 = n30;
                    n15 = e9.isNull(n30) ? 1 : 0;
                    if (n15 != 0) {
                        object4 = this;
                        n10 = 0;
                        object3 = null;
                    } else {
                        object3 = e9.n0(n30);
                        object4 = this;
                    }
                    try {
                        boolean bl3;
                        boolean bl4;
                        Object object13;
                        long l13;
                        Object object14;
                        object5 = ((d1)object4).c;
                        ArrayList arrayList = ((b)object5).b((String)object3);
                        n10 = n31;
                        n16 = e9.isNull(n31) ? 1 : 0;
                        if (n16 != 0) {
                            n10 = n32;
                            object14 = null;
                        } else {
                            l13 = e9.getLong(n31);
                            object14 = object3 = Long.valueOf(l13);
                            n10 = n32;
                        }
                        n16 = e9.isNull(n10) ? 1 : 0;
                        if (n16 != 0) {
                            n10 = n33;
                            object13 = null;
                        } else {
                            l13 = e9.getLong(n10);
                            object13 = object3 = Long.valueOf(l13);
                            n10 = n33;
                        }
                        l13 = e9.getLong(n10);
                        n10 = (int)l13;
                        if (n10 != 0) {
                            n10 = n34;
                            bl4 = true;
                        } else {
                            bl4 = false;
                            n10 = n34;
                        }
                        l13 = e9.getLong(n10);
                        n10 = (int)l13;
                        if (n10 != 0) {
                            n10 = n35;
                            bl3 = true;
                        } else {
                            bl3 = false;
                            n10 = n35;
                        }
                        l13 = e9.getLong(n10);
                        n10 = (int)l13;
                        boolean bl5 = n10 != 0;
                        n10 = e9.isNull(n11) ? 1 : 0;
                        if (n10 == 0) {
                            object = e9.n0(n11);
                        }
                        String string21 = object;
                        object = new VideoDetailPlayBean(string19, string20, n13, n12, l10, string18, string17, string16, string15, l11, string14, (Long)object12, (Long)object11, (String)object10, (Integer)object9, bl2, (String)object8, (String)object7, (String)object6, l12, arrayList, (Long)object14, (Long)object13, bl4, bl3, bl5, string21);
                        break block45;
                    }
                    catch (Throwable throwable) {
                        break block44;
                    }
                }
                object4 = this;
            }
            e9.close();
            return object;
        }
        e9.close();
        throw var5_8;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ VideoDetailPlayBean J(String string2, int n8, int n9, z3.b b9) {
        void var5_8;
        z3.e e9;
        block44: {
            Object object;
            block45: {
                int n10;
                Object object2;
                String string3;
                block43: {
                    string3 = string2;
                    object2 = b9;
                    e9 = b9.D0("SELECT * FROM VIDEO_DETAIL_PLAY WHERE subjectId = ? AND se = ? AND ep = ?");
                    n10 = 1;
                    if (string2 == null) {
                        try {
                            e9.g(n10);
                            break block43;
                        }
                        catch (Throwable throwable) {
                            d1 d12 = this;
                            break block44;
                        }
                    }
                    e9.j(n10, string2);
                }
                int n11 = 2;
                int n12 = n8;
                long l8 = n8;
                e9.c(n11, l8);
                n11 = 3;
                n12 = n9;
                l8 = n9;
                e9.c(n11, l8);
                string3 = "subjectId";
                n11 = k.d(e9, string3);
                String string4 = "id";
                n12 = k.d(e9, string4);
                Object object3 = "ep";
                int n13 = k.d(e9, (String)object3);
                String string5 = "se";
                int n14 = k.d(e9, string5);
                Object object4 = "progress";
                int n15 = k.d(e9, (String)object4);
                Object object5 = "title";
                int n16 = k.d(e9, (String)object5);
                String string6 = "coverUrl";
                int n17 = k.d(e9, string6);
                String string7 = "thumbnail";
                int n18 = k.d(e9, string7);
                String string8 = "videoUrl";
                int n19 = k.d(e9, string8);
                String string9 = "timeStamp";
                int n20 = k.d(e9, string9);
                String string10 = "subtitleSelectId";
                int n21 = k.d(e9, string10);
                String string11 = "totalDuration";
                int n22 = k.d(e9, string11);
                String string12 = "subjectDurationSeconds";
                int n23 = k.d(e9, string12);
                String string13 = "averageHueLight";
                int n24 = k.d(e9, string13);
                object2 = "subjectType";
                int n25 = n10 = k.d(e9, (String)object2);
                object2 = "hasDelete";
                n8 = n10 = k.d(e9, (String)object2);
                object2 = "playMode";
                n9 = n10 = k.d(e9, (String)object2);
                object2 = "downloadUrl";
                int n26 = n10 = k.d(e9, (String)object2);
                object2 = "downloadFilePath";
                int n27 = n10 = k.d(e9, (String)object2);
                object2 = "downloadSize";
                int n28 = n10 = k.d(e9, (String)object2);
                object2 = "dubs";
                int n29 = n10 = k.d(e9, (String)object2);
                object2 = "lastAdStartTimeStamp";
                int n30 = n10 = k.d(e9, (String)object2);
                object2 = "lastAdEndTimeStamp";
                int n31 = n10 = k.d(e9, (String)object2);
                object2 = "rewardPlayed";
                int n32 = n10 = k.d(e9, (String)object2);
                object2 = "rewardUnlock";
                int n33 = n10 = k.d(e9, (String)object2);
                object2 = "rewardFree";
                int n34 = n10 = k.d(e9, (String)object2);
                object2 = "ops";
                n10 = k.d(e9, (String)object2);
                boolean bl = e9.A0();
                object = null;
                if (bl) {
                    Object object6;
                    Object object7;
                    Object object8;
                    boolean bl2;
                    Object object9;
                    Object object10;
                    Object object11;
                    long l9;
                    Object object12;
                    String string14;
                    String string15;
                    String string16;
                    String string17;
                    String string18;
                    bl = e9.isNull(n11);
                    String string19 = bl ? null : (string3 = e9.n0(n11));
                    n11 = e9.isNull(n12) ? 1 : 0;
                    String string20 = n11 != 0 ? null : (string3 = e9.n0(n12));
                    l8 = e9.getLong(n13);
                    n11 = (int)l8;
                    l8 = e9.getLong(n14);
                    n12 = (int)l8;
                    long l10 = e9.getLong(n15);
                    n13 = e9.isNull(n16) ? 1 : 0;
                    if (n13 != 0) {
                        string18 = null;
                    } else {
                        object3 = e9.n0(n16);
                        string18 = object3;
                    }
                    n13 = e9.isNull(n17) ? 1 : 0;
                    if (n13 != 0) {
                        string17 = null;
                    } else {
                        object3 = e9.n0(n17);
                        string17 = object3;
                    }
                    n13 = e9.isNull(n18) ? 1 : 0;
                    if (n13 != 0) {
                        string16 = null;
                    } else {
                        object3 = e9.n0(n18);
                        string16 = object3;
                    }
                    n13 = e9.isNull(n19) ? 1 : 0;
                    if (n13 != 0) {
                        string15 = null;
                    } else {
                        object3 = e9.n0(n19);
                        string15 = object3;
                    }
                    long l11 = e9.getLong(n20);
                    n13 = e9.isNull(n21) ? 1 : 0;
                    if (n13 != 0) {
                        string14 = null;
                    } else {
                        object3 = e9.n0(n21);
                        string14 = object3;
                    }
                    n13 = e9.isNull(n22) ? 1 : 0;
                    if (n13 != 0) {
                        object12 = null;
                    } else {
                        l9 = e9.getLong(n22);
                        object12 = object3 = Long.valueOf(l9);
                    }
                    n13 = e9.isNull(n23) ? 1 : 0;
                    if (n13 != 0) {
                        object11 = null;
                    } else {
                        l9 = e9.getLong(n23);
                        object11 = object3 = Long.valueOf(l9);
                    }
                    n13 = e9.isNull(n24) ? 1 : 0;
                    if (n13 != 0) {
                        n13 = n25;
                        object10 = null;
                    } else {
                        object10 = object3 = e9.n0(n24);
                        n13 = n25;
                    }
                    n14 = e9.isNull(n13) ? 1 : 0;
                    if (n14 != 0) {
                        n13 = n8;
                        object9 = null;
                    } else {
                        l9 = e9.getLong(n13);
                        n13 = (int)l9;
                        object9 = object3 = Integer.valueOf(n13);
                        n13 = n8;
                    }
                    l9 = e9.getLong(n13);
                    n13 = (int)l9;
                    n14 = 0;
                    string5 = null;
                    if (n13 != 0) {
                        n13 = n9;
                        bl2 = true;
                    } else {
                        n13 = n9;
                        bl2 = false;
                    }
                    n15 = e9.isNull(n13) ? 1 : 0;
                    if (n15 != 0) {
                        n13 = n26;
                        object8 = null;
                    } else {
                        object8 = object3 = e9.n0(n13);
                        n13 = n26;
                    }
                    n15 = e9.isNull(n13) ? 1 : 0;
                    if (n15 != 0) {
                        n13 = n27;
                        object7 = null;
                    } else {
                        object7 = object3 = e9.n0(n13);
                        n13 = n27;
                    }
                    n15 = e9.isNull(n13) ? 1 : 0;
                    if (n15 != 0) {
                        n13 = n28;
                        object6 = null;
                    } else {
                        object6 = object3 = e9.n0(n13);
                        n13 = n28;
                    }
                    long l12 = e9.getLong(n13);
                    n13 = n29;
                    n15 = e9.isNull(n29) ? 1 : 0;
                    if (n15 != 0) {
                        object4 = this;
                        n13 = 0;
                        object3 = null;
                    } else {
                        object3 = e9.n0(n29);
                        object4 = this;
                    }
                    try {
                        boolean bl3;
                        boolean bl4;
                        Object object13;
                        long l13;
                        Object object14;
                        object5 = ((d1)object4).c;
                        ArrayList arrayList = ((b)object5).b((String)object3);
                        n13 = n30;
                        n16 = e9.isNull(n30) ? 1 : 0;
                        if (n16 != 0) {
                            n13 = n31;
                            object14 = null;
                        } else {
                            l13 = e9.getLong(n30);
                            object14 = object3 = Long.valueOf(l13);
                            n13 = n31;
                        }
                        n16 = e9.isNull(n13) ? 1 : 0;
                        if (n16 != 0) {
                            n13 = n32;
                            object13 = null;
                        } else {
                            l13 = e9.getLong(n13);
                            object13 = object3 = Long.valueOf(l13);
                            n13 = n32;
                        }
                        l13 = e9.getLong(n13);
                        n13 = (int)l13;
                        if (n13 != 0) {
                            n13 = n33;
                            bl4 = true;
                        } else {
                            bl4 = false;
                            n13 = n33;
                        }
                        l13 = e9.getLong(n13);
                        n13 = (int)l13;
                        if (n13 != 0) {
                            n13 = n34;
                            bl3 = true;
                        } else {
                            bl3 = false;
                            n13 = n34;
                        }
                        l13 = e9.getLong(n13);
                        n13 = (int)l13;
                        boolean bl5 = n13 != 0;
                        n13 = e9.isNull(n10) ? 1 : 0;
                        if (n13 == 0) {
                            object = e9.n0(n10);
                        }
                        String string21 = object;
                        object = new VideoDetailPlayBean(string19, string20, n11, n12, l10, string18, string17, string16, string15, l11, string14, (Long)object12, (Long)object11, (String)object10, (Integer)object9, bl2, (String)object8, (String)object7, (String)object6, l12, arrayList, (Long)object14, (Long)object13, bl4, bl3, bl5, string21);
                        break block45;
                    }
                    catch (Throwable throwable) {
                        break block44;
                    }
                }
                object4 = this;
            }
            e9.close();
            return object;
        }
        e9.close();
        throw var5_8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ List K(String string2, z3.b b9) {
        int n8;
        z3.e e9;
        ArrayList<Object> arrayList;
        String string3;
        block46: {
            Throwable throwable2;
            block47: {
                string3 = string2;
                arrayList = b9;
                e9 = b9.D0("SELECT * FROM VIDEO_DETAIL_PLAY WHERE subjectId = ? ORDER BY timeStamp DESC");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block46;
                    }
                    catch (Throwable throwable2) {
                        break block47;
                    }
                }
                e9.j(n8, string2);
                break block46;
            }
            e9.close();
            throw throwable2;
        }
        string3 = "subjectId";
        int n9 = k.d(e9, string3);
        String string4 = "id";
        int n10 = k.d(e9, string4);
        Object object = "ep";
        int n11 = k.d(e9, (String)object);
        Object object2 = "se";
        int n12 = k.d(e9, (String)object2);
        String string5 = "progress";
        int n13 = k.d(e9, string5);
        Object object3 = "title";
        int n14 = k.d(e9, (String)object3);
        String string6 = "coverUrl";
        int n15 = k.d(e9, string6);
        String string7 = "thumbnail";
        int n16 = k.d(e9, string7);
        String string8 = "videoUrl";
        int n17 = k.d(e9, string8);
        String string9 = "timeStamp";
        int n18 = k.d(e9, string9);
        String string10 = "subtitleSelectId";
        int n19 = k.d(e9, string10);
        String string11 = "totalDuration";
        int n20 = k.d(e9, string11);
        String string12 = "subjectDurationSeconds";
        int n21 = k.d(e9, string12);
        String string13 = "averageHueLight";
        int n22 = k.d(e9, string13);
        arrayList = "subjectType";
        int n23 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "hasDelete";
        int n24 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "playMode";
        int n25 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadUrl";
        int n26 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadFilePath";
        int n27 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadSize";
        int n28 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "dubs";
        int n29 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "lastAdStartTimeStamp";
        int n30 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "lastAdEndTimeStamp";
        int n31 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardPlayed";
        int n32 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardUnlock";
        int n33 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardFree";
        int n34 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = "ops";
        int n35 = n8 = k.d(e9, (String)((Object)arrayList));
        arrayList = new ArrayList<Object>();
        while (true) {
            boolean bl;
            boolean bl2;
            boolean bl3;
            Long l8;
            Object object4;
            int n36;
            int n37;
            String string14;
            String string15;
            String string16;
            boolean bl4;
            long l9;
            Object object5;
            int n38;
            Object object6;
            Object object7;
            long l10;
            Object object8;
            String string17;
            String string18;
            String string19;
            String string20;
            String string21;
            String string22;
            ArrayList<Object> arrayList2;
            String string23;
            int n39;
            if ((n39 = e9.A0()) == 0) {
                e9.close();
                return arrayList;
            }
            n39 = e9.isNull(n9);
            String string24 = null;
            String string25 = n39 != 0 ? null : (string23 = e9.n0(n9));
            n39 = e9.isNull(n10);
            if (n39 != 0) {
                arrayList2 = arrayList;
                n39 = n10;
                string22 = null;
            } else {
                string23 = e9.n0(n10);
                arrayList2 = arrayList;
                string22 = string23;
                n39 = n10;
            }
            long l11 = e9.getLong(n11);
            n8 = (int)l11;
            int n40 = n11;
            long l12 = e9.getLong(n12);
            n10 = (int)l12;
            long l13 = e9.getLong(n13);
            n11 = e9.isNull(n14) ? 1 : 0;
            if (n11 != 0) {
                string21 = null;
            } else {
                object = e9.n0(n14);
                string21 = object;
            }
            n11 = e9.isNull(n15) ? 1 : 0;
            if (n11 != 0) {
                string20 = null;
            } else {
                object = e9.n0(n15);
                string20 = object;
            }
            n11 = e9.isNull(n16) ? 1 : 0;
            if (n11 != 0) {
                string19 = null;
            } else {
                object = e9.n0(n16);
                string19 = object;
            }
            n11 = e9.isNull(n17) ? 1 : 0;
            if (n11 != 0) {
                string18 = null;
            } else {
                object = e9.n0(n17);
                string18 = object;
            }
            long l14 = e9.getLong(n18);
            n11 = e9.isNull(n19) ? 1 : 0;
            if (n11 != 0) {
                string17 = null;
            } else {
                object = e9.n0(n19);
                string17 = object;
            }
            n11 = e9.isNull(n20) ? 1 : 0;
            if (n11 != 0) {
                object8 = null;
            } else {
                l10 = e9.getLong(n20);
                object8 = object = Long.valueOf(l10);
            }
            n11 = e9.isNull(n21) ? 1 : 0;
            if (n11 != 0) {
                object7 = null;
            } else {
                l10 = e9.getLong(n21);
                object7 = object = Long.valueOf(l10);
            }
            n11 = e9.isNull(n22) ? 1 : 0;
            if (n11 != 0) {
                n11 = n23;
                object6 = null;
            } else {
                object6 = object = e9.n0(n22);
                n11 = n23;
            }
            boolean bl5 = e9.isNull(n11);
            if (bl5) {
                n23 = n12;
                n38 = n13;
                n12 = n24;
                object5 = null;
            } else {
                n23 = n12;
                n38 = n13;
                l9 = e9.getLong(n11);
                n12 = (int)l9;
                object5 = object2 = Integer.valueOf(n12);
                n12 = n24;
            }
            n24 = n14;
            long l15 = e9.getLong(n12);
            n13 = (int)l15;
            if (n13 != 0) {
                n13 = n25;
                bl4 = true;
            } else {
                n13 = n25;
                bl4 = false;
            }
            n25 = e9.isNull(n13) ? 1 : 0;
            if (n25 != 0) {
                n14 = n26;
                string16 = null;
            } else {
                String string26;
                string16 = string26 = e9.n0(n13);
                n14 = n26;
            }
            n26 = e9.isNull(n14) ? 1 : 0;
            if (n26 != 0) {
                n26 = n9;
                n9 = n27;
                string15 = null;
            } else {
                String string27;
                string15 = string27 = e9.n0(n14);
                n26 = n9;
                n9 = n27;
            }
            n27 = e9.isNull(n9) ? 1 : 0;
            if (n27 != 0) {
                n27 = n9;
                n9 = n28;
                string14 = null;
            } else {
                String string28;
                string14 = string28 = e9.n0(n9);
                n27 = n9;
                n9 = n28;
            }
            long l16 = e9.getLong(n9);
            n28 = n9;
            n9 = n29;
            n29 = e9.isNull(n29) ? 1 : 0;
            if (n29 != 0) {
                n37 = n9;
                n29 = n11;
                n36 = n12;
                n9 = 0;
                string3 = null;
            } else {
                String string29 = e9.n0(n9);
                n37 = n9;
                n36 = n12;
                string3 = string29;
                n29 = n11;
            }
            object = this;
            object2 = this.c;
            ArrayList arrayList3 = ((b)object2).b(string3);
            n9 = n30;
            n12 = e9.isNull(n30) ? 1 : 0;
            if (n12 != 0) {
                n12 = n31;
                object4 = null;
            } else {
                l10 = e9.getLong(n30);
                object4 = object2 = Long.valueOf(l10);
                n12 = n31;
            }
            n30 = e9.isNull(n12) ? 1 : 0;
            if (n30 != 0) {
                n30 = n9;
                n31 = n12;
                n9 = n32;
                l8 = null;
            } else {
                long l17 = e9.getLong(n12);
                Long l18 = l17;
                n31 = n12;
                l8 = l18;
                n30 = n9;
                n9 = n32;
            }
            long l19 = e9.getLong(n9);
            n11 = (int)l19;
            n32 = n13;
            if (n11 != 0) {
                n11 = n33;
                bl3 = true;
            } else {
                n11 = n33;
                bl3 = false;
            }
            l9 = e9.getLong(n11);
            n12 = (int)l9;
            n33 = n14;
            if (n12 != 0) {
                n12 = n34;
                bl2 = true;
            } else {
                n12 = n34;
                bl2 = false;
            }
            l15 = e9.getLong(n12);
            n13 = (int)l15;
            if (n13 != 0) {
                n13 = n35;
                bl = true;
            } else {
                n13 = n35;
                bl = false;
            }
            n14 = e9.isNull(n13) ? 1 : 0;
            if (n14 == 0) {
                string24 = e9.n0(n13);
            }
            object3 = new VideoDetailPlayBean(string25, string22, n8, n10, l13, string21, string20, string19, string18, l14, string17, (Long)object8, (Long)object7, (String)object6, (Integer)object5, bl4, string16, string15, string14, l16, arrayList3, (Long)object4, l8, bl3, bl2, bl, string24);
            arrayList = arrayList2;
            arrayList2.add(object3);
            n34 = n12;
            n35 = n13;
            n14 = n24;
            n25 = n32;
            n10 = n39;
            n13 = n38;
            n24 = n36;
            n12 = n23;
            n32 = n9;
            n9 = n26;
            n23 = n29;
            n26 = n33;
            n29 = n37;
            n33 = n11;
            n11 = n40;
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ VideoDetailPlayBean L(String string2, z3.b b9) {
        void var3_6;
        z3.e e9;
        block44: {
            Object object;
            block45: {
                int n8;
                Object object2;
                String string3;
                block43: {
                    string3 = string2;
                    object2 = b9;
                    e9 = b9.D0("SELECT * FROM VIDEO_DETAIL_PLAY WHERE dubs LIKE '%' || ? || '%' ORDER BY timeStamp DESC LIMIT 1");
                    n8 = 1;
                    if (string2 == null) {
                        try {
                            e9.g(n8);
                            break block43;
                        }
                        catch (Throwable throwable) {
                            d1 d12 = this;
                            break block44;
                        }
                    }
                    e9.j(n8, string2);
                }
                string3 = "subjectId";
                int n9 = k.d(e9, string3);
                String string4 = "id";
                int n10 = k.d(e9, string4);
                Object object3 = "ep";
                int n11 = k.d(e9, (String)object3);
                String string5 = "se";
                int n12 = k.d(e9, string5);
                Object object4 = "progress";
                int n13 = k.d(e9, (String)object4);
                Object object5 = "title";
                int n14 = k.d(e9, (String)object5);
                String string6 = "coverUrl";
                int n15 = k.d(e9, string6);
                String string7 = "thumbnail";
                int n16 = k.d(e9, string7);
                String string8 = "videoUrl";
                int n17 = k.d(e9, string8);
                String string9 = "timeStamp";
                int n18 = k.d(e9, string9);
                String string10 = "subtitleSelectId";
                int n19 = k.d(e9, string10);
                String string11 = "totalDuration";
                int n20 = k.d(e9, string11);
                String string12 = "subjectDurationSeconds";
                int n21 = k.d(e9, string12);
                String string13 = "averageHueLight";
                int n22 = k.d(e9, string13);
                object2 = "subjectType";
                int n23 = n8 = k.d(e9, (String)object2);
                object2 = "hasDelete";
                int n24 = n8 = k.d(e9, (String)object2);
                object2 = "playMode";
                int n25 = n8 = k.d(e9, (String)object2);
                object2 = "downloadUrl";
                int n26 = n8 = k.d(e9, (String)object2);
                object2 = "downloadFilePath";
                int n27 = n8 = k.d(e9, (String)object2);
                object2 = "downloadSize";
                int n28 = n8 = k.d(e9, (String)object2);
                object2 = "dubs";
                int n29 = n8 = k.d(e9, (String)object2);
                object2 = "lastAdStartTimeStamp";
                int n30 = n8 = k.d(e9, (String)object2);
                object2 = "lastAdEndTimeStamp";
                int n31 = n8 = k.d(e9, (String)object2);
                object2 = "rewardPlayed";
                int n32 = n8 = k.d(e9, (String)object2);
                object2 = "rewardUnlock";
                int n33 = n8 = k.d(e9, (String)object2);
                object2 = "rewardFree";
                int n34 = n8 = k.d(e9, (String)object2);
                object2 = "ops";
                n8 = k.d(e9, (String)object2);
                boolean bl = e9.A0();
                object = null;
                if (bl) {
                    Object object6;
                    Object object7;
                    Object object8;
                    boolean bl2;
                    Object object9;
                    Object object10;
                    Object object11;
                    long l8;
                    Object object12;
                    String string14;
                    String string15;
                    String string16;
                    String string17;
                    String string18;
                    bl = e9.isNull(n9);
                    String string19 = bl ? null : (string3 = e9.n0(n9));
                    n9 = e9.isNull(n10) ? 1 : 0;
                    String string20 = n9 != 0 ? null : (string3 = e9.n0(n10));
                    long l9 = e9.getLong(n11);
                    n9 = (int)l9;
                    l9 = e9.getLong(n12);
                    n10 = (int)l9;
                    long l10 = e9.getLong(n13);
                    n11 = e9.isNull(n14) ? 1 : 0;
                    if (n11 != 0) {
                        string18 = null;
                    } else {
                        object3 = e9.n0(n14);
                        string18 = object3;
                    }
                    n11 = e9.isNull(n15) ? 1 : 0;
                    if (n11 != 0) {
                        string17 = null;
                    } else {
                        object3 = e9.n0(n15);
                        string17 = object3;
                    }
                    n11 = e9.isNull(n16) ? 1 : 0;
                    if (n11 != 0) {
                        string16 = null;
                    } else {
                        object3 = e9.n0(n16);
                        string16 = object3;
                    }
                    n11 = e9.isNull(n17) ? 1 : 0;
                    if (n11 != 0) {
                        string15 = null;
                    } else {
                        object3 = e9.n0(n17);
                        string15 = object3;
                    }
                    long l11 = e9.getLong(n18);
                    n11 = e9.isNull(n19) ? 1 : 0;
                    if (n11 != 0) {
                        string14 = null;
                    } else {
                        object3 = e9.n0(n19);
                        string14 = object3;
                    }
                    n11 = e9.isNull(n20) ? 1 : 0;
                    if (n11 != 0) {
                        object12 = null;
                    } else {
                        l8 = e9.getLong(n20);
                        object12 = object3 = Long.valueOf(l8);
                    }
                    n11 = e9.isNull(n21) ? 1 : 0;
                    if (n11 != 0) {
                        object11 = null;
                    } else {
                        l8 = e9.getLong(n21);
                        object11 = object3 = Long.valueOf(l8);
                    }
                    n11 = e9.isNull(n22) ? 1 : 0;
                    if (n11 != 0) {
                        n11 = n23;
                        object10 = null;
                    } else {
                        object10 = object3 = e9.n0(n22);
                        n11 = n23;
                    }
                    n12 = e9.isNull(n11) ? 1 : 0;
                    if (n12 != 0) {
                        n11 = n24;
                        object9 = null;
                    } else {
                        l8 = e9.getLong(n11);
                        n11 = (int)l8;
                        object9 = object3 = Integer.valueOf(n11);
                        n11 = n24;
                    }
                    l8 = e9.getLong(n11);
                    n11 = (int)l8;
                    n12 = 0;
                    string5 = null;
                    if (n11 != 0) {
                        n11 = n25;
                        bl2 = true;
                    } else {
                        bl2 = false;
                        n11 = n25;
                    }
                    n13 = e9.isNull(n11) ? 1 : 0;
                    if (n13 != 0) {
                        n11 = n26;
                        object8 = null;
                    } else {
                        object8 = object3 = e9.n0(n11);
                        n11 = n26;
                    }
                    n13 = e9.isNull(n11) ? 1 : 0;
                    if (n13 != 0) {
                        n11 = n27;
                        object7 = null;
                    } else {
                        object7 = object3 = e9.n0(n11);
                        n11 = n27;
                    }
                    n13 = e9.isNull(n11) ? 1 : 0;
                    if (n13 != 0) {
                        n11 = n28;
                        object6 = null;
                    } else {
                        object6 = object3 = e9.n0(n11);
                        n11 = n28;
                    }
                    long l12 = e9.getLong(n11);
                    n11 = n29;
                    n13 = e9.isNull(n29) ? 1 : 0;
                    if (n13 != 0) {
                        object4 = this;
                        n11 = 0;
                        object3 = null;
                    } else {
                        object3 = e9.n0(n29);
                        object4 = this;
                    }
                    try {
                        boolean bl3;
                        boolean bl4;
                        Object object13;
                        long l13;
                        Object object14;
                        object5 = ((d1)object4).c;
                        ArrayList arrayList = ((b)object5).b((String)object3);
                        n11 = n30;
                        n14 = e9.isNull(n30) ? 1 : 0;
                        if (n14 != 0) {
                            n11 = n31;
                            object14 = null;
                        } else {
                            l13 = e9.getLong(n30);
                            object14 = object3 = Long.valueOf(l13);
                            n11 = n31;
                        }
                        n14 = e9.isNull(n11) ? 1 : 0;
                        if (n14 != 0) {
                            n11 = n32;
                            object13 = null;
                        } else {
                            l13 = e9.getLong(n11);
                            object13 = object3 = Long.valueOf(l13);
                            n11 = n32;
                        }
                        l13 = e9.getLong(n11);
                        n11 = (int)l13;
                        if (n11 != 0) {
                            n11 = n33;
                            bl4 = true;
                        } else {
                            bl4 = false;
                            n11 = n33;
                        }
                        l13 = e9.getLong(n11);
                        n11 = (int)l13;
                        if (n11 != 0) {
                            n11 = n34;
                            bl3 = true;
                        } else {
                            bl3 = false;
                            n11 = n34;
                        }
                        l13 = e9.getLong(n11);
                        n11 = (int)l13;
                        boolean bl5 = n11 != 0;
                        n11 = e9.isNull(n8) ? 1 : 0;
                        if (n11 == 0) {
                            object = e9.n0(n8);
                        }
                        String string21 = object;
                        object = new VideoDetailPlayBean(string19, string20, n9, n10, l10, string18, string17, string16, string15, l11, string14, (Long)object12, (Long)object11, (String)object10, (Integer)object9, bl2, (String)object8, (String)object7, (String)object6, l12, arrayList, (Long)object14, (Long)object13, bl4, bl3, bl5, string21);
                        break block45;
                    }
                    catch (Throwable throwable) {
                        break block44;
                    }
                }
                object4 = this;
            }
            e9.close();
            return object;
        }
        e9.close();
        throw var3_6;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ List M(int n8, int n9, z3.b b9) {
        Throwable throwable2;
        AutoCloseable autoCloseable;
        block44: {
            ArrayList<Object> arrayList = "SELECT * FROM VIDEO_DETAIL_PLAY WHERE coverUrl IS NOT NULL AND rowid IN (SELECT rowid FROM (SELECT rowid, subjectId, MAX(timeStamp) as maxTimeStamp FROM VIDEO_DETAIL_PLAY WHERE coverUrl IS NOT NULL GROUP BY subjectId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?;";
            autoCloseable = b9;
            autoCloseable = b9.D0((String)((Object)arrayList));
            int n10 = n8;
            long l8 = n8;
            n10 = 1;
            try {
                int n11;
                autoCloseable.c(n10, l8);
                int n12 = 2;
                int n13 = n9;
                long l9 = n9;
                autoCloseable.c(n12, l9);
                String string2 = "subjectId";
                n12 = k.d((z3.e)autoCloseable, string2);
                String string3 = "id";
                n13 = k.d((z3.e)autoCloseable, string3);
                Object object = "ep";
                int n14 = k.d((z3.e)autoCloseable, (String)object);
                Object object2 = "se";
                int n15 = k.d((z3.e)autoCloseable, (String)object2);
                Object object3 = "progress";
                int n16 = k.d((z3.e)autoCloseable, (String)object3);
                String string4 = "title";
                int n17 = k.d((z3.e)autoCloseable, string4);
                String string5 = "coverUrl";
                int n18 = k.d((z3.e)autoCloseable, string5);
                String string6 = "thumbnail";
                int n19 = k.d((z3.e)autoCloseable, string6);
                String string7 = "videoUrl";
                int n20 = k.d((z3.e)autoCloseable, string7);
                String string8 = "timeStamp";
                int n21 = k.d((z3.e)autoCloseable, string8);
                String string9 = "subtitleSelectId";
                int n22 = k.d((z3.e)autoCloseable, string9);
                String string10 = "totalDuration";
                int n23 = k.d((z3.e)autoCloseable, string10);
                String string11 = "subjectDurationSeconds";
                int n24 = k.d((z3.e)autoCloseable, string11);
                String string12 = "averageHueLight";
                int n25 = k.d((z3.e)autoCloseable, string12);
                arrayList = "subjectType";
                n9 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "hasDelete";
                int n26 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "playMode";
                int n27 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadUrl";
                int n28 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadFilePath";
                int n29 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadSize";
                int n30 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "dubs";
                int n31 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "lastAdStartTimeStamp";
                int n32 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "lastAdEndTimeStamp";
                int n33 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardPlayed";
                int n34 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardUnlock";
                int n35 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardFree";
                int n36 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "ops";
                int n37 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = new ArrayList<Object>();
                while ((n11 = autoCloseable.A0()) != 0) {
                    boolean bl;
                    boolean bl2;
                    boolean bl3;
                    Long l10;
                    Object object4;
                    int n38;
                    int n39;
                    String string13;
                    String string14;
                    String string15;
                    boolean bl4;
                    long l11;
                    Object object5;
                    int n40;
                    Object object6;
                    Object object7;
                    long l12;
                    Object object8;
                    String string16;
                    String string17;
                    String string18;
                    String string19;
                    String string20;
                    String string21;
                    int n41;
                    String string22;
                    n11 = autoCloseable.isNull(n12);
                    String string23 = null;
                    String string24 = n11 != 0 ? null : (string22 = autoCloseable.n0(n12));
                    n11 = autoCloseable.isNull(n13);
                    if (n11 != 0) {
                        n11 = n12;
                        n41 = n13;
                        string21 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n41 = n13;
                        string21 = string22;
                        n11 = n12;
                    }
                    l8 = autoCloseable.getLong(n14);
                    n12 = (int)l8;
                    int n42 = n14;
                    l9 = autoCloseable.getLong(n15);
                    n13 = (int)l9;
                    long l13 = autoCloseable.getLong(n16);
                    n14 = autoCloseable.isNull(n17) ? 1 : 0;
                    if (n14 != 0) {
                        string20 = null;
                    } else {
                        object = autoCloseable.n0(n17);
                        string20 = object;
                    }
                    n14 = autoCloseable.isNull(n18) ? 1 : 0;
                    if (n14 != 0) {
                        string19 = null;
                    } else {
                        object = autoCloseable.n0(n18);
                        string19 = object;
                    }
                    n14 = autoCloseable.isNull(n19) ? 1 : 0;
                    if (n14 != 0) {
                        string18 = null;
                    } else {
                        object = autoCloseable.n0(n19);
                        string18 = object;
                    }
                    n14 = autoCloseable.isNull(n20) ? 1 : 0;
                    if (n14 != 0) {
                        string17 = null;
                    } else {
                        object = autoCloseable.n0(n20);
                        string17 = object;
                    }
                    long l14 = autoCloseable.getLong(n21);
                    n14 = autoCloseable.isNull(n22) ? 1 : 0;
                    if (n14 != 0) {
                        string16 = null;
                    } else {
                        object = autoCloseable.n0(n22);
                        string16 = object;
                    }
                    n14 = autoCloseable.isNull(n23) ? 1 : 0;
                    if (n14 != 0) {
                        object8 = null;
                    } else {
                        l12 = autoCloseable.getLong(n23);
                        object8 = object = Long.valueOf(l12);
                    }
                    n14 = autoCloseable.isNull(n24) ? 1 : 0;
                    if (n14 != 0) {
                        object7 = null;
                    } else {
                        l12 = autoCloseable.getLong(n24);
                        object7 = object = Long.valueOf(l12);
                    }
                    n14 = autoCloseable.isNull(n25) ? 1 : 0;
                    if (n14 != 0) {
                        n14 = n9;
                        object6 = null;
                    } else {
                        object6 = object = autoCloseable.n0(n25);
                        n14 = n9;
                    }
                    boolean bl5 = autoCloseable.isNull(n14);
                    if (bl5) {
                        n9 = n15;
                        n40 = n16;
                        object5 = null;
                    } else {
                        n9 = n15;
                        n40 = n16;
                        l11 = autoCloseable.getLong(n14);
                        n15 = (int)l11;
                        object5 = object2 = Integer.valueOf(n15);
                    }
                    n15 = n26;
                    n26 = n17;
                    long l15 = autoCloseable.getLong(n15);
                    n16 = (int)l15;
                    if (n16 != 0) {
                        n16 = n27;
                        bl4 = true;
                    } else {
                        n16 = n27;
                        bl4 = false;
                    }
                    n27 = autoCloseable.isNull(n16) ? 1 : 0;
                    if (n27 != 0) {
                        n17 = n28;
                        string15 = null;
                    } else {
                        String string25;
                        string15 = string25 = autoCloseable.n0(n16);
                        n17 = n28;
                    }
                    n28 = autoCloseable.isNull(n17) ? 1 : 0;
                    if (n28 != 0) {
                        n28 = n14;
                        n14 = n29;
                        string14 = null;
                    } else {
                        String string26;
                        string14 = string26 = autoCloseable.n0(n17);
                        n28 = n14;
                        n14 = n29;
                    }
                    n29 = autoCloseable.isNull(n14) ? 1 : 0;
                    if (n29 != 0) {
                        n29 = n14;
                        n14 = n30;
                        string13 = null;
                    } else {
                        String string27;
                        string13 = string27 = autoCloseable.n0(n14);
                        n29 = n14;
                        n14 = n30;
                    }
                    long l16 = autoCloseable.getLong(n14);
                    n30 = n14;
                    n14 = n31;
                    n31 = autoCloseable.isNull(n31) ? 1 : 0;
                    if (n31 != 0) {
                        n39 = n14;
                        n31 = n15;
                        n38 = n16;
                        n14 = 0;
                        object = null;
                    } else {
                        String string28 = autoCloseable.n0(n14);
                        n39 = n14;
                        n38 = n16;
                        object = string28;
                        n31 = n15;
                    }
                    object2 = this;
                    object3 = this.c;
                    ArrayList arrayList2 = ((b)object3).b((String)object);
                    n14 = n32;
                    n16 = autoCloseable.isNull(n32) ? 1 : 0;
                    if (n16 != 0) {
                        n16 = n33;
                        object4 = null;
                    } else {
                        l12 = autoCloseable.getLong(n32);
                        object4 = object3 = Long.valueOf(l12);
                        n16 = n33;
                    }
                    n32 = autoCloseable.isNull(n16) ? 1 : 0;
                    if (n32 != 0) {
                        n32 = n14;
                        n33 = n16;
                        n14 = n34;
                        l10 = null;
                    } else {
                        long l17 = autoCloseable.getLong(n16);
                        Long l18 = l17;
                        n33 = n16;
                        l10 = l18;
                        n32 = n14;
                        n14 = n34;
                    }
                    l11 = autoCloseable.getLong(n14);
                    n15 = (int)l11;
                    n34 = n17;
                    if (n15 != 0) {
                        n15 = n35;
                        bl3 = true;
                    } else {
                        n15 = n35;
                        bl3 = false;
                    }
                    l15 = autoCloseable.getLong(n15);
                    n16 = (int)l15;
                    n17 = n14;
                    n35 = n15;
                    if (n16 != 0) {
                        n16 = n36;
                        bl2 = true;
                    } else {
                        n16 = n36;
                        bl2 = false;
                    }
                    long l19 = autoCloseable.getLong(n16);
                    n14 = (int)l19;
                    if (n14 != 0) {
                        n14 = n37;
                        bl = true;
                    } else {
                        n14 = n37;
                        bl = false;
                    }
                    n15 = autoCloseable.isNull(n14) ? 1 : 0;
                    if (n15 == 0) {
                        string23 = autoCloseable.n0(n14);
                    }
                    object2 = new VideoDetailPlayBean(string24, string21, n12, n13, l13, string20, string19, string18, string17, l14, string16, (Long)object8, (Long)object7, (String)object6, (Integer)object5, bl4, string15, string14, string13, l16, arrayList2, (Long)object4, l10, bl3, bl2, bl, string23);
                    arrayList.add(object2);
                    n15 = n9;
                    n37 = n14;
                    n36 = n16;
                    n9 = n28;
                    n28 = n34;
                    n12 = n11;
                    n13 = n41;
                    n14 = n42;
                    n16 = n40;
                    n27 = n38;
                    n34 = n17;
                    n17 = n26;
                    n26 = n31;
                    n31 = n39;
                }
            }
            catch (Throwable throwable2) {
                break block44;
            }
            autoCloseable.close();
            return arrayList;
        }
        autoCloseable.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Long N(String string2, z3.b autoCloseable) {
        Throwable throwable2;
        block6: {
            int n8;
            Object object;
            block5: {
                object = "SELECT SUM(progress) AS totalProgress FROM VIDEO_DETAIL_PLAY WHERE subjectId = ?";
                autoCloseable = autoCloseable.D0((String)object);
                n8 = 1;
                if (string2 == null) {
                    try {
                        autoCloseable.g(n8);
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                autoCloseable.j(n8, string2);
            }
            boolean bl = autoCloseable.A0();
            n8 = 0;
            object = null;
            if (bl) {
                bl = false;
                string2 = null;
                boolean bl2 = autoCloseable.isNull(0);
                if (!bl2) {
                    long l8 = autoCloseable.getLong(0);
                    object = l8;
                }
            }
            autoCloseable.close();
            return object;
        }
        autoCloseable.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ List O(int n8, int n9, int n10, z3.b b9) {
        Throwable throwable2;
        AutoCloseable autoCloseable;
        block44: {
            ArrayList<Object> arrayList = "SELECT * FROM VIDEO_DETAIL_PLAY WHERE coverUrl IS NOT NULL AND subjectType=? AND subjectDurationSeconds > 0 AND rowid IN (SELECT rowid FROM (SELECT rowid, subjectId, MAX(timeStamp) as maxTimeStamp FROM VIDEO_DETAIL_PLAY WHERE coverUrl IS NOT NULL GROUP BY subjectId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?;";
            autoCloseable = b9;
            autoCloseable = b9.D0((String)((Object)arrayList));
            int n11 = n8;
            long l8 = n8;
            n11 = 1;
            try {
                int n12;
                autoCloseable.c(n11, l8);
                int n13 = 2;
                int n14 = n9;
                long l9 = n9;
                autoCloseable.c(n13, l9);
                n13 = 3;
                n14 = n10;
                l9 = n10;
                autoCloseable.c(n13, l9);
                String string2 = "subjectId";
                n13 = k.d((z3.e)autoCloseable, string2);
                String string3 = "id";
                n14 = k.d((z3.e)autoCloseable, string3);
                Object object = "ep";
                int n15 = k.d((z3.e)autoCloseable, (String)object);
                Object object2 = "se";
                int n16 = k.d((z3.e)autoCloseable, (String)object2);
                Object object3 = "progress";
                int n17 = k.d((z3.e)autoCloseable, (String)object3);
                String string4 = "title";
                int n18 = k.d((z3.e)autoCloseable, string4);
                String string5 = "coverUrl";
                int n19 = k.d((z3.e)autoCloseable, string5);
                String string6 = "thumbnail";
                int n20 = k.d((z3.e)autoCloseable, string6);
                String string7 = "videoUrl";
                int n21 = k.d((z3.e)autoCloseable, string7);
                String string8 = "timeStamp";
                int n22 = k.d((z3.e)autoCloseable, string8);
                String string9 = "subtitleSelectId";
                int n23 = k.d((z3.e)autoCloseable, string9);
                String string10 = "totalDuration";
                int n24 = k.d((z3.e)autoCloseable, string10);
                String string11 = "subjectDurationSeconds";
                int n25 = k.d((z3.e)autoCloseable, string11);
                String string12 = "averageHueLight";
                int n26 = k.d((z3.e)autoCloseable, string12);
                arrayList = "subjectType";
                n9 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "hasDelete";
                n10 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "playMode";
                int n27 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadUrl";
                int n28 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadFilePath";
                int n29 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadSize";
                int n30 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "dubs";
                int n31 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "lastAdStartTimeStamp";
                int n32 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "lastAdEndTimeStamp";
                int n33 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardPlayed";
                int n34 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardUnlock";
                int n35 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardFree";
                int n36 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "ops";
                int n37 = n11 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = new ArrayList<Object>();
                while ((n12 = autoCloseable.A0()) != 0) {
                    boolean bl;
                    boolean bl2;
                    boolean bl3;
                    Long l10;
                    Object object4;
                    int n38;
                    int n39;
                    String string13;
                    String string14;
                    Object object5;
                    String string15;
                    boolean bl4;
                    long l11;
                    Object object6;
                    int n40;
                    Object object7;
                    Object object8;
                    long l12;
                    Object object9;
                    String string16;
                    String string17;
                    String string18;
                    String string19;
                    String string20;
                    String string21;
                    int n41;
                    String string22;
                    n12 = autoCloseable.isNull(n13);
                    String string23 = null;
                    String string24 = n12 != 0 ? null : (string22 = autoCloseable.n0(n13));
                    n12 = autoCloseable.isNull(n14);
                    if (n12 != 0) {
                        n12 = n13;
                        n41 = n14;
                        string21 = null;
                    } else {
                        string22 = autoCloseable.n0(n14);
                        n41 = n14;
                        string21 = string22;
                        n12 = n13;
                    }
                    l8 = autoCloseable.getLong(n15);
                    n13 = (int)l8;
                    int n42 = n15;
                    l9 = autoCloseable.getLong(n16);
                    n14 = (int)l9;
                    long l13 = autoCloseable.getLong(n17);
                    n15 = autoCloseable.isNull(n18) ? 1 : 0;
                    if (n15 != 0) {
                        string20 = null;
                    } else {
                        object = autoCloseable.n0(n18);
                        string20 = object;
                    }
                    n15 = autoCloseable.isNull(n19) ? 1 : 0;
                    if (n15 != 0) {
                        string19 = null;
                    } else {
                        object = autoCloseable.n0(n19);
                        string19 = object;
                    }
                    n15 = autoCloseable.isNull(n20) ? 1 : 0;
                    if (n15 != 0) {
                        string18 = null;
                    } else {
                        object = autoCloseable.n0(n20);
                        string18 = object;
                    }
                    n15 = autoCloseable.isNull(n21) ? 1 : 0;
                    if (n15 != 0) {
                        string17 = null;
                    } else {
                        object = autoCloseable.n0(n21);
                        string17 = object;
                    }
                    long l14 = autoCloseable.getLong(n22);
                    n15 = autoCloseable.isNull(n23) ? 1 : 0;
                    if (n15 != 0) {
                        string16 = null;
                    } else {
                        object = autoCloseable.n0(n23);
                        string16 = object;
                    }
                    n15 = autoCloseable.isNull(n24) ? 1 : 0;
                    if (n15 != 0) {
                        object9 = null;
                    } else {
                        l12 = autoCloseable.getLong(n24);
                        object9 = object = Long.valueOf(l12);
                    }
                    n15 = autoCloseable.isNull(n25) ? 1 : 0;
                    if (n15 != 0) {
                        object8 = null;
                    } else {
                        l12 = autoCloseable.getLong(n25);
                        object8 = object = Long.valueOf(l12);
                    }
                    n15 = autoCloseable.isNull(n26) ? 1 : 0;
                    if (n15 != 0) {
                        n15 = n9;
                        object7 = null;
                    } else {
                        object7 = object = autoCloseable.n0(n26);
                        n15 = n9;
                    }
                    boolean bl5 = autoCloseable.isNull(n15);
                    if (bl5) {
                        n9 = n16;
                        n40 = n17;
                        object6 = null;
                    } else {
                        n9 = n16;
                        n40 = n17;
                        l11 = autoCloseable.getLong(n15);
                        n16 = (int)l11;
                        object6 = object2 = Integer.valueOf(n16);
                    }
                    n16 = n10;
                    n10 = n18;
                    long l15 = autoCloseable.getLong(n16);
                    n17 = (int)l15;
                    if (n17 != 0) {
                        n17 = n27;
                        bl4 = true;
                    } else {
                        n17 = n27;
                        bl4 = false;
                    }
                    bl5 = autoCloseable.isNull(n17);
                    if (bl5) {
                        n18 = n28;
                        string15 = null;
                    } else {
                        object5 = autoCloseable.n0(n17);
                        n18 = n28;
                        string15 = object5;
                    }
                    n28 = autoCloseable.isNull(n18) ? 1 : 0;
                    if (n28 != 0) {
                        n28 = n15;
                        n15 = n29;
                        string14 = null;
                    } else {
                        String string25;
                        string14 = string25 = autoCloseable.n0(n18);
                        n28 = n15;
                        n15 = n29;
                    }
                    n29 = autoCloseable.isNull(n15) ? 1 : 0;
                    if (n29 != 0) {
                        n29 = n15;
                        n15 = n30;
                        string13 = null;
                    } else {
                        String string26;
                        string13 = string26 = autoCloseable.n0(n15);
                        n29 = n15;
                        n15 = n30;
                    }
                    long l16 = autoCloseable.getLong(n15);
                    n30 = n15;
                    n15 = n31;
                    n31 = autoCloseable.isNull(n31) ? 1 : 0;
                    if (n31 != 0) {
                        n39 = n15;
                        n31 = n16;
                        n38 = n17;
                        n15 = 0;
                        object = null;
                    } else {
                        String string27 = autoCloseable.n0(n15);
                        n39 = n15;
                        n38 = n17;
                        object = string27;
                        n31 = n16;
                    }
                    object2 = this;
                    object3 = this.c;
                    ArrayList arrayList2 = ((b)object3).b((String)object);
                    n15 = n32;
                    n17 = autoCloseable.isNull(n32) ? 1 : 0;
                    if (n17 != 0) {
                        n17 = n33;
                        object4 = null;
                    } else {
                        l12 = autoCloseable.getLong(n32);
                        object4 = object3 = Long.valueOf(l12);
                        n17 = n33;
                    }
                    n32 = autoCloseable.isNull(n17) ? 1 : 0;
                    if (n32 != 0) {
                        n32 = n15;
                        n33 = n17;
                        n15 = n34;
                        l10 = null;
                    } else {
                        long l17 = autoCloseable.getLong(n17);
                        Long l18 = l17;
                        n33 = n17;
                        l10 = l18;
                        n32 = n15;
                        n15 = n34;
                    }
                    l11 = autoCloseable.getLong(n15);
                    n16 = (int)l11;
                    n34 = n18;
                    if (n16 != 0) {
                        n16 = n35;
                        bl3 = true;
                    } else {
                        n16 = n35;
                        bl3 = false;
                    }
                    l15 = autoCloseable.getLong(n16);
                    n17 = (int)l15;
                    n18 = n15;
                    n35 = n16;
                    if (n17 != 0) {
                        n17 = n36;
                        bl2 = true;
                    } else {
                        n17 = n36;
                        bl2 = false;
                    }
                    long l19 = autoCloseable.getLong(n17);
                    n15 = (int)l19;
                    if (n15 != 0) {
                        n15 = n37;
                        bl = true;
                    } else {
                        n15 = n37;
                        bl = false;
                    }
                    n16 = autoCloseable.isNull(n15) ? 1 : 0;
                    if (n16 == 0) {
                        string23 = autoCloseable.n0(n15);
                    }
                    object5 = object2;
                    object2 = new VideoDetailPlayBean(string24, string21, n13, n14, l13, string20, string19, string18, string17, l14, string16, (Long)object9, (Long)object8, (String)object7, (Integer)object6, bl4, string15, string14, string13, l16, arrayList2, (Long)object4, l10, bl3, bl2, bl, string23);
                    arrayList.add(object2);
                    n16 = n9;
                    n37 = n15;
                    n36 = n17;
                    n9 = n28;
                    n28 = n34;
                    n13 = n12;
                    n14 = n41;
                    n15 = n42;
                    n17 = n40;
                    n27 = n38;
                    n34 = n18;
                    n18 = n10;
                    n10 = n31;
                    n31 = n39;
                }
            }
            catch (Throwable throwable2) {
                break block44;
            }
            autoCloseable.close();
            return arrayList;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit P(VideoDetailPlayBean videoDetailPlayBean, z3.b b9) {
        this.b.d(b9, videoDetailPlayBean);
        return Unit.a;
    }

    private /* synthetic */ Unit Q(VideoDetailPlayBean videoDetailPlayBean, z3.b b9) {
        this.e.c(b9, videoDetailPlayBean);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Unit R(String object, String string2, z3.b autoCloseable) {
        Throwable throwable2;
        block6: {
            block5: {
                String string3 = "UPDATE VIDEO_DETAIL_PLAY SET subtitleSelectId = ? WHERE subjectId = ? ";
                autoCloseable = autoCloseable.D0(string3);
                int n8 = 1;
                if (object == null) {
                    try {
                        autoCloseable.g(n8);
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                autoCloseable.j(n8, (String)object);
            }
            int n9 = 2;
            if (string2 == null) {
                autoCloseable.g(n9);
            } else {
                autoCloseable.j(n9, string2);
            }
            autoCloseable.A0();
            object = Unit.a;
            autoCloseable.close();
            return object;
        }
        autoCloseable.close();
        throw throwable2;
    }

    public static /* synthetic */ VideoDetailPlayBean q(d1 d12, String string2, int n8, int n9, z3.b b9) {
        return d12.J(string2, n8, n9, b9);
    }

    public static /* synthetic */ Unit r(String string2, String string3, z3.b b9) {
        return d1.R(string2, string3, b9);
    }

    public static /* synthetic */ List s(d1 d12, int n8, int n9, z3.b b9) {
        return d12.M(n8, n9, b9);
    }

    public static /* synthetic */ Unit t(d1 d12, VideoDetailPlayBean videoDetailPlayBean, z3.b b9) {
        return d12.F(videoDetailPlayBean, b9);
    }

    public static /* synthetic */ List u(d1 d12, String string2, z3.b b9) {
        return d12.K(string2, b9);
    }

    public static /* synthetic */ VideoDetailPlayBean v(d1 d12, int n8, int n9, String string2, z3.b b9) {
        return d12.I(n8, n9, string2, b9);
    }

    public static /* synthetic */ Unit w(d1 d12, VideoDetailPlayBean videoDetailPlayBean, z3.b b9) {
        return d12.Q(videoDetailPlayBean, b9);
    }

    public static /* synthetic */ List x(d1 d12, int n8, int n9, int n10, z3.b b9) {
        return d12.O(n8, n9, n10, b9);
    }

    public static /* synthetic */ VideoDetailPlayBean y(d1 d12, String string2, z3.b b9) {
        return d12.H(string2, b9);
    }

    public static /* synthetic */ Unit z(z3.b b9) {
        return d1.G(b9);
    }

    public Object a(Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        c1 c12 = new c1();
        return androidx.room.util.b.f(roomDatabase, false, true, c12, continuation);
    }

    public Object b(String string2, String string3, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        t0 t02 = new t0(string3, string2);
        return androidx.room.util.b.f(roomDatabase, false, true, t02, continuation);
    }

    public Object c(String string2, Continuation continuation) {
        return VideoDetailPlayDao$DefaultImpls.a(this, string2, continuation);
    }

    public Object d(int n8, int n9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        w0 w02 = new w0(this, n9, n8);
        return androidx.room.util.b.f(roomDatabase, true, false, w02, continuation);
    }

    public Object e(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        a1 a12 = new a1(this, string2);
        return androidx.room.util.b.f(roomDatabase, true, false, a12, continuation);
    }

    public Object f(String string2, int n8, int n9, long l8, long l9, Continuation continuation) {
        return VideoDetailPlayDao$DefaultImpls.c(this, string2, n8, n9, l8, l9, continuation);
    }

    public Object g(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        z0 z02 = new z0(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, z02, continuation);
    }

    public Object h(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        videoDetailPlayBean.getClass();
        RoomDatabase roomDatabase = this.a;
        s0 s02 = new s0(this, videoDetailPlayBean);
        return androidx.room.util.b.f(roomDatabase, false, true, s02, continuation);
    }

    public Object i(int n8, int n9, int n10, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        v0 v02 = new v0(this, n10, n9, n8);
        return androidx.room.util.b.f(roomDatabase, true, false, v02, continuation);
    }

    public Object j(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        r0 r02 = new r0(this, string2);
        return androidx.room.util.b.f(roomDatabase, true, false, r02, continuation);
    }

    public Object k(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        videoDetailPlayBean.getClass();
        RoomDatabase roomDatabase = this.a;
        x0 x02 = new x0(this, videoDetailPlayBean);
        return androidx.room.util.b.f(roomDatabase, false, true, x02, continuation);
    }

    public Object l(String string2, int n8, int n9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        y0 y02 = new y0(this, n8, n9, string2);
        return androidx.room.util.b.f(roomDatabase, true, false, y02, continuation);
    }

    public Object m(String string2, int n8, int n9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        u0 u02 = new u0(this, string2, n8, n9);
        return androidx.room.util.b.f(roomDatabase, true, false, u02, continuation);
    }

    public Object n(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        b1 b12 = new b1(this, string2);
        return androidx.room.util.b.f(roomDatabase, true, false, b12, continuation);
    }

    public Object o(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        videoDetailPlayBean.getClass();
        RoomDatabase roomDatabase = this.a;
        q0 q02 = new q0(this, videoDetailPlayBean);
        return androidx.room.util.b.f(roomDatabase, false, true, q02, continuation);
    }

    public Object p(VideoDetailPlayBean videoDetailPlayBean, Continuation continuation) {
        return VideoDetailPlayDao$DefaultImpls.b(this, videoDetailPlayBean, continuation);
    }
}

