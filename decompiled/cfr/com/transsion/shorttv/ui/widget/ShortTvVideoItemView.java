/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Insets;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.v;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.g2;
import androidx.core.view.j2;
import androidx.core.view.o2;
import androidx.core.view.t2;
import androidx.core.view.v2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.r;
import androidx.lifecycle.u;
import androidx.lifecycle.y0;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.RequestListener;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.noober.background.view.BLTextView;
import com.tencent.mmkv.MMKV;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.global.TnPlayerType;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.R$color;
import com.transsion.shorttv.R$id;
import com.transsion.shorttv.R$layout;
import com.transsion.shorttv.R$string;
import com.transsion.shorttv.ad.AdLoadState;
import com.transsion.shorttv.ad.common.STCommonVideoAdHelper;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdContainer;
import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdManager;
import com.transsion.shorttv.base.dialog.BaseDialog;
import com.transsion.shorttv.base.image.blurhash.e;
import com.transsion.shorttv.base.pager.PagerLayoutManager;
import com.transsion.shorttv.base.widget.e$a;
import com.transsion.shorttv.base.widget.expand.ExpandView;
import com.transsion.shorttv.base.widget.expand.ExpandView$c;
import com.transsion.shorttv.bean.Cover;
import com.transsion.shorttv.bean.DubsInfo;
import com.transsion.shorttv.bean.DubsInfoData;
import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.ShortTVFavInfo;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.ShortTvInnerPlayBean;
import com.transsion.shorttv.bean.SkuInfo;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.bean.SubjectType;
import com.transsion.shorttv.bean.Video;
import com.transsion.shorttv.order.bean.CreatePaynicornOrderReqBean;
import com.transsion.shorttv.subtitle.manager.b$a;
import com.transsion.shorttv.ui.dialog.ShortTvLanguageSelectDialog;
import com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$a;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$b;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$c;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$d;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$e;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$f;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$g;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$h;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView$i;
import com.transsion.shorttv.ui.widget.ShortTvVideoProgressDragGestureView;
import com.transsion.shorttv.ui.widget.a0;
import com.transsion.shorttv.ui.widget.a1;
import com.transsion.shorttv.ui.widget.b0;
import com.transsion.shorttv.ui.widget.c;
import com.transsion.shorttv.ui.widget.c0;
import com.transsion.shorttv.ui.widget.d;
import com.transsion.shorttv.ui.widget.d0;
import com.transsion.shorttv.ui.widget.e0;
import com.transsion.shorttv.ui.widget.f0;
import com.transsion.shorttv.ui.widget.g0;
import com.transsion.shorttv.ui.widget.h0;
import com.transsion.shorttv.ui.widget.i0;
import com.transsion.shorttv.ui.widget.j0;
import com.transsion.shorttv.ui.widget.k0;
import com.transsion.shorttv.ui.widget.l0;
import com.transsion.shorttv.ui.widget.m0;
import com.transsion.shorttv.ui.widget.n0;
import com.transsion.shorttv.ui.widget.o0;
import com.transsion.shorttv.ui.widget.p0;
import com.transsion.shorttv.ui.widget.q0;
import com.transsion.shorttv.ui.widget.r0;
import com.transsion.shorttv.ui.widget.s0;
import com.transsion.shorttv.ui.widget.t0;
import com.transsion.shorttv.ui.widget.u0;
import com.transsion.shorttv.ui.widget.v0;
import com.transsion.shorttv.ui.widget.w0;
import com.transsion.shorttv.ui.widget.x;
import com.transsion.shorttv.ui.widget.x0;
import com.transsion.shorttv.ui.widget.y;
import com.transsion.shorttv.ui.widget.z;
import com.transsion.shorttv.utils.ShortTvVideoCtrBean;
import com.transsion.shorttv.utils.h;
import com.transsion.shorttv.utils.i;
import com.transsion.shorttv.utils.l;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lg.a$a;
import lr.a;
import nh.m;
import ss.b;

