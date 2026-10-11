/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer.local;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.text.TextUtils;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.helper.d;
import com.transsion.baselib.report.l;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.layer.local.c0$a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoBelongToCollection;
import hj.i;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ko.l0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import ox.e;
import ox.e$a;
import yj.a;
import yj.c;

public final class c0 {
    public static final c0$a g0;
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private int G;
    private String H;
    private String I;
    private DownloadBean J;
    private String K;
    private int L;
    private boolean M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private String R;
    private String S;
    private String T;
    private UGCVideo U;
    private String V;
    private String W;
    private String X;
    private Map Y;
    private final List Z;
    private g a;
    private boolean a0;
    private final String b;
    private TnPlayerType b0;
    private long c;
    private boolean c0;
    private long d;
    private boolean d0;
    private long e;
    private c e0;
    private long f;
    private boolean f0;
    private long g;
    private int h;
    private int i;
    private Double j;
    private Double k;
    private long l;
    private long m;
    private long n;
    private long o;
    private long p;
    private long q;
    private boolean r;
    private boolean s;
    private boolean t;
    private boolean u;
    private long v;
    private long w;
    private int x;
    private long y;
    private Integer z;

    static {
        c0$a c0$a;
        g0 = c0$a = new c0$a(null);
    }

    public c0() {
        int n8;
        Cloneable cloneable = "long_video_play";
        this.b = cloneable;
        this.s = true;
        this.G = n8 = -1;
        this.P = n8;
        this.Q = n8;
        this.S = "local_video_detail";
        this.T = cloneable;
        this.Y = cloneable = new Cloneable();
        this.Z = cloneable;
    }

    public static /* synthetic */ void c(c0 c02, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        c02.b(bl);
    }

    private final c f() {
        Object object = this.e0;
        if (object == null) {
            object = yj.a.a;
            Class<c> clazz = c.class;
            this.e0 = object = (c)((yj.a$a)object).a(clazz);
        }
        return this.e0;
    }

    private final void y(boolean bl) {
        String string2;
        long l8;
        this.c = l8 = 0L;
        this.d = l8;
        this.e = l8;
        this.f = l8;
        this.g = l8;
        this.h = 0;
        this.m = l8;
        this.n = l8;
        this.v = l8;
        this.w = l8;
        this.x = 0;
        this.o = l8;
        this.p = l8;
        this.q = l8;
        this.i = 0;
        this.r = false;
        this.z = null;
        this.A = null;
        this.L = 0;
        this.B = string2 = "";
        if (!bl) {
            this.l = l8;
            this.y = l8;
            this.b0 = null;
            this.c0 = false;
            this.d0 = false;
            this.u = false;
        }
    }

    public final void A(DownloadBean object, String string2) {
        Object object2;
        int n8;
        int n9;
        this.K = string2;
        this.J = object;
        string2 = null;
        if (object != null && (n9 = ((DownloadBean)object).isInnerRes()) == (n8 = 1)) {
            if (object != null && (n9 = ((DownloadBean)object).getStatus()) == (n8 = 5)) {
                this.H = string2 = "0";
                this.I = object = ((DownloadBean)object).getPath();
            } else {
                this.H = object2 = "1";
                if (object != null) {
                    string2 = ((DownloadBean)object).getUrl();
                }
                this.I = string2;
            }
        } else {
            object2 = "2";
            this.H = object2;
            if (object != null) {
                string2 = ((DownloadBean)object).getPath();
            }
            this.I = string2;
        }
        object2 = lg.a.a;
        String string3 = this.b;
        a$a.f((a$a)object2, string3, "setData", false, 4, null);
    }

    public final void B(int n8) {
        this.Q = n8;
    }

    public final void C(int n8) {
        this.P = n8;
    }

    public final void D(boolean bl) {
        this.t = bl;
    }

    public final void E(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.T = string2;
    }

    public final void F(boolean bl) {
        this.a0 = bl;
    }

    public final void G(boolean bl) {
        this.f0 = bl;
    }

    public final void H(int n8, String string2) {
        String string3;
        int n9;
        int n10 = 1;
        if (n8 != n10 && (n9 = this.L) == n10 && (string3 = this.B) != null && (n10 = string3.length()) > 0) {
            return;
        }
        this.L = n8;
        this.B = string2;
    }

    public final void I(g g9) {
        this.a = g9;
    }

    public final void J(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.S = string2;
    }

    public final void K(String string2) {
        this.H = string2;
    }

    public final void L(String string2) {
        this.R = string2;
    }

    public final void M(boolean bl) {
        this.d0 = bl;
    }

    public final void N(String string2) {
        this.V = string2;
    }

    public final void O(String string2) {
        this.X = string2;
    }

    public final void P(String string2) {
        this.W = string2;
    }

    public final void Q(UGCVideo uGCVideo) {
        this.U = uGCVideo;
    }

    public final void a() {
        long l8;
        this.d = l8 = System.currentTimeMillis();
        a$a a$a = lg.a.a;
        String string2 = this.b;
        a$a.f(a$a, string2, "addSurface", false, 4, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(boolean bl) {
        Object object;
        int n8;
        String string2;
        float f9;
        long l8;
        long l9;
        Object object2;
        String string3;
        long l10;
        int n9;
        int n10;
        Object object3;
        Object object4;
        long l11;
        Object object5;
        float f10;
        Object object6;
        double d9;
        long l12;
        Object object7;
        int n11;
        Object object8;
        Object object9;
        Object object10;
        float f11;
        int n12;
        String string4;
        Object object11;
        Object object12;
        String string5;
        Object object13;
        long l13;
        boolean bl2;
        c0 c02;
        block83: {
            block82: {
                block80: {
                    block81: {
                        boolean bl3;
                        float f12;
                        int n13;
                        c02 = this;
                        bl2 = bl;
                        long l14 = this.c;
                        l13 = 0L;
                        long l15 = l14 - l13;
                        long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
                        if (l16 == false && (l16 = (long)this.u) == false) {
                            a$a a$a = lg.a.a;
                            String string6 = this.b;
                            a$a.f(a$a, string6, " exitPlay, return", false, 4, null);
                            return;
                        }
                        l16 = (long)c02.u;
                        if (l16 == false) {
                            object13 = lg.a.a;
                            string5 = c02.b;
                            object12 = new StringBuilder();
                            object11 = " curVideoIsApp2Background = ";
                            ((StringBuilder)object12).append((String)object11);
                            ((StringBuilder)object12).append(bl2);
                            string4 = ((StringBuilder)object12).toString();
                            n12 = 4;
                            f11 = 5.6E-45f;
                            object10 = null;
                            boolean bl4 = false;
                            object9 = null;
                            a$a.v((a$a)object13, string5, string4, false, n12, null);
                            c02.u = bl2;
                        }
                        object12 = new LinkedHashMap();
                        object11 = c02.J;
                        object13 = "";
                        if (object11 == null || (object11 = ((DownloadBean)object11).getPostId()) == null) {
                            object11 = object13;
                        }
                        string5 = "post_id";
                        object12.put(string5, object11);
                        object11 = c02.J;
                        if (object11 == null || (object11 = ((DownloadBean)object11).getSubjectId()) == null) {
                            object11 = object13;
                        }
                        string5 = "subject_id";
                        object12.put(string5, object11);
                        object11 = c02.J;
                        if (object11 == null || (object11 = ((DownloadBean)object11).getResourceId()) == null) {
                            object11 = object13;
                        }
                        string4 = "resource_id";
                        object12.put(string4, object11);
                        object11 = c02.H;
                        if (object11 == null) {
                            object11 = object13;
                        }
                        object9 = "play_type";
                        object12.put(object9, object11);
                        object11 = c02.K;
                        if (object11 == null) {
                            object11 = hj.i.a.i();
                        }
                        object8 = "page_from";
                        object12.put(object8, object11);
                        object11 = c02.I;
                        if (object11 == null) {
                            object11 = object13;
                        }
                        object12.put("url", object11);
                        object11 = com.transsion.baselib.helper.d.a;
                        f11 = ((d)object11).d();
                        object8 = String.valueOf(f11);
                        object12.put("speed", object8);
                        object11 = String.valueOf(((d)object11).c().getValue());
                        object12.put("scale_mode", object11);
                        n11 = c02.a0;
                        object8 = "1";
                        object10 = "0";
                        object11 = n11 != 0 ? object8 : object10;
                        object7 = "lock";
                        object12.put(object7, object11);
                        object11 = l0.a;
                        n11 = ((l0)object11).i();
                        if (n11) {
                            double d10;
                            double d11;
                            object11 = c02.j;
                            l12 = 0L;
                            double d12 = 0.0;
                            if (object11 != null && (n11 = (d11 = (d9 = ((Number)object11).doubleValue()) - d12) == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1)) > 0) {
                                object11 = String.valueOf(c02.j);
                                object6 = "redundancyRate";
                                object12.put(object6, object11);
                            }
                            if ((object11 = c02.k) != null && (n11 = (int)((d10 = (d9 = ((Number)object11).doubleValue()) - d12) == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1))) > 0) {
                                object11 = String.valueOf(c02.k);
                                object7 = "poolPercentDouble";
                                object12.put(object7, object11);
                            }
                        }
                        if ((object11 = c02.U) == null || (object11 = ((UGCVideo)object11).getUgcVideoId()) == null) {
                            object11 = c02.J;
                            if (object11 != null) {
                                object11 = ((DownloadBean)object11).getUgcVideoId();
                            } else {
                                n11 = 0;
                                f10 = 0.0f;
                                object11 = null;
                            }
                        }
                        if (object11 != null && (n13 = object11.length()) != 0) {
                            object5 = c02.U;
                            if (object5 == null || (object5 = ((UGCVideo)object5).getBelongToCollection()) == null || (object5 = ((UGCVideoBelongToCollection)object5).getCollectionId()) == null) {
                                object5 = c02.J;
                                if (object5 != null) {
                                    object5 = ((DownloadBean)object5).getUgcVideoCollectionId();
                                } else {
                                    n13 = 0;
                                    f12 = 0.0f;
                                    object5 = null;
                                }
                                if (object5 == null) {
                                    object5 = object13;
                                }
                            }
                            object6 = "content_id";
                            object12.put(object6, object11);
                            object12.put("belong_to_collection_id", object5);
                            object5 = "ugc_video";
                            object12.put("content_type", object5);
                            object11 = c02.J;
                            if (object11 == null || (object11 = ((DownloadBean)object11).getSubjectId()) == null) {
                                object11 = object13;
                            }
                            object5 = "refer_subject_id";
                            object12.put(object5, object11);
                        }
                        if ((object11 = c02.V) != null) {
                            object5 = "parent_content_id";
                            object12.put(object5, object11);
                        }
                        if ((object11 = c02.W) != null) {
                            object5 = "track_id";
                            object12.put(object5, object11);
                        }
                        if ((object11 = c02.X) != null) {
                            object5 = "parent_track_id";
                            object12.put(object5, object11);
                        }
                        object11 = ox.e.a;
                        n13 = ((e$a)object11).b().c() ? 1 : 0;
                        object5 = String.valueOf(n13 != 0);
                        object6 = "pip_feature";
                        object12.put(object6, object5);
                        n11 = ((e$a)object11).b().g() ? 1 : 0;
                        object11 = String.valueOf(n11 != 0);
                        object5 = "pip_system_feature";
                        object12.put(object5, object11);
                        object11 = c02.R;
                        if (object11 != null && (n11 = object11.length()) > 0) {
                            object11 = c02.R;
                            Intrinsics.e(object11);
                            object5 = "resolution";
                            object12.put(object5, object11);
                        }
                        if ((n11 = (int)(Intrinsics.c(object11 = c02.H, object10) ? 1 : 0)) || (n11 = (int)(Intrinsics.c(object11 = c02.H, object8) ? 1 : 0))) {
                            object11 = c02.J;
                            if (object11 != null) {
                                n11 = ((DownloadBean)object11).getType();
                                object11 = n11;
                            } else {
                                n11 = 0;
                                f10 = 0.0f;
                                object11 = null;
                            }
                            object11 = String.valueOf(object11);
                            object5 = "item_type";
                            object12.put(object5, object11);
                        }
                        if ((object11 = c02.J) != null) {
                            object11 = ((DownloadBean)object11).getOps();
                        } else {
                            n11 = 0;
                            f10 = 0.0f;
                            object11 = null;
                        }
                        n11 = TextUtils.isEmpty((CharSequence)object11) ? 1 : 0;
                        if (!n11) {
                            object11 = c02.J;
                            if (object11 == null || (object11 = ((DownloadBean)object11).getOps()) == null) {
                                object11 = object13;
                            }
                            object5 = "ops";
                            object12.put(object5, object11);
                        }
                        if ((object11 = c02.J) != null && (object11 = ((DownloadBean)object11).getSize()) != null) {
                            long l17 = ((Number)object11).longValue();
                            object11 = "resource_size";
                            object5 = String.valueOf(l17);
                            object12.put(object11, object5);
                        }
                        object11 = c02.J;
                        n13 = 1120403456;
                        f12 = 100.0f;
                        if (object11 != null) {
                            l11 = ((DownloadBean)object11).getProgress();
                            object11 = c02.H;
                            n11 = Intrinsics.c(object11, object8) ? 1 : 0;
                            if (n11) {
                                f10 = (float)l11 * f12;
                                object6 = c02.J;
                                if (object6 != null && (object6 = ((DownloadBean)object6).getSize()) != null) {
                                    l11 = (Long)object6;
                                } else {
                                    l11 = 1L;
                                    d9 = Double.MIN_VALUE;
                                }
                                float f13 = l11;
                                object11 = String.valueOf(f10 /= f13);
                                object6 = "downloaded_percent";
                                object12.put(object6, object11);
                            }
                        }
                        object11 = c02.Y.entrySet().iterator();
                        while (bl3 = object11.hasNext()) {
                            object6 = (Map.Entry)object11.next();
                            SubtitleDownloadTable subtitleDownloadTable = ((eu.a)object6.getKey()).b();
                            int n14 = subtitleDownloadTable.getType();
                            SubtitleDownloadTable subtitleDownloadTable2 = ((eu.a)object6.getKey()).b();
                            object7 = subtitleDownloadTable2.getLan();
                            object5 = new StringBuilder();
                            ((StringBuilder)object5).append("subtitle_use_time_");
                            ((StringBuilder)object5).append(n14);
                            ((StringBuilder)object5).append("_");
                            ((StringBuilder)object5).append((String)object7);
                            object4 = ((StringBuilder)object5).toString();
                            l12 = ((Number)object6.getValue()).longValue();
                            object3 = String.valueOf(l12);
                            object12.put(object4, object3);
                            l13 = 0L;
                            n13 = 1120403456;
                            f12 = 100.0f;
                        }
                        object11 = c02.J;
                        n10 = 1;
                        if (object11 == null || (n11 = (int)(((DownloadBean)object11).isSeries() ? 1 : 0)) != n10) break block80;
                        object11 = c02.J;
                        if (object11 != null) {
                            n11 = ((DownloadBean)object11).getEp();
                        } else {
                            n11 = 0;
                            f10 = 0.0f;
                            object11 = null;
                        }
                        if (n11 <= 0) break block81;
                        object11 = c02.J;
                        if (object11 != null) {
                            n11 = ((DownloadBean)object11).getSe();
                        } else {
                            n11 = 0;
                            f10 = 0.0f;
                            object11 = null;
                        }
                        object7 = c02.J;
                        if (object7 == null) break block82;
                        n9 = ((DownloadBean)object7).getEp();
                        break block83;
                    }
                    object11 = c02.J;
                    if (object11 != null) {
                        n11 = ((DownloadBean)object11).getEpse() / 100;
                    } else {
                        n11 = 0;
                        f10 = 0.0f;
                        object11 = null;
                    }
                    object7 = c02.J;
                    if (object7 == null) break block82;
                    n9 = ((DownloadBean)object7).getEpse() % 100;
                    break block83;
                }
                n11 = 0;
                f10 = 0.0f;
                object11 = null;
            }
            n9 = 0;
            object7 = null;
        }
        if (n11 > 0) {
            object5 = "seasons";
            object11 = String.valueOf(n11);
            object12.put(object5, object11);
        }
        if (n9 > 0) {
            object11 = "episode";
            object7 = String.valueOf(n9);
            object12.put(object11, object7);
        }
        if ((n11 = c02.P) >= 0) {
            object7 = "position";
            object11 = String.valueOf(n11);
            object12.put(object7, object11);
        }
        if ((n11 = c02.Q) >= 0) {
            object7 = "parent_position";
            object11 = String.valueOf(n11);
            object12.put(object7, object11);
        }
        l12 = c02.v;
        l11 = 0L;
        d9 = 0.0;
        n11 = l12 == l11 ? 0 : (l12 < l11 ? -1 : 1);
        if (n11) {
            l12 = System.currentTimeMillis();
            l13 = c02.v;
            l12 -= l13;
            c02.w = l13 = c02.w + l12;
            c02.v = l11;
        }
        l13 = c02.e;
        n10 = l13 == l11 ? 0 : (l13 < l11 ? -1 : 1);
        object3 = "delay";
        object7 = "delay_v";
        object5 = "is_start";
        if (n10 <= 0 && !(n10 = (int)(c02.u ? 1 : 0))) {
            object12.put(object5, object10);
            l10 = c02.c;
            n11 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            if (n11 > 0) {
                l10 = System.currentTimeMillis();
                l11 = c02.c;
                object11 = String.valueOf(l10 -= l11);
            } else {
                object11 = object10;
            }
            object12.put(object7, object11);
            l10 = c02.d;
            l11 = 0L;
            d9 = 0.0;
            n11 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            if (n11 > 0) {
                l10 = System.currentTimeMillis();
                l11 = c02.d;
                object11 = String.valueOf(l10 -= l11);
            } else {
                object11 = object10;
            }
            object12.put(object3, object11);
            object11 = String.valueOf(c02.B);
            object4 = "not_play_error_msg";
            object12.put(object4, object11);
            string3 = object9;
            object2 = object8;
        } else {
            long l18;
            long l19;
            object12.put(object5, object8);
            l10 = c02.c;
            l11 = 0L;
            d9 = 0.0;
            long l20 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            string3 = object9;
            object2 = object8;
            object11 = l20 > 0 && (l20 = (l19 = (l9 = c02.e) - l11) == 0L ? 0 : (l19 < 0L ? -1 : 1)) > 0 ? String.valueOf(l9 -= l10) : object10;
            object12.put(object7, object11);
            l10 = c02.d;
            long l21 = l10 == l11 ? 0 : (l10 < l11 ? -1 : 1);
            object11 = l21 > 0 && (n9 = (int)((l18 = (l9 = c02.e) - l11) == 0L ? 0 : (l18 < 0L ? -1 : 1))) > 0 ? String.valueOf(l9 -= l10) : object10;
            object12.put(object3, object11);
            object11 = String.valueOf(c02.f);
            object12.put("buffer_time", object11);
            object11 = String.valueOf(c02.h);
            object12.put("buffer_count", object11);
            n11 = c02.i;
            object11 = String.valueOf(n11);
            object4 = "seek_count";
            object12.put(object4, object11);
            l10 = c02.y;
            l9 = 0L;
            l8 = l10 == l9 ? 0 : (l10 < l9 ? -1 : 1);
            if (l8 > 0) {
                l9 = c02.l;
                f9 = l9;
                f10 = l10;
                f9 /= f10;
                n11 = 1120403456;
                f10 = 100.0f;
                object4 = String.valueOf(f9 *= f10);
                object12.put("play_complete", object4);
                l10 = c02.y;
                object11 = String.valueOf(l10);
                object4 = "total_duration";
                object12.put(object4, object11);
            }
            object11 = String.valueOf(c02.n);
            object12.put("play_duration", object11);
            object11 = String.valueOf(c02.p);
            object12.put("play_duration_middlepage", object11);
            object11 = String.valueOf(c02.o);
            object12.put("play_duration_fullscreen", object11);
            object11 = String.valueOf(c02.q);
            object12.put("play_duration_pip", object11);
            l10 = c02.w;
            object11 = String.valueOf(l10);
            object12.put("pause_duration", object11);
            object11 = String.valueOf(c02.x);
            object4 = "pause_count";
            object12.put(object4, object11);
            n11 = c02.r ? 1 : 0;
            object11 = n11 != 0 ? object2 : object10;
            object12.put("complete", object11);
            object11 = String.valueOf(c02.N);
            object12.put("video_bitrate", object11);
            n11 = c02.O;
            object11 = String.valueOf(n11);
            object4 = "audio_bitrate";
            object12.put(object4, object11);
        }
        object11 = bl2 ? object2 : object10;
        object4 = "app_to_background";
        object12.put(object4, object11);
        n11 = c02.M ? 1 : 0;
        object11 = n11 != 0 ? object2 : object10;
        object4 = "is_replay";
        object12.put(object4, object11);
        object11 = c02.b0;
        if (object11 != null) {
            object11 = String.valueOf(object11);
            object4 = "error_player";
            object12.put(object4, object11);
        }
        object11 = (n11 = (int)(c02.c0 ? 1 : 0)) != 0 ? object2 : object10;
        object4 = "aliyun_2_sfotdecoder";
        object12.put(object4, object11);
        n11 = c02.d0 ? 1 : 0;
        object8 = n11 != 0 ? object2 : object10;
        object12.put("timeout_replay", object8);
        object11 = com.transsnet.downloader.util.i.a.a();
        n10 = object11.isEmpty() ? 1 : 0;
        if (!n10) {
            object11 = object11.entrySet().iterator();
            while (n10 = (int)(object11.hasNext() ? 1 : 0)) {
                object4 = (Map.Entry)object11.next();
                object3 = (String)object4.getKey();
                l9 = ((Number)object4.getValue()).longValue();
                object4 = String.valueOf(l9);
                object12.put(object3, object4);
            }
        }
        if ((object11 = c02.z) != null) {
            n11 = ((Number)object11).intValue();
            object4 = "player_error_code";
            object11 = String.valueOf(n11);
            object12.put(object4, object11);
        }
        if ((object11 = c02.A) != null) {
            object4 = "player_error_msg";
            object12.put(object4, object11);
        }
        if (n11 = (int)((object11 = c02.Z).isEmpty() ? 1 : 0)) {
            object11 = "subtitle_downloaded";
            object12.put(object11, object10);
        } else {
            try {
                object11 = new LinkedHashMap();
                object4 = c02.Z;
                object3 = new ArrayList();
                object4 = (Collection)object4;
                object3.addAll(object4);
                object4 = object3.iterator();
                while ((l8 = (long)object4.hasNext()) != false) {
                    object3 = object4.next();
                    boolean bl5 = ((eu.a)(object3 = (eu.a)object3)).d();
                    if (!bl5) continue;
                    object9 = ((eu.a)object3).b();
                    object9 = ((SubtitleDownloadTable)object9).getLan();
                    Intrinsics.e(object9);
                    bl5 = object11.containsKey(object9);
                    if (bl5) continue;
                    object3 = ((eu.a)object3).b();
                    object3 = ((SubtitleDownloadTable)object3).getLan();
                    Intrinsics.e(object3);
                    object11.put(object3, object13);
                }
            }
            catch (Throwable throwable) {}
            if ((object11 = c02.E) == null) {
                object11 = object13;
            }
            object4 = "subtitle_type";
            object12.put(object4, object11);
            object11 = c02.F;
            if (object11 == null) {
                object11 = object13;
            }
            object12.put("subtitle_lan", object11);
            n11 = c02.G;
            object11 = String.valueOf(n11);
            object12.put("subtitle_from", object11);
            object2 = lg.a.a;
            object11 = c02.E;
            object4 = c02.F;
            l8 = c02.G;
            object9 = new StringBuilder();
            object8 = "LanName= ";
            ((StringBuilder)object9).append((String)object8);
            ((StringBuilder)object9).append((String)object11);
            ((StringBuilder)object9).append(",Lan = ");
            ((StringBuilder)object9).append((String)object4);
            object11 = ", From = ";
            ((StringBuilder)object9).append((String)object11);
            ((StringBuilder)object9).append((int)l8);
            string2 = ((StringBuilder)object9).toString();
            n8 = 4;
            object = "ORSubtitle";
            a$a.f((a$a)object2, (String)object, string2, false, n8, null);
        }
        object11 = c02.C;
        n11 = TextUtils.isEmpty((CharSequence)object11) ? 1 : 0;
        if (!n11 || !(n11 = (int)(TextUtils.isEmpty((CharSequence)(object11 = c02.D)) ? 1 : 0))) {
            object11 = c02.C;
            object4 = c02.D;
            object11 = CollectionsKt.q(object11, object4).toString();
            object4 = "subtitle_bilingual";
            object12.put(object4, object11);
        }
        if ((object11 = c02.J) != null && (n11 = ((DownloadBean)object11).getSubjectType()) == (n10 = 6)) {
            l8 = 1;
            f9 = Float.MIN_VALUE;
        } else {
            l8 = 0;
            f9 = 0.0f;
            object3 = null;
        }
        if (l8 == false && (object11 = this.f()) != null) {
            l13 = c02.n;
            object11.b(l13);
        }
        object4 = lg.a.a;
        object11 = c02.b;
        n8 = 4;
        string2 = "video exit\uff0c report and reset data";
        object2 = object4;
        object = object11;
        a$a.f((a$a)object4, (String)object11, string2, false, n8, null);
        object11 = c02.z;
        if (object11 != null) {
            object11 = c02.b;
            object3 = hj.i.a.o((Map)object12);
            object9 = new StringBuilder();
            object8 = "error ";
            ((StringBuilder)object9).append((String)object8);
            ((StringBuilder)object9).append((String)object3);
            object3 = ((StringBuilder)object9).toString();
            boolean bl6 = true;
            ((a$a)object4).i((String)object11, (String)object3, bl6);
        } else {
            object3 = c02.b;
            object9 = object12.get(object5);
            object8 = c02.J;
            if (object8 != null) {
                object8 = ((DownloadBean)object8).getSubjectId();
            } else {
                n12 = 0;
                f11 = 0.0f;
                object8 = null;
            }
            object10 = c02.J;
            if (object10 != null) {
                object7 = ((DownloadBean)object10).getResourceId();
            } else {
                n9 = 0;
                object7 = null;
            }
            object10 = c02.I;
            object5 = new StringBuilder();
            object6 = "is_start=";
            ((StringBuilder)object5).append((String)object6);
            ((StringBuilder)object5).append(object9);
            ((StringBuilder)object5).append(" subject_id=");
            ((StringBuilder)object5).append((String)object8);
            ((StringBuilder)object5).append(" requestId=");
            ((StringBuilder)object5).append((String)object7);
            ((StringBuilder)object5).append(" urlOrPath=");
            ((StringBuilder)object5).append((String)object10);
            object9 = ((StringBuilder)object5).toString();
            n11 = 1;
            f10 = Float.MIN_VALUE;
            ((a$a)object4).i((String)object3, (String)object9, n11 != 0);
        }
        object7 = hj.i.a;
        object5 = c02.S;
        object6 = c02.T;
        l10 = c02.n;
        ((i)object7).H((String)object5, (String)object6, l10, (Map)object12);
        object12 = new Bundle();
        object11 = c02.J;
        if (object11 == null || (object11 = ((DownloadBean)object11).getSubjectId()) == null) {
            object11 = object13;
        }
        ((BaseBundle)object12).putString(string5, (String)object11);
        object11 = c02.J;
        if (object11 == null || (object11 = ((DownloadBean)object11).getResourceId()) == null) {
            object11 = object13;
        }
        ((BaseBundle)object12).putString(string4, (String)object11);
        object11 = c02.H;
        if (object11 != null) {
            object13 = object11;
        }
        object11 = string3;
        ((BaseBundle)object12).putString(string3, (String)object13);
        n10 = c02.f0;
        ((BaseBundle)object12).putBoolean("is_music_liked_fragment", n10 != 0);
        object11 = com.transsion.baselib.report.e.a;
        object4 = c02.T;
        object3 = com.transsion.baselib.report.l.a.o();
        ((com.transsion.baselib.report.e)object11).l((String)object4, (Bundle)object12, (Context)object3);
        this.y(bl);
    }