public final class ShortTvVideoItemView
extends ConstraintLayout
implements f,
View.OnClickListener,
r,
d,
com.transsion.subtitle_download.a {
    private ws.a A;
    private int B;
    private int C;
    private com.transsion.shorttv.subtitle.a D;
    private Group E;
    private final boolean F;
    private boolean G;
    private final androidx.lifecycle.c0 H;
    private final androidx.lifecycle.c0 I;
    private final ShortTvVideoItemView$d J;
    private boolean K;
    private boolean L;
    private final Runnable M;
    private boolean N;
    private final Handler O;
    private final Runnable P;
    private Integer Q;
    private View R;
    private boolean S;
    private STCommonVideoAdHelper T;
    private boolean U;
    private a1 V;
    private ts.b W;
    private final String a;
    private boolean a0;
    private final int b;
    private final ms.k0 c;
    private js.e d;
    private Subject e;
    private ShortTvDetailListFragment f;
    private Boolean g;
    private Integer h;
    private String i;
    private g j;
    private ORPlayerView k;
    private PagerLayoutManager l;
    private GestureDetector m;
    private ss.c n;
    private boolean o;
    private boolean p;
    private boolean q;
    private long r;
    private boolean s;
    private c t;
    private final int u;
    private final int v;
    private final int w;
    private final int x;
    private String y;
    private ShortTvViewModel z;

    public ShortTvVideoItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ShortTvVideoItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ShortTvVideoItemView(Context object, AttributeSet object2, int n8) {
        Object object3;
        block20: {
            Throwable throwable2;
            block19: {
                block18: {
                    int n9;
                    block14: {
                        Object object4;
                        int n10;
                        block17: {
                            int n11;
                            block15: {
                                block16: {
                                    Intrinsics.h(object, "context");
                                    super((Context)object, (AttributeSet)object2, n8);
                                    this.a = "ShortTv-Imm";
                                    this.b = n10 = com.blankj.utilcode.util.y.e();
                                    this.y = object2 = "";
                                    n8 = lr.a.a.c() ? 1 : 0;
                                    this.F = n8;
                                    object3 = this.getContext();
                                    n11 = R$layout.short_tv_layout_video_item_view;
                                    View.inflate((Context)object3, n11, this);
                                    object3 = ms.k0.a(this);
                                    Intrinsics.g(object3, "bind(...)");
                                    this.c = object3;
                                    ((ms.k0)object3).y.setText((CharSequence)object2);
                                    n10 = com.blankj.utilcode.util.d.c();
                                    ((ms.k0)object3).v.setPadding(0, n10, 0, 0);
                                    object4 = ((ms.k0)object3).H;
                                    Intrinsics.g(object4, "tvWatchFreeCountdown");
                                    ViewGroup.LayoutParams layoutParams = ((View)object4).getLayoutParams();
                                    if (layoutParams == null) {
                                        object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                        throw object;
                                    }
                                    layoutParams = (ConstraintLayout$b)layoutParams;
                                    float f9 = 10.0f;
                                    int n12 = com.blankj.utilcode.util.a0.a(f9);
                                    ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n10 += n12;
                                    ((View)object4).setLayoutParams(layoutParams);
                                    ((ms.k0)object3).j.setOnClickListener(this);
                                    ((ms.k0)object3).z.setOnClickListener(this);
                                    ((ms.k0)object3).y.setOnClickListener(this);
                                    ((ms.k0)object3).n.setOnClickListener(this);
                                    ((ms.k0)object3).m.setOnClickListener(this);
                                    ((ms.k0)object3).l.setOnClickListener(this);
                                    ((ms.k0)object3).o.setOnClickListener(this);
                                    ((ms.k0)object3).B.setOnClickListener(this);
                                    ((ms.k0)object3).E.setOnClickListener(this);
                                    ((ms.k0)object3).A.setOnClickListener(this);
                                    ((ms.k0)object3).w.setOnClickListener(this);
                                    ((ms.k0)object3).F.setOnClickListener(this);
                                    ((ms.k0)object3).D.setOnClickListener(this);
                                    this.u = n10 = com.blankj.utilcode.util.a0.a(48.0f);
                                    this.v = n10 = com.blankj.utilcode.util.a0.a(64.0f);
                                    this.w = n10 = com.blankj.utilcode.util.a0.a(24.0f);
                                    float f10 = 32.0f;
                                    this.x = n10 = com.blankj.utilcode.util.a0.a(f10);
                                    object2 = lr.c.a.b().d();
                                    n10 = object2.c() ? 1 : 0;
                                    if (n10 != 0) {
                                        object2 = ((ms.k0)object3).n;
                                        Intrinsics.g(object2, "ivShare");
                                        yr.b.b((View)object2);
                                        object2 = ((ms.k0)object3).z;
                                        object4 = "tvFavorite";
                                        Intrinsics.g(object2, (String)object4);
                                        yr.b.b((View)object2);
                                        object2 = ((ms.k0)object3).g;
                                        Intrinsics.e(object2);
                                    } else {
                                        object2 = ((ms.k0)object3).h;
                                        Intrinsics.e(object2);
                                    }
                                    this.E = object2;
                                    this.Z((Context)object);
                                    this.a0();
                                    this.H = object = new q0(this);
                                    this.I = object = new r0(this);
                                    this.J = object = new ShortTvVideoItemView$d(this);
                                    this.M = object = new s0(this);
                                    object2 = Looper.myLooper();
                                    Intrinsics.e(object2);
                                    this.O = object = new Handler((Looper)object2);
                                    this.P = object = new t0(this);
                                    object = ur.a.a;
                                    object = "autoWatchAdCountDown";
                                    object2 = "ShortTvPlayerUnlockPlayScene";
                                    n8 = 0;
                                    object3 = null;
                                    try {
                                        object4 = Result.Companion;
                                        object4 = com.transsion.ad.scene.d.a;
                                        object2 = ((com.transsion.ad.scene.d)object4).b((String)object2);
                                        if (object2 != null) {
                                            object = ((JsonObject)object2).get((String)object);
                                        } else {
                                            n9 = 0;
                                            object = null;
                                        }
                                        object2 = Integer.class;
                                        object2 = Reflection.b(object2);
                                        object4 = String.class;
                                        object4 = Reflection.b(object4);
                                        n11 = Intrinsics.c(object2, object4) ? 1 : 0;
                                        if (n11 != 0) {
                                            if (object != null) {
                                                ((JsonElement)object).getAsString();
                                            }
                                            break block14;
                                        }
                                        object4 = Integer.TYPE;
                                        n11 = Intrinsics.c(object2, object4 = Reflection.b(object4)) ? 1 : 0;
                                        if (n11 == 0) break block15;
                                        if (object != null) {
                                            n9 = ((JsonElement)object).getAsInt();
                                            object = n9;
                                            break block16;
                                        }
                                        n9 = 0;
                                        object = null;
                                    }
                                    catch (Throwable throwable2) {}
                                }
                                n10 = object instanceof Integer;
                                if (n10 != 0) break block18;
                                break block14;
                            }
                            object4 = Long.TYPE;
                            object4 = Reflection.b(object4);
                            n11 = Intrinsics.c(object2, object4) ? 1 : 0;
                            if (n11 == 0) break block17;
                            if (object != null) {
                                ((JsonElement)object).getAsLong();
                            }
                            break block14;
                            break block19;
                        }
                        object4 = Boolean.TYPE;
                        n10 = Intrinsics.c(object2, object4 = Reflection.b(object4)) ? 1 : 0;
                        if (n10 != 0 && object != null) {
                            ((JsonElement)object).getAsBoolean();
                        }
                    }
                    n9 = 0;
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block20;
            }
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object);
        if (object2 == null) {
            object3 = object;
        }
        this.Q = object3 = (Integer)object3;
    }

    public static /* synthetic */ Unit A(ShortTvVideoItemView shortTvVideoItemView, boolean bl) {
        return ShortTvVideoItemView.c0(shortTvVideoItemView, bl);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit A0(ShortTvVideoItemView object, Ref$IntRef object2, ShortTVItem object3, ShortTvVideoCtrBean object4) {
        Object object5 = "clickItem";
        Intrinsics.h(object4, (String)object5);
        super.L();
        float f9 = ((ShortTvVideoCtrBean)object4).getContent();
        float f10 = ((Ref$IntRef)object2).element;
        float f11 = f10 == f9 ? 0 : (f10 < f9 ? -1 : 1);
        if (f11 == false) {
            return Unit.a;
        }
        object2 = com.transsion.shorttv.utils.h.a.d();
        int n8 = (int)((ShortTvVideoCtrBean)object4).getContent();
        ((MMKV)object2).putInt("k_short_tv_resolution", n8);
        object2 = ((ShortTvVideoItemView)object).c.D;
        n8 = (int)f9;
        Object object6 = new StringBuilder();
        ((StringBuilder)object6).append(n8);
        ((StringBuilder)object6).append("P");
        String string2 = ((StringBuilder)object6).toString();
        ((TextView)object2).setText(string2);
        object2 = ((ShortTVItem)object3).getVideo();
        object3 = null;
        n8 = 0;
        string2 = null;
        if (object2 != null && (object2 = ((Media)object2).getAddressList()) != null) {
            int n9;
            Object object7;
            block22: {
                boolean bl2;
                object2 = ((Iterable)object2).iterator();
                while (bl2 = object2.hasNext()) {
                    float f12;
                    int bl;
                    object7 = object6 = object2.next();
                    object7 = ((Video)object6).getResolution();
                    if (object7 != null && (object7 = StringsKt.v((String)object7)) != null) {
                        bl = (Integer)object7;
                    } else {
                        bl = 0;
                        object7 = null;
                    }
                    if (bl != (n9 = (int)(f12 = ((ShortTvVideoCtrBean)object4).getContent()))) continue;
                    break block22;
                }
                bl2 = false;
                object6 = null;
            }
            object6 = (Video)object6;
            if (object6 != null) {
                void var13_18;
                void var19_26;
                Object object8;
                Object object9 = ((Video)object6).getUrl();
                object7 = ((Video)object6).getUrl();
                Object object10 = "";
                Object object11 = object7 == null ? object10 : object7;
                object7 = ((ShortTvVideoItemView)object).d;
                if (object7 != null && (object7 = ((js.e)object7).d()) != null) {
                    int n10;
                    int n11 = n10 = ((ShortTVItem)object7).getEp();
                } else {
                    boolean bl = false;
                    object8 = null;
                }
                int n12 = 24;
                StringBuilder stringBuilder = null;
                int n13 = 0;
                String string3 = null;
                object7 = object2;
                object2 = new ao.e((String)object9, (String)object11, (int)var19_26, null, null, n12, null);
                object7 = ((ShortTvVideoItemView)object).j;
                n9 = object7 instanceof lo.f;
                if (n9 != 0) {
                    object7 = (lo.f)object7;
                } else {
                    boolean bl = false;
                    object7 = null;
                }
                if (object7 != null && (object7 = object7.a()) != null) {
                    object9 = ((ao.e)object2).e();
                    boolean bl = object7.containsKey(object9);
                } else {
                    boolean bl = false;
                    object7 = null;
                }
                object9 = lg.a.a;
                object11 = ((ShortTvVideoItemView)object).a;
                float f13 = ((ShortTvVideoCtrBean)object4).getContent();
                object8 = ((ShortTvVideoItemView)object).d;
                if (object8 != null && (object8 = ((js.e)object8).d()) != null) {
                    int n14 = ((ShortTVItem)object8).getEp();
                    object8 = n14;
                } else {
                    boolean bl = false;
                    object8 = null;
                }
                object6 = ((Video)object6).getUrl();
                stringBuilder = new StringBuilder();
                string3 = "resolution play, res:";
                stringBuilder.append(string3);
                stringBuilder.append(f13);
                stringBuilder.append(", EP:");
                stringBuilder.append(object8);
                stringBuilder.append(", inList:");
                stringBuilder.append((boolean)var13_18);
                stringBuilder.append(", url:");
                stringBuilder.append((String)object6);
                object8 = stringBuilder.toString();
                n13 = 4;
                n12 = 0;
                stringBuilder = null;
                a$a.f((a$a)object9, (String)object11, (String)object8, false, n13, null);
                object4 = ((ShortTvVideoItemView)object).j;
                long l8 = object4 != null ? object4.getCurrentPosition() : 0L;
                if (var13_18 == false) {
                    object4 = ((ShortTvVideoItemView)object).j;
                    if (object4 != null) {
                        object4.addDataSource((ao.e)object2);
                    }
                    if ((object4 = ((ShortTvVideoItemView)object).j) != null) {
                        object4.prepare();
                    }
                }
                if ((object4 = ((ShortTvVideoItemView)object).j) != null) {
                    if ((object2 = ((ao.e)object2).e()) != null) {
                        object10 = object2;
                    }
                    object4.seekTo((String)object10, l8);
                }
            }
        }
        if ((object2 = ((ShortTvVideoItemView)object).z) != null) {
            boolean bl;
            object4 = String.valueOf(f9);
            object5 = ((ShortTvVideoItemView)object).d;
            if (object5 != null && (object5 = ((js.e)object5).d()) != null) {
                n8 = ((ShortTVItem)object5).getEp();
            }
            if (bl = (object = ((ShortTvVideoItemView)object).j) instanceof lo.f) {
                object3 = object;
                object3 = (lo.f)object;
            }
            ((ShortTvViewModel)object2).W0((String)object4, n8, (lo.f)object3);
        }
        return Unit.a;
    }

    public static /* synthetic */ void B(ShortTvVideoItemView shortTvVideoItemView, View view) {
        ShortTvVideoItemView.L0(shortTvVideoItemView, view);
    }

    private final void B0(View object) {
        object = this.z;
        if (object != null && (object = ((ShortTvViewModel)object).H0()) != null && (object = (Subject)((LiveData)object).f()) != null) {
            Object object2 = ss.b.a;
            Object object3 = ((Subject)object).getSubjectId();
            Object object4 = ((Subject)object).getOps();
            Object object5 = this.d;
            String string2 = null;
            if (object5 != null) {
                int n8 = ((js.e)object5).c();
                object5 = n8;
            } else {
                boolean bl = false;
                object5 = null;
            }
            int n9 = 8;
            ss.b.n((b)object2, (String)object3, (String)object4, (Integer)object5, null, n9, null);
            object2 = this.z;
            if (object2 != null && (object2 = ((ShortTvViewModel)object2).C0()) != null) {
                object3 = this.f;
                object = ((Subject)object).getSubjectId();
                object4 = this.e;
                if (object4 != null) {
                    string2 = ((Subject)object4).getTitle();
                }
                if ((object4 = this.f) == null || (object4 = ((ShortTvDetailListFragment)object4).getPageName()) == null) {
                    object4 = "";
                }
                object2.a((Fragment)object3, (String)object, string2, (String)object4);
            }
        }
    }

    public static /* synthetic */ Unit C(ShortTvVideoItemView shortTvVideoItemView, js.e e9) {
        return ShortTvVideoItemView.d1(shortTvVideoItemView, e9);
    }

    private final void C0() {
        Object object = lg.a.a;
        Object object2 = this.a;
        int n8 = 4;
        Object object3 = "VideoSpeed, click";
        int n9 = 0;
        float f9 = 0.0f;
        l0 l02 = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        this.P0();
        object = com.transsion.shorttv.utils.h.a.d();
        int n10 = 1065353216;
        float f10 = 1.0f;
        float f11 = ((MMKV)object).getFloat("k_short_tv_speed", f10);
        object2 = ((Iterable)com.transsion.shorttv.utils.l.b()).iterator();
        while ((n10 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            object3 = (ShortTvVideoCtrBean)object2.next();
            f9 = ((ShortTvVideoCtrBean)object3).getContent();
            float f12 = f9 - f11;
            n9 = f12 == 0.0f ? 0 : (f12 < 0.0f ? -1 : 1);
            if (!n9) {
                n9 = 1;
                f9 = Float.MIN_VALUE;
            } else {
                n9 = 0;
                f9 = 0.0f;
                l02 = null;
            }
            ((ShortTvVideoCtrBean)object3).setSelect(n9 != 0);
        }
        object2 = this.c.E;
        Intrinsics.g(object2, "tvSpeed");
        object3 = com.transsion.shorttv.utils.l.b();
        l02 = new l0(this, f11);
        com.transsion.shorttv.utils.l.c((View)object2, (List)object3, l02);
    }

    public static /* synthetic */ Unit D(com.transsion.shorttv.ad.playeroverlayad.a a9) {
        return ShortTvVideoItemView.m0(a9);
    }

    private static final Unit D0(ShortTvVideoItemView object, float f9, ShortTvVideoCtrBean shortTvVideoCtrBean) {
        Object object2 = "clickItem";
        Intrinsics.h(shortTvVideoCtrBean, (String)object2);
        ((ShortTvVideoItemView)object).L();
        float f10 = shortTvVideoCtrBean.getContent();
        float f11 = f9 == f10 ? 0 : (f9 < f10 ? -1 : 1);
        if (f11 == false) {
            return Unit.a;
        }
        Object object3 = com.transsion.shorttv.utils.h.a.d();
        object2 = "k_short_tv_speed";
        ((MMKV)object3).putFloat((String)object2, f10);
        f11 = (int)f10;
        float f12 = f11;
        float f13 = f12 == f10 ? 0 : (f12 < f10 ? -1 : 1);
        object3 = f13 == false ? String.valueOf((int)f11) : String.valueOf(f10);
        object2 = ((ShortTvVideoItemView)object).c.E;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object3);
        stringBuilder.append("x");
        object3 = stringBuilder.toString();
        ((TextView)object2).setText((CharSequence)object3);
        object = ((ShortTvVideoItemView)object).j;
        if (object != null) {
            object.setSpeed(f10);
        }
        return Unit.a;
    }

    public static /* synthetic */ void E(ShortTvVideoItemView shortTvVideoItemView, SubtitleDownloadTable subtitleDownloadTable) {
        ShortTvVideoItemView.u0(shortTvVideoItemView, subtitleDownloadTable);
    }

    private final void E0() {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            object = fs.b.a;
            Object object2 = Utils.a();
            int n8 = R$string.short_tv_no_network_toast;
            object2 = ((Context)object2).getString(n8);
            ((fs.b$a)object).e((CharSequence)object2);
            return;
        }
        object = this.A;
        if (object != null && (object = ((ws.a)object).d()) != null) {
            object = (List)((LiveData)object).f();
        } else {
            bl = false;
            object = null;
        }
        object = (Collection)object;
        if (object != null && !(bl = object.isEmpty())) {
            object = new ShortTvLanguageSelectDialog();
            int n9 = 2;
            ((ShortTvLanguageSelectDialog)object).D0(n9);
            Object object3 = new d0(this);
            ((ShortTvLanguageSelectDialog)object).C0((Function1)object3);
            object3 = this.f;
            if (object3 != null) {
                String string2 = "ShortTvLanguageSelectDialog_Subtitle";
                ((BaseDialog)object).j0((Fragment)object3, string2);
            }
            return;
        }
        object = fs.b.a;
        Object object4 = Utils.a();
        int n10 = R$string.short_tv_no_error_content;
        object4 = ((Context)object4).getString(n10);
        ((fs.b$a)object).e((CharSequence)object4);
    }

    public static /* synthetic */ void F(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvVideoItemView.M(shortTvVideoItemView);
    }

    private static final Unit F0(ShortTvVideoItemView object, DubsInfo object2) {
        Intrinsics.h(object2, "item");
        String string2 = ((DubsInfo)object2).getLanCode();
        String string3 = "off";
        boolean bl = Intrinsics.c(string2, string3);
        if (bl) {
            object = ((ShortTvVideoItemView)object).D;
            if (object != null) {
                object.f();
            }
        } else if ((object2 = ((DubsInfo)object2).getSubInfo()) != null) {
            super.G0((ts.b)object2);
        }
        return Unit.a;
    }

    public static /* synthetic */ void G(ShortTvVideoItemView shortTvVideoItemView, Integer n8, Integer n9) {
        ShortTvVideoItemView.a1(shortTvVideoItemView, n8, n9);
    }

    private final void G0(ts.b b9) {
        Object object = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        a$a.f((a$a)object, string2, "onSubtitleSelect", false, n8, null);
        object = com.transsion.shorttv.utils.h.a.d();
        string2 = b9.a().getLanName();
        ((MMKV)object).putString("k_subtitle_language", string2);
        object = com.transsion.subtitle_download.utils.d.a.b();
        string2 = b9.a().getLan();
        String string3 = "k_subtitle_select_lan";
        ((MMKV)object).putString(string3, string2);
        boolean bl = b9.b();
        if (!bl) {
            this.S(b9);
            return;
        }
        object = this.D;
        if (object != null) {
            object.h(b9);
        }
        this.W = null;
    }

    public static /* synthetic */ void H(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvVideoItemView.t0(shortTvVideoItemView);
    }

    private final void H0() {
        boolean bl;
        a$a a$a = lg.a.a;
        String string2 = this.a;
        Object object = this.d;
        Object object2 = this.j;
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "playVideo   data:";
        stringBuilder.append(string3);
        stringBuilder.append(object);
        stringBuilder.append("  orPlayer:");
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        object = a$a;
        a$a.f(a$a, string2, (String)object2, false, n8, null);
        object = this.j;
        if (object != null && !(bl = js.l.b((js.e)(object = this.d))) && (object = this.j) != null && !(bl = js.l.b((js.e)(object = this.d)))) {
            bl = this.i0();
            if (!bl && !(bl = this.U)) {
                string2 = this.a;
                n8 = 4;
                object2 = "player- no free now, show pay dialog";
                stringBuilder = null;
                object = a$a;
                a$a.f(a$a, string2, (String)object2, false, n8, null);
                bl = false;
                this.setLoading(false);
                object = this.j;
                if (object != null) {
                    object.pause();
                }
            } else {
                boolean bl2;
                object = this.j;
                if (object != null && (bl = object.isComplete()) == (bl2 = true) && (object = this.j) != null) {
                    long l8 = 0L;
                    object.seekTo(l8);
                }
                if ((object = this.j) != null) {
                    object.play();
                }
                string2 = this.a;
                n8 = 4;
                object2 = "player- startplay    ";
                stringBuilder = null;
                object = a$a;
                a$a.f(a$a, string2, (String)object2, false, n8, null);
            }
        }
    }

    private final void I(ORPlayerView object, Video serializable) {
        FrameLayout frameLayout;
        Object object2 = ((View)object).getParent();
        int n8 = Intrinsics.c(object2, frameLayout = this.c.e);
        if (n8 == 0) {
            n8 = object2 instanceof ViewGroup;
            if (n8 != 0) {
                object2 = (ViewGroup)object2;
                ((ViewGroup)object2).removeView((View)object);
            }
            n8 = -1;
            object2 = new FrameLayout.LayoutParams(n8, n8);
            frameLayout = this.c.e;
            frameLayout.addView((View)object, (ViewGroup.LayoutParams)object2);
        }
        if (serializable != null) {
            object = serializable.getWidth();
            serializable = serializable.getHeight();
            this.Z0((Integer)object, (Integer)serializable);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void I0(String object, Subject object2, ShortTVItem object3, boolean bl) {
        void var1_4;
        void var2_11;
        int n8;
        String string2;
        int n9 = 2;
        int n10 = 1;
        ExpandView expandView = this.c.d;
        Object[] objectArray = new ShortTvVideoItemView$h(this);
        expandView.setExpandListener((ExpandView$c)objectArray);
        if (string2 != null && (objectArray = ((ShortTVItem)((Object)string2)).getDescription()) != null && (n8 = objectArray.length()) > 0) {
            String string3 = ((ShortTVItem)((Object)string2)).getDescription();
        } else {
            void var2_7;
            String string4 = var2_7.getDescription();
            if (string4 == null) {
                String string5 = "";
            }
        }
        string2 = "format(...)";
        if (var2_11 != null && (n8 = var2_11.length()) != 0) {
            objectArray = StringCompanionObject.a;
            objectArray = new Object[n9];
            objectArray[0] = object;
            objectArray[n10] = var2_11;
            Object[] objectArray2 = Arrays.copyOf(objectArray, n9);
            String string6 = "EP%s | %s";
            String string7 = String.format(string6, objectArray2);
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            Object[] objectArray3 = new Object[n10];
            objectArray3[0] = object;
            Object[] objectArray4 = Arrays.copyOf(objectArray3, n10);
            String string8 = "EP%s";
            String string9 = String.format(string8, objectArray4);
        }
        Intrinsics.g(var1_4, string2);
        expandView.setTitle((CharSequence)var1_4);
    }

    private final void J(View view, Subject object) {
        View view2;
        View view3;
        View view4;
        if (object == null || (object = ((Subject)object).getUnlockType()) == null) {
            object = CollectionsKt.l();
        }
        Integer n8 = 1;
        boolean bl = object.contains(n8);
        Integer n9 = 2;
        boolean bl2 = object.contains(n9);
        int n10 = 0;
        n9 = null;
        if (view != null) {
            int n11 = R$id.iv_lock_icon;
            view4 = (View)view.findViewById(n11);
        } else {
            boolean bl3 = false;
            view4 = null;
        }
        if (view != null) {
            int n12 = R$id.btn_watch_ad_unlock;
            view3 = (View)view.findViewById(n12);
        } else {
            boolean bl4 = false;
            view3 = null;
        }
        if (view != null) {
            int n13 = R$id.tv_buy_to_continue;
            view2 = (View)view.findViewById(n13);
        } else {
            boolean bl5 = false;
            view2 = null;
        }
        if (view != null) {
            n10 = R$id.container_series_info;
            n9 = view.findViewById(n10);
        }
        if (bl && bl2) {
            if (view4 != null) {
                yr.b.e(view4);
            }
            if (view3 != null) {
                yr.b.e(view3);
            }
            if (view2 != null) {
                yr.b.b(view2);
            }
            if (n9 != null) {
                yr.b.e((View)((Object)n9));
            }
        } else if (bl) {
            if (view4 != null) {
                yr.b.e(view4);
            }
            if (view3 != null) {
                yr.b.b(view3);
            }
            if (view2 != null) {
                yr.b.e(view2);
            }
            if (n9 != null) {
                yr.b.e((View)((Object)n9));
            }
        } else if (bl2) {
            if (view4 != null) {
                yr.b.e(view4);
            }
            if (view3 != null) {
                yr.b.e(view3);
            }
            if (view2 != null) {
                yr.b.b(view2);
            }
            if (n9 != null) {
                yr.b.b((View)((Object)n9));
            }
        } else {
            if (view4 != null) {
                yr.b.b(view4);
            }
            if (view3 != null) {
                yr.b.b(view3);
            }
            if (view2 != null) {
                yr.b.b(view2);
            }
            if (n9 != null) {
                yr.b.b((View)((Object)n9));
            }
        }
    }

    private final void J0() {
        int n8;
        int n9 = 2;
        int n10 = 1;
        Object object = this.z;
        if (object != null && (object = ((ShortTvViewModel)object).H0()) != null && (object = (Subject)((LiveData)object).f()) != null) {
            n8 = ((Subject)object).getUnlockFrom();
        } else {
            n8 = 0;
            object = null;
        }
        if (n8 <= 0) {
            return;
        }
        this.U = n10;
        Integer n11 = n8 / 60;
        object = n8 % 60;
        Object[] objectArray = new Object[n9];
        objectArray[0] = n11;
        objectArray[n10] = object;
        Object object2 = Arrays.copyOf(objectArray, n9);
        object2 = String.format("%02d:%02d", object2);
        Intrinsics.g(object2, "format(...)");
        BLTextView bLTextView = this.c.H;
        object2 = this.N((String)object2);
        bLTextView.setText((CharSequence)object2);
        object2 = this.c.H;
        Intrinsics.g(object2, "tvWatchFreeCountdown");
        yr.b.e((View)object2);
    }

    private final void K(View object, Subject object2) {
        boolean bl;
        View view;
        View view2;
        View view3;
        if (object2 == null || (object2 = ((Subject)object2).getUnlockType()) == null) {
            object2 = CollectionsKt.l();
        }
        int n8 = 0;
        View view4 = null;
        if (object != null) {
            int n9 = R$id.iv_lock_icon;
            view3 = (View)((View)object).findViewById(n9);
        } else {
            boolean bl2 = false;
            view3 = null;
        }
        if (object != null) {
            int n10 = R$id.btn_watch_ad_unlock;
            view2 = (View)((View)object).findViewById(n10);
        } else {
            boolean bl3 = false;
            view2 = null;
        }
        if (object != null) {
            int n11 = R$id.tv_buy_to_continue;
            view = (View)((View)object).findViewById(n11);
        } else {
            boolean bl4 = false;
            view = null;
        }
        if (object != null) {
            n8 = R$id.container_series_info;
            view4 = (View)((View)object).findViewById(n8);
        }
        if (bl = object2.contains(object = Integer.valueOf(1))) {
            if (view3 != null) {
                yr.b.e(view3);
            }
            if (view2 != null) {
                yr.b.b(view2);
            }
            if (view != null) {
                yr.b.e(view);
            }
            if (view4 != null) {
                yr.b.e(view4);
            }
        } else {
            object = 2;
            bl = object2.contains(object);
            if (bl) {
                if (view3 != null) {
                    yr.b.e(view3);
                }
                if (view2 != null) {
                    yr.b.e(view2);
                }
                if (view != null) {
                    yr.b.b(view);
                }
                if (view4 != null) {
                    yr.b.b(view4);
                }
            } else {
                if (view3 != null) {
                    yr.b.b(view3);
                }
                if (view2 != null) {
                    yr.b.b(view2);
                }
                if (view != null) {
                    yr.b.b(view);
                }
                if (view4 != null) {
                    yr.b.b(view4);
                }
            }
        }
    }

    private final void K0(js.e object) {
        int n8;
        int n9;
        String string2;
        Object[] objectArray;
        Object object2;
        Object object3;
        int n10;
        Object object4;
        int n11;
        int n12 = 0;
        int n13 = 1;
        Object object5 = this.R;
        if (object5 == null) {
            object5 = this.c.L.inflate();
            this.R = object5;
            if (object5 != null && (object5 = ((View)object5).findViewById(n11 = R$id.btn_buy_full_series)) != null) {
                object4 = new y(this);
                ((View)object5).setOnClickListener((View.OnClickListener)object4);
            }
        }
        if ((object5 = this.R) != null && (object5 = (AppCompatTextView)((View)object5).findViewById(n11 = R$id.btn_watch_ad_unlock)) != null) {
            object4 = new z(this);
            ((View)object5).setOnClickListener((View.OnClickListener)object4);
        }
        object5 = this.z;
        n11 = 0;
        object4 = null;
        object5 = object5 != null && (object5 = ((ShortTvViewModel)object5).H0()) != null ? (Subject)((LiveData)object5).f() : null;
        Object object6 = this.R;
        if (object6 != null && (object6 = (AppCompatTextView)((View)object6).findViewById(n10 = R$id.tv_series_title)) != null) {
            if (object5 != null) {
                object3 = ((Subject)object5).getTitle();
            } else {
                n10 = 0;
                object3 = null;
            }
            ((TextView)object6).setText((CharSequence)object3);
        }
        if ((object6 = this.R) != null && (object6 = (AppCompatTextView)((View)object6).findViewById(n10 = R$id.tv_series_price)) != null) {
            if (object5 != null && (object3 = ((Subject)object5).getSkuInfo()) != null && (object3 = object3.getPrice()) != null) {
                object3 = StringsKt.t((String)object3);
            } else {
                n10 = 0;
                object3 = null;
            }
            if (object5 == null || (object2 = ((Subject)object5).getSkuInfo()) == null || (object2 = ((SkuInfo)object2).getCurrencySymbol()) == null) {
                object2 = "$";
            }
            if (object3 != null) {
                objectArray = new StringBuilder();
                string2 = "From ";
                objectArray.append(string2);
                objectArray.append((String)object2);
                objectArray.append("%.2f");
                object2 = objectArray.toString();
                objectArray = new Object[n13];
                objectArray[0] = object3;
                object3 = Arrays.copyOf(objectArray, n13);
                object3 = String.format((String)object2, object3);
                object2 = "format(...)";
                Intrinsics.g(object3, (String)object2);
                ((TextView)object6).setText((CharSequence)object3);
                yr.b.e((View)object6);
            } else {
                yr.b.b((View)object6);
            }
        }
        if ((object6 = this.f) == null || (object6 = ((Fragment)object6).getActivity()) == null) {
            object6 = this.getContext();
            n10 = object6 instanceof FragmentActivity;
            object6 = n10 != 0 ? (FragmentActivity)object6 : null;
        }
        if (object5 != null && (object3 = ((Subject)object5).getCover()) != null) {
            object3 = object3.getUrl();
        } else {
            n10 = 0;
            object3 = null;
        }
        object2 = this.R;
        if (object2 != null) {
            n9 = R$id.iv_series_cover;
            object2 = (AppCompatImageView)((View)object2).findViewById(n9);
        } else {
            object2 = null;
        }
        if (object2 != null && object3 != null && (n9 = object3.length()) != 0 && object6 != null) {
            object6 = (RequestBuilder)Glide.with((FragmentActivity)object6).load((String)object3).centerCrop();
            ((RequestBuilder)object6).into((ImageView)object2);
        }
        if ((object6 = this.R) != null) {
            n10 = R$id.iv_blur_bg;
            object6 = (AppCompatImageView)((View)object6).findViewById(n10);
        } else {
            object6 = null;
        }
        if (object != null && (object = ((js.e)object).d()) != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getCover()) != null) {
            object4 = ((Cover)object).getUrl();
        }
        object2 = object4;
        if (object6 != null && object4 != null && (n8 = object4.length()) != 0) {
            object3 = com.transsion.shorttv.base.image.blurhash.e.a;
            a0 a02 = new a0((AppCompatImageView)object6);
            int n14 = 6;
            n9 = 0;
            objectArray = null;
            string2 = null;
            com.transsion.shorttv.base.image.blurhash.e.d((e)object3, (String)object4, 0, 0, a02, n14, null);
        }
        n8 = 2;
        if (object5 != null && (n11 = ((Subject)object5).getMiniTvType()) == n8) {
            object4 = this.R;
            this.K((View)object4, (Subject)object5);
        } else {
            object4 = this.R;
            this.J((View)object4, (Subject)object5);
        }
        object4 = this.R;
        if (object4 != null) {
            yr.b.e((View)object4);
        }
        this.S = n13;
        object4 = this.O;
        object6 = this.P;
        ((Handler)object4).removeCallbacks((Runnable)object6);
        this.P0();
        if (object5 != null && (object4 = ((Subject)object5).getUnlockType()) != null && (n11 = (int)(object4.contains(object6 = Integer.valueOf(n13)) ? 1 : 0)) == n13) {
            object4 = this.c.i;
            object6 = "groupPayLockHide";
            Intrinsics.g(object4, (String)object6);
            yr.b.b((View)object4);
        }
        this.V();
        if (object5 != null && (n11 = ((Subject)object5).getMiniTvType()) == n8 && (object4 = ((Subject)object5).getUnlockType()) != null && (n11 = (int)(object4.contains(object6 = Integer.valueOf(n13)) ? 1 : 0)) == n13) {
            n11 = n13;
        } else {
            n11 = 0;
            object4 = null;
        }
        if (object5 != null && (object6 = ((Subject)object5).getUnlockType()) != null && (n8 = (int)(object6.contains(object = Integer.valueOf(n8)) ? 1 : 0)) == n13 && n11 == 0) {
            this.R0();
        }
        object = ss.b.a;
        js.e e9 = this.d;
        if (e9 != null) {
            n12 = e9.c();
        }
        ((b)object).i((Subject)object5, n12);
    }

    private final void L() {
        int n8 = this.S;
        if (n8 != 0) {
            return;
        }
        Object object = this.c.l;
        Object object2 = "ivDownload";
        Intrinsics.g(object, (String)object2);
        n8 = ((View)object).getVisibility();
        if (n8 == 0) {
            object = this.O;
            object2 = this.P;
            ((Handler)object).removeCallbacks((Runnable)object2);
            object = this.O;
            object2 = this.P;
            long l8 = 3000L;
            ((Handler)object).postDelayed((Runnable)object2, l8);
        }
    }

    private static final void L0(ShortTvVideoItemView shortTvVideoItemView, View view) {
        shortTvVideoItemView.S0();
        shortTvVideoItemView.O();
    }

    private static final void M(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.X();
    }

    private static final void M0(ShortTvVideoItemView shortTvVideoItemView, View view) {
        shortTvVideoItemView.S0();
        ShortTvVideoItemView.watchAdToUnlock$shortTvLib_release$default(shortTvVideoItemView, false, 1, null);
    }

    private final SpannableString N(String string2) {
        Object object = this.getContext();
        int n8 = R$string.short_tv_watch_free_countdown;
        Object object2 = new Object[1];
        ForegroundColorSpan foregroundColorSpan = null;
        object2[0] = string2;
        object = ((Context)object).getString(n8, object2);
        Intrinsics.g(object, "getString(...)");
        SpannableString spannableString = new SpannableString((CharSequence)object);
        int n9 = 6;
        int n10 = 0;
        ForegroundColorSpan foregroundColorSpan2 = null;
        Object object3 = object;
        Object object4 = string2;
        int n11 = StringsKt.o0((CharSequence)object, string2, 0, false, n9, null);
        if (n11 < 0) {
            return spannableString;
        }
        int n12 = string2.length() + n11;
        object3 = this.getContext();
        int n13 = R$color.short_tv_white_60;
        int n14 = androidx.core.content.b.getColor((Context)object3, n13);
        object4 = this.getContext();
        n10 = R$color.short_tv_white;
        n13 = androidx.core.content.b.getColor((Context)object4, n10);
        n10 = 33;
        if (n11 > 0) {
            foregroundColorSpan2 = new ForegroundColorSpan(n14);
            spannableString.setSpan(foregroundColorSpan2, 0, n11, n10);
        }
        foregroundColorSpan = new ForegroundColorSpan(n13);
        spannableString.setSpan(foregroundColorSpan, n11, n12, n10);
        n11 = ((String)object).length();
        if (n12 < n11) {
            object2 = new ForegroundColorSpan(n14);
            int n15 = ((String)object).length();
            spannableString.setSpan(object2, n12, n15, n10);
        }
        return spannableString;
    }

    private static final Unit N0(AppCompatImageView appCompatImageView, BitmapDrawable bitmapDrawable) {
        Intrinsics.h(bitmapDrawable, "drawable");
        appCompatImageView.setImageDrawable(bitmapDrawable);
        return Unit.a;
    }

    private final void O() {
        int n8;
        Object object = ss.b.a;
        Object object2 = this.z;
        object2 = object2 != null && (object2 = ((ShortTvViewModel)object2).H0()) != null ? (Subject)((LiveData)object2).f() : null;
        Object object3 = this.d;
        if (object3 != null) {
            n8 = ((js.e)object3).c();
        } else {
            n8 = 0;
            object3 = null;
        }
        String string2 = "minitv_pay";
        String string3 = "";
        ((b)object).h((Subject)object2, n8, string2, string3);
        this.S0();
        object = this.z;
        if (object != null && (object = ((ShortTvViewModel)object).B0()) != null) {
            object2 = this.f;
            if (object2 == null) {
                return;
            }
            n8 = object.a() ? 1 : 0;
            if (n8 != 0) {
                object = object.getUserId();
                this.Q((String)object);
                return;
            }
            object3 = new e0(this, (ShortTvDetailListFragment)object2, (qs.i)object);
            ((ShortTvDetailListFragment)object2).e1((qs.i)object, (Function0)object3);
        }
    }

    private final void O0() {
        ShortTvDetailListFragment shortTvDetailListFragment = this.f;
        if (shortTvDetailListFragment != null) {
            shortTvDetailListFragment.p1();
        }
    }

    private static final Unit P(ShortTvVideoItemView object, ShortTvDetailListFragment u8, qs.i object2) {
        Object object3 = ((ShortTvVideoItemView)object).d;
        if (object3 != null && (object3 = ((js.e)object3).e()) != null) {
            js.e e9 = ((ShortTvVideoItemView)object).d;
            if (e9 != null) {
                int n8 = e9.c();
                ShortTvVideoItemView$b shortTvVideoItemView$b = new ShortTvVideoItemView$b((ShortTvVideoItemView)object, (qs.i)object2);
                object2 = ((ShortTvVideoItemView)object).z;
                if (object2 != null && (object2 = ((ShortTvViewModel)object2).l0()) != null) {
                    u8 = u8.getViewLifecycleOwner();
                    ((LiveData)object2).j(u8, shortTvVideoItemView$b);
                }
                boolean bl = true;
                ((ShortTvVideoItemView)object).setLoading(bl);
                object = ((ShortTvVideoItemView)object).z;
                if (object != null) {
                    ((ShortTvViewModel)object).T((String)object3, n8);
                }
                return Unit.a;
            }
            return Unit.a;
        }
        return Unit.a;
    }

    private final void P0() {
        Object object = this.O;
        Runnable runnable2 = this.P;
        ((Handler)object).removeCallbacks(runnable2);
        object = this.z;
        if (object != null) {
            boolean bl = true;
            ((ShortTvViewModel)object).q1(bl);
        }
    }

    private final void Q(String object) {
        ShortTvVideoItemView shortTvVideoItemView = this;
        Object object2 = nh.m.a;
        boolean n8 = ((m)object2).e();
        if (!n8) {
            object2 = fs.b.a;
            Object object3 = Utils.a();
            int n9 = R$string.short_tv_no_network_toast;
            object3 = ((Context)object3).getString(n9);
            ((fs.b$a)object2).e((CharSequence)object3);
            return;
        }
        if (object != null) {
            int n10 = object.length();
            Object object4 = null;
            if (n10 > 0) {
                object2 = object;
            } else {
                boolean bl = false;
                object2 = null;
            }
            if (object2 != null) {
                Object object5 = shortTvVideoItemView.z;
                if (object5 != null && (object5 = ((ShortTvViewModel)object5).H0()) != null) {
                    Object object6 = object5 = ((LiveData)object5).f();
                    object6 = (Subject)object5;
                    if (object6 != null) {
                        int n11;
                        Object object7;
                        object5 = ((Subject)object6).getSkuInfo();
                        if (object5 == null) {
                            a$a a$a = lg.a.a;
                            String string2 = shortTvVideoItemView.a;
                            a$a.l(a$a, string2, "callPayMethod failed, no sku info.", false, 4, null);
                            return;
                        }
                        if ((object5 = ((SkuInfo)object5).getSkuId()) != null && (object7 = (n11 = object5.length()) > 0 ? object5 : null) != null) {
                            object5 = ((Subject)object6).getSubjectId();
                            if (object5 != null) {
                                n11 = object5.length();
                                if (n11 > 0) {
                                    object4 = object5;
                                }
                                if (object4 != null) {
                                    int n12;
                                    object5 = shortTvVideoItemView.d;
                                    if (object5 != null) {
                                        n12 = ((js.e)object5).c();
                                    } else {
                                        n12 = 0;
                                        object5 = null;
                                    }
                                    com.transsion.shorttv.order.d d9 = com.transsion.shorttv.order.d.a;
                                    Context context = this.getContext();
                                    Map map2 = MapsKt.f(TuplesKt.a("subject_id", object4));
                                    int n13 = 312;
                                    Object var16_24 = null;
                                    boolean bl = false;
                                    Object var18_28 = null;
                                    object5 = object4;
                                    Object object8 = object2;
                                    Context context2 = context;
                                    context = null;
                                    object = object4;
                                    object4 = new CreatePaynicornOrderReqBean("MovieBox", (String)object7, (String)object2, null, null, null, map2, false, null, n13, null);
                                    object5 = new ShortTvVideoItemView$c(shortTvVideoItemView, (Subject)object6, n12, (String)object2);
                                    Object object9 = object4;
                                    object4 = context2;
                                    object2 = d9;
                                    d9.d(context2, (CreatePaynicornOrderReqBean)object, (com.transsion.shorttv.order.b)object5);
                                }
                            }
                            return;
                        }
                        object7 = lg.a.a;
                        String string3 = shortTvVideoItemView.a;
                        int n14 = 4;
                        Object var14_22 = null;
                        String string4 = "callPayMethod failed, skuId is empty.";
                        a$a.l((a$a)object7, string3, string4, false, n14, null);
                    }
                }
                return;
            }
        }
        a$a a$a = lg.a.a;
        String string5 = shortTvVideoItemView.a;
        a$a.l(a$a, string5, "callPayMethod failed, userId is empty.", false, 4, null);
    }

    private final void Q0() {
        Object object = this.f;
        if (object != null && (object = ((Fragment)object).getActivity()) != null) {
            if ((object = ((Activity)object).getWindow()) == null) {
                return;
            }
            int n8 = Build.VERSION.SDK_INT;
            int n9 = 30;
            if (n8 >= n9) {
                if ((object = t2.a((Window)object)) != null) {
                    n8 = j2.a();
                    androidx.core.view.b0.a((WindowInsetsController)object, n8);
                }
            } else {
                ((Window)object).clearFlags(1024);
                object = ((Window)object).getDecorView();
                n8 = 256;
                ((View)object).setSystemUiVisibility(n8);
            }
        }
    }

    private static final void R(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.O0();
    }

    private final void R0() {
        int n8;
        int n9;
        this.S0();
        Integer n10 = this.Q;
        a1 a12 = null;
        if (n10 == null || (n9 = ((Number)n10).intValue()) <= 0) {
            n8 = 0;
            n10 = null;
        }
        this.updateUnlockCountdownText$shortTvLib_release(n10);
        if (n10 != null && (a12 = this.V) != null) {
            n8 = n10;
            a12.a(n8);
        }
    }

    private final void S(ts.b object) {
        int n8 = this.a0;
        if (n8 != 0) {
            object = fs.b.a;
            n8 = R$string.short_tv_subtitle_is_downloading;
            ((fs.b$a)object).d(n8);
            return;
        }
        Object object2 = nh.m.a;
        n8 = ((m)object2).e() ? 1 : 0;
        if (n8 == 0) {
            object = fs.b.a;
            n8 = R$string.short_tv_no_network_toast;
            ((fs.b$a)object).d(n8);
            return;
        }
        object2 = com.transsion.shorttv.subtitle.manager.b.a;
        ((b$a)object2).b().b(this);
        ((ts.b)object).a().setStatus(2);
        this.a0 = true;
        a$a a$a = lg.a.a;
        String string2 = this.a;
        String string3 = ShortTvVideoItemView.class.getSimpleName();
        String string4 = ((ts.b)object).a().getName();
        int n9 = ((ts.b)object).a().getType();
        String string5 = ((ts.b)object).a().getSubtitleName();
        String string6 = ((ts.b)object).a().getResourceId();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> downloadSubtitle() --> \u5185\u7f6e\u5b57\u5e55\u5217\u8868\uff0c\u4e0b\u8f7d\u5b57\u5e55\uff0cname = ");
        stringBuilder.append(string4);
        stringBuilder.append(", subtype = ");
        stringBuilder.append(n9);
        stringBuilder.append(",download subtitleName = ");
        stringBuilder.append(string5);
        stringBuilder.append(", subResourceId = ");
        stringBuilder.append(string6);
        stringBuilder.append("~");
        string4 = stringBuilder.toString();
        a$a.f(a$a, string2, string4, false, 4, null);
        ((ts.b)object).a().setAutoDownload(false);
        this.W = object;
        ((b$a)object2).b().d((ts.b)object);
    }

    private final void S0() {
        a1 a12 = this.V;
        if (a12 != null) {
            a12.b();
        }
        this.updateUnlockCountdownText$shortTvLib_release(null);
    }

    private static final void T(ShortTvVideoItemView shortTvVideoItemView, Boolean bl) {
        shortTvVideoItemView.T0();
    }

    private final void T0() {
        boolean bl;
        Object object = this.z;
        long l8 = object != null && (object = ((ShortTvViewModel)object).H0()) != null && (object = (Subject)((LiveData)object).f()) != null && (object = ((Subject)object).getShortTVFavInfo()) != null && (object = ((ShortTVFavInfo)object).getFavoriteNum()) != null ? Long.parseLong((String)object) : 0L;
        object = ds.f.a(l8);
        this.c.z.setText((CharSequence)object);
        object = this.c.z;
        Object object2 = this.z;
        if (object2 != null && (object2 = ((ShortTvViewModel)object2).H0()) != null && (object2 = (Subject)((LiveData)object2).f()) != null && (object2 = ((Subject)object2).getShortTVFavInfo()) != null) {
            bl = ((ShortTVFavInfo)object2).getHasFavorite();
        } else {
            bl = false;
            object2 = null;
        }
        ((View)object).setSelected(bl);
    }

    private final void U(js.f object) {
        int n8;
        boolean bl = object instanceof js.i;
        if (bl) {
            n8 = R$string.short_tv_error_load_failed;
            object = n8;
        } else {
            bl = object instanceof js.h;
            if (bl) {
                n8 = R$string.short_tv_favorite_remove_toast;
                object = n8;
            } else {
                n8 = object instanceof js.g;
                if (n8 != 0) {
                    n8 = R$string.short_tv_favorite_toast;
                    object = n8;
                } else {
                    n8 = 0;
                    object = null;
                }
            }
        }
        if (object != null) {
            n8 = ((Number)object).intValue();
            fs.b$a b$a = fs.b.a;
            b$a.d(n8);
        }
    }

    private final void U0(long l8) {
        l8 = RangesKt.g(l8 / 1000L, 0L);
        long l9 = 60;
        Long l10 = l8 / l9;
        Object object = Long.valueOf(l8 % l9);
        int n8 = 2;
        Object[] objectArray = new Object[n8];
        objectArray[0] = l10;
        objectArray[1] = object;
        object = Arrays.copyOf(objectArray, n8);
        object = String.format("%02d:%02d", object);
        Intrinsics.g(object, "format(...)");
        BLTextView bLTextView = this.c.H;
        object = this.N((String)object);
        bLTextView.setText((CharSequence)object);
    }

    private final void V() {
        this.U = false;
        BLTextView bLTextView = this.c.H;
        Intrinsics.g(bLTextView, "tvWatchFreeCountdown");
        yr.b.b(bLTextView);
    }

    private final void V0(long l8) {
        AppCompatSeekBar appCompatSeekBar = this.c.u;
        int n8 = (int)l8;
        appCompatSeekBar.setProgress(n8);
        this.c.s.setProgress(n8);
    }

    private final void W() {
        this.S0();
        this.V();
        Object object = this.T;
        if (object != null) {
            int n8 = 1;
            STCommonVideoAdHelper.q((STCommonVideoAdHelper)object, 0, n8, null);
        }
        this.T = null;
        this.S = false;
        object = this.R;
        if (object != null) {
            yr.b.b((View)object);
        }
        object = this.c.i;
        Intrinsics.g(object, "groupPayLockHide");
        yr.b.e((View)object);
        this.L();
    }

    private final void W0(long l8) {
        Object object = this.c.u;
        int n8 = (int)l8;
        ((ProgressBar)object).setMax(n8);
        this.c.s.setMax(n8);
        a$a a$a = lg.a.a;
        String string2 = this.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("updateProgressMax: ");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append("  : ");
        ((StringBuilder)object).append(this);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    private final void X() {
        boolean bl = this.S;
        if (bl) {
            return;
        }
        Object object = this.O;
        Runnable runnable2 = this.P;
        ((Handler)object).removeCallbacks(runnable2);
        object = this.z;
        if (object != null) {
            runnable2 = null;
            ((ShortTvViewModel)object).q1(false);
        }
    }

    private static final void X0(ShortTvVideoItemView object) {
        object = ((ShortTvVideoItemView)object).z;
        if (object != null) {
            ((ShortTvViewModel)object).e1(false);
        }
    }

    private final void Y() {
        Object object = this.f;
        if (object != null && (object = ((Fragment)object).getActivity()) != null) {
            if ((object = ((Activity)object).getWindow()) == null) {
                return;
            }
            int n8 = Build.VERSION.SDK_INT;
            int n9 = 30;
            if (n8 >= n9) {
                if ((object = t2.a((Window)object)) != null) {
                    n8 = j2.a();
                    androidx.core.view.e0.a((WindowInsetsController)object, n8);
                    n8 = 2;
                    v2.a((WindowInsetsController)object, n8);
                }
            } else {
                ((Window)object).addFlags(1024);
                object = ((Window)object).getDecorView();
                n8 = 1284;
                ((View)object).setSystemUiVisibility(n8);
            }
        }
    }

    private final void Y0(boolean bl) {
        boolean bl2;
        int n8 = com.blankj.utilcode.util.y.c();
        double d9 = bl ? 0.27 : ((bl2 = this.G) ? 0.4 : 0.36);
        double d10 = (double)n8 * d9;
        int n9 = (int)d10;
        FrameLayout frameLayout = this.c.f;
        Intrinsics.g(frameLayout, "flSubtitle");
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            int n10;
            layoutParams = (ConstraintLayout$b)layoutParams;
            ((ConstraintLayout$b)layoutParams).k = n10 = -1;
            ((ConstraintLayout$b)layoutParams).l = 0;
            ((ViewGroup.MarginLayoutParams)layoutParams).bottomMargin = n9;
            ((ConstraintLayout$b)layoutParams).u = n10;
            ((ConstraintLayout$b)layoutParams).v = 0;
            frameLayout.setLayoutParams(layoutParams);
            return;
        }
        NullPointerException nullPointerException = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        throw nullPointerException;
    }

    private final void Z(Context context) {
        GestureDetector gestureDetector;
        ShortTvVideoItemView$e shortTvVideoItemView$e = new ShortTvVideoItemView$e(this);
        this.m = gestureDetector = new GestureDetector(context, shortTvVideoItemView$e);
        this.e0();
    }

    private final void Z0(Integer object, Integer object2) {
        block5: {
            String string2;
            block14: {
                block11: {
                    int n8;
                    Object object3;
                    block6: {
                        block7: {
                            block12: {
                                block13: {
                                    float f9;
                                    String string3;
                                    int n9;
                                    int n10;
                                    int n11;
                                    block8: {
                                        block9: {
                                            block10: {
                                                if (object == null || object2 == null || (n11 = ((Integer)object).intValue()) == 0) break block5;
                                                n11 = this.F ? 1 : 0;
                                                object3 = "flContainer";
                                                string2 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
                                                if (n11 == 0) break block6;
                                                n11 = this.getWidth();
                                                if (n11 <= 0 || (n11 = this.getHeight()) <= 0) break block7;
                                                n11 = this.getWidth();
                                                int n12 = this.getHeight();
                                                this.G = false;
                                                com.blankj.utilcode.util.a0.a(54.0f);
                                                float f10 = 14.0f;
                                                n10 = com.blankj.utilcode.util.a0.a(f10);
                                                float f11 = 4.0f;
                                                com.blankj.utilcode.util.a0.a(f11);
                                                int n13 = (Integer)object2;
                                                int n14 = (Integer)object;
                                                n9 = -1;
                                                string3 = "llCtr";
                                                if (n13 <= n14) break block8;
                                                float f12 = 50.0f;
                                                int n15 = com.blankj.utilcode.util.a0.a(f12);
                                                object2 = this.c.e;
                                                Intrinsics.g(object2, (String)object3);
                                                object3 = ((View)object2).getLayoutParams();
                                                if (object3 == null) break block9;
                                                object3 = (ConstraintLayout$b)object3;
                                                ((ViewGroup.MarginLayoutParams)object3).width = n11;
                                                ((ViewGroup.MarginLayoutParams)object3).height = n12 -= n15;
                                                n15 = 0;
                                                f12 = 0.0f;
                                                ((ConstraintLayout$b)object3).H = 0.0f;
                                                ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object3);
                                                object = this.j;
                                                if (object != null) {
                                                    object2 = ScaleMode.SCALE_ASPECT_FILL;
                                                    object.setScaleMode((ScaleMode)((Object)object2));
                                                }
                                                object = this.c.p;
                                                Intrinsics.g(object, string3);
                                                object2 = ((View)object).getLayoutParams();
                                                if (object2 == null) break block10;
                                                object2 = (ConstraintLayout$b)object2;
                                                ((ConstraintLayout$b)object2).l = 0;
                                                ((ConstraintLayout$b)object2).k = n9;
                                                ((ViewGroup.MarginLayoutParams)object2).bottomMargin = n10;
                                                ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
                                                break block11;
                                            }
                                            object = new NullPointerException(string2);
                                            throw object;
                                        }
                                        object = new NullPointerException(string2);
                                        throw object;
                                    }
                                    FrameLayout frameLayout = this.c.e;
                                    Intrinsics.g(frameLayout, (String)object3);
                                    object3 = frameLayout.getLayoutParams();
                                    if (object3 == null) break block12;
                                    object3 = (ConstraintLayout$b)object3;
                                    ((ViewGroup.MarginLayoutParams)object3).width = n11;
                                    int n16 = (Integer)object2 * n11;
                                    int n17 = (Integer)object;
                                    ((ViewGroup.MarginLayoutParams)object3).height = n16 /= n17;
                                    n17 = 0x3F000000;
                                    ((ConstraintLayout$b)object3).H = f9 = 0.5f;
                                    frameLayout.setLayoutParams((ViewGroup.LayoutParams)object3);
                                    object = this.j;
                                    if (object != null) {
                                        object2 = ScaleMode.SCALE_ASPECT_FIT;
                                        object.setScaleMode((ScaleMode)((Object)object2));
                                    }
                                    object = this.c.p;
                                    Intrinsics.g(object, string3);
                                    object2 = ((View)object).getLayoutParams();
                                    if (object2 == null) break block13;
                                    object2 = (ConstraintLayout$b)object2;
                                    ((ConstraintLayout$b)object2).l = 0;
                                    ((ConstraintLayout$b)object2).k = n9;
                                    ((ViewGroup.MarginLayoutParams)object2).bottomMargin = n10;
                                    ((View)object).setLayoutParams((ViewGroup.LayoutParams)object2);
                                    break block11;
                                }
                                object = new NullPointerException(string2);
                                throw object;
                            }
                            object = new NullPointerException(string2);
                            throw object;
                        }
                        m0 m02 = new m0(this, (Integer)object, (Integer)object2);
                        this.post(m02);
                        return;
                    }
                    FrameLayout frameLayout = this.c.e;
                    Intrinsics.g(frameLayout, (String)object3);
                    object3 = frameLayout.getLayoutParams();
                    if (object3 == null) break block14;
                    object3 = (ConstraintLayout$b)object3;
                    ((ViewGroup.MarginLayoutParams)object3).width = n8 = com.blankj.utilcode.util.y.e();
                    int n18 = (Integer)object2;
                    n8 = ((ViewGroup.MarginLayoutParams)object3).width;
                    n18 *= n8;
                    int n19 = (Integer)object;
                    ((ViewGroup.MarginLayoutParams)object3).height = n18 /= n19;
                    frameLayout.setLayoutParams((ViewGroup.LayoutParams)object3);
                }
                return;
            }
            object = new NullPointerException(string2);
            throw object;
        }
    }

    private final void a0() {
        c c9;
        LinearLayout linearLayout = this.c.q;
        Intrinsics.g(linearLayout, "llDownloadGuideBubble");
        ShortTvVideoItemView$f shortTvVideoItemView$f = new ShortTvVideoItemView$f(this);
        this.t = c9 = new c(linearLayout, shortTvVideoItemView$f);
    }

    private static final void a1(ShortTvVideoItemView shortTvVideoItemView, Integer n8, Integer n9) {
        shortTvVideoItemView.Z0(n8, n9);
    }

    public static final /* synthetic */ void access$autoHideRightMenu(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.L();
    }

    public static final /* synthetic */ void access$callPayMethod(ShortTvVideoItemView shortTvVideoItemView, String string2) {
        shortTvVideoItemView.Q(string2);
    }

    public static final /* synthetic */ void access$favoriteResultToast(ShortTvVideoItemView shortTvVideoItemView, js.f f9) {
        shortTvVideoItemView.U(f9);
    }

    public static final /* synthetic */ js.e access$getData$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.d;
    }

    public static final /* synthetic */ ShortTvViewModel access$getMShortTvViewModel$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.z;
    }

    public static final /* synthetic */ g access$getOrPlayer$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.j;
    }

    public static final /* synthetic */ ORPlayerView access$getOrPlayerView$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.k;
    }

    public static final /* synthetic */ PagerLayoutManager access$getPagerLayoutManager$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.l;
    }

    public static final /* synthetic */ String access$getTAG$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.a;
    }

    public static final /* synthetic */ ms.k0 access$getViewBinding$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.c;
    }

    public static final /* synthetic */ boolean access$isHorizontalDragging$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.p;
    }

    public static final /* synthetic */ boolean access$isLoading$p(ShortTvVideoItemView shortTvVideoItemView) {
        return shortTvVideoItemView.N;
    }

    public static final /* synthetic */ void access$onDoubleClick(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.v0();
    }

    public static final /* synthetic */ void access$playVideo(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.H0();
    }

    public static final /* synthetic */ void access$setHorizontalDragging$p(ShortTvVideoItemView shortTvVideoItemView, boolean bl) {
        shortTvVideoItemView.p = bl;
    }

    public static final /* synthetic */ void access$setLoading(ShortTvVideoItemView shortTvVideoItemView, boolean bl) {
        shortTvVideoItemView.setLoading(bl);
    }

    public static final /* synthetic */ void access$showRightMenu(ShortTvVideoItemView shortTvVideoItemView) {
        shortTvVideoItemView.P0();
    }

    public static final /* synthetic */ void access$updateProgress(ShortTvVideoItemView shortTvVideoItemView, long l8) {
        shortTvVideoItemView.V0(l8);
    }

    /*
     * Unable to fully structure code
     */
    private final void b0() {
        block21: {
            block20: {
                var1_1 = lg.a.a;
                var2_2 = this.a;
                var3_3 = 4;
                var4_4 = 5.6E-45f;
                var5_5 = 0.0f;
                var6_6 = null;
                var7_7 = 0;
                var8_8 = null;
                var9_9 = var1_1;
                a$a.f(var1_1, (String)var2_2, "initLanguage", false, var3_3, null);
                var10_10 = this.F;
                var11_11 = 2;
                var12_12 = false;
                var13_13 = null;
                if (var10_10 != 0) {
                    var9_9 = this.c.K;
                    var9_9.setTextSize(var11_11, 24.0f);
                    var2_2 = Typeface.create("sans-serif-medium", 0);
                    var9_9.setTypeface((Typeface)var2_2);
                    var2_2 = "#CC000000";
                    var11_11 = Color.parseColor((String)var2_2);
                    var3_3 = 0x40800000;
                    var4_4 = 4.0f;
                    var5_5 = 2.0f;
                    var9_9.setShadowLayer(var4_4, 0.0f, var5_5, var11_11);
                    var11_11 = 17;
                    var9_9.setGravity(var11_11);
                } else {
                    var9_9 = this.c.K;
                    var3_3 = 1098907648;
                    var4_4 = 16.0f;
                    var9_9.setTextSize(var11_11, var4_4);
                    var2_2 = Typeface.DEFAULT;
                    var9_9.setTypeface((Typeface)var2_2);
                    var9_9.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
                }
                var9_9 = this.z;
                var14_14 = null;
                var15_15 = var9_9 != null && (var9_9 = var9_9.Z()) != null ? (var9_9 = (DubsInfoData)var9_9.f()) : null;
                var16_16 = 1;
                if (var15_15 != null && (var9_9 = (Collection)var15_15.getDubs()) != null && (var10_10 = var9_9.isEmpty()) == 0) {
                    var10_10 = var16_16;
                } else {
                    var10_10 = 0;
                    var9_9 = null;
                }
                var11_11 = (int)this.F;
                var13_13 = "tvLanguage";
                if (var11_11 == 0) break block20;
                var2_2 = this.c.A;
                Intrinsics.g(var2_2, (String)var13_13);
                yr.b.b((View)var2_2);
                var2_2 = "tvAudio";
                if (var10_10 == 0) ** GOTO lbl-1000
                if (var15_15 != null && (var9_9 = var15_15.getDubs()) != null) {
                    var10_10 = var9_9.size();
                } else {
                    var10_10 = 0;
                    var9_9 = null;
                }
                if (var10_10 > var16_16) {
                    var9_9 = this.c.w;
                    Intrinsics.g(var9_9, (String)var2_2);
                    yr.b.e((View)var9_9);
                } else lbl-1000:
                // 2 sources

                {
                    var9_9 = this.c.w;
                    Intrinsics.g(var9_9, (String)var2_2);
                    yr.b.b((View)var9_9);
                }
                break block21;
            }
            var2_2 = this.c.A;
            Intrinsics.g(var2_2, (String)var13_13);
            yr.b.e((View)var2_2);
            if (var10_10 != 0) {
                var2_2 = this.a;
                if (var15_15 != null) {
                    var9_9 = var15_15.getDubs();
                } else {
                    var10_10 = 0;
                    var9_9 = null;
                }
                var13_13 = new StringBuilder();
                var13_13.append("initLanguage--- hasDubs :");
                var13_13.append(var9_9);
                var13_13 = var13_13.toString();
                var3_3 = 4;
                var4_4 = 5.6E-45f;
                var5_5 = 0.0f;
                var6_6 = null;
                var7_7 = 0;
                var8_8 = null;
                var9_9 = var1_1;
                a$a.f(var1_1, (String)var2_2, (String)var13_13, false, var3_3, null);
                var9_9 = this.c.A;
                var9_9.setSelected((boolean)var16_16);
                if (var15_15 != null && (var9_9 = var15_15.getDubs()) != null) {
                    var9_9 = ((Iterable)var9_9).iterator();
                    while ((var11_11 = (int)var9_9.hasNext()) != 0) {
                        var2_2 = (DubsInfo)var9_9.next();
                        var13_13 = var2_2.getSubjectId();
                        var8_8 = this.z;
                        if (var8_8 != null && (var8_8 = var8_8.H0()) != null && (var8_8 = (Subject)var8_8.f()) != null) {
                            var8_8 = var8_8.getSubjectId();
                        } else {
                            var7_7 = 0;
                            var8_8 = null;
                        }
                        if (!(var12_12 = Intrinsics.c(var13_13, var8_8))) continue;
                        var13_13 = this.c.A;
                        var2_2 = var2_2.getLanName();
                        var13_13.setText((CharSequence)var2_2);
                    }
                }
                return;
            }
        }
        var9_9 = this.d;
        if (var9_9 != null && (var10_10 = var9_9.c()) == 0) {
            var7_7 = var16_16;
        }
        if (var7_7 != 0) {
            var2_2 = this.a;
            var9_9 = var1_1;
            a$a.f(var1_1, (String)var2_2, "\u9884\u544a\u7247\u6ca1\u6709\u5b57\u5e55\uff0c\u4e0d\u5904\u7406", false, 4, null);
            return;
        }
        var2_2 = this.a;
        var9_9 = this.h;
        var13_13 = new StringBuilder();
        var13_13.append(">>>>>>>--------------------initLanguage subtitle, position:");
        var13_13.append(var9_9);
        var13_13 = var13_13.toString();
        var3_3 = 4;
        var4_4 = 5.6E-45f;
        var5_5 = 0.0f;
        var6_6 = null;
        var7_7 = 0;
        var8_8 = null;
        var9_9 = var1_1;
        a$a.f(var1_1, (String)var2_2, (String)var13_13, false, var3_3, null);
        var9_9 = this.f;
        if (var9_9 != null && (var13_13 = var9_9.getActivity()) != null && (var10_10 = (int)var13_13.isDestroyed()) == 0 && (var10_10 = (int)var13_13.isFinishing()) == 0 && (var6_6 = this.d) != null) {
            var9_9 = this.D;
            if (var9_9 != null) {
                var9_9.onDestroy();
            }
            var2_2 = com.transsion.shorttv.subtitle.a.a;
            var8_8 = this.c;
            var17_17 = this.z;
            if (var17_17 != null && (var9_9 = var17_17.H0()) != null && (var9_9 = (Subject)var9_9.f()) != null) {
                var14_14 = var9_9.getOps();
            }
            var1_1 = var14_14;
            var9_9 = var2_2.a((FragmentActivity)var13_13, (ms.k0)var8_8, var17_17, var6_6, var14_14);
            var9_9.e();
            var2_2 = new b0(this);
            var9_9.a((Function1)var2_2);
            var2_2 = new c0(this);
            var9_9.b((Function1)var2_2);
            this.D = var9_9;
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void b1(js.e var1_1) {
        var2_2 = 1;
        var3_3 = 0L;
        this.V0(var3_3);
        if (var1_1 != null) {
            var5_4 = var1_1.c();
            if (var5_4 == 0) {
                var6_5 = this.c.G;
                var7_6 = this.getContext();
                var8_7 = R$string.short_tv_trailer;
                var7_6 = var7_6.getString(var8_7);
                var6_5.setText((CharSequence)var7_6);
            } else {
                var9_8 = this.c.G;
                var10_9 = StringCompanionObject.a;
                var7_6 = com.transsion.shorttv.utils.i.e(var5_4);
                var10_9 = new Object[var2_2];
                var10_9[0] = var7_6;
                var6_5 = Arrays.copyOf(var10_9, var2_2);
                var6_5 = String.format("EP%s", (Object[])var6_5);
                var7_6 = "format(...)";
                Intrinsics.g(var6_5, (String)var7_6);
                var9_8.setText((CharSequence)var6_5);
            }
        }
        var2_2 = 0;
        var6_5 = null;
        if (var1_1 == null || (var1_1 = var1_1.d()) == null || (var1_1 = var1_1.getVideo()) == null) ** GOTO lbl-1000
        var7_6 = var1_1.getFirstFrame();
        if (var7_6 != null && (var7_6 = var7_6.getUrl()) != null) lbl-1000:
        // 2 sources

        {
            while (true) {
                var10_9 = var7_6;
                break;
            }
        } else {
            if ((var1_1 = var1_1.getCover()) != null) {
                var7_6 = var1_1.getUrl();
                ** continue;
            }
            var10_9 = null;
        }
        if (var10_9 != null) {
            var9_8 = as.b.a;
            var11_10 = this.b;
            var12_11 = 120;
            var1_1 = as.b$a.e((as.b$a)var9_8, (String)var10_9, var11_10, var11_10, false, false, false, 0, var12_11, null);
            var2_2 = (int)Intrinsics.c(var1_1, var6_5 = this.c.k.getTag());
            if (var2_2 != 0) {
                return;
            }
            var6_5 = this.f;
            if (var6_5 != null && (var6_5 = var6_5.getActivity()) != null) {
                var7_6 = lg.a.a;
                var9_8 = this.a;
                var10_9 = new StringBuilder();
                var10_9.append("into  ");
                var10_9.append(this);
                var10_9 = var10_9.toString();
                var11_10 = 4;
                a$a.f((a$a)var7_6, (String)var9_8, (String)var10_9, false, var11_10, null);
                var7_6 = this.c.k;
                var7_6.setTag(var1_1);
                var1_1 = Glide.with((FragmentActivity)var6_5).load((String)var1_1);
                var6_5 = new ShortTvVideoItemView$i(this);
                var1_1 = var1_1.addListener((RequestListener)var6_5);
                var6_5 = this.c.k;
                var1_1.into((ImageView)var6_5);
            }
        } else lbl-1000:
        // 2 sources

        {
            var1_1 = this.c.k;
            var1_1.setImageDrawable(null);
        }
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit c0(ShortTvVideoItemView view, boolean bl) {
        int n8 = ((ShortTvVideoItemView)view).F;
        if (n8 != 0) {
            void var1_4;
            view = ((ShortTvVideoItemView)view).c.F;
            String string2 = "tvSubtitles";
            Intrinsics.g(view, string2);
            if (bl) {
                boolean bl2 = false;
                Object var4_8 = null;
            } else {
                int n9 = 8;
            }
            view.setVisibility((int)var1_4);
        } else {
            Object object = ((ShortTvVideoItemView)view).z;
            if (object != null && (object = ((ShortTvViewModel)object).Z()) != null) {
                object = (DubsInfoData)((LiveData)object).f();
            } else {
                n8 = 0;
                object = null;
            }
            if (object != null && (object = (Collection)((DubsInfoData)object).getDubs()) != null && (n8 = object.isEmpty()) == 0) {
                return Unit.a;
            }
            object = ((ShortTvVideoItemView)view).c.A;
            ((View)object).setSelected(bl);
            if (!bl) {
                view = ((ShortTvVideoItemView)view).c.A;
                Object object2 = Utils.a();
                n8 = R$string.short_tv_language;
                object2 = ((Context)object2).getString(n8);
                ((TextView)view).setText((CharSequence)object2);
            }
        }
        return Unit.a;
    }

    private static final Unit c1(ShortTvVideoItemView shortTvVideoItemView, FragmentActivity object, Subject subject, int n8, AppCompatTextView appCompatTextView, js.e e9, boolean bl, String object2, String object3) {
        Intrinsics.h(object2, "errorCode");
        Object object4 = "errorMessage";
        Intrinsics.h(object3, (String)object4);
        if (bl) {
            STCommonVideoAdHelper sTCommonVideoAdHelper = shortTvVideoItemView.T;
            if (sTCommonVideoAdHelper != null) {
                object2 = new j0(shortTvVideoItemView, e9);
                object4 = object3;
                object3 = new k0(shortTvVideoItemView, subject, n8, e9, appCompatTextView);
                sTCommonVideoAdHelper.u((Activity)object, (Function0)object2, (Function1)object3);
            }
        } else {
            object4 = ss.b.a;
            String string2 = "fail";
            String string3 = "play";
            ((b)object4).l(subject, n8, string2, (String)object3, (String)object2, string3);
            object = fs.b.a;
            int n9 = R$string.short_tv_ad_unlocked_get_ad_failed;
            ((fs.b$a)object).d(n9);
            object = null;
            shortTvVideoItemView.T = null;
            if (appCompatTextView != null) {
                boolean bl2 = true;
                ((View)appCompatTextView).setEnabled(bl2);
            }
        }
        return Unit.a;
    }

    private static final Unit d0(ShortTvVideoItemView view, ts.b object) {
        boolean bl = ((ShortTvVideoItemView)view).F;
        if (!bl) {
            view = ((ShortTvVideoItemView)view).c.A;
            object = object != null && (object = ((ts.b)object).a()) != null ? ((SubtitleDownloadTable)object).getLanName() : null;
            ((TextView)view).setText((CharSequence)object);
        }
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final Unit d1(ShortTvVideoItemView object, js.e object2) {
        Object object3;
        block16: {
            int n8;
            Object object4;
            Object object5;
            Object object6;
            block19: {
                Throwable throwable2;
                block18: {
                    block17: {
                        block12: {
                            Object object7;
                            block15: {
                                boolean bl;
                                block13: {
                                    block14: {
                                        object3 = ((ShortTvVideoItemView)object).z;
                                        if (object3 == null) return Unit.a;
                                        if ((object3 = ((ShortTvViewModel)object3).H0()) == null) return Unit.a;
                                        if ((object3 = (Subject)((LiveData)object3).f()) == null) {
                                            return Unit.a;
                                        }
                                        if (object2 == null || (object2 = ((js.e)object2).d()) == null) break block16;
                                        object6 = ur.a.a;
                                        object6 = "unlockEpCount";
                                        object5 = "ShortTvPlayerUnlockPlayScene";
                                        object4 = null;
                                        try {
                                            object7 = Result.Companion;
                                            object7 = com.transsion.ad.scene.d.a;
                                            object5 = ((com.transsion.ad.scene.d)object7).b((String)object5);
                                            if (object5 != null) {
                                                object6 = ((JsonObject)object5).get((String)object6);
                                            } else {
                                                n8 = 0;
                                                object6 = null;
                                            }
                                            object5 = Integer.class;
                                            object5 = Reflection.b(object5);
                                            object7 = String.class;
                                            object7 = Reflection.b(object7);
                                            bl = Intrinsics.c(object5, object7);
                                            if (bl) {
                                                if (object6 != null) {
                                                    ((JsonElement)object6).getAsString();
                                                }
                                                break block12;
                                            }
                                            object7 = Integer.TYPE;
                                            bl = Intrinsics.c(object5, object7 = Reflection.b(object7));
                                            if (!bl) break block13;
                                            if (object6 != null) {
                                                n8 = ((JsonElement)object6).getAsInt();
                                                object6 = n8;
                                                break block14;
                                            }
                                            n8 = 0;
                                            object6 = null;
                                        }
                                        catch (Throwable throwable2) {}
                                    }
                                    boolean bl2 = object6 instanceof Integer;
                                    if (bl2) break block17;
                                    break block12;
                                }
                                object7 = Long.TYPE;
                                object7 = Reflection.b(object7);
                                bl = Intrinsics.c(object5, object7);
                                if (!bl) break block15;
                                if (object6 != null) {
                                    ((JsonElement)object6).getAsLong();
                                }
                                break block12;
                                break block18;
                            }
                            object7 = Boolean.TYPE;
                            boolean bl = Intrinsics.c(object5, object7 = Reflection.b(object7));
                            if (bl && object6 != null) {
                                ((JsonElement)object6).getAsBoolean();
                            }
                        }
                        n8 = 0;
                        object6 = null;
                    }
                    object6 = Result.constructor-impl(object6);
                    break block19;
                }
                object5 = Result.Companion;
                object6 = Result.constructor-impl(ResultKt.a(throwable2));
            }
            object5 = Result.exceptionOrNull-impl(object6);
            if (object5 == null) {
                object4 = object6;
            }
            n8 = (object4 = (Integer)object4) != null ? (Integer)object4 : 1;
            object5 = zr.b.a;
            ((zr.b)object5).g((Subject)object3, (ShortTVItem)object2, n8);
        }
        if ((object2 = ((Subject)object3).getSubjectId()) == null) return Unit.a;
        object = ((ShortTvVideoItemView)object).z;
        if (object == null) return Unit.a;
        ((ShortTvViewModel)object).a1((String)object2);
        return Unit.a;
    }

    private final void e0() {
        Object object = this.getContext();
        ShortTvVideoProgressDragGestureView shortTvVideoProgressDragGestureView = this.c.J;
        Object object2 = new com.transsion.shorttv.base.widget.e((Context)object, shortTvVideoProgressDragGestureView);
        object = new ShortTvVideoItemView$g(this);
        ((com.transsion.shorttv.base.widget.e)object2).r((e$a)object);
        object2 = this.c.u;
        object = new n0();
        ((View)object2).setOnTouchListener((View.OnTouchListener)object);
    }

    private static final Unit e1(ShortTvVideoItemView object, Subject object2, int n8, js.e e9, AppCompatTextView appCompatTextView, boolean bl) {
        b b9 = null;
        ((ShortTvVideoItemView)object).T = null;
        if (bl) {
            b b10 = ss.b.a;
            String string2 = "0";
            String string3 = "play";
            String string4 = "success";
            String string5 = "";
            b10.l((Subject)object2, n8, string4, string5, string2, string3);
            object2 = ((ShortTvVideoItemView)object).j;
            ORPlayerView oRPlayerView = ((ShortTvVideoItemView)object).k;
            ((ShortTvVideoItemView)object).updateShortTvInfo((g)object2, oRPlayerView, e9);
            if (e9 != null) {
                ((ShortTvVideoItemView)object).o0(e9);
            }
            object = fs.b.a;
            int n9 = R$string.short_tv_locked_episode_unlocked;
            ((fs.b$a)object).d(n9);
        } else {
            b9 = ss.b.a;
            String string6 = "0";
            String string7 = "play";
            String string8 = "cancel";
            String string9 = "";
            Subject subject = object2;
            b9.l((Subject)object2, n8, string8, string9, string6, string7);
        }
        if (appCompatTextView != null) {
            boolean bl2 = true;
            ((View)appCompatTextView).setEnabled(bl2);
        }
        return Unit.a;
    }

    private static final boolean f0(View view, MotionEvent motionEvent) {
        return true;
    }

    private final void g0() {
        int n8;
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        Object object4;
        Object object5;
        block14: {
            block13: {
                block12: {
                    object5 = this.z;
                    object4 = null;
                    if (object5 == null || (object5 = ((ShortTvViewModel)object5).a0()) == null || (object5 = (List)((LiveData)object5).f()) == null) break block13;
                    object5 = ((Iterable)object5).iterator();
                    while (bl = object5.hasNext()) {
                        int n9;
                        int n10;
                        object2 = object3 = object5.next();
                        object2 = object3;
                        object = this.d;
                        if (object == null || (n10 = ((ShortTVItem)object2).getEp()) != (n9 = ((js.e)object).c())) continue;
                        break block12;
                    }
                    bl = false;
                    object3 = null;
                }
                if (object3 != null) break block14;
            }
            if ((object5 = this.d) != null) {
                object3 = ((js.e)object5).d();
            } else {
                bl = false;
                object3 = null;
            }
        }
        if (object3 != null && (object5 = ((ShortTVItem)object3).getVideo()) != null) {
            object4 = ((Media)object5).getAddressList();
        }
        object5 = this.c.D;
        Intrinsics.g(object5, "tvResolution");
        yr.b.e((View)object5);
        object5 = object4;
        object5 = (Collection)object4;
        bl = false;
        object3 = null;
        object2 = "k_short_tv_resolution";
        object = "P";
        if (object5 != null && (n8 = object5.isEmpty()) == 0) {
            int n11;
            n8 = object4.size();
            if (n8 == (n11 = 1)) {
                a$a a$a = lg.a.a;
                String string2 = this.a;
                a$a.f(a$a, string2, "initResolution, size 1", false, 4, null);
                object5 = this.c.D;
                object4 = ((Video)CollectionsKt.i0((List)object4)).getResolution();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object4);
                ((StringBuilder)object3).append((String)object);
                object4 = ((StringBuilder)object3).toString();
                ((TextView)object5).setText((CharSequence)object4);
                return;
            }
            object5 = com.transsion.shorttv.utils.h.a.d();
            n8 = ((MMKV)object5).getInt((String)object2, 0);
            object3 = lg.a.a;
            String string3 = this.a;
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("initResolution, --save resolution:");
            ((StringBuilder)object2).append(n8);
            String string4 = ((StringBuilder)object2).toString();
            int n12 = 4;
            Object object6 = object3;
            a$a.f((a$a)object3, string3, string4, false, n12, null);
            object4 = com.transsion.shorttv.utils.i.d((List)object4, n8);
            if (object4 != null) {
                string3 = this.a;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("initResolution, --target resolution:");
                ((StringBuilder)object2).append(n8);
                string4 = ((StringBuilder)object2).toString();
                n12 = 4;
                a$a.f((a$a)object3, string3, string4, false, n12, null);
                object5 = this.c.D;
                object4 = ((Video)object4).getResolution();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object4);
                ((StringBuilder)object3).append((String)object);
                object4 = ((StringBuilder)object3).toString();
                ((TextView)object5).setText((CharSequence)object4);
            }
            return;
        }
        a$a a$a = lg.a.a;
        String string5 = this.a;
        int n13 = 4;
        String string6 = "initResolution, \u5206\u8fa8\u7387\u5217\u8868\u4e3a\u7a7a";
        a$a.f(a$a, string5, string6, false, n13, null);
        object5 = this.c.D.getText();
        if (object5 == null || (n8 = object5.length()) == 0) {
            object5 = com.transsion.shorttv.utils.h.a.d();
            n8 = ((MMKV)object5).getInt((String)object2, 0);
            if (n8 <= 0) {
                n8 = 720;
            }
            object4 = this.c.D;
            object3 = new StringBuilder();
            ((StringBuilder)object3).append(n8);
            ((StringBuilder)object3).append((String)object);
            object5 = ((StringBuilder)object3).toString();
            ((TextView)object4).setText((CharSequence)object5);
        }
    }

    public static /* synthetic */ void h(ShortTvVideoItemView shortTvVideoItemView, Boolean bl) {
        ShortTvVideoItemView.T(shortTvVideoItemView, bl);
    }

    private final void h0() {
        Object object;
        MMKV mMKV = com.transsion.shorttv.utils.h.a.d();
        float f9 = mMKV.getFloat((String)(object = "k_short_tv_speed"), 1.0f);
        int n8 = (int)f9;
        float f10 = n8;
        float f11 = f10 - f9;
        float f12 = f11 == 0.0f ? 0 : (f11 < 0.0f ? -1 : 1);
        object = f12 == false ? String.valueOf(n8) : String.valueOf(f9);
        Object object2 = this.c.E;
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append("x");
        object = charSequence.toString();
        ((TextView)object2).setText((CharSequence)object);
        object = this.j;
        if (object != null) {
            object.setSpeed(f9);
        }
        object2 = lg.a.a;
        charSequence = this.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("initVideoSpeed, speed:");
        ((StringBuilder)object).append(f9);
        String string2 = ((StringBuilder)object).toString();
        a$a.f((a$a)object2, (String)charSequence, string2, false, 4, null);
    }

    public static /* synthetic */ void i(ShortTvVideoItemView shortTvVideoItemView, boolean bl) {
        ShortTvVideoItemView.p0(shortTvVideoItemView, bl);
    }

    private final boolean i0() {
        return this.j0() ^ true;
    }

    public static /* synthetic */ void j(ShortTvVideoItemView shortTvVideoItemView, View view) {
        ShortTvVideoItemView.M0(shortTvVideoItemView, view);
    }

    private final boolean j0() {
        zr.b b9 = zr.b.a;
        Object object = this.z;
        ShortTVItem shortTVItem = null;
        object = object != null && (object = ((ShortTvViewModel)object).H0()) != null ? (Subject)((LiveData)object).f() : null;
        js.e e9 = this.d;
        if (e9 != null) {
            shortTVItem = e9.d();
        }
        return b9.c((Subject)object, shortTVItem);
    }

    public static /* synthetic */ Unit k(ShortTvVideoItemView shortTvVideoItemView, DubsInfo dubsInfo) {
        return ShortTvVideoItemView.r0(shortTvVideoItemView, dubsInfo);
    }

    private final void k0(js.e object) {
        Object object2 = this.c.b;
        Object object3 = "adOverlayContainerView";
        Intrinsics.g(object2, (String)object3);
        ((View)object2).setVisibility(8);
        boolean bl = this.j0();
        if (bl) {
            ur.a.e(ur.a.a, "overlay", "loadAd, this video is locked, don't load", null, 4, null);
            return;
        }
        object3 = ShortTvPlayerOverlayAdManager.a;
        Object object4 = ((js.e)object).a();
        if ((object3 = ((ShortTvPlayerOverlayAdManager)object3).c((String)object4)) == null) {
            return;
        }
        Object object5 = ((com.transsion.shorttv.ad.playeroverlayad.a)object3).d();
        if (object5 == 0) {
            ur.a a9 = ur.a.a;
            object = ((js.e)object).a();
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("loadAd, this video no need to load, key=");
            ((StringBuilder)object2).append((String)object);
            String string2 = ((StringBuilder)object2).toString();
            ur.a.c(a9, "overlay", string2, null, 4, null);
            return;
        }
        boolean bl2 = true;
        ((com.transsion.shorttv.ad.playeroverlayad.a)object3).i(bl2);
        object = ur.a.a;
        object4 = ((com.transsion.shorttv.ad.playeroverlayad.a)object3).c();
        Object object6 = new StringBuilder();
        ((StringBuilder)object6).append("loadAd, adLoadState=");
        ((StringBuilder)object6).append(object4);
        String string3 = ((StringBuilder)object6).toString();
        int n8 = 4;
        Object var8_10 = null;
        object4 = object;
        ur.a.g((ur.a)object, "overlay", string3, null, n8, null);
        object4 = ((com.transsion.shorttv.ad.playeroverlayad.a)object3).c();
        object6 = ShortTvVideoItemView$a.b;
        object5 = ((Enum)object4).ordinal();
        object5 = object6[object5];
        switch (object5) {
            default: {
                object = new NoWhenBranchMatchedException();
                throw object;
            }
            case 6: {
                object5 = this.j0();
                if (object5 != 0) {
                    object4 = object;
                    ur.a.e((ur.a)object, "overlay", "show cached ad, video is locked, skip show", null, 4, null);
                    return;
                }
                object = ((com.transsion.shorttv.ad.playeroverlayad.a)object3).b();
                if (object == null) break;
                object4 = new i0((com.transsion.shorttv.ad.playeroverlayad.a)object3);
                ((com.transsion.shorttv.ad.playeroverlayad.e)object).k((ShortTvPlayerOverlayAdContainer)object2, (Function0)object4);
                break;
            }
            case 1: {
                object = AdLoadState.LOADING;
                ((com.transsion.shorttv.ad.playeroverlayad.a)object3).g((AdLoadState)((Object)object));
                object = ((com.transsion.shorttv.ad.playeroverlayad.a)object3).b();
                if (object == null) break;
                object4 = new x((com.transsion.shorttv.ad.playeroverlayad.a)object3, this, (ShortTvPlayerOverlayAdContainer)object2);
                ((com.transsion.shorttv.ad.playeroverlayad.e)object).i((Function1)object4);
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: 
        }
    }

    public static /* synthetic */ Unit l(ShortTvVideoItemView shortTvVideoItemView, float f9, ShortTvVideoCtrBean shortTvVideoCtrBean) {
        return ShortTvVideoItemView.D0(shortTvVideoItemView, f9, shortTvVideoCtrBean);
    }

    private static final Unit l0(com.transsion.shorttv.ad.playeroverlayad.a a9, ShortTvVideoItemView object, ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, boolean bl) {
        if (bl) {
            Object object2 = AdLoadState.SUCCEED;
            a9.g((AdLoadState)((Object)object2));
            boolean bl2 = ((ShortTvVideoItemView)object).j0();
            if (bl2) {
                ur.a.e(ur.a.a, "overlay", "loadAd callback, video is now locked, skip show", null, 4, null);
                return Unit.a;
            }
            object = a9.b();
            if (object != null) {
                object2 = new f0(a9);
                ((com.transsion.shorttv.ad.playeroverlayad.e)object).k(shortTvPlayerOverlayAdContainer, (Function0)object2);
            }
        } else {
            a9.a();
            object = AdLoadState.FAILED;
            a9.g((AdLoadState)((Object)object));
        }
        return Unit.a;
    }

    public static /* synthetic */ Unit m(ShortTvVideoItemView shortTvVideoItemView, ts.b b9) {
        return ShortTvVideoItemView.d0(shortTvVideoItemView, b9);
    }

    private static final Unit m0(com.transsion.shorttv.ad.playeroverlayad.a a9) {
        a9.a();
        return Unit.a;
    }

    public static /* synthetic */ Unit n(ShortTvVideoItemView shortTvVideoItemView, Subject subject, int n8, js.e e9, AppCompatTextView appCompatTextView, boolean bl) {
        return ShortTvVideoItemView.e1(shortTvVideoItemView, subject, n8, e9, appCompatTextView, bl);
    }

    private static final Unit n0(com.transsion.shorttv.ad.playeroverlayad.a a9) {
        a9.a();
        return Unit.a;
    }

    public static /* synthetic */ Unit o(com.transsion.shorttv.ad.playeroverlayad.a a9, ShortTvVideoItemView shortTvVideoItemView, ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, boolean bl) {
        return ShortTvVideoItemView.l0(a9, shortTvVideoItemView, shortTvPlayerOverlayAdContainer, bl);
    }

    private final void o0(js.e e9) {
        this.k0(e9);
    }

    public static /* synthetic */ Unit p(ShortTvVideoItemView shortTvVideoItemView, ShortTvDetailListFragment shortTvDetailListFragment, qs.i i8) {
        return ShortTvVideoItemView.P(shortTvVideoItemView, shortTvDetailListFragment, i8);
    }

    private static final void p0(ShortTvVideoItemView shortTvVideoItemView, boolean n8) {
        boolean bl = shortTvVideoItemView.F;
        if (bl) {
            bl = n8 ^ true;
            shortTvVideoItemView.Y0(bl);
        }
        String string2 = "progressBar";
        String string3 = "llCtr";
        String string4 = "groupPayLockHide";
        if (n8 != 0) {
            int n9;
            Integer n10;
            yr.b.e(shortTvVideoItemView.E);
            Object object = shortTvVideoItemView.c.i;
            Intrinsics.g(object, string4);
            yr.b.e((View)object);
            object = shortTvVideoItemView.c.p;
            Intrinsics.g(object, string3);
            yr.b.e((View)object);
            n8 = shortTvVideoItemView.S;
            if (n8 != 0 && (object = shortTvVideoItemView.z) != null && (object = ((ShortTvViewModel)object).H0()) != null && (object = (Subject)((LiveData)object).f()) != null && (object = ((Subject)object).getUnlockType()) != null && (n8 = object.contains(n10 = Integer.valueOf(n9 = 1))) == n9) {
                object = shortTvVideoItemView.c.i;
                Intrinsics.g(object, string4);
                yr.b.b((View)object);
            }
            if ((n8 = shortTvVideoItemView.F) != 0) {
                object = shortTvVideoItemView.c.s;
                Intrinsics.g(object, string2);
                yr.b.e((View)object);
            }
            shortTvVideoItemView.Q0();
        } else {
            yr.b.b(shortTvVideoItemView.E);
            Object object = shortTvVideoItemView.c.i;
            Intrinsics.g(object, string4);
            yr.b.b((View)object);
            object = shortTvVideoItemView.c.p;
            Intrinsics.g(object, string3);
            yr.b.b((View)object);
            object = shortTvVideoItemView.t;
            if (object != null) {
                ((c)object).f();
            }
            if ((n8 = shortTvVideoItemView.F) != 0) {
                object = shortTvVideoItemView.c.s;
                Intrinsics.g(object, string2);
                yr.b.b((View)object);
            }
            shortTvVideoItemView.Y();
        }
    }

    public static /* synthetic */ void q(ShortTvVideoItemView shortTvVideoItemView, SubtitleDownloadTable subtitleDownloadTable) {
        ShortTvVideoItemView.w0(shortTvVideoItemView, subtitleDownloadTable);
    }

    private final void q0() {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            object = fs.b.a;
            Object object2 = Utils.a();
            int n8 = R$string.short_tv_no_network_toast;
            object2 = ((Context)object2).getString(n8);
            ((fs.b$a)object).e((CharSequence)object2);
            return;
        }
        object = this.z;
        if (object != null && (object = ((ShortTvViewModel)object).Z()) != null) {
            object = (DubsInfoData)((LiveData)object).f();
        } else {
            bl = false;
            object = null;
        }
        if (object != null && (object = (Collection)((DubsInfoData)object).getDubs()) != null && !(bl = object.isEmpty())) {
            object = new ShortTvLanguageSelectDialog();
            int n9 = 1;
            ((ShortTvLanguageSelectDialog)object).D0(n9);
            Object object3 = new h0(this);
            ((ShortTvLanguageSelectDialog)object).C0((Function1)object3);
            object3 = this.f;
            if (object3 != null) {
                String string2 = "ShortTvLanguageSelectDialog_Audio";
                ((BaseDialog)object).j0((Fragment)object3, string2);
            }
            return;
        }
        object = fs.b.a;
        Object object4 = Utils.a();
        int n10 = R$string.short_tv_no_error_content;
        object4 = ((Context)object4).getString(n10);
        ((fs.b$a)object).e((CharSequence)object4);
    }

    public static /* synthetic */ boolean r(View view, MotionEvent motionEvent) {
        return ShortTvVideoItemView.f0(view, motionEvent);
    }

    private static final Unit r0(ShortTvVideoItemView shortTvVideoItemView, DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "item");
        shortTvVideoItemView.s0(dubsInfo);
        return Unit.a;
    }

    public static /* synthetic */ Unit s(ShortTvVideoItemView shortTvVideoItemView, DubsInfo dubsInfo) {
        return ShortTvVideoItemView.F0(shortTvVideoItemView, dubsInfo);
    }

    private final void s0(DubsInfo dubsInfo) {
        boolean bl;
        ShortTvVideoItemView shortTvVideoItemView = this;
        Object object = lg.a.a;
        Object object2 = this.a;
        Object object3 = dubsInfo.getLanName();
        Object object4 = dubsInfo.getSubjectId();
        Object object5 = new StringBuilder();
        Object object6 = "onAudioTrackSelect, lanName:";
        ((StringBuilder)object5).append((String)object6);
        ((StringBuilder)object5).append((String)object3);
        ((StringBuilder)object5).append(", subjectId:");
        ((StringBuilder)object5).append((String)object4);
        object4 = ((StringBuilder)object5).toString();
        int n8 = 4;
        StringBuilder stringBuilder = null;
        int n9 = 0;
        object5 = null;
        object3 = object;
        a$a.f((a$a)object, (String)object2, (String)object4, false, n8, null);
        object3 = this.z;
        Object object7 = null;
        if (object3 != null && (object3 = ((ShortTvViewModel)object3).H0()) != null && (object3 = (Subject)((LiveData)object3).f()) != null) {
            object3 = ((Subject)object3).getSubjectId();
        } else {
            bl = false;
            object3 = null;
        }
        if (object3 != null && (object2 = dubsInfo.getSubjectId()) != null) {
            object2 = com.transsion.shorttv.utils.h.a.d();
            object4 = new StringBuilder();
            object5 = "k_audio_subject_";
            ((StringBuilder)object4).append((String)object5);
            ((StringBuilder)object4).append((String)object3);
            object3 = ((StringBuilder)object4).toString();
            object4 = dubsInfo.getSubjectId();
            ((MMKV)object2).putString((String)object3, (String)object4);
        }
        if ((object3 = shortTvVideoItemView.z) != null) {
            object2 = dubsInfo.getSubjectId();
            ((ShortTvViewModel)object3).f1((String)object2);
        }
        object3 = shortTvVideoItemView.z;
        int n10 = 0;
        if (object3 != null && (object3 = ((ShortTvViewModel)object3).u0()) != null) {
            object2 = dubsInfo.getSubjectId();
            bl = object3.containsKey(object2);
        } else {
            bl = false;
            object3 = null;
        }
        int n11 = 1;
        if (bl) {
            int n12;
            object3 = shortTvVideoItemView.z;
            if (object3 != null && (object3 = ((ShortTvViewModel)object3).u0()) != null && (object3 = (androidx.lifecycle.b0)object3.get(object2 = dubsInfo.getSubjectId())) != null && (object3 = (List)((LiveData)object3).f()) != null) {
                block41: {
                    boolean bl2;
                    object3 = ((Iterable)object3).iterator();
                    while (bl2 = object3.hasNext()) {
                        object4 = object2 = object3.next();
                        object4 = (ShortTVItem)object2;
                        object5 = shortTvVideoItemView.d;
                        if (object5 != null && (n12 = ((ShortTVItem)object4).getEp()) == (n9 = ((js.e)object5).c())) {
                            n12 = n11;
                        } else {
                            n12 = 0;
                            object4 = null;
                        }
                        if (n12 == 0) continue;
                        break block41;
                    }
                    bl2 = false;
                    object2 = null;
                }
                object2 = (ShortTVItem)object2;
            } else {
                boolean bl3 = false;
                object2 = null;
            }
            if (object2 == null) {
                a$a a$a = lg.a.a;
                String string2 = shortTvVideoItemView.a;
                int n13 = 4;
                String string3 = "onAudioTrackSelect, \u6709\u8be5\u4f5c\u54c1\u4fe1\u606f\uff0c\u6ca1\u6709\u8be5\u96c6\u4fe1\u606f\uff0c\u9700\u8981\u8bf7\u6c42";
                boolean bl4 = false;
                a$a.f(a$a, string2, string3, false, n13, null);
                object3 = dubsInfo.getSubjectId();
                if (object3 != null) {
                    object2 = shortTvVideoItemView.z;
                    if (object2 != null && (object2 = ((ShortTvViewModel)object2).X()) != null) {
                        object4 = Boolean.TRUE;
                        ((androidx.lifecycle.b0)object2).q(object4);
                    }
                    if ((object2 = shortTvVideoItemView.z) != null) {
                        object4 = shortTvVideoItemView.d;
                        n12 = object4 != null ? ((js.e)object4).c() : n11;
                        ((ShortTvViewModel)object2).v0((String)object3, null, n12, false);
                    }
                    if ((object2 = shortTvVideoItemView.z) != null) {
                        object4 = shortTvVideoItemView.d;
                        if (object4 != null) {
                            n11 = ((js.e)object4).c();
                        }
                        ((ShortTvViewModel)object2).w0((String)object3, n11);
                    }
                }
            } else {
                object3 = lg.a.a;
                Object object8 = shortTvVideoItemView.a;
                int n14 = 4;
                Object object9 = "onAudioTrackSelect, \u6709\u8be5\u4f5c\u54c1\u4fe1\u606f\uff0c\u76f4\u63a5\u64ad\u653e";
                int n15 = 0;
                Object object10 = object3;
                a$a.f(object3, (String)object8, (String)object9, false, n14, null);
                object2 = ((ShortTVItem)object2).getVideo();
                if (object2 != null && (object2 = ((Media)object2).getVideo()) != null && (object2 = ((Video)object2).getUrl()) != null) {
                    object5 = shortTvVideoItemView.d;
                    n15 = object5 != null && (object5 = ((js.e)object5).d()) != null ? (n9 = ((ShortTVItem)object5).getEp()) : 0;
                    int n16 = 24;
                    n14 = 0;
                    object10 = object4;
                    object8 = object2;
                    object9 = object2;
                    object4 = new ao.e((String)object2, (String)object2, n15, null, null, n16, null);
                    object5 = shortTvVideoItemView.j;
                    n8 = object5 instanceof lo.f;
                    if (n8 != 0) {
                        object5 = (lo.f)object5;
                    } else {
                        n9 = 0;
                        object5 = null;
                    }
                    if (object5 != null && (object5 = object5.a()) != null) {
                        object6 = ((ao.e)object4).e();
                        n9 = object5.containsKey(object6) ? 1 : 0;
                    } else {
                        n9 = 0;
                        object5 = null;
                    }
                    object8 = shortTvVideoItemView.a;
                    object6 = shortTvVideoItemView.d;
                    if (object6 != null && (object6 = ((js.e)object6).d()) != null) {
                        n8 = ((ShortTVItem)object6).getEp();
                        object6 = n8;
                    } else {
                        n8 = 0;
                        object6 = null;
                    }
                    stringBuilder = new StringBuilder();
                    object = "onAudioTrackSelect, url:";
                    stringBuilder.append((String)object);
                    stringBuilder.append((String)object2);
                    stringBuilder.append(",EP:");
                    stringBuilder.append(object6);
                    object2 = ",inList:";
                    stringBuilder.append((String)object2);
                    stringBuilder.append(n9 != 0);
                    object9 = stringBuilder.toString();
                    n14 = 4;
                    n15 = 0;
                    object10 = object3;
                    a$a.f((a$a)object3, (String)object8, (String)object9, false, n14, null);
                    if (!n9) {
                        object3 = shortTvVideoItemView.j;
                        if (object3 != null) {
                            object3.addDataSource((ao.e)object4);
                        }
                        if ((object3 = shortTvVideoItemView.j) != null) {
                            object3.prepare();
                        }
                    }
                    if ((object3 = shortTvVideoItemView.z) != null) {
                        ((ShortTvViewModel)object3).e1(n11 != 0);
                    }
                    if ((object3 = shortTvVideoItemView.j) != null) {
                        object2 = ((ao.e)object4).e();
                        if (object2 == null) {
                            object2 = "";
                        }
                        long l8 = 0L;
                        object3.seekTo((String)object2, l8);
                    }
                    object3 = new p0(shortTvVideoItemView);
                    shortTvVideoItemView.post((Runnable)object3);
                }
                this.onAudioTrackChange();
            }
        } else {
            object2 = shortTvVideoItemView.a;
            n8 = 4;
            stringBuilder = null;
            object4 = "onAudioTrackSelect, \u6ca1\u6709\u8be5\u4f5c\u54c1\u4fe1\u606f\uff0c\u9700\u8981\u91cd\u65b0\u8bf7\u6c42";
            n9 = 0;
            object5 = null;
            object3 = object;
            a$a.f((a$a)object, (String)object2, (String)object4, false, n8, null);
            object3 = dubsInfo.getSubjectId();
            if (object3 != null) {
                object2 = shortTvVideoItemView.z;
                if (object2 != null && (object2 = ((ShortTvViewModel)object2).X()) != null) {
                    object4 = Boolean.TRUE;
                    ((androidx.lifecycle.b0)object2).q(object4);
                }
                if ((object2 = shortTvVideoItemView.z) != null) {
                    object4 = shortTvVideoItemView.d;
                    int n17 = object4 != null ? ((js.e)object4).c() : n11;
                    ((ShortTvViewModel)object2).v0((String)object3, null, n17, false);
                }
                if ((object2 = shortTvVideoItemView.z) != null) {
                    object4 = shortTvVideoItemView.d;
                    if (object4 != null) {
                        n11 = ((js.e)object4).c();
                    }
                    ((ShortTvViewModel)object2).w0((String)object3, n11);
                }
            }
        }
        if ((object3 = dubsInfo.getSubjectId()) != null && (object2 = shortTvVideoItemView.z) != null) {
            object4 = shortTvVideoItemView.d;
            if (object4 != null) {
                n10 = ((js.e)object4).c();
            }
            if (n9 = (object4 = shortTvVideoItemView.j) instanceof lo.f) {
                object7 = object4;
                object7 = (lo.f)object4;
            }
            ((ShortTvViewModel)object2).U0((String)object3, n10, (lo.f)object7);
        }
    }

    private final void setLoading(boolean bl) {
        this.N = bl;
        String string2 = "null cannot be cast to non-null type com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment";
        if (bl) {
            ShortTvDetailListFragment shortTvDetailListFragment = this.f;
            Intrinsics.f(shortTvDetailListFragment, string2);
            shortTvDetailListFragment.startLoading();
        } else {
            ShortTvDetailListFragment shortTvDetailListFragment = this.f;
            Intrinsics.f(shortTvDetailListFragment, string2);
            shortTvDetailListFragment.hideLoading();
        }
    }

    public static /* synthetic */ Unit t(com.transsion.shorttv.ad.playeroverlayad.a a9) {
        return ShortTvVideoItemView.n0(a9);
    }

    private static final void t0(ShortTvVideoItemView object) {
        object = ((ShortTvVideoItemView)object).z;
        if (object != null) {
            ((ShortTvViewModel)object).e1(false);
        }
    }

    public static /* synthetic */ Unit u(ShortTvVideoItemView shortTvVideoItemView, Ref$IntRef ref$IntRef, ShortTVItem shortTVItem, ShortTvVideoCtrBean shortTvVideoCtrBean) {
        return ShortTvVideoItemView.A0(shortTvVideoItemView, ref$IntRef, shortTVItem, shortTvVideoCtrBean);
    }

    private static final void u0(ShortTvVideoItemView shortTvVideoItemView, SubtitleDownloadTable object) {
        Object object2 = shortTvVideoItemView.W;
        if (object2 != null) {
            boolean bl;
            if (object2 != null && (object2 = ((ts.b)object2).a()) != null) {
                object2 = ((SubtitleDownloadTable)object2).getLan();
            } else {
                bl = false;
                object2 = null;
            }
            Object object3 = ((SubtitleDownloadTable)object).getLan();
            bl = Intrinsics.c(object2, object3);
            if (bl) {
                object3 = lg.a.a;
                String string2 = shortTvVideoItemView.a;
                object2 = ((SubtitleDownloadTable)object).getName();
                String string3 = ((SubtitleDownloadTable)object).getResourceId();
                String string4 = ((SubtitleDownloadTable)object).getName();
                String string5 = ((SubtitleDownloadTable)object).getLan();
                int n8 = ((SubtitleDownloadTable)object).getStatus();
                StringBuilder stringBuilder = new StringBuilder();
                String string6 = "\u5185\u7f6e\u5b57\u5e55\u70b9\u51fb\u4e0b\u8f7d\u6210\u529f\uff0cname = ";
                stringBuilder.append(string6);
                stringBuilder.append((String)object2);
                stringBuilder.append(", videoResourceId = ");
                stringBuilder.append(string3);
                stringBuilder.append(", download subtitleName = ");
                stringBuilder.append(string4);
                stringBuilder.append(", lan = ");
                stringBuilder.append(string5);
                object2 = "\uff0c status:";
                stringBuilder.append((String)object2);
                stringBuilder.append(n8);
                stringBuilder.append("~");
                string3 = stringBuilder.toString();
                int n9 = 4;
                stringBuilder = null;
                string4 = null;
                a$a.f((a$a)object3, string2, string3, false, n9, null);
                object = shortTvVideoItemView.W;
                Intrinsics.e(object);
                shortTvVideoItemView.G0((ts.b)object);
            }
        }
    }

    public static /* synthetic */ Unit v(ShortTvVideoItemView shortTvVideoItemView, FragmentActivity fragmentActivity, Subject subject, int n8, AppCompatTextView appCompatTextView, js.e e9, boolean bl, String string2, String string3) {
        return ShortTvVideoItemView.c1(shortTvVideoItemView, fragmentActivity, subject, n8, appCompatTextView, e9, bl, string2, string3);
    }

    private final void v0() {
        boolean bl;
        boolean bl2;
        boolean bl22 = this.S;
        if (bl22) {
            return;
        }
        boolean bl3 = this.N;
        Object object = "ivDownload";
        if (bl3) {
            AppCompatImageView appCompatImageView = this.c.l;
            Intrinsics.g(appCompatImageView, (String)object);
            int n8 = appCompatImageView.getVisibility();
            if (n8 == 0) {
                this.X();
            } else {
                this.P0();
            }
            return;
        }
        Object object2 = this.j;
        if (object2 != null && (bl2 = object2.isPlaying()) == (bl = true)) {
            object2 = this.c.l;
            Intrinsics.g(object2, (String)object);
            int n9 = ((View)object2).getVisibility();
            if (n9 == 0) {
                this.o = bl;
                object2 = this.f;
                if (object2 != null) {
                    ((ShortTvDetailListFragment)object2).m1(bl);
                }
                if ((object2 = this.n) != null) {
                    ((ss.c)object2).b();
                }
                if ((object2 = this.j) != null) {
                    object2.pause();
                }
                this.P0();
            } else {
                this.P0();
                this.L();
            }
        } else {
            object2 = this.c.l;
            Intrinsics.g(object2, (String)object);
            int n10 = ((View)object2).getVisibility();
            if (n10 != 0) {
                this.P0();
            }
            object2 = this.n;
            if (object2 != null) {
                ((ss.c)object2).c();
            }
            this.H0();
            boolean bl4 = false;
            object2 = null;
            this.o = false;
            object = this.f;
            if (object != null) {
                ((ShortTvDetailListFragment)object).m1(false);
            }
        }
    }

    public static /* synthetic */ Unit w(ShortTvVideoItemView shortTvVideoItemView, DubsInfo dubsInfo) {
        return ShortTvVideoItemView.y0(shortTvVideoItemView, dubsInfo);
    }

    private static final void w0(ShortTvVideoItemView object, SubtitleDownloadTable subtitleDownloadTable) {
        Object object2 = ((ShortTvVideoItemView)object).W;
        if (object2 != null) {
            ((ts.b)object2).e(subtitleDownloadTable);
        }
        a$a a$a = lg.a.a;
        String string2 = ((ShortTvVideoItemView)object).a;
        object = ShortTvVideoItemView.class.getSimpleName();
        object2 = subtitleDownloadTable.getName();
        String string3 = subtitleDownloadTable.getResourceId();
        String string4 = subtitleDownloadTable.getName();
        String string5 = subtitleDownloadTable.getLan();
        int n8 = subtitleDownloadTable.getStatus();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onFail() --> \u5185\u7f6e\u5b57\u5e55\u70b9\u51fb\u4e0b\u8f7d\u5931\u8d25TnT\uff0cname = ");
        stringBuilder.append((String)object2);
        stringBuilder.append(", videoResourceId = ");
        stringBuilder.append(string3);
        stringBuilder.append(", download subtitleName = ");
        stringBuilder.append(string4);
        stringBuilder.append(", lan = ");
        stringBuilder.append(string5);
        stringBuilder.append("\uff0c status:");
        stringBuilder.append(n8);
        stringBuilder.append("~");
        string3 = stringBuilder.toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    public static /* synthetic */ void watchAdToUnlock$shortTvLib_release$default(ShortTvVideoItemView shortTvVideoItemView, boolean bl, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            bl = false;
        }
        shortTvVideoItemView.watchAdToUnlock$shortTvLib_release(bl);
    }

    public static /* synthetic */ Unit x(AppCompatImageView appCompatImageView, BitmapDrawable bitmapDrawable) {
        return ShortTvVideoItemView.N0(appCompatImageView, bitmapDrawable);
    }

    private final void x0() {
        Object object = nh.m.a;
        boolean bl = ((m)object).e();
        if (!bl) {
            object = fs.b.a;
            Object object2 = Utils.a();
            int n8 = R$string.short_tv_no_network_toast;
            object2 = ((Context)object2).getString(n8);
            ((fs.b$a)object).e((CharSequence)object2);
            return;
        }
        object = this.z;
        Object object3 = null;
        if (object != null && (object = ((ShortTvViewModel)object).Z()) != null) {
            object = (DubsInfoData)((LiveData)object).f();
        } else {
            bl = false;
            object = null;
        }
        Object object4 = this.A;
        if (object4 != null && (object4 = ((ws.a)object4).d()) != null) {
            object3 = (List)((LiveData)object4).f();
        }
        if (object != null && ((object = (Collection)((DubsInfoData)object).getDubs()) != null && !(bl = object.isEmpty()) || (object3 = (Collection)object3) != null && !(bl = object3.isEmpty()))) {
            object = new ShortTvLanguageSelectDialog();
            object3 = new g0(this);
            ((ShortTvLanguageSelectDialog)object).C0((Function1)object3);
            object3 = this.f;
            if (object3 != null) {
                object4 = "ShortTvLanguageSelectDialog";
                ((BaseDialog)object).j0((Fragment)object3, (String)object4);
            }
            return;
        }
        object = fs.b.a;
        object3 = Utils.a();
        int n9 = R$string.short_tv_no_error_content;
        object3 = ((Context)object3).getString(n9);
        ((fs.b$a)object).e((CharSequence)object3);
    }

    public static /* synthetic */ void y(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvVideoItemView.R(shortTvVideoItemView);
    }

    private static final Unit y0(ShortTvVideoItemView shortTvVideoItemView, DubsInfo object) {
        Object object2 = "item";
        Intrinsics.h(object, (String)object2);
        boolean bl = ((DubsInfo)object).isSubtitle();
        if (bl) {
            if ((object = ((DubsInfo)object).getSubInfo()) != null) {
                object2 = shortTvVideoItemView.c.A;
                String string2 = ((ts.b)object).a().getLanName();
                ((TextView)object2).setText(string2);
                shortTvVideoItemView.G0((ts.b)object);
            }
        } else {
            object2 = shortTvVideoItemView.c.A;
            String string3 = ((DubsInfo)object).getLanName();
            ((TextView)object2).setText(string3);
            shortTvVideoItemView.s0((DubsInfo)object);
        }
        return Unit.a;
    }

    public static /* synthetic */ void z(ShortTvVideoItemView shortTvVideoItemView) {
        ShortTvVideoItemView.X0(shortTvVideoItemView);
    }

    private final void z0() {
        Object object;
        Object object2;
        ShortTVItem shortTVItem;
        o0 o02;
        Object object3;
        block17: {
            boolean bl2;
            block16: {
                block15: {
                    object3 = this.z;
                    o02 = null;
                    if (object3 == null || (object3 = ((ShortTvViewModel)object3).a0()) == null || (object3 = (List)((LiveData)object3).f()) == null) break block16;
                    object3 = ((Iterable)object3).iterator();
                    while (bl2 = object3.hasNext()) {
                        int n8;
                        int bl;
                        shortTVItem = object3.next();
                        object2 = shortTVItem;
                        object2 = shortTVItem;
                        object = this.d;
                        if (object == null || (bl = ((ShortTVItem)object2).getEp()) != (n8 = ((js.e)object).c())) continue;
                        break block15;
                    }
                    bl2 = false;
                    shortTVItem = null;
                }
                if (shortTVItem != null) break block17;
            }
            if ((object3 = this.d) != null) {
                shortTVItem = ((js.e)object3).d();
            } else {
                bl2 = false;
                shortTVItem = null;
            }
        }
        if (shortTVItem != null && (object3 = shortTVItem.getVideo()) != null && (object3 = ((Media)object3).getAddressList()) != null) {
            boolean bl;
            object2 = com.transsion.shorttv.utils.h.a.d();
            int n9 = ((MMKV)object2).getInt("k_short_tv_resolution", 0);
            object = com.transsion.shorttv.utils.i.d((List)object3, n9);
            ArrayList<ShortTvVideoCtrBean> arrayList = new ArrayList<ShortTvVideoCtrBean>();
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = n9;
            object3 = ((Iterable)object3).iterator();
            while (bl = object3.hasNext()) {
                int n10;
                float f9;
                object2 = (Video)object3.next();
                Object object4 = ((Video)object2).getResolution();
                if (object4 != null && (object4 = StringsKt.t((String)object4)) != null) {
                    f9 = ((Float)object4).floatValue();
                } else {
                    n10 = 0;
                    f9 = 0.0f;
                    object4 = null;
                }
                String string2 = ((Video)object2).getResolution();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("P");
                string2 = stringBuilder.toString();
                ShortTvVideoCtrBean shortTvVideoCtrBean = new ShortTvVideoCtrBean(f9, string2);
                object4 = ((Video)object2).getResolution();
                string2 = object != null ? ((Video)object).getResolution() : null;
                n10 = Intrinsics.c(object4, string2);
                if (n10 != 0) {
                    object4 = ((Video)object2).getResolution();
                    if (object4 != null && (object4 = StringsKt.v((String)object4)) != null) {
                        n10 = (Integer)object4;
                    } else {
                        n10 = 0;
                        object4 = null;
                        f9 = 0.0f;
                    }
                    ref$IntRef.element = n10;
                }
                object2 = ((Video)object2).getResolution();
                if (object != null) {
                    object4 = ((Video)object).getResolution();
                } else {
                    n10 = 0;
                    object4 = null;
                    f9 = 0.0f;
                }
                bl = Intrinsics.c(object2, object4);
                shortTvVideoCtrBean.setSelect(bl);
                arrayList.add(shortTvVideoCtrBean);
            }
            this.P0();
            object3 = this.c.D;
            Intrinsics.g(object3, "tvResolution");
            o02 = new o0(this, ref$IntRef, shortTVItem);
            com.transsion.shorttv.utils.l.c((View)object3, arrayList, o02);
        }
    }

    public void app2Background() {
        ss.c c9 = this.n;
        if (c9 != null) {
            boolean bl = this.i0();
            boolean bl2 = true;
            c9.e(bl, bl2);
        }
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, mo.d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public final a1 getCountdownController() {
        return this.V;
    }

    public FrameLayout getPlayerContainer() {
        FrameLayout frameLayout = this.c.e;
        Intrinsics.g(frameLayout, "flContainer");
        return frameLayout;
    }

    public long getProgress() {
        return this.c.u.getProgress();
    }

    public ShortTvViewModel getViewModel(FragmentActivity fragmentActivity) {
        Intrinsics.h(fragmentActivity, "activity");
        androidx.lifecycle.v0 v02 = new androidx.lifecycle.v0(fragmentActivity);
        return (ShortTvViewModel)v02.a(ShortTvViewModel.class);
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public final boolean isFirstPlayInSession() {
        return this.s;
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(ao.e e9) {
        f$a.c(this, e9);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        u u8 = this.f;
        if (u8 != null && (u8 = u8.getViewLifecycleOwner()) != null) {
            Object object;
            Object object2 = this.z;
            if (object2 != null && (object2 = ((ShortTvViewModel)object2).d0()) != null) {
                object = this.I;
                ((LiveData)object2).j(u8, (androidx.lifecycle.c0)object);
            }
            object2 = this.J;
            object = this.z;
            object = object != null && (object = ((ShortTvViewModel)object).e0()) != null ? (js.f)((LiveData)object).f() : null;
            ((ShortTvVideoItemView$d)object2).b((js.f)object);
            object2 = this.z;
            if (object2 != null && (object2 = ((ShortTvViewModel)object2).e0()) != null) {
                object = this.J;
                ((LiveData)object2).j(u8, (androidx.lifecycle.c0)object);
            }
        }
    }

    public void onAudioTrackChange() {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        a$a.f(a$a, string2, "onAudioTrackChange initResolution", false, 4, null);
        this.g0();
    }

    public void onBufferedPosition(long l8, ao.e e9) {
        f$a.d(this, l8, e9);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public void onClick(View object) {
        boolean bl;
        void var11_14;
        String string2;
        int n8;
        Object object2;
        int n9;
        Object object3 = ds.d.a;
        boolean bl2 = false;
        if (object != null) {
            n9 = ((View)object).getId();
        } else {
            n9 = 0;
            object2 = null;
        }
        long l8 = 500L;
        int n10 = ((ds.d)object3).a(n9, l8);
        if (n10 != 0) {
            return;
        }
        n10 = this.S;
        if (n10 != 0) {
            this.S0();
        }
        object2 = lg.a.a;
        Object object4 = this.a;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("onclick, ");
        ((StringBuilder)object3).append(object);
        Object object5 = ((StringBuilder)object3).toString();
        int n11 = 4;
        boolean bl3 = false;
        Object object6 = null;
        int n12 = 0;
        Object object7 = null;
        a$a.f((a$a)object2, (String)object4, (String)object5, false, n11, null);
        n10 = 0;
        object3 = null;
        if (object != null) {
            n9 = ((View)object).getId();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        int n13 = R$id.tv_episode;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n13) {
            this.showEpisodeListDialog();
            return;
        }
        n13 = R$id.tv_favorite;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n13) {
            object = this.z;
            if (object == null) return;
            if ((object = ((ShortTvViewModel)object).H0()) == null) return;
            if ((object = (Subject)((LiveData)object).f()) == null) {
                return;
            }
            object3 = nh.m.a;
            n10 = ((m)object3).e();
            if (n10 == 0) {
                this.O0();
                return;
            }
            object3 = this.d;
            if (object3 != null) {
                object2 = ss.b.a;
                object4 = ((Subject)object).getSubjectId();
                object5 = ((Subject)object).getOps();
                object3 = ((Subject)object).getShortTVFavInfo();
                if (object3 != null) {
                    bl2 = ((ShortTVFavInfo)object3).getHasFavorite();
                }
                boolean bl4 = bl2;
                object3 = this.f;
                if (object3 == null || (object3 = ((ShortTvDetailListFragment)object3).getPageName()) == null) {
                    object3 = "";
                }
                object6 = object3;
                int n14 = 32;
                boolean bl5 = false;
                object7 = "";
                boolean bl6 = false;
                Object var21_27 = null;
                ss.b.g((b)object2, (String)object4, (String)object5, (String)object7, bl4, (String)object3, null, n14, null);
            }
            if ((object3 = this.z) == null) return;
            ((ShortTvViewModel)object3).P((Subject)object);
            return;
        }
        n13 = R$id.iv_play_status;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n13) {
            this.v0();
            return;
        }
        n13 = R$id.iv_share;
        if (object2 != null && (n8 = ((Integer)object2).intValue()) == n13) {
            this.B0((View)object);
            return;
        }
        n13 = R$id.iv_download;
        if (object2 == null || (n8 = ((Integer)object2).intValue()) != n13) {
            n13 = R$id.iv_short_cover;
            if (object2 == null || (n8 = ((Integer)object2).intValue()) != n13) {
                n13 = R$id.tv_name;
                if (object2 == null || (n8 = ((Integer)object2).intValue()) != n13) {
                    int n15 = R$id.iv_back;
                    if (object2 != null && (n10 = ((Integer)object2).intValue()) == n15) {
                        object = this.f;
                        if (object == null) return;
                        if ((object = ((Fragment)object).getActivity()) == null) return;
                        ((Activity)object).finish();
                        return;
                    }
                    n15 = R$id.tv_language;
                    if (object2 != null && (n10 = ((Integer)object2).intValue()) == n15) {
                        object = this.c.A;
                        n15 = ((View)object).isSelected() ? 1 : 0;
                        if (n15 != 0) {
                            this.x0();
                            return;
                        }
                        object = fs.b.a;
                        n10 = R$string.short_tv_no_language_toast;
                        ((fs.b$a)object).d(n10);
                        return;
                    }
                    n15 = R$id.tv_audio;
                    if (object2 != null && (n10 = ((Integer)object2).intValue()) == n15) {
                        this.q0();
                        return;
                    }
                    n15 = R$id.tv_subtitles;
                    if (object2 != null && (n10 = ((Integer)object2).intValue()) == n15) {
                        this.E0();
                        return;
                    }
                    n15 = R$id.tv_resolution;
                    if (object2 != null && (n10 = ((Integer)object2).intValue()) == n15) {
                        this.z0();
                        return;
                    }
                    n15 = R$id.tv_speed;
                    if (object2 == null) {
                        return;
                    }
                    n10 = (Integer)object2;
                    if (n10 != n15) return;
                    this.C0();
                    return;
                }
            }
        }
        if ((object2 = this.t) != null) {
            ((c)object2).f();
        }
        if ((object2 = this.z) == null) return;
        if ((object2 = ((ShortTvViewModel)object2).H0()) == null) return;
        Object object8 = object2 = ((LiveData)object2).f();
        object8 = (Subject)object2;
        if (object8 == null) return;
        object2 = this.f;
        if (object2 == null) return;
        if ((object2 = ((Fragment)object2).getActivity()) == null) {
            return;
        }
        object4 = this.d;
        if (object4 != null) {
            n12 = n13 = ((js.e)object4).c();
        } else {
            n12 = 0;
            object7 = null;
        }
        object4 = ss.b.a;
        n8 = ((Subject)object8).getNeedPaid();
        boolean bl7 = true;
        if (n8 == 0) {
            boolean bl8 = bl7;
        } else {
            boolean bl9 = false;
            string2 = null;
        }
        n8 = this.j0() ? 1 : 0;
        boolean bl10 = n8 ^ 1;
        String string3 = zr.b.a.b((Subject)object8, n12);
        object5 = object8;
        ((b)object4).c((Subject)object8, n12, (boolean)var11_14, bl10, string3);
        object4 = ns.a.a;
        object5 = this.f;
        if (object5 != null) {
            object3 = ((ShortTvDetailListFragment)object5).getPageName();
        }
        object7 = object3;
        string2 = ((Subject)object8).getOps();
        n10 = ((View)object).getId();
        if (n10 == (n8 = R$id.iv_download)) {
            bl = bl7;
        } else {
            bl = false;
            string3 = null;
        }
        int n16 = ((View)object).getId();
        n10 = R$id.iv_download;
        if (n16 != n10) {
            bl2 = bl7;
        }
        Boolean bl11 = bl2;
        int n17 = 64;
        object6 = "download_subject";
        bl7 = false;
        object5 = object2;
        ns.a.b((ns.a)object4, (FragmentActivity)object2, (String)object7, string2, (String)object6, bl, (Subject)object8, null, bl11, n17, null);
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        this.a0 = false;
        w0 w02 = new w0(this, subtitleDownloadTable);
        ThreadUtils.k(w02);
    }

    public void onCompletion(ao.e object) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        String[] stringArray = new String[]{"onCompletion\uff0c play next"};
        int n8 = 4;
        a$a.r(a$a, string2, stringArray, false, n8, null);
        object = this.n;
        if (object != null) {
            int n9 = 1;
            string2 = null;
            f$a.f((f)object, null, n9, null);
        }
        this.V0(0L);
    }

    protected void onDetachedFromWindow() {
        androidx.lifecycle.c0 c02;
        super.onDetachedFromWindow();
        Object object = this.z;
        if (object != null && (object = ((ShortTvViewModel)object).d0()) != null) {
            c02 = this.I;
            ((LiveData)object).o(c02);
        }
        object = this.O;
        c02 = null;
        ((Handler)object).removeCallbacksAndMessages(null);
        object = this.t;
        if (object != null) {
            ((c)object).c();
        }
        this.S0();
        object = this.T;
        if (object != null) {
            int n8 = 1;
            STCommonVideoAdHelper.q((STCommonVideoAdHelper)object, 0, n8, null);
        }
        this.T = null;
        this.V();
        object = this.z;
        if (object != null && (object = ((ShortTvViewModel)object).e0()) != null) {
            c02 = this.J;
            ((LiveData)object).o(c02);
        }
        if ((object = this.z) != null) {
            ((ShortTvViewModel)object).N();
        }
        com.transsion.shorttv.subtitle.manager.b.a.b().c(this);
        object = this.D;
        if (object != null) {
            object.onDestroy();
        }
    }

    public void onDownloading(int n8, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception object, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(object, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.a0 = false;
        object = new x0(this, subtitleDownloadTable);
        ThreadUtils.k((Runnable)object);
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onGetDubsInfo() {
        this.b0();
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(ao.e object) {
        object = this.n;
        int n8 = 1;
        if (object != null) {
            f$a.j((f)object, null, n8, null);
        }
        this.setLoading(n8 != 0);
        object = this.t;
        if (object != null) {
            ((c)object).i();
        }
    }

    public void onLoadingEnd(ao.e object) {
        object = this.n;
        if (object != null) {
            int n8 = 1;
            f$a.l((f)object, null, n8, null);
        }
        this.setLoading(false);
        object = this.M;
        this.removeCallbacks((Runnable)object);
        object = this.t;
        if (object != null) {
            ((c)object).h();
        }
    }

    public void onLoadingProgress(int n8, float f9, ao.e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
    }

    public final void onMediaItemTransition() {
        Object object = lg.a.a;
        String string2 = this.a;
        int n8 = this.c.s.getMax();
        StringBuilder stringBuilder = new StringBuilder();
        String string3 = "onMediaItemTransition: ";
        stringBuilder.append(string3);
        stringBuilder.append(n8);
        stringBuilder.append("  : ");
        stringBuilder.append(this);
        String string4 = stringBuilder.toString();
        int n9 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, string2, string4, false, n9, null);
        object = this.n;
        if (object != null) {
            int n10 = 1;
            n8 = 0;
            string4 = null;
            f$a.f((f)object, null, n10, null);
        }
        this.reset();
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public final void onNetConnect() {
        Object object = lg.a.a;
        int n8 = 4;
        String string2 = "ORSubtitle_v";
        String string3 = "onNetConnect, \u7f51\u7edc\u6062\u590d\uff0c\u68c0\u6d4b\u5b57\u5e55";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = this.D;
        if (object != null) {
            object.e();
        }
    }

    public void onPageRelease(int n8) {
        Object object;
        Object object2 = this.d;
        if (object2 != null) {
            n8 = ((js.e)object2).c();
            object = this.z;
            if (object != null) {
                long l8 = this.getProgress();
                ((ShortTvViewModel)object).K(n8, l8);
            }
        }
        this.S0();
        n8 = 0;
        object2 = null;
        this.V = null;
        object = this.T;
        if (object != null) {
            int n9 = 1;
            STCommonVideoAdHelper.q((STCommonVideoAdHelper)object, 0, n9, null);
        }
        this.T = null;
        this.onPlayerReset();
        object2 = this.z;
        if (object2 != null && (object2 = ((ShortTvViewModel)object2).G0()) != null) {
            object = this.H;
            ((LiveData)object2).o((androidx.lifecycle.c0)object);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void onPageSelected(g object, ORPlayerView oRPlayerView, js.e e9) {
        int n8;
        boolean bl;
        boolean bl2;
        androidx.lifecycle.c0 c02;
        Object object2 = this.f;
        if (object2 == null) {
            return;
        }
        int n9 = ((Fragment)object2).isAdded();
        if (n9 == 0) {
            return;
        }
        Object object3 = ((Fragment)object2).getView();
        if (object3 == null) {
            return;
        }
        object3 = this.t;
        if (object3 != null) {
            ((c)object3).d();
        }
        object2 = ((Fragment)object2).getViewLifecycleOwner();
        Intrinsics.g(object2, "getViewLifecycleOwner(...)");
        object3 = this.z;
        if (object3 != null && (object3 = ((ShortTvViewModel)object3).G0()) != null) {
            c02 = this.H;
            ((LiveData)object3).j((u)object2, c02);
        }
        this.j = object;
        this.k = oRPlayerView;
        object2 = this.n;
        if (object2 != null) {
            ((ss.c)object2).p((g)object);
        }
        if ((object2 = this.n) != null && object != null) {
            object.addPlayerListener((f)object2);
        }
        if (e9 != null && (object2 = this.z) != null) {
            n9 = e9.c();
            ((ShortTvViewModel)object2).d1(n9);
        }
        this.updateShortTvInfo((g)object, oRPlayerView, e9);
        this.b0();
        this.g0();
        this.h0();
        this.P0();
        this.L();
        if (e9 != null) {
            this.o0(e9);
        }
        if ((object = this.z) != null && (object = ((ShortTvViewModel)object).H0()) != null) {
            object = (Subject)((LiveData)object).f();
        } else {
            bl2 = false;
            object = null;
        }
        object3 = object;
        object = this.d;
        oRPlayerView = null;
        if (object != null) {
            bl = bl2 = ((js.e)object).c();
        } else {
            bl = false;
            c02 = null;
        }
        object = zr.b.a;
        String string2 = ((zr.b)object).b((Subject)object3, bl ? 1 : 0);
        object2 = ss.b.a;
        bl2 = true;
        boolean bl3 = object3 != null && (n8 = ((Subject)object3).getNeedPaid()) == 0 ? bl2 : false;
        boolean bl4 = this.j0() ^ true;
        ((b)object2).k((Subject)object3, bl ? 1 : 0, bl3, bl4, string2);
    }

    public void onPlayError(PlayError object, ao.e object2) {
        int n8;
        int n9;
        Intrinsics.h(object, "errorInfo");
        Object object3 = this.n;
        boolean bl = false;
        String string2 = null;
        if (object3 != null) {
            int n10 = 2;
            f$a.r((f)object3, (PlayError)object, null, n10, null);
        }
        object3 = lg.a.a;
        String string3 = this.a;
        Integer n11 = ((PlayError)object).getErrorCode();
        String string4 = ((PlayError)object).getErrorMessage();
        if (object2 != null) {
            string2 = ((ao.e)object2).k();
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append(" --> IPlayerListener --> onPlayError()  errorCode:");
        ((StringBuilder)object2).append(n11);
        ((StringBuilder)object2).append(" errorMessage:");
        ((StringBuilder)object2).append(string4);
        ((StringBuilder)object2).append(" url:");
        ((StringBuilder)object2).append(string2);
        string2 = " --> \u77ed\u64ad\u653e\u5931\u8d25\u4e86";
        ((StringBuilder)object2).append(string2);
        object2 = ((StringBuilder)object2).toString();
        bl = true;
        string3 = "i_media";
        ((a$a)object3).i(string3, (String)object2, bl);
        int n12 = 0;
        this.setLoading(false);
        object2 = this.t;
        if (object2 != null) {
            ((c)object2).h();
        }
        if ((object2 = ((PlayError)object).getErrorCode()) != null && (n12 = ((Integer)object2).intValue()) == (n9 = 2001) || (object = ((PlayError)object).getErrorCode()) != null && (n8 = ((Integer)object).intValue()) == (n12 = 2002)) {
            this.O0();
        }
    }

    public void onPlayErrorChangePayer(TnPlayerType tnPlayerType, ao.e e9) {
        f$a.s(this, tnPlayerType, e9);
    }

    public void onPlayerRelease(ao.e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        long l8;
        a$a a$a = lg.a.a;
        Object object = this.a;
        Object object2 = this.d;
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append("player- onPlayerReset data: ");
        ((StringBuilder)object3).append(object2);
        object3 = ((StringBuilder)object3).toString();
        int n8 = 4;
        int n9 = 0;
        AppCompatSeekBar appCompatSeekBar = null;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)object3, false, n8, null);
        object2 = this.t;
        if (object2 != null) {
            ((c)object2).d();
        }
        this.V();
        object2 = this.D;
        if (object2 != null) {
            object2.onDestroy();
        }
        this.D = null;
        object2 = null;
        this.setKeepScreenOn(false);
        this.o = false;
        object = this.f;
        if (object != null) {
            ((ShortTvDetailListFragment)object).m1(false);
        }
        this.K = false;
        this.L = false;
        boolean bl = this.i0();
        object3 = this.n;
        if (object3 != null) {
            ((ss.c)object3).e(bl, false);
        }
        if (bl && (object2 = this.z) != null) {
            if (object2 != null && (object = ((ShortTvViewModel)object2).H0()) != null) {
                object = (Subject)((LiveData)object).f();
            } else {
                bl = false;
                object = null;
            }
            object3 = this.d;
            appCompatSeekBar = this.c.u;
            n9 = appCompatSeekBar.getProgress();
            long l9 = n9;
            ((ShortTvViewModel)object2).s1((Subject)object, (js.e)object3, l9);
        }
        object2 = this.c.k;
        Intrinsics.g(object2, "ivCover");
        yr.b.e((View)object2);
        object = this.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onPlayerReset   visible  ");
        ((StringBuilder)object2).append(this);
        object3 = ((StringBuilder)object2).toString();
        n8 = 4;
        n9 = 0;
        appCompatSeekBar = null;
        object2 = a$a;
        a$a.f(a$a, (String)object, (String)object3, false, n8, null);
        object2 = this.c.m;
        object = "ivPlayStatus";
        Intrinsics.g(object2, (String)object);
        yr.b.b((View)object2);
        object2 = this.j;
        if (object2 != null) {
            object2.removePlayerListener(this);
        }
        if ((object2 = this.n) != null && (object = this.j) != null) {
            object.removePlayerListener((f)object2);
        }
        this.j = null;
        this.k = null;
        this.l = null;
        this.r = l8 = 0L;
        this.V0(l8);
        this.W0(100);
    }

    public void onPrepare(ao.e e9) {
        boolean bl = this.L;
        if (!bl) {
            String string2;
            int n8;
            int n9;
            this.L = bl = true;
            Object object = this.j;
            long l8 = 0L;
            long l9 = object != null ? object.getDuration() : l8;
            this.W0(l9);
            long l10 = 1000;
            l9 /= l10;
            l10 = 30;
            long l11 = l9 == l10 ? 0 : (l9 < l10 ? -1 : 1);
            Object object2 = "vProgressGesture";
            if (l11 >= 0) {
                object = this.c.J;
                Intrinsics.g(object, (String)object2);
                yr.b.e((View)object);
            } else {
                object = this.c.J;
                Intrinsics.g(object, (String)object2);
                yr.b.b((View)object);
            }
            object = this.z;
            if (object != null && (object = ((ShortTvViewModel)object).f0()) != null && (object = (ShortTvInnerPlayBean)((LiveData)object).f()) != null && (object2 = this.d) != null && (object2 = ((js.e)object2).d()) != null && (n9 = ((ShortTvInnerPlayBean)object).getEp()) == (n8 = ((ShortTVItem)object2).getEp())) {
                l9 = ((ShortTvInnerPlayBean)object).getProgress();
                a$a a$a = lg.a.a;
                string2 = this.a;
                l11 = this.c.u.getProgress();
                CharSequence charSequence = new StringBuilder();
                charSequence.append("player- onPrepare, duration = ");
                charSequence.append((int)l11);
                charSequence.append(", progress = ");
                charSequence.append(l9);
                object = "  this = ";
                charSequence.append((String)object);
                charSequence.append(this);
                charSequence = charSequence.toString();
                int n10 = 4;
                a$a.f(a$a, string2, (String)charSequence, false, n10, null);
                l11 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
                if (l11 > 0) {
                    this.r = l9;
                    object = this.j;
                    if (object != null) {
                        object.seekTo(l9);
                    }
                }
                if ((object = this.z) != null) {
                    ((ShortTvViewModel)object).O();
                }
            }
            if ((l11 = (long)this.o) == false && (l11 = (long)this.q) == false && (object = this.f) != null && (l11 = (long)((Fragment)object).isVisible()) == bl) {
                a$a a$a = lg.a.a;
                String string3 = this.a;
                int n11 = 4;
                string2 = null;
                object2 = "player- onPrepare\uff0c play~";
                n9 = 0;
                a$a.f(a$a, string3, (String)object2, false, n11, null);
            }
            this.setKeepScreenOn(bl);
        }
    }

    public void onProgress(long l8, ao.e e9) {
        int n8;
        long l9;
        g g9;
        long l10;
        long l11;
        long l12;
        ShortTvVideoItemView shortTvVideoItemView = this;
        long l13 = l8;
        int n9 = this.p;
        if (n9 != 0) {
            return;
        }
        Object object = this.c.u;
        n9 = ((ProgressBar)object).getMax();
        long l14 = n9;
        long l15 = l14 - (l12 = 0L);
        long l16 = l15 == 0L ? 0 : (l15 < 0L ? -1 : 1);
        if (l16 <= 0 || (l16 = (l11 = l14 - (l10 = (long)100)) == 0L ? 0 : (l11 < 0L ? -1 : 1)) == false || (g9 = this.j) == null || (n9 = (int)((l9 = l14 - (l10 = g9.getDuration())) == 0L ? 0 : (l9 < 0L ? -1 : 1))) != 0) {
            object = shortTvVideoItemView.j;
            l14 = object != null ? object.getDuration() : l12;
            long l17 = l14 - l12;
            l16 = l17 == 0L ? 0 : (l17 < 0L ? -1 : 1);
            if (l16 <= 0) {
                a$a a$a = lg.a.a;
                String string2 = shortTvVideoItemView.a;
                a$a.f(a$a, string2, "onProgress- duration <= 0, return", false, 4, null);
                return;
            }
            shortTvVideoItemView.W0(l14);
        }
        if ((object = shortTvVideoItemView.n) != null) {
            int n10 = 2;
            f$a.z((f)object, l8, null, n10, null);
        }
        if ((object = shortTvVideoItemView.D) != null) {
            object.d(l13);
        }
        this.V0(l8);
        object = null;
        shortTvVideoItemView.setLoading(false);
        n9 = l13 == l12 ? 0 : (l13 < l12 ? -1 : 1);
        if (n9 > 0) {
            object = shortTvVideoItemView.c.k;
            String string3 = "ivCover";
            Intrinsics.g(object, string3);
            n9 = ((View)object).getVisibility();
            if (n9 == 0 && (object = shortTvVideoItemView.j) != null && (n9 = (int)(object.isPlaying() ? 1 : 0)) == (l16 = (long)1)) {
                a$a a$a = lg.a.a;
                String string4 = shortTvVideoItemView.a;
                int n11 = 4;
                String string5 = "onProgress-progress>= cover gone";
                a$a.f(a$a, string4, string5, false, n11, null);
                object = shortTvVideoItemView.c.k;
                Intrinsics.g(object, string3);
                yr.b.b((View)object);
            }
        }
        if ((object = shortTvVideoItemView.z) != null && (object = ((ShortTvViewModel)object).H0()) != null) {
            object = (Subject)((LiveData)object).f();
        } else {
            n9 = 0;
            object = null;
        }
        if (object != null && (n8 = ((Subject)object).getMiniTvType()) == (l16 = (long)2) && (n8 = (int)(this.j0() ? 1 : 0)) != 0) {
            l10 = 1L;
            n9 = ((Subject)object).getUnlockFrom();
            l14 = (long)n9 * 1000L;
            long l18 = l10 - l14;
            l16 = l18 == 0L ? 0 : (l18 < 0L ? -1 : 1);
            if (l16 <= 0 && (l16 = l14 == l13 ? 0 : (l14 < l13 ? -1 : 1)) <= 0) {
                object = shortTvVideoItemView.j;
                if (object != null) {
                    object.pause();
                }
                this.V();
                object = shortTvVideoItemView.d;
                shortTvVideoItemView.K0((js.e)object);
            } else {
                l16 = l14 == l12 ? 0 : (l14 < l12 ? -1 : 1);
                if (l16 > 0) {
                    shortTvVideoItemView.U0(l14 -= l13);
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void onRenderFirstFrame() {
        void var5_8;
        Object object = lg.a.a;
        String string2 = this.a;
        Object object2 = this.c.k;
        String string3 = "ivCover";
        Intrinsics.g(object2, string3);
        int bl = ((View)object2).getVisibility();
        boolean bl2 = true;
        if (bl == 0) {
            boolean bl3 = bl2;
        } else {
            boolean bl4 = false;
            object2 = null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String string4 = "player-   viewBinding.ivCover.isVisible:";
        stringBuilder.append(string4);
        stringBuilder.append((boolean)var5_8);
        stringBuilder.append(" onRenderFirstFrame");
        stringBuilder.append(this);
        object2 = stringBuilder.toString();
        int n8 = 4;
        stringBuilder = null;
        a$a.f((a$a)object, string2, (String)object2, false, n8, null);
        boolean bl5 = this.K;
        if (!bl5) {
            this.K = bl2;
            object = this.n;
            if (object != null) {
                ((ss.c)object).onRenderFirstFrame();
            }
        }
        this.setLoading(false);
        object = this.t;
        if (object != null) {
            ((c)object).h();
        }
        object = this.c.k;
        Intrinsics.g(object, string3);
        yr.b.b((View)object);
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        com.transsion.subtitle_download.a$a.a(this, subtitleDownloadTable);
    }

    public void onSetDataSource() {
    }

    public void onStateChanged(u object, Lifecycle$Event object2) {
        Object object3 = "source";
        Intrinsics.h(object, (String)object3);
        Intrinsics.h(object2, "event");
        object = ShortTvVideoItemView$a.a;
        int n8 = ((Enum)object2).ordinal();
        Object object4 = object[n8];
        n8 = 1;
        if (object4 != n8) {
            int n9 = 2;
            if (object4 != n9) {
                n8 = 5;
                if (object4 == n8) {
                    object = this.f;
                    if (object != null && (object = ((Fragment)object).getLifecycle()) != null) {
                        ((Lifecycle)object).d(this);
                    }
                    if ((object = this.n) != null) {
                        ((ss.c)object).h();
                    }
                    if ((object = this.j) != null) {
                        object.removePlayerListener(this);
                    }
                    if ((object = this.n) != null && (object2 = this.j) != null) {
                        object2.removePlayerListener((f)object);
                    }
                }
            } else {
                object = null;
                this.q = false;
                object4 = this.o;
                if (object4 == false && (object = this.f) != null && (object4 = (Object)((Fragment)object).isVisible()) == n8) {
                    object3 = lg.a.a;
                    String string2 = this.a;
                    int n10 = 4;
                    String string3 = "ON_RESUME";
                    a$a.f((a$a)object3, string2, string3, false, n10, null);
                    this.H0();
                }
            }
        } else {
            this.q = n8;
            a$a a$a = lg.a.a;
            String string4 = this.a;
            int n11 = 4;
            String string5 = "player- onPause";
            a$a.f(a$a, string4, string5, false, n11, null);
            object = this.z;
            if ((object == null || (object = ((ShortTvViewModel)object).z0()) == null || (object4 = (Object)object.f((g)(object3 = this.j))) != n8) && (object = this.j) != null) {
                object.pause();
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean bl;
        boolean bl2;
        Intrinsics.h(motionEvent, "event");
        GestureDetector gestureDetector = this.m;
        if (gestureDetector == null || (bl2 = gestureDetector.onTouchEvent(motionEvent)) != (bl = true)) {
            bl = super.onTouchEvent(motionEvent);
        }
        return bl;
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(mo.c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        com.transsion.subtitle_download.a$a.b(this, subtitleDownloadTable);
    }

    public void onVideoPause(ao.e object) {
        a$a a$a = lg.a.a;
        String string2 = this.a;
        int n8 = 4;
        String string3 = "player- onVideoPause";
        a$a.f(a$a, string2, string3, false, n8, null);
        boolean bl = this.o;
        a$a = null;
        if (bl) {
            object = this.c.m;
            string2 = "ivPlayStatus";
            Intrinsics.g(object, string2);
            ((View)object).setVisibility(0);
        }
        if ((object = this.n) != null) {
            int n9 = 1;
            string3 = null;
            f$a.G((f)object, null, n9, null);
        }
        if ((object = this.D) != null) {
            object.c(false);
        }
        this.setKeepScreenOn(false);
        this.P0();
    }

    public void onVideoSizeChanged(int n8, int n9) {
        this.B = n8;
        this.C = n9;
        Comparable<Integer> comparable = n8;
        Integer n10 = n9;
        this.Z0((Integer)comparable, n10);
        a$a a$a = lg.a.a;
        String string2 = this.a;
        comparable = new Comparable<Integer>();
        ((StringBuilder)comparable).append("onVideoSizeChanged ");
        ((StringBuilder)comparable).append(this);
        String string3 = ((StringBuilder)comparable).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    public void onVideoStart(ao.e object) {
        int n8;
        a$a a$a = lg.a.a;
        String string2 = this.a;
        int n9 = 4;
        String string3 = "player- onVideoStart";
        a$a.f(a$a, string2, string3, false, n9, null);
        this.onPrepare((ao.e)object);
        object = this.n;
        boolean bl = true;
        if (object != null) {
            n8 = 0;
            string2 = null;
            f$a.J((f)object, null, bl ? 1 : 0, null);
        }
        object = this.c.m;
        string2 = "ivPlayStatus";
        Intrinsics.g(object, string2);
        n8 = 8;
        ((View)object).setVisibility(n8);
        object = this.D;
        if (object != null) {
            object.c(bl);
        }
        this.setLoading(false);
        this.setKeepScreenOn(bl);
        this.L();
    }

    public void onWindowFocusChanged(boolean bl) {
        super.onWindowFocusChanged(bl);
    }

    public final void reset() {
        long l8;
        Object object = lg.a.a;
        Object object2 = this.a;
        Object object3 = this.d;
        Object object4 = new StringBuilder();
        String string2 = "playNewMedia data: ";
        ((StringBuilder)object4).append(string2);
        ((StringBuilder)object4).append(object3);
        object3 = ((StringBuilder)object4).toString();
        int n8 = 4;
        int n9 = 0;
        object4 = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        boolean bl = false;
        object = null;
        this.setKeepScreenOn(false);
        this.o = false;
        object2 = this.f;
        if (object2 != null) {
            ((ShortTvDetailListFragment)object2).m1(false);
        }
        this.K = false;
        object2 = this.n;
        if (object2 != null) {
            boolean bl2 = this.i0();
            ((ss.c)object2).e(bl2, false);
        }
        if ((bl = this.i0()) && (object = this.z) != null) {
            object2 = object != null && (object2 = ((ShortTvViewModel)object).H0()) != null ? (Subject)((LiveData)object2).f() : null;
            object3 = this.d;
            object4 = this.c.u;
            n9 = ((ProgressBar)object4).getProgress();
            long l9 = n9;
            ((ShortTvViewModel)object).s1((Subject)object2, (js.e)object3, l9);
        }
        object = this.c.m;
        Intrinsics.g(object, "ivPlayStatus");
        yr.b.b((View)object);
        this.r = l8 = 0L;
        this.V0(l8);
        this.W0(100);
    }

    public final void setCountdownController(a1 a12) {
        this.V = a12;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void setData(js.e e9, ShortTvDetailListFragment shortTvDetailListFragment, Integer n8, boolean bl, String string2, String string3, boolean bl2, boolean bl3) {
        int n9;
        int n10;
        Object object;
        int n11;
        int n12;
        int n13;
        ShortTvVideoItemView shortTvVideoItemView = this;
        Object object2 = e9;
        Object object3 = shortTvDetailListFragment;
        Object object4 = n8;
        Object object5 = string2;
        Intrinsics.h(e9, "item");
        Intrinsics.h(shortTvDetailListFragment, "fragment");
        Object object6 = lg.a.a;
        Object object7 = this.a;
        int n14 = e9.c();
        Object object8 = new StringBuilder();
        ((StringBuilder)object8).append("setData position:");
        ((StringBuilder)object8).append(n8);
        ((StringBuilder)object8).append("  ep:");
        ((StringBuilder)object8).append(n14);
        ((StringBuilder)object8).append(" item:");
        ((StringBuilder)object8).append(e9);
        ((StringBuilder)object8).append(" ");
        ((StringBuilder)object8).append(this);
        object8 = ((StringBuilder)object8).toString();
        int n15 = 4;
        int n16 = 0;
        float f9 = 0.0f;
        int n17 = 0;
        Object object9 = null;
        a$a.f((a$a)object6, (String)object7, (String)object8, false, n15, null);
        this.f = shortTvDetailListFragment;
        Object object10 = bl;
        this.g = object10;
        this.i = string2;
        this.h = n8;
        object4 = shortTvDetailListFragment.getActivity();
        if (object4 != null) {
            this.z = object10 = this.getViewModel((FragmentActivity)object4);
            object10 = new androidx.lifecycle.v0((y0)object4);
            this.A = object4 = (ws.a)((androidx.lifecycle.v0)object10).a(ws.a.class);
        }
        shortTvDetailListFragment.getLifecycle().a(shortTvVideoItemView);
        shortTvVideoItemView.d = object2;
        object4 = e9.d();
        if (object4 != null) {
            this.g0();
        }
        if (!bl2) {
            object10 = shortTvVideoItemView.z;
            shortTvVideoItemView.n = object4 = new ss.c((Fragment)object3, (ShortTvViewModel)object10);
        }
        if ((object4 = shortTvVideoItemView.n) != null) {
            ((ss.c)object4).k((String)object5);
        }
        if ((object4 = shortTvVideoItemView.n) != null) {
            object5 = string3;
            ((ss.c)object4).j(string3);
        }
        if ((object4 = shortTvVideoItemView.n) != null) {
            object5 = shortTvDetailListFragment.getPageName();
            ((ss.c)object4).r((String)object5);
        }
        if ((object4 = shortTvVideoItemView.n) != null) {
            n13 = e9.b();
            ((ss.c)object4).l(n13);
        }
        this.T0();
        object4 = shortTvVideoItemView.z;
        n13 = 0;
        object5 = null;
        if (object4 != null && (object4 = ((ShortTvViewModel)object4).H0()) != null && (object4 = (Subject)((LiveData)object4).f()) != null) {
            object10 = shortTvVideoItemView.n;
            if (object10 != null) {
                ((ss.c)object10).t((Subject)object4);
            }
            shortTvVideoItemView.e = object4;
            object10 = shortTvVideoItemView.d;
            if (object10 != null) {
                n14 = ((js.e)object10).c();
                object10 = n14;
            } else {
                n14 = 0;
                object10 = null;
            }
            object10 = com.transsion.shorttv.utils.i.e((Integer)object10);
            object6 = shortTvVideoItemView.e;
            if (object6 != null) {
                n12 = ((Subject)object6).getTotalEpisode();
                object6 = com.transsion.shorttv.utils.i.e(n12);
            } else {
                n12 = 0;
                object6 = null;
            }
            n11 = e9.c();
            object8 = " / EP";
            if (n11 == 0) {
                object7 = this.getContext();
                n17 = R$string.short_tv_trailer;
                object7 = ((Context)object7).getString(n17);
                object9 = new StringBuilder();
                ((StringBuilder)object9).append((String)object7);
                ((StringBuilder)object9).append((String)object8);
                ((StringBuilder)object9).append((String)object6);
                object6 = ((StringBuilder)object9).toString();
                object7 = shortTvVideoItemView.c.y;
                ((TextView)object7).setText((CharSequence)object6);
            } else {
                object7 = new StringBuilder();
                object9 = "EP";
                ((StringBuilder)object7).append((String)object9);
                ((StringBuilder)object7).append((String)object10);
                ((StringBuilder)object7).append((String)object8);
                ((StringBuilder)object7).append((String)object6);
                object6 = ((StringBuilder)object7).toString();
                object7 = shortTvVideoItemView.c.y;
                ((TextView)object7).setText((CharSequence)object6);
            }
            object6 = ((Subject)object4).getCover();
            if (object6 != null && (object8 = shortTvDetailListFragment.getActivity()) != null) {
                object7 = as.b.a;
                object9 = shortTvVideoItemView.c.o;
                Intrinsics.g(object9, "ivShortCover");
                object3 = ((Cover)object6).getUrl();
                object = "";
                if (object3 == null) {
                    object3 = object;
                }
                f9 = 21.0f;
                n16 = com.blankj.utilcode.util.i.e(f9);
                float f10 = 30.0f;
                int n18 = com.blankj.utilcode.util.i.e(f10);
                Object object11 = (object6 = ((Cover)object6).getThumbnail()) == null ? object : object6;
                int n19 = 8096;
                object = object3;
                as.b$a.m((as.b$a)object7, (Context)object8, (ImageView)object9, (String)object3, n16, n18, false, (String)object11, false, false, false, false, false, 0, n19, null);
            }
            if ((object3 = e9.d()) != null && (object3 = ((ShortTVItem)object3).getVideo()) != null && (object3 = ((Media)object3).getVideoAddress()) != null) {
                object6 = ((Video)object3).getWidth();
                object3 = ((Video)object3).getHeight();
                shortTvVideoItemView.Z0((Integer)object6, (Integer)object3);
            }
            object3 = shortTvVideoItemView.c.B;
            object6 = ((Subject)object4).getTitle();
            ((TextView)object3).setText((CharSequence)object6);
            object3 = e9.d();
            n12 = bl3 ? 1 : 0;
            shortTvVideoItemView.I0((String)object10, (Subject)object4, (ShortTVItem)object3, bl3);
        }
        if ((n10 = shortTvVideoItemView.F) == 0 && (n10 = Build.VERSION.SDK_INT) >= (n9 = 30)) {
            object3 = this.getContext();
            object4 = "null cannot be cast to non-null type android.app.Activity";
            Intrinsics.f(object3, (String)object4);
            object3 = ((Activity)object3).getWindow();
            if (object3 != null && (object4 = ((Window)object3).getDecorView().getRootWindowInsets()) != null && (object4 = g2.a((WindowInsets)object4, n14 = o2.a())) != null) {
                n10 = com.blankj.utilcode.util.d.e((Window)object3) ? 1 : 0;
                n14 = 0;
                object10 = null;
                if (n10 == 0 || (n10 = com.blankj.utilcode.util.d.a()) <= (n12 = 1)) {
                    n12 = 0;
                    object6 = null;
                }
                float f11 = 16.0f;
                n10 = com.blankj.utilcode.util.i.e(f11);
                object7 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams";
                object8 = "progressGuideline";
                if (n12 == 0 && (n12 = androidx.appcompat.widget.v.a((Insets)object4)) > 0) {
                    object6 = shortTvVideoItemView.c.t;
                    Intrinsics.g(object6, (String)object8);
                    object8 = ((View)object6).getLayoutParams();
                    if (object8 == null) {
                        object2 = new NullPointerException((String)object7);
                        throw object2;
                    }
                    object8 = (ConstraintLayout$b)object8;
                    object7 = this.getLayoutParams();
                    n17 = object7 instanceof ViewGroup.MarginLayoutParams;
                    if (n17 != 0) {
                        object7 = (ViewGroup.MarginLayoutParams)object7;
                    } else {
                        n11 = 0;
                        object7 = null;
                    }
                    if (object7 != null) {
                        n11 = ((ViewGroup.MarginLayoutParams)object7).leftMargin;
                    } else {
                        n11 = 0;
                        object7 = null;
                    }
                    object9 = this.getLayoutParams();
                    n15 = object9 instanceof ViewGroup.MarginLayoutParams;
                    if (n15 != 0) {
                        object9 = (ViewGroup.MarginLayoutParams)object9;
                    } else {
                        n17 = 0;
                        object9 = null;
                    }
                    if (object9 != null) {
                        n17 = ((ViewGroup.MarginLayoutParams)object9).topMargin;
                    } else {
                        n17 = 0;
                        object9 = null;
                    }
                    object = this.getLayoutParams();
                    n16 = object instanceof ViewGroup.MarginLayoutParams;
                    if (n16 != 0) {
                        object5 = object;
                        object5 = (ViewGroup.MarginLayoutParams)object;
                    }
                    if (object5 != null) {
                        n14 = ((ViewGroup.MarginLayoutParams)object5).rightMargin;
                    }
                    n9 = androidx.appcompat.widget.v.a((Insets)object4);
                    n10 = RangesKt.f(n10, n9);
                    ((ViewGroup.MarginLayoutParams)object8).setMargins(n11, n17, n14, n10);
                    ((View)object6).setLayoutParams((ViewGroup.LayoutParams)object8);
                } else {
                    object4 = shortTvVideoItemView.c.t;
                    Intrinsics.g(object4, (String)object8);
                    object6 = ((View)object4).getLayoutParams();
                    if (object6 == null) {
                        object2 = new NullPointerException((String)object7);
                        throw object2;
                    }
                    object6 = (ConstraintLayout$b)object6;
                    object7 = this.getLayoutParams();
                    int n20 = object7 instanceof ViewGroup.MarginLayoutParams;
                    if (n20 != 0) {
                        object7 = (ViewGroup.MarginLayoutParams)object7;
                    } else {
                        n11 = 0;
                        object7 = null;
                    }
                    if (object7 != null) {
                        n11 = ((ViewGroup.MarginLayoutParams)object7).leftMargin;
                    } else {
                        n11 = 0;
                        object7 = null;
                    }
                    object8 = this.getLayoutParams();
                    n17 = object8 instanceof ViewGroup.MarginLayoutParams;
                    if (n17 != 0) {
                        object8 = (ViewGroup.MarginLayoutParams)object8;
                    } else {
                        n20 = 0;
                        object8 = null;
                    }
                    if (object8 != null) {
                        n20 = ((ViewGroup.MarginLayoutParams)object8).topMargin;
                    } else {
                        n20 = 0;
                        object8 = null;
                    }
                    object9 = this.getLayoutParams();
                    n15 = object9 instanceof ViewGroup.MarginLayoutParams;
                    if (n15 != 0) {
                        object5 = object9;
                        object5 = (ViewGroup.MarginLayoutParams)object9;
                    }
                    if (object5 != null) {
                        n14 = ((ViewGroup.MarginLayoutParams)object5).rightMargin;
                    }
                    ((ViewGroup.MarginLayoutParams)object6).setMargins(n11, n20, n14, n10);
                    ((View)object4).setLayoutParams((ViewGroup.LayoutParams)object6);
                }
            }
        }
        this.b1(e9);
        this.updateLockState(e9);
    }

    public final void setFirstPlayInSession(boolean bl) {
        this.s = bl;
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }

    public void setPagerLayoutManager(PagerLayoutManager pagerLayoutManager) {
        Intrinsics.h(pagerLayoutManager, "pagerLayoutManager");
        this.l = pagerLayoutManager;
    }

    public final void setVideoUrl(String string2) {
        Intrinsics.h(string2, "url");
        ss.c c9 = this.n;
        if (c9 != null) {
            c9.v(string2);
        }
    }

    public final void showEpisodeListDialog() {
        ShortTvDetailListFragment shortTvDetailListFragment = this.f;
        Intrinsics.f(shortTvDetailListFragment, "null cannot be cast to non-null type com.transsion.shorttv.ui.fragment.ShortTvDetailListFragment");
        shortTvDetailListFragment.n1();
    }

    public void updateLockState(js.e e9) {
        int n8;
        int n9;
        if (e9 == null) {
            return;
        }
        int n10 = this.j0();
        if (n10 == 0) {
            this.W();
            this.V();
            return;
        }
        Object object = this.z;
        if (object != null && (object = ((ShortTvViewModel)object).H0()) != null) {
            object = (Subject)((LiveData)object).f();
        } else {
            n10 = 0;
            object = null;
        }
        if (object != null && (n9 = ((Subject)object).getMiniTvType()) == (n8 = 2) && (n10 = ((Subject)object).getUnlockFrom()) > 0) {
            return;
        }
        this.K0(e9);
    }

    /*
     * Unable to fully structure code
     */
    public void updateShortTvInfo(g var1_1, ORPlayerView var2_2, js.e var3_3) {
        block40: {
            var4_4 = this;
            var5_5 = var1_1;
            var6_6 = var2_2;
            var7_7 = var3_3;
            var8_8 = this.z;
            var9_9 = false;
            var10_10 = null;
            if (var8_8 != null && (var8_8 = var8_8.H0()) != null) {
                var8_8 = (Subject)var8_8.f();
            } else {
                var11_11 = 0;
                var8_8 = null;
            }
            var12_12 = lg.a.a;
            var13_13 = var4_4.a;
            var14_14 = var4_4.h;
            if (var8_8 != null) {
                var8_8 = var8_8.getSubjectId();
            } else {
                var11_11 = 0;
                var8_8 = null;
            }
            var15_15 = new StringBuilder();
            var16_16 = "updateShortTvInfo:";
            var15_15.append((String)var16_16);
            var15_15.append(var14_14);
            var14_14 = " subjectId:";
            var15_15.append((String)var14_14);
            var15_15.append((String)var8_8);
            var8_8 = var15_15.toString();
            var17_17 = true;
            var12_12.u((String)var13_13, (String)var8_8, var17_17);
            var11_11 = this.j0();
            var13_13 = "onPageSelect position:";
            if (var11_11 == 0) ** GOTO lbl62
            var8_8 = var4_4.a;
            var15_15 = var4_4.h;
            var16_16 = new StringBuilder();
            var16_16.append((String)var13_13);
            var16_16.append(var15_15);
            var16_16.append(" item is locked");
            var15_15 = var16_16.toString();
            var12_12.c((String)var8_8, (String)var15_15, var17_17);
            var8_8 = var4_4.z;
            if (var8_8 != null && (var8_8 = var8_8.H0()) != null) {
                var8_8 = (Subject)var8_8.f();
            } else {
                var11_11 = 0;
                var8_8 = null;
            }
            if (var8_8 != null && (var18_18 = var8_8.getMiniTvType()) == (var19_19 = 2) && (var11_11 = var8_8.getUnlockFrom()) > 0) {
                this.J0();
            } else {
                if (var5_5 != null) {
                    var1_1.pause();
                }
                var4_4.K0((js.e)var7_7);
                return;
lbl62:
                // 1 sources

                this.W();
                this.V();
            }
            var8_8 = var4_4.z;
            if (var8_8 == null || (var8_8 = var8_8.u0()) == null) ** GOTO lbl-1000
            if (var7_7 != null) {
                var12_12 = var3_3.e();
            } else {
                var18_18 = 0;
                var12_12 = null;
            }
            var8_8 = (androidx.lifecycle.b0)var8_8.get(var12_12);
            if (var8_8 == null || (var8_8 = (List)var8_8.f()) == null) ** GOTO lbl-1000
            var8_8 = ((Iterable)var8_8).iterator();
            while ((var18_18 = var8_8.hasNext()) != 0) {
                var15_15 = var12_12 = var8_8.next();
                var15_15 = (ShortTVItem)var12_12;
                if (var7_7 == null || (var19_19 = var15_15.getEp()) != (var20_20 = var3_3.c())) continue;
                break block40;
            }
            var18_18 = 0;
            var12_12 = null;
        }
        var12_12 = (ShortTVItem)var12_12;
        if (var12_12 != null && (var8_8 = var12_12.getVideo()) != null) {
            var8_8 = var8_8.getVideo();
        } else lbl-1000:
        // 3 sources

        {
            var11_11 = 0;
            var8_8 = null;
        }
        if (var7_7 != null && (var12_12 = var3_3.d()) != null && (var12_12 = var12_12.getVideo()) != null) {
            var12_12 = var12_12.getVideo();
        } else {
            var18_18 = 0;
            var12_12 = null;
        }
        if (var8_8 == null) {
            if (var12_12 == null) {
                return;
            }
            var8_8 = var12_12;
        }
        if ((var18_18 = js.l.b(var3_3)) != 0) {
            var6_6 = lg.a.a;
            var7_7 = var4_4.a;
            var8_8 = var4_4.h;
            var10_10 = new StringBuilder();
            var10_10.append((String)var13_13);
            var10_10.append(var8_8);
            var10_10.append(" item is null ");
            var8_8 = var10_10.toString();
            var6_6.c((String)var7_7, (String)var8_8, var17_17);
            if (var5_5 != null) {
                var1_1.pause();
            }
            return;
        }
        if (var5_5 != null) {
            var5_5.setPlayerListener(var4_4);
        }
        if (var6_6 != null) {
            if (var7_7 != null && (var12_12 = var3_3.d()) != null && (var12_12 = var12_12.getVideo()) != null) {
                var12_12 = var12_12.getVideoAddress();
            } else {
                var18_18 = 0;
                var12_12 = null;
            }
            var4_4.I((ORPlayerView)var6_6, (Video)var12_12);
            var15_15 = lg.a.a;
            var16_16 = var4_4.a;
            var21_21 = 4;
            var22_22 = "addView-----";
            var23_23 = null;
            a$a.f((a$a)var15_15, (String)var16_16, (String)var22_22, false, var21_21, null);
        }
        var6_6 = var4_4.y;
        var4_4.videoStartPrepare((String)var6_6);
        var6_6 = lg.a.a;
        var16_16 = var4_4.a;
        var12_12 = var8_8.getUrl();
        var13_13 = var8_8.getWidth();
        var15_15 = var8_8.getHeight();
        var22_22 = var8_8.getDuration();
        var23_23 = new StringBuilder();
        var24_24 = "play url=";
        var23_23.append(var24_24);
        var23_23.append((String)var12_12);
        var23_23.append("  width:");
        var23_23.append(var13_13);
        var23_23.append(",height:");
        var23_23.append(var15_15);
        var23_23.append(", duration: ");
        var23_23.append(var22_22);
        var23_23.append(", builtIn = false");
        var22_22 = var23_23.toString();
        var21_21 = 4;
        var23_23 = null;
        var15_15 = var6_6;
        a$a.f((a$a)var6_6, (String)var16_16, (String)var22_22, false, var21_21, null);
        var12_12 = var8_8.getUrl();
        if (var12_12 != null) {
            if (var7_7 != null) {
                var25_25 = var3_3.c();
                var15_15 = var4_4.z;
                if (var15_15 != null) {
                    var15_15.L(var25_25);
                }
                if ((var15_15 = var4_4.z) != null) {
                    var26_26 = var15_15.W(var25_25);
                    var13_13 = var26_26;
                } else {
                    var25_25 = 0;
                    var13_13 = null;
                }
                if (var13_13 != null) {
                    var26_26 = var13_13.longValue();
lbl176:
                    // 2 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
            }
            var26_26 = 0L;
            ** continue;
            var28_27 = var26_26;
            var25_25 = var5_5 instanceof lo.f;
            if (var25_25 != 0) {
                var10_10 = var5_5;
                var10_10 = (lo.f)var5_5;
            }
            if (!(var9_9 = var10_10 != null && (var10_10 = var10_10.a()) != null ? var10_10.containsKey(var12_12) : var17_17)) {
                var13_13 = var4_4.z;
                if (var13_13 != null) {
                    var13_13.e1(var17_17);
                }
                if (var7_7 != null && (var7_7 = var3_3.d()) != null) {
                    var30_28 = var7_7.getEp();
                } else {
                    var30_28 = 0;
                    var7_7 = null;
                }
                var31_29 = 24;
                var13_13 = new ao.e((String)var12_12, (String)var12_12, var30_28, null, null, var31_29, null);
                var7_7 = var5_5;
                var7_7 = (lo.f)var5_5;
                if (var7_7 != null) {
                    var7_7.addDataSource((ao.e)var13_13);
                }
                if (var7_7 != null) {
                    var7_7.prepare();
                }
            }
            var16_16 = var4_4.a;
            var7_7 = var8_8.getResolution();
            var8_8 = new StringBuilder();
            var13_13 = "------seekTo resolution:";
            var8_8.append((String)var13_13);
            var8_8.append((String)var7_7);
            var8_8.append(",url=");
            var8_8.append((String)var12_12);
            var8_8.append(", cachedProgress=");
            var8_8.append(var28_27);
            var7_7 = var8_8.toString();
            var22_22 = new String[]{var7_7};
            var30_28 = 4;
            var11_11 = 0;
            var8_8 = null;
            var23_23 = null;
            var15_15 = var6_6;
            var21_21 = var30_28;
            a$a.r((a$a)var6_6, (String)var16_16, var22_22, false, var30_28, null);
            if (var5_5 != null) {
                var5_5.seekTo((String)var12_12, var28_27);
            }
            var4_4.setVideoUrl((String)var12_12);
            if (!var9_9) {
                var5_5 = new v0(var4_4);
                var4_4.post((Runnable)var5_5);
            }
        }
        this.H0();
    }

    public final void updateUnlockCountdownText$shortTvLib_release(Integer object) {
        View view = this.R;
        if (view != null) {
            int n8 = R$id.btn_watch_ad_unlock;
            view = (AppCompatTextView)view.findViewById(n8);
        } else {
            view = null;
        }
        Object object2 = this.getContext();
        int n9 = R$string.short_tv_locked_watch_ad_unlock_static;
        object2 = ((Context)object2).getString(n9);
        CharSequence charSequence = "getString(...)";
        Intrinsics.g(object2, (String)charSequence);
        if (object != null) {
            if (view != null) {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object2);
                object2 = " \u00b7 ";
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(object);
                ((StringBuilder)charSequence).append("s");
                object = ((StringBuilder)charSequence).toString();
                ((TextView)view).setText((CharSequence)object);
            }
        } else if (view != null) {
            ((TextView)view).setText((CharSequence)object2);
        }
    }

    public final void videoStartPrepare(String object) {
        int n8;
        Intrinsics.h(object, "pageFrom");
        boolean bl = false;
        Integer n9 = null;
        this.K = false;
        this.y = object;
        Object object2 = this.n;
        if (object2 != null) {
            ((ss.c)object2).q((String)object);
        }
        if ((object = this.n) != null) {
            object2 = "immersive_play";
            ((ss.c)object).o((String)object2);
        }
        if ((object = this.n) != null) {
            object2 = SubjectType.SHORT_TV;
            n8 = ((SubjectType)((Object)object2)).getValue();
            ((ss.c)object).u(n8);
        }
        if ((object = this.n) != null) {
            object2 = this.d;
            if (object2 != null) {
                n8 = ((js.e)object2).c();
            } else {
                n8 = 0;
                object2 = null;
            }
            object2 = String.valueOf(n8);
            ((ss.c)object).m((String)object2);
        }
        if ((object = this.n) != null) {
            ((ss.c)object).g(this, false);
        }
        if ((object = this.n) != null) {
            ((ss.c)object).a(0, 0);
        }
        if ((object = this.n) != null) {
            n9 = this.h;
            ((ss.c)object).s(n9);
        }
        if ((object = this.n) != null) {
            bl = this.s;
            ((ss.c)object).n(bl);
        }
        boolean bl2 = true;
        this.setLoading(bl2);
        object = this.z;
        if (object != null) {
            ((ShortTvViewModel)object).T0();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void watchAdToUnlock$shortTvLib_release(boolean bl) {
        Object object;
        int n8;
        int n9;
        Object object2 = ss.b.a;
        Object object3 = this.z;
        Object object4 = null;
        if (object3 != null && (object3 = ((ShortTvViewModel)object3).H0()) != null) {
            object3 = (Subject)((LiveData)object3).f();
        } else {
            n9 = 0;
            object3 = null;
        }
        js.e e9 = this.d;
        int n10 = 0;
        if (e9 != null) {
            n8 = e9.c();
        } else {
            n8 = 0;
            e9 = null;
        }
        Object object5 = bl ? "auto" : "manual";
        Object object6 = "minitv_ad";
        ((b)object2).h((Subject)object3, n8, (String)object6, (String)object5);
        object5 = nh.m.a;
        bl = ((m)object5).e();
        if (!bl) {
            object5 = fs.b.a;
            object2 = Utils.a();
            n9 = R$string.short_tv_no_network_toast;
            object2 = ((Context)object2).getString(n9);
            ((fs.b$a)object5).e((CharSequence)object2);
            return;
        }
        object5 = this.f;
        if (object5 == null) return;
        object2 = ((Fragment)object5).getView();
        if (object2 == null) return;
        if (object5 == null) {
            return;
        }
        object5 = ((Fragment)object5).getViewLifecycleOwner();
        Intrinsics.g(object5, "getViewLifecycleOwner(...)");
        object5 = androidx.lifecycle.v.a((u)object5);
        object2 = this.f;
        if (object2 == null || (object2 = ((Fragment)object2).getActivity()) == null) {
            object2 = this.getContext();
            n9 = object2 instanceof FragmentActivity;
            if (n9 == 0) return;
            object2 = (FragmentActivity)object2;
            if (object2 == null) {
                return;
            }
        }
        Object object7 = object2;
        object2 = this.R;
        if (object2 != null) {
            n9 = R$id.btn_watch_ad_unlock;
            object = object2 = (AppCompatTextView)((View)object2).findViewById(n9);
        } else {
            object = null;
        }
        if (object != null) {
            ((View)object).setEnabled(false);
        }
        js.e e10 = this.d;
        object2 = this.T;
        if (object2 != null) {
            n9 = 1;
            STCommonVideoAdHelper.q((STCommonVideoAdHelper)object2, 0, n9, null);
        }
        object3 = "ShortTvPlayerUnlockPlayScene";
        this.T = object2 = new STCommonVideoAdHelper((String)object3, (kotlinx.coroutines.n0)object5);
        object5 = this.z;
        if (object5 != null && (object5 = ((ShortTvViewModel)object5).H0()) != null) {
            object4 = object5 = ((LiveData)object5).f();
            object4 = (Subject)object5;
        }
        Object object8 = object4;
        object5 = this.d;
        if (object5 != null) {
            n10 = ((js.e)object5).c();
        }
        if ((object5 = this.T) == null) return;
        object6 = object2;
        object2 = new u0(this, (FragmentActivity)object7, (Subject)object8, n10, (AppCompatTextView)object, e10);
        ((STCommonVideoAdHelper)object5).t((Function3)object2);
    }
}