    public final boolean d() {
        return this.a0;
    }

    public final Map e() {
        return this.Y;
    }

    public final void g() {
        long l8;
        this.c = l8 = System.currentTimeMillis();
        a$a a$a = lg.a.a;
        String string2 = this.b;
        a$a.f(a$a, string2, "initView", false, 4, null);
    }

    public final void h(Double d9, long l8, long l9, Double d10) {
        Object object = lg.a.a;
        String string2 = this.b;
        a$a.f((a$a)object, string2, "onBandwidthRedundancyRate", false, 4, null);
        object = new StringBuilder();
        ((StringBuilder)object).append("onBandwidthRedundancyRate: redundancyRate:");
        ((StringBuilder)object).append(d9);
        ((StringBuilder)object).append("\uff0ctotalDownloadBytesAll : ");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append("\uff0cconsumed:");
        ((StringBuilder)object).append(l9);
        ((StringBuilder)object).append(",poolPercent:");
        ((StringBuilder)object).append(d10);
        this.j = d9;
        this.k = d10;
    }

    public final void i() {
        a$a a$a = lg.a.a;
        String string2 = this.b;
        a$a.f(a$a, string2, "onCompletion", false, 4, null);
        this.r = true;
    }

    public final void j() {
        long l8;
        a$a a$a = lg.a.a;
        String string2 = this.b;
        a$a.f(a$a, string2, "onLoadingBegin", false, 4, null);
        this.g = l8 = System.currentTimeMillis();
    }

    public final void k() {
        long l8 = this.g;
        long l9 = 0L;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 > 0) {
            l8 = System.currentTimeMillis();
            long l12 = this.g;
            l8 -= l12;
            this.f = l12 = this.f + l8;
            l11 = this.h + 1;
            this.h = (int)l11;
            this.g = l9;
        }
    }

    public final void l(LocalUiType localUiType) {
        boolean bl;
        Intrinsics.h((Object)localUiType, "uiType");
        Object object = LocalUiType.MIDDLE;
        if (localUiType == object) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        this.s = bl;
        a$a a$a = lg.a.a;
        String string2 = this.b;
        object = new StringBuilder();
        ((StringBuilder)object).append("onLocalUiChanged\uff0c uiType= ");
        ((StringBuilder)object).append((Object)localUiType);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    public final void m(PlayError object) {
        Intrinsics.h(object, "errorInfo");
        Object object2 = ((PlayError)object).getErrorCode();
        this.z = object2;
        this.A = object = ((PlayError)object).getErrorMessage();
        object2 = lg.a.a;
        String string2 = this.b;
        Object object3 = this.z;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlayError, playerErrorCode  =");
        stringBuilder.append(object3);
        stringBuilder.append(", playerErrorMessage =");
        stringBuilder.append((String)object);
        object3 = stringBuilder.toString();
        a$a.f((a$a)object2, string2, (String)object3, false, 4, null);
        object2 = this.A;
        this.H(3, (String)object2);
    }

    public final void n(long l8) {
        int n8;
        int n9;
        Object object;
        long l9;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14 = this.y;
        long l15 = 0L;
        long l16 = l14 - l15;
        long l17 = l16 == 0L ? 0 : (l16 < 0L ? -1 : 1);
        if (l17 <= 0) {
            g g9 = this.a;
            if (g9 != null) {
                l15 = g9.getDuration();
            }
            this.y = l15;
        }
        if ((l13 = (l12 = (l11 = 1L) - (l15 = l8 - (l14 = this.m))) == 0L ? 0 : (l12 < 0L ? -1 : 1)) <= 0 && (l10 = (l9 = l15 - (l11 = 2000L)) == 0L ? 0 : (l9 < 0L ? -1 : 1)) < 0) {
            l15 = this.n;
            l11 = l8 - l14;
            this.n = l15 += l11;
            l10 = (long)this.t;
            if (l10 != false) {
                l15 = this.q;
                l14 = l8 - l14;
                this.q = l15 += l14;
            } else {
                l10 = (long)this.s;
                if (l10 != false) {
                    l15 = this.p;
                    l14 = l8 - l14;
                    this.p = l15 += l14;
                } else {
                    l15 = this.o;
                    l14 = l8 - l14;
                    this.o = l15 += l14;
                }
            }
        }
        this.m = l8;
        l14 = this.l;
        long l18 = l8 - l14;
        l17 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
        if (l17 > 0) {
            this.l = l8;
        }
        if (((object = this.J) == null || (n9 = ((DownloadBean)object).getSubjectType()) != (n8 = 6)) && (object = this.f()) != null) {
            l14 = this.n;
            object.a(l14);
        }
    }

    public final void o() {
        long l8;
        a$a a$a = lg.a.a;
        String string2 = this.b;
        a$a.f(a$a, string2, "onRenderFirstFrame", false, 4, null);
        this.e = l8 = System.currentTimeMillis();
    }

    public final void p() {
        a$a a$a = lg.a.a;
        String string2 = this.b;
        a$a.f(a$a, string2, "oonReplayonReplay", false, 4, null);
        this.M = true;
        this.u = false;
    }

    public final void q() {
        int n8;
        this.i = n8 = this.i + 1;
    }

    public final void r(List collection) {
        Intrinsics.h(collection, "list");
        this.Z.clear();
        List list2 = this.Z;
        collection = collection;
        list2.addAll(collection);
    }

    public final void s(String string2, String string3, int n8) {
        Intrinsics.h(string2, "name");
        Intrinsics.h(string3, "lan");
        a$a a$a = lg.a.a;
        String string4 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onSubtitleSelected = ");
        stringBuilder.append(string2);
        String string5 = stringBuilder.toString();
        a$a.f(a$a, string4, string5, false, 4, null);
        this.E = string2;
        this.F = string3;
        this.G = n8;
    }

    public final void t(String string2, String string3) {
        this.C = string2;
        this.D = string3;
    }

    public final void u(int n8) {
        this.O = n8;
    }

    public final void v(int n8) {
        this.N = n8;
    }

    public final void w() {
        long l8;
        int n8;
        this.x = n8 = this.x + 1;
        a$a a$a = lg.a.a;
        String string2 = this.b;
        a$a.f(a$a, string2, "onVideoPause", false, 4, null);
        this.v = l8 = System.currentTimeMillis();
    }

    public final void x() {
        a$a a$a = lg.a.a;
        String string2 = this.b;
        int n8 = 4;
        String string3 = "onVideoStart";
        a$a.f(a$a, string2, string3, false, n8, null);
        long l8 = this.v;
        long l9 = 0L;
        long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
        if (l10 != false) {
            l8 = System.currentTimeMillis();
            long l11 = this.v;
            l8 -= l11;
            this.w = l11 = this.w + l8;
            this.v = l9;
        }
    }

    public final void z(boolean bl) {
        this.c0 = bl;
    }
}

