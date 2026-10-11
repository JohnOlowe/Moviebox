package com.transsion.subtitle;

import android.app.Application;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.amazonaws.services.s3.model.BucketVersioningConfiguration;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.y;
import com.cloud.tmc.integration.constants.IntegrationConstants;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.transsion.baselib.db.AppDatabase;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.VideoDetailPlayDao;
import com.transsion.baseui.R$string;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.subtitle.dialog.SubtitleMainDialog2;
import com.transsion.subtitle.h;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.e;
import com.transsion.subtitle.helper.f;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import hj.i;
import hu.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import nh.m;

/* compiled from: source */
public final class VideoSubtitleControl {
    private final Lazy A;
    private Map B;
    private final b C;
    private final VideoSubtitleControl$downloadListener$1 D;
    private long E;
    /* access modifiers changed from: private */
    public final Set F;
    /* access modifiers changed from: private */
    public boolean G;
    /* access modifiers changed from: private */
    public String H;
    private final c I;
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final FragmentActivity f66856a;

    /* renamed from: b  reason: collision with root package name */
    private final String f66857b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public float f66858c;

    /* renamed from: d  reason: collision with root package name */
    private List f66859d;

    /* renamed from: e  reason: collision with root package name */
    private final Function1 f66860e;

    /* renamed from: f  reason: collision with root package name */
    private final Function2 f66861f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final Function3 f66862g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final Function1 f66863h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public final Function1 f66864i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public final Function1 f66865j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final Function2 f66866k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public List f66867l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f66868m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public long f66869n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f66870o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public DownloadBean f66871p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public f f66872q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public LocalVideoUiType f66873r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public final n0 f66874s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public Map f66875t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public ViewGroup f66876u;

    /* renamed from: v  reason: collision with root package name */
    private final Map f66877v;

    /* renamed from: w  reason: collision with root package name */
    private final Map f66878w;

    /* renamed from: x  reason: collision with root package name */
    private Function1 f66879x;

    /* renamed from: y  reason: collision with root package name */
    private Map f66880y;

    /* renamed from: z  reason: collision with root package name */
    private Map f66881z;

    /* compiled from: source */
    public static final class a implements i5.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VideoSubtitleControl f66882a;

        a(VideoSubtitleControl videoSubtitleControl) {
            this.f66882a = videoSubtitleControl;
        }

        public long getCurrentPosition() {
            return this.f66882a.f66869n;
        }

        public Float getSpeed() {
            return Float.valueOf(this.f66882a.f66858c);
        }

        public boolean isPlaying() {
            return this.f66882a.L();
        }
    }

    /* compiled from: source */
    public static final class b implements hu.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VideoSubtitleControl f66883a;

        b(VideoSubtitleControl videoSubtitleControl) {
            this.f66883a = videoSubtitleControl;
        }

        public void J(boolean z10, DownloadBean downloadBean) {
            String str;
            Intrinsics.h(downloadBean, "bean");
            String resourceId = downloadBean.getResourceId();
            DownloadBean j11 = this.f66883a.f66871p;
            if (j11 != null) {
                str = j11.getResourceId();
            } else {
                str = null;
            }
            if (Intrinsics.c(resourceId, str) && z10 && this.f66883a.f66867l.isEmpty()) {
                a aVar = a.f66886a;
                String simpleName = this.f66883a.getClass().getSimpleName();
                aVar.a(simpleName + " --> -------- 检测到有字幕但是在下载中");
            }
        }

        public void g(eu.a aVar) {
            c.a.b(this, aVar);
        }
    }

    /* compiled from: source */
    public static final class c implements hu.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ VideoSubtitleControl f66884a;

        c(VideoSubtitleControl videoSubtitleControl) {
            this.f66884a = videoSubtitleControl;
        }

        public SimpleSubtitleView a() {
            return (SimpleSubtitleView) this.f66884a.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_DEFAULT);
        }

        public void b(boolean z10) {
            this.f66884a.Q(z10);
            this.f66884a.X((eu.a) null, z10);
        }

        public void c(String str) {
            Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
            Function1 n11 = this.f66884a.f66865j;
            if (n11 != null) {
                n11.invoke(str);
            }
        }

        public void d(eu.a aVar, long j11) {
            String str;
            if (aVar != null) {
                this.f66884a.Y(aVar);
            }
            if (aVar != null) {
                str = aVar.a();
            } else {
                str = null;
            }
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != 0) {
                    if (hashCode != 50770) {
                        if (hashCode == 51560 && str.equals("2nd")) {
                            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView) this.f66884a.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_DEFAULT);
                            if (simpleSubtitleView != null) {
                                simpleSubtitleView.subtitleDelay(j11);
                                return;
                            }
                            return;
                        }
                    } else if (str.equals("1st")) {
                        SimpleSubtitleView simpleSubtitleView2 = (SimpleSubtitleView) this.f66884a.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP);
                        if (simpleSubtitleView2 != null) {
                            simpleSubtitleView2.subtitleDelay(j11);
                            return;
                        }
                        return;
                    }
                } else if (str.equals("")) {
                    SimpleSubtitleView simpleSubtitleView3 = (SimpleSubtitleView) this.f66884a.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP);
                    if (simpleSubtitleView3 != null) {
                        simpleSubtitleView3.subtitleDelay(j11);
                        return;
                    }
                    return;
                }
            }
            a aVar2 = a.f66886a;
            String simpleName = this.f66884a.getClass().getSimpleName();
            aVar2.a(simpleName + " --> onSubtitleDelay() --> 异常");
        }

        public SimpleSubtitleView e() {
            return (SimpleSubtitleView) this.f66884a.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP);
        }

        public void f(boolean z10) {
            this.f66884a.G = z10;
            this.f66884a.V(z10);
        }

        public boolean g() {
            return this.f66884a.G;
        }

        public ViewGroup getSubtitleViewGroup() {
            return this.f66884a.f66876u;
        }

        public void h(DubsInfo dubsInfo) {
            Intrinsics.h(dubsInfo, "info");
            this.f66884a.f66863h.invoke(dubsInfo);
        }

        public f i() {
            return this.f66884a.f66872q;
        }

        public List j() {
            return this.f66884a.f66867l;
        }

        public void k(eu.a aVar, eu.a aVar2, boolean z10, eu.a aVar3) {
            String str;
            String str2;
            String str3;
            String str4;
            int i11;
            String str5;
            SubtitleDownloadTable b11;
            SubtitleDownloadTable b12;
            SubtitleDownloadTable b13;
            SubtitleDownloadTable b14;
            String lan;
            SubtitleDownloadTable b15;
            SubtitleDownloadTable b16;
            SubtitleDownloadTable b17;
            SubtitleDownloadTable b18;
            this.f66884a.G = z10;
            a aVar4 = a.f66886a;
            String simpleName = this.f66884a.getClass().getSimpleName();
            String str6 = null;
            if (aVar == null || (b18 = aVar.b()) == null) {
                str = null;
            } else {
                str = b18.getName();
            }
            if (aVar2 == null || (b17 = aVar2.b()) == null) {
                str2 = null;
            } else {
                str2 = b17.getName();
            }
            if (aVar3 == null || (b16 = aVar3.b()) == null) {
                str3 = null;
            } else {
                str3 = b16.getName();
            }
            aVar4.a(simpleName + " --> onSubtitleSelect() --> isOpenBilingual = " + z10 + " --> top = " + str + " --> bottom = " + str2 + " --> selected = " + str3);
            Function3 r11 = this.f66884a.f66862g;
            String str7 = "";
            if (aVar == null || (b15 = aVar.b()) == null || (str4 = b15.getLanName()) == null) {
                str4 = str7;
            }
            if (!(aVar == null || (b14 = aVar.b()) == null || (lan = b14.getLan()) == null)) {
                str7 = lan;
            }
            if (aVar == null || (b13 = aVar.b()) == null) {
                i11 = 1;
            } else {
                i11 = b13.getType();
            }
            r11.invoke(str4, str7, Integer.valueOf(i11));
            Function2 s11 = this.f66884a.f66866k;
            if (aVar == null || (b12 = aVar.b()) == null) {
                str5 = null;
            } else {
                str5 = b12.getLan();
            }
            if (!(aVar2 == null || (b11 = aVar2.b()) == null)) {
                str6 = b11.getLan();
            }
            s11.invoke(str5, str6);
            VideoSubtitleControl videoSubtitleControl = this.f66884a;
            videoSubtitleControl.f0(aVar, (SimpleSubtitleView) videoSubtitleControl.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP), true);
            VideoSubtitleControl videoSubtitleControl2 = this.f66884a;
            videoSubtitleControl2.f0(aVar2, (SimpleSubtitleView) videoSubtitleControl2.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_DEFAULT), false);
            this.f66884a.F.clear();
            if (aVar != null) {
                this.f66884a.F.add(aVar);
            }
            if (aVar2 != null) {
                this.f66884a.F.add(aVar2);
            }
            this.f66884a.W(aVar3);
        }

        public boolean l() {
            int i11 = com.transsion.baselib.report.launch.b.f1681a.b().getInt("subtitle_options_position", 10);
            f l11 = this.f66884a.f66872q;
            if (l11 != null) {
                l11.j(this.f66884a.f66873r, this.f66884a.f66876u, i11);
            }
            return !Intrinsics.c(this.f66884a.H, BucketVersioningConfiguration.OFF);
        }
    }

    public VideoSubtitleControl(FragmentActivity fragmentActivity, String str, float f11, List list, Function1 function1, Function2 function2, Function3 function3, Function1 function12, Function1 function13, Function1 function14, Function2 function22) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(list, "dubs");
        Intrinsics.h(function1, "loadingCallback");
        Intrinsics.h(function2, "controlCallback");
        Intrinsics.h(function3, "subtitleSelected");
        Intrinsics.h(function12, "audioSelected");
        Intrinsics.h(function13, "setSublistData");
        Intrinsics.h(function22, "subtitleSelectedBilingual");
        this.f66856a = fragmentActivity;
        this.f66857b = str;
        this.f66858c = f11;
        this.f66859d = list;
        this.f66860e = function1;
        this.f66861f = function2;
        this.f66862g = function3;
        this.f66863h = function12;
        this.f66864i = function13;
        this.f66865j = function14;
        this.f66866k = function22;
        this.f66867l = new ArrayList();
        this.f66873r = LocalVideoUiType.MIDDLE;
        this.f66874s = o0.a(y0.c());
        this.f66875t = new LinkedHashMap();
        this.f66877v = new LinkedHashMap();
        this.f66878w = new LinkedHashMap();
        this.f66880y = new LinkedHashMap();
        this.f66881z = new LinkedHashMap();
        this.A = LazyKt.b(new b());
        this.B = new LinkedHashMap();
        b bVar = new b(this);
        this.C = bVar;
        VideoSubtitleControl$downloadListener$1 videoSubtitleControl$downloadListener$1 = new VideoSubtitleControl$downloadListener$1(this);
        this.D = videoSubtitleControl$downloadListener$1;
        this.f66872q = new f(fragmentActivity);
        a aVar = a.f66886a;
        String simpleName = VideoSubtitleControl.class.getSimpleName();
        aVar.a(simpleName + " --> init{} --> VideoSubtitleControl --> 创建了");
        h.a aVar2 = h.f2110a;
        aVar2.b().b(videoSubtitleControl$downloadListener$1);
        aVar2.b().d(bVar);
        this.F = new LinkedHashSet();
        this.H = "";
        this.I = new c(this);
    }

    /* access modifiers changed from: private */
    public final VideoDetailPlayDao H() {
        return (VideoDetailPlayDao) this.A.getValue();
    }

    private final void I() {
        for (Map.Entry entry : this.f66875t.entrySet()) {
            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView) entry.getValue();
            if (simpleSubtitleView != null) {
                simpleSubtitleView.turnOff(true);
            }
            SimpleSubtitleView simpleSubtitleView2 = (SimpleSubtitleView) entry.getValue();
            if (simpleSubtitleView2 != null) {
                simpleSubtitleView2.setVisibility(8);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:65:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0226  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x023a  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x027b  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x028f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void J() {
        /*
            r12 = this;
            java.util.Locale r0 = com.transsion.subtitle.helper.e.a()
            com.transsion.subtitle.a r1 = com.transsion.subtitle.a.f66886a
            java.lang.Class<com.transsion.subtitle.VideoSubtitleControl> r2 = com.transsion.subtitle.VideoSubtitleControl.class
            java.lang.String r3 = r2.getSimpleName()
            java.lang.String r4 = r0.getLanguage()
            java.lang.String r5 = r0.getCountry()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r3)
            java.lang.String r3 = " --> initDefaultSubtitle() --> cur language = "
            r6.append(r3)
            r6.append(r4)
            java.lang.String r3 = " -- country = "
            r6.append(r3)
            r6.append(r5)
            java.lang.String r3 = r6.toString()
            r1.a(r3)
            com.transsion.baselib.report.launch.b r3 = com.transsion.baselib.report.launch.b.f1681a
            com.tencent.mmkv.MMKV r3 = r3.b()
            java.lang.String r4 = "k_subtitle_language"
            java.lang.String r5 = ""
            java.lang.String r3 = r3.getString(r4, r5)
            com.transsion.baselib.db.download.DownloadBean r4 = r12.f66871p
            r6 = 0
            if (r4 == 0) goto L_0x004b
            java.lang.String r4 = r4.getSubtitleSelectId()
            goto L_0x004c
        L_0x004b:
            r4 = r6
        L_0x004c:
            java.lang.String r7 = r2.getSimpleName()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            java.lang.String r7 = " --> initDefaultSubtitle() --> savedDiffId = "
            r8.append(r7)
            r8.append(r4)
            java.lang.String r7 = " -- savedLan = "
            r8.append(r7)
            r8.append(r3)
            java.lang.String r7 = r8.toString()
            r1.a(r7)
            java.util.List r1 = r12.f66867l
            java.util.Iterator r1 = r1.iterator()
            r8 = r5
            r7 = r6
        L_0x0077:
            boolean r9 = r1.hasNext()
            if (r9 == 0) goto L_0x014c
            java.lang.Object r9 = r1.next()
            eu.a r9 = (eu.a) r9
            boolean r10 = r9.d()
            if (r10 != 0) goto L_0x008a
            goto L_0x0077
        L_0x008a:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r10 = r9.b()
            java.lang.String r10 = r10.getLan()
            java.lang.String r11 = "en"
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r11)
            if (r10 == 0) goto L_0x009b
            r6 = r9
        L_0x009b:
            if (r4 == 0) goto L_0x00a3
            int r10 = r4.length()
            if (r10 != 0) goto L_0x00dc
        L_0x00a3:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r10 = r9.b()
            java.lang.String r10 = r10.getLanAbbr()
            java.lang.String r11 = r0.getLanguage()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r11)
            if (r10 == 0) goto L_0x00dc
            com.transsion.subtitle_download.db.SubtitleDownloadTable r7 = r9.b()
            java.lang.String r8 = r7.getId()
            com.transsion.subtitle.a r7 = com.transsion.subtitle.a.f66886a
            java.lang.String r10 = r2.getSimpleName()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = " --> initDefaultSubtitle() --> 没有自己选择的默认语言，使用手机语言 -- phone set def language = "
            r11.append(r10)
            r11.append(r8)
            java.lang.String r10 = r11.toString()
            r7.a(r10)
        L_0x00da:
            r7 = r9
            goto L_0x0077
        L_0x00dc:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r10 = r9.b()
            java.lang.String r10 = r10.getId()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r4)
            if (r10 == 0) goto L_0x0110
            com.transsion.subtitle_download.db.SubtitleDownloadTable r7 = r9.b()
            java.lang.String r8 = r7.getId()
            com.transsion.subtitle.a r7 = com.transsion.subtitle.a.f66886a
            java.lang.String r10 = r2.getSimpleName()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = " --> initDefaultSubtitle() --> 使用之前选择的字幕 saved flag = "
            r11.append(r10)
            r11.append(r8)
            java.lang.String r10 = r11.toString()
            r7.a(r10)
            goto L_0x00da
        L_0x0110:
            if (r4 == 0) goto L_0x0118
            int r10 = r4.length()
            if (r10 != 0) goto L_0x0077
        L_0x0118:
            com.transsion.subtitle_download.db.SubtitleDownloadTable r10 = r9.b()
            java.lang.String r10 = r10.getLanName()
            boolean r10 = kotlin.jvm.internal.Intrinsics.c(r10, r3)
            if (r10 == 0) goto L_0x0077
            com.transsion.subtitle_download.db.SubtitleDownloadTable r7 = r9.b()
            java.lang.String r8 = r7.getId()
            com.transsion.subtitle.a r7 = com.transsion.subtitle.a.f66886a
            java.lang.String r10 = r2.getSimpleName()
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r10)
            java.lang.String r10 = " --> initDefaultSubtitle() --> 使用之前选择的语言 local set savedLan = "
            r11.append(r10)
            r11.append(r3)
            java.lang.String r10 = r11.toString()
            r7.a(r10)
            goto L_0x00da
        L_0x014c:
            int r0 = r8.length()
            if (r0 != 0) goto L_0x01ce
            if (r6 == 0) goto L_0x0180
            boolean r0 = r6.d()
            if (r0 == 0) goto L_0x0180
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r6.b()
            java.lang.String r8 = r0.getId()
            com.transsion.subtitle.a r0 = com.transsion.subtitle.a.f66886a
            java.lang.String r1 = r2.getSimpleName()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> initDefaultSubtitle() --> 没有设置默认语言 --> english set def language = "
            r2.append(r1)
            r2.append(r8)
            java.lang.String r1 = r2.toString()
            r0.a(r1)
            goto L_0x01cf
        L_0x0180:
            java.util.List r0 = r12.f66867l
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x01ce
            java.util.List r0 = r12.f66867l
            java.util.Iterator r0 = r0.iterator()
        L_0x0190:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x01ac
            java.lang.Object r1 = r0.next()
            eu.a r1 = (eu.a) r1
            boolean r3 = r1.d()
            if (r3 == 0) goto L_0x0190
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r1.b()
            java.lang.String r8 = r0.getId()
            r6 = r1
            goto L_0x01ad
        L_0x01ac:
            r6 = r7
        L_0x01ad:
            int r0 = r8.length()
            if (r0 != 0) goto L_0x01cf
            com.transsion.subtitle.a r0 = com.transsion.subtitle.a.f66886a
            java.lang.String r1 = r2.getSimpleName()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r1 = " --> initDefaultSubtitle() --> 可能外部只读取到了数据库前面没下载的字幕 --> 没有对应的语言，不设置，需要用户手动设置或当前下载后自动设置上"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.a(r1)
            return
        L_0x01ce:
            r6 = r7
        L_0x01cf:
            r12.H = r8
            kotlin.jvm.functions.Function3 r0 = r12.f66862g
            if (r6 == 0) goto L_0x01e1
            com.transsion.subtitle_download.db.SubtitleDownloadTable r1 = r6.b()
            if (r1 == 0) goto L_0x01e1
            java.lang.String r1 = r1.getLanName()
            if (r1 != 0) goto L_0x01e2
        L_0x01e1:
            r1 = r5
        L_0x01e2:
            if (r6 == 0) goto L_0x01f2
            com.transsion.subtitle_download.db.SubtitleDownloadTable r2 = r6.b()
            if (r2 == 0) goto L_0x01f2
            java.lang.String r2 = r2.getLan()
            if (r2 != 0) goto L_0x01f1
            goto L_0x01f2
        L_0x01f1:
            r5 = r2
        L_0x01f2:
            r2 = 1
            if (r6 == 0) goto L_0x0200
            com.transsion.subtitle_download.db.SubtitleDownloadTable r3 = r6.b()
            if (r3 == 0) goto L_0x0200
            int r3 = r3.getType()
            goto L_0x0201
        L_0x0200:
            r3 = r2
        L_0x0201:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.invoke(r1, r5, r3)
            if (r6 == 0) goto L_0x0238
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r6.b()
            if (r0 == 0) goto L_0x0238
            java.lang.String r0 = r0.getPath()
            if (r0 == 0) goto L_0x0238
            java.util.Map r1 = r12.f66875t
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x0220:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0238
            java.lang.Object r3 = r1.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r3 = r3.getValue()
            com.avery.subtitle.widget.SimpleSubtitleView r3 = (com.avery.subtitle.widget.SimpleSubtitleView) r3
            if (r3 == 0) goto L_0x0220
            r3.setDefaultSubtitle(r0)
            goto L_0x0220
        L_0x0238:
            if (r6 == 0) goto L_0x023d
            r6.l(r2)
        L_0x023d:
            if (r6 == 0) goto L_0x028d
            com.transsion.subtitle_download.db.SubtitleDownloadTable r0 = r6.b()
            if (r0 == 0) goto L_0x028d
            java.lang.Long r0 = r0.getDelay()
            if (r0 == 0) goto L_0x028d
            long r0 = r0.longValue()
            lg.a$a r3 = lg.a.f27369a
            com.transsion.baselib.report.a r4 = com.transsion.baselib.report.a.f52567a
            java.lang.String r4 = r4.a()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r7 = "default delayDuration = "
            r5.append(r7)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r3.c(r4, r5, r2)
            java.util.Map r3 = r12.f66875t
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x0275:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x028d
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            com.avery.subtitle.widget.SimpleSubtitleView r4 = (com.avery.subtitle.widget.SimpleSubtitleView) r4
            if (r4 == 0) goto L_0x0275
            r4.subtitleDelay(r0)
            goto L_0x0275
        L_0x028d:
            if (r6 == 0) goto L_0x0294
            java.util.Set r0 = r12.F
            r0.add(r6)
        L_0x0294:
            java.util.Map r0 = r12.f66875t
            java.lang.String r1 = "top"
            java.lang.Object r0 = r0.get(r1)
            com.avery.subtitle.widget.SimpleSubtitleView r0 = (com.avery.subtitle.widget.SimpleSubtitleView) r0
            r12.f0(r6, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.VideoSubtitleControl.J():void");
    }

    private final void K(SimpleSubtitleView simpleSubtitleView) {
        if (simpleSubtitleView != null) {
            simpleSubtitleView.initSubtitle(new a(this), false);
            return;
        }
        a aVar = a.f66886a;
        String simpleName = VideoSubtitleControl.class.getSimpleName();
        aVar.a(simpleName + " --> vdSubtitle --> initSubtitle() --> null");
    }

    private final boolean M() {
        int i11 = 0;
        for (eu.a b11 : this.f66867l) {
            if (!b11.b().isInner()) {
                i11++;
            }
        }
        if (i11 > 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public final void Q(boolean z10) {
        a aVar = a.f66886a;
        String simpleName = VideoSubtitleControl.class.getSimpleName();
        aVar.a(simpleName + " --> onSubtitleSwitchClick() --> turnOn = " + z10 + " --> 字幕开关状态变化");
        String str = "";
        if (z10) {
            this.H = str;
            n0();
        } else {
            this.H = BucketVersioningConfiguration.OFF;
            I();
        }
        if (!z10) {
            this.f66862g.invoke(BucketVersioningConfiguration.OFF, BucketVersioningConfiguration.OFF, 0);
        } else if (!this.F.isEmpty()) {
            eu.a aVar2 = (eu.a) CollectionsKt.h0(this.F);
            Function3 function3 = this.f66862g;
            String lanName = aVar2.b().getLanName();
            if (lanName == null) {
                lanName = str;
            }
            String lan = aVar2.b().getLan();
            if (lan != null) {
                str = lan;
            }
            function3.invoke(lanName, str, Integer.valueOf(aVar2.b().getType()));
        }
        if (z10 && M()) {
            o0();
        }
    }

    /* access modifiers changed from: private */
    public final void V(boolean z10) {
        String str = this.f66857b;
        if (str != null && str.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("bilingual", String.valueOf(z10));
            i.f61672a.p(this.f66857b, linkedHashMap);
        }
    }

    /* access modifiers changed from: private */
    public final void W(eu.a aVar) {
        String str;
        String str2;
        String str3 = this.f66857b;
        if (str3 != null && str3.length() != 0 && aVar != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            DownloadBean downloadBean = this.f66871p;
            String str4 = "";
            if (downloadBean == null || (str = downloadBean.getSubjectId()) == null) {
                str = str4;
            }
            linkedHashMap.put("subject_id", str);
            DownloadBean downloadBean2 = this.f66871p;
            if (downloadBean2 == null || (str2 = downloadBean2.getResourceId()) == null) {
                str2 = str4;
            }
            linkedHashMap.put("resource_id", str2);
            if (aVar.b().getEp() > 0) {
                linkedHashMap.put("ep", String.valueOf(aVar.b().getEp()));
            }
            if (aVar.b().getSe() > 0) {
                linkedHashMap.put("se", String.valueOf(aVar.b().getSe()));
            }
            String lan = aVar.b().getLan();
            if (lan == null) {
                lan = str4;
            }
            linkedHashMap.put("lan", lan);
            String lanName = aVar.b().getLanName();
            if (lanName != null) {
                str4 = lanName;
            }
            linkedHashMap.put("lan_name", str4);
            linkedHashMap.put("id", aVar.b().getId());
            linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(aVar.b().getType()));
            linkedHashMap.put("switch_type", "subtitle_select");
            i.f61672a.s(this.f66857b, "subtitle_switch", linkedHashMap);
        }
    }

    /* access modifiers changed from: private */
    public final void X(eu.a aVar, boolean z10) {
        String str;
        String str2;
        int i11;
        String str3;
        String str4;
        String str5;
        SubtitleDownloadTable b11;
        SubtitleDownloadTable b12;
        String id2;
        SubtitleDownloadTable b13;
        SubtitleDownloadTable b14;
        Integer num;
        SubtitleDownloadTable b15;
        SubtitleDownloadTable b16;
        Integer num2;
        SubtitleDownloadTable b17;
        SubtitleDownloadTable b18;
        String str6 = this.f66857b;
        if (str6 != null && str6.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            DownloadBean downloadBean = this.f66871p;
            String str7 = "";
            if (downloadBean == null || (str = downloadBean.getSubjectId()) == null) {
                str = str7;
            }
            linkedHashMap.put("subject_id", str);
            DownloadBean downloadBean2 = this.f66871p;
            if (downloadBean2 == null || (str2 = downloadBean2.getResourceId()) == null) {
                str2 = str7;
            }
            linkedHashMap.put("resource_id", str2);
            int i12 = 0;
            if (aVar == null || (b18 = aVar.b()) == null) {
                i11 = 0;
            } else {
                i11 = b18.getEp();
            }
            Integer num3 = null;
            if (i11 > 0) {
                if (aVar == null || (b17 = aVar.b()) == null) {
                    num2 = null;
                } else {
                    num2 = Integer.valueOf(b17.getEp());
                }
                linkedHashMap.put("ep", String.valueOf(num2));
            }
            if (!(aVar == null || (b16 = aVar.b()) == null)) {
                i12 = b16.getSe();
            }
            if (i12 > 0) {
                if (aVar == null || (b15 = aVar.b()) == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(b15.getSe());
                }
                linkedHashMap.put("se", String.valueOf(num));
            }
            if (aVar == null || (b14 = aVar.b()) == null || (str3 = b14.getLan()) == null) {
                str3 = str7;
            }
            linkedHashMap.put("lan", str3);
            if (aVar == null || (b13 = aVar.b()) == null || (str4 = b13.getLanName()) == null) {
                str4 = str7;
            }
            linkedHashMap.put("lan_name", str4);
            if (!(aVar == null || (b12 = aVar.b()) == null || (id2 = b12.getId()) == null)) {
                str7 = id2;
            }
            linkedHashMap.put("id", str7);
            if (!(aVar == null || (b11 = aVar.b()) == null)) {
                num3 = Integer.valueOf(b11.getType());
            }
            linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(num3));
            if (z10) {
                str5 = "1";
            } else {
                str5 = "0";
            }
            linkedHashMap.put("result", str5);
            i.f61672a.s(this.f66857b, "subtitle_switch", linkedHashMap);
        }
    }

    /* access modifiers changed from: private */
    public final void Y(eu.a aVar) {
        String str;
        String str2;
        String str3;
        if (!this.B.containsKey(aVar.b().getId()) && (str = this.f66857b) != null && str.length() != 0) {
            String str4 = "";
            this.B.put(aVar.b().getId(), str4);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            DownloadBean downloadBean = this.f66871p;
            if (downloadBean == null || (str2 = downloadBean.getSubjectId()) == null) {
                str2 = str4;
            }
            linkedHashMap.put("subject_id", str2);
            DownloadBean downloadBean2 = this.f66871p;
            if (downloadBean2 == null || (str3 = downloadBean2.getResourceId()) == null) {
                str3 = str4;
            }
            linkedHashMap.put("resource_id", str3);
            if (aVar.b().getEp() > 0) {
                linkedHashMap.put("ep", String.valueOf(aVar.b().getEp()));
            }
            if (aVar.b().getSe() > 0) {
                linkedHashMap.put("se", String.valueOf(aVar.b().getSe()));
            }
            String lan = aVar.b().getLan();
            if (lan == null) {
                lan = str4;
            }
            linkedHashMap.put("lan", lan);
            String lanName = aVar.b().getLanName();
            if (lanName != null) {
                str4 = lanName;
            }
            linkedHashMap.put("lan_name", str4);
            linkedHashMap.put("id", aVar.b().getId());
            linkedHashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(aVar.b().getType()));
            i.f61672a.s(this.f66857b, "subtitle_sync", linkedHashMap);
        }
    }

    /* access modifiers changed from: private */
    public final void a0(eu.a aVar) {
        String str;
        String str2;
        String str3;
        SubtitleDownloadTable b11;
        String str4;
        SubtitleDownloadTable b12;
        SubtitleDownloadTable b13;
        SubtitleDownloadTable b14;
        if (!(aVar == null || (b14 = aVar.b()) == null || !b14.isInner())) {
            com.transsion.baselib.report.launch.b.f1681a.b().putString("k_subtitle_language", aVar.b().getLanName());
        }
        a aVar2 = a.f66886a;
        String simpleName = VideoSubtitleControl.class.getSimpleName();
        DownloadBean downloadBean = this.f66871p;
        if (downloadBean != null) {
            str = downloadBean.getSubjectId();
        } else {
            str = null;
        }
        if (aVar == null || (b13 = aVar.b()) == null) {
            str2 = null;
        } else {
            str2 = b13.getId();
        }
        aVar2.a(simpleName + " --> saveSelectedFlag() --> saveSelectId = " + str + " -- id = " + str2);
        DownloadBean downloadBean2 = this.f66871p;
        if (downloadBean2 != null) {
            if (aVar == null || (b12 = aVar.b()) == null) {
                str4 = null;
            } else {
                str4 = b12.getId();
            }
            downloadBean2.setSubtitleSelectId(str4);
        }
        Function1 function1 = this.f66879x;
        if (function1 != null) {
            if (aVar == null || (b11 = aVar.b()) == null) {
                str3 = null;
            } else {
                str3 = b11.getId();
            }
            function1.invoke(str3);
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new VideoSubtitleControl$saveSelectedFlag$1(this, aVar, (Continuation<? super VideoSubtitleControl$saveSelectedFlag$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void c0(VideoSubtitleControl videoSubtitleControl, View view) {
        for (Map.Entry value : videoSubtitleControl.f66881z.entrySet()) {
            Intrinsics.e(view);
            ((Function1) value.getValue()).invoke(view);
        }
        videoSubtitleControl.o0();
    }

    /* access modifiers changed from: private */
    public final void f0(eu.a aVar, SimpleSubtitleView simpleSubtitleView, boolean z10) {
        String str;
        String str2;
        SubtitleDownloadTable b11;
        String str3 = "";
        if (aVar == null || (b11 = aVar.b()) == null || (str = b11.getId()) == null) {
            str = str3;
        }
        this.H = str;
        int i11 = 0;
        Class<VideoSubtitleControl> cls = VideoSubtitleControl.class;
        if (aVar == null) {
            if (simpleSubtitleView != null) {
                simpleSubtitleView.turnOff(true);
                simpleSubtitleView.setVisibility(8);
            }
            a aVar2 = a.f66886a;
            String simpleName = cls.getSimpleName();
            if (z10) {
                str2 = "topBean";
            } else {
                str2 = "bottomBean";
            }
            if (simpleSubtitleView != null) {
                i11 = simpleSubtitleView.hashCode();
            }
            aVar2.a(simpleName + " --> setSubtitle() --> " + str2 + " == null --> isTop = " + z10 + " --> view.hashCode = " + i11);
        } else if (simpleSubtitleView != null) {
            simpleSubtitleView.setVisibility(0);
            String path = aVar.b().getPath();
            if (path == null) {
                path = str3;
            }
            simpleSubtitleView.setSubtitlePath(path, e.b(aVar));
            String path2 = aVar.b().getPath();
            if (path2 != null) {
                str3 = path2;
            }
            simpleSubtitleView.selectSubtitle(str3, e.b(aVar), new e(this, simpleSubtitleView, aVar, z10, simpleSubtitleView));
            Function1 function1 = this.f66879x;
            if (function1 != null) {
                function1.invoke(aVar.b().getId());
            }
        } else {
            a aVar3 = a.f66886a;
            String simpleName2 = cls.getSimpleName();
            aVar3.b(simpleName2 + " --> setSubtitle() --> subtitleView ==null --> isTop = " + z10);
        }
    }

    /* access modifiers changed from: private */
    public static final void g0(VideoSubtitleControl videoSubtitleControl, SimpleSubtitleView simpleSubtitleView, eu.a aVar, boolean z10, SimpleSubtitleView simpleSubtitleView2, boolean z11) {
        videoSubtitleControl.f66860e.invoke(Boolean.FALSE);
        simpleSubtitleView.turnOff(false);
        simpleSubtitleView.refreshImmediately();
        h.f2110a.b().g(aVar);
        Long delay = aVar.b().getDelay();
        if (delay != null) {
            simpleSubtitleView.subtitleDelay(delay.longValue());
        }
        a aVar2 = a.f66886a;
        String simpleName = VideoSubtitleControl.class.getSimpleName();
        String name = aVar.b().getName();
        int hashCode = simpleSubtitleView2.hashCode();
        String path = aVar.b().getPath();
        aVar2.a(simpleName + " --> setSubtitle() --> refreshImmediately() --> 展示字幕 --> bean.dbBean.name = " + name + " --> isTop = " + z10 + "  --> view.hashCode = " + hashCode + " -- path = " + path);
    }

    public static /* synthetic */ void m0(VideoSubtitleControl videoSubtitleControl, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        videoSubtitleControl.l0(z10, z11);
    }

    private final void n0() {
        int i11 = 0;
        for (Object next : this.F) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.u();
            }
            eu.a aVar = (eu.a) next;
            if (i11 == 0) {
                f0(aVar, (SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP), true);
            } else if (i11 == 1) {
                f0(aVar, (SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_DEFAULT), false);
            }
            i11 = i12;
        }
    }

    private final void o0() {
        boolean z10;
        int i11;
        if (this.f66867l.isEmpty()) {
            l0(false, true);
            return;
        }
        FragmentActivity fragmentActivity = this.f66856a;
        SubtitleMainDialog2.a aVar = SubtitleMainDialog2.f66892x;
        if (this.f66873r == LocalVideoUiType.LAND) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean c11 = Intrinsics.c(this.H, BucketVersioningConfiguration.OFF);
        List list = this.f66867l;
        List list2 = this.f66859d;
        DownloadBean downloadBean = this.f66871p;
        LocalVideoUiType localVideoUiType = this.f66873r;
        f fVar = this.f66872q;
        if (fVar != null) {
            i11 = fVar.h(localVideoUiType);
        } else {
            i11 = y.c();
        }
        SubtitleMainDialog2 b11 = aVar.b(z10, c11, list, list2, downloadBean, localVideoUiType, Integer.valueOf(i11), this.f66857b);
        b11.F0(this.I);
        b11.J0(new d(this));
        b11.k0(fragmentActivity, "fragment_subtitle_main_dialog");
    }

    /* access modifiers changed from: private */
    public static final Unit p0(VideoSubtitleControl videoSubtitleControl, eu.a aVar) {
        Intrinsics.h(aVar, "bean");
        videoSubtitleControl.q0(aVar);
        return Unit.f74408a;
    }

    private final void q0(eu.a aVar) {
        String string;
        a aVar2 = a.f66886a;
        Class<VideoSubtitleControl> cls = VideoSubtitleControl.class;
        String simpleName = cls.getSimpleName();
        boolean z10 = this.G;
        aVar2.a(simpleName + " --> subtitleSelectFromSearch() --> 搜索字幕选中 --> 直接设置使用 --> isOpenBilingual = " + z10);
        String str = "";
        if (this.G) {
            for (eu.a aVar3 : this.f66867l) {
                if (aVar3.f() && TextUtils.equals(aVar3.a(), "1st")) {
                    aVar3.l(false);
                    aVar3.g(str);
                    a aVar4 = a.f66886a;
                    String simpleName2 = cls.getSimpleName();
                    aVar4.a(simpleName2 + " --> subtitleSelectFromSearch() --> 这里默认替换 1st --> it.isSelect = false");
                }
            }
            for (eu.a aVar5 : this.f66867l) {
                if (Intrinsics.c(aVar5.b().getId(), aVar.b().getId())) {
                    aVar5.l(true);
                    aVar5.g("1st");
                    a aVar6 = a.f66886a;
                    String simpleName3 = cls.getSimpleName();
                    aVar6.a(simpleName3 + " --> subtitleSelectFromSearch() --> 这里默认替换 1st --> it.isSelect = true");
                }
            }
        } else {
            for (eu.a aVar7 : this.f66867l) {
                if (aVar7.f()) {
                    aVar7.l(false);
                }
            }
            a aVar8 = a.f66886a;
            String simpleName4 = cls.getSimpleName();
            aVar8.a(simpleName4 + " --> subtitleSelectFromSearch() --> 能从搜索选中回调，一定在字幕列表里面了");
            for (eu.a aVar9 : this.f66867l) {
                if (Intrinsics.c(aVar.b().getId(), aVar9.b().getId())) {
                    aVar9.l(true);
                }
            }
            a aVar10 = a.f66886a;
            String simpleName5 = cls.getSimpleName();
            aVar10.a(simpleName5 + " --> subtitleSelectFromSearch() --> 找到ID相同的哪个设置 选中");
        }
        f0(aVar, (SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP), true);
        a aVar11 = a.f66886a;
        String simpleName6 = cls.getSimpleName();
        String id2 = aVar.b().getId();
        aVar11.a(simpleName6 + " --> subtitleSelectFromSearch() --> 设置字幕 --> bean.id = " + id2);
        Function1 function1 = this.f66865j;
        if (function1 != null) {
            Application a11 = Utils.a();
            if (!(a11 == null || (string = a11.getString(R$string.subtitle_switch_toast)) == null)) {
                str = string;
            }
            function1.invoke(str);
        }
    }

    /* access modifiers changed from: private */
    public static final VideoDetailPlayDao u0() {
        AppDatabase.g1 g1Var = AppDatabase.f1616p;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return g1Var.b(a11).D1();
    }

    public final void F(LocalVideoUiType localVideoUiType, Function2 function2, Function1 function1) {
        Intrinsics.h(localVideoUiType, "uitType");
        Intrinsics.h(function2, "switchCallback");
        Intrinsics.h(function1, "settingCallback");
        this.f66880y.put(localVideoUiType, function2);
        this.f66881z.put(localVideoUiType, function1);
    }

    public final Map G() {
        return new LinkedHashMap();
    }

    public final boolean L() {
        return this.f66870o;
    }

    public final void N() {
        a aVar = a.f66886a;
        String simpleName = VideoSubtitleControl.class.getSimpleName();
        aVar.a(simpleName + " --> onDestroy()");
        for (Map.Entry entry : this.f66875t.entrySet()) {
            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView) entry.getValue();
            if (simpleSubtitleView != null) {
                simpleSubtitleView.stop();
            }
            SimpleSubtitleView simpleSubtitleView2 = (SimpleSubtitleView) entry.getValue();
            if (simpleSubtitleView2 != null) {
                simpleSubtitleView2.destroy();
            }
        }
        if (this.f66868m) {
            try {
                Result.Companion companion = Result.Companion;
                for (Map.Entry value : this.f66877v.entrySet()) {
                    for (Map.Entry value2 : ((Map) value.getValue()).entrySet()) {
                        SimpleSubtitleView simpleSubtitleView3 = (SimpleSubtitleView) value2.getValue();
                        if (simpleSubtitleView3 != null) {
                            simpleSubtitleView3.destroy();
                        }
                    }
                }
                Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
        this.f66875t.clear();
        this.f66880y.clear();
        this.f66881z.clear();
        h.a aVar2 = h.f2110a;
        aVar2.b().c(this.D);
        aVar2.b().f(this.C);
        aVar2.b().reset();
    }

    public final void O(eu.a aVar) {
        Intrinsics.h(aVar, "bean");
        a aVar2 = a.f66886a;
        Class<VideoSubtitleControl> cls = VideoSubtitleControl.class;
        String simpleName = cls.getSimpleName();
        String lan = aVar.b().getLan();
        String lanName = aVar.b().getLanName();
        boolean d11 = aVar.d();
        aVar2.a(simpleName + " --> onDetailPageSubtitleSelect--> " + lan + ", " + lanName + ", " + d11);
        String str = null;
        if (aVar.d()) {
            this.I.k(aVar, (eu.a) null, false, aVar);
        } else if (!m.f34545a.e()) {
            com.tn.lib.widget.toast.core.h.f33286a.k(R$string.base_network_fail);
        } else {
            aVar.b().setStatus(2);
            aVar.b().setSetImmediately(true);
            String simpleName2 = cls.getSimpleName();
            DownloadBean downloadBean = this.f66871p;
            if (downloadBean != null) {
                str = downloadBean.getTotalTitleName();
            }
            int type = aVar.b().getType();
            String subtitleName = aVar.b().getSubtitleName();
            String resourceId = aVar.b().getResourceId();
            aVar2.a(simpleName2 + " --> DetailPage downloadSubtitle() --> 内置字幕列表，下载字幕，name = " + str + ", subtype = " + type + ",\"  download subtitleName = " + subtitleName + ", subResourceId = " + resourceId + "~");
            h.f2110a.b().h(aVar);
        }
    }

    public final void P(LocalVideoUiType localVideoUiType) {
        SimpleSubtitleView simpleSubtitleView;
        Intrinsics.h(localVideoUiType, NativeComponentConstants.KEY_COMPONENT_TYPE);
        this.f66873r = localVideoUiType;
        Class<VideoSubtitleControl> cls = VideoSubtitleControl.class;
        if (this.f66868m) {
            Map map = (Map) this.f66877v.get(localVideoUiType);
            if (map == null) {
                map = new LinkedHashMap();
            }
            this.f66875t = map;
            this.f66876u = (ViewGroup) this.f66878w.get(this.f66873r);
            a.f66886a.a(cls.getSimpleName() + " --> onLocalUiChanged() --> currentUiType = " + this.f66873r + " --> subtitleSelectList.size = " + this.F.size());
            for (eu.a aVar : this.F) {
                boolean z10 = true;
                if (this.G) {
                    String a11 = aVar.a();
                    int hashCode = a11.hashCode();
                    if (hashCode != 0) {
                        if (hashCode != 50770) {
                            if (hashCode == 51560 && a11.equals("2nd")) {
                                simpleSubtitleView = (SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_DEFAULT);
                            }
                        } else if (a11.equals("1st")) {
                            simpleSubtitleView = (SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP);
                            f0(aVar, simpleSubtitleView, z10);
                        }
                        simpleSubtitleView = null;
                    } else {
                        if (a11.equals("")) {
                            simpleSubtitleView = (SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP);
                            f0(aVar, simpleSubtitleView, z10);
                        }
                        simpleSubtitleView = null;
                    }
                    z10 = false;
                    f0(aVar, simpleSubtitleView, z10);
                } else {
                    f0(aVar, (SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP), true);
                }
            }
        }
        f fVar = this.f66872q;
        if (fVar != null) {
            fVar.i((SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_TOP), (SimpleSubtitleView) this.f66875t.get(IntegrationConstants.TAB_BAR_POSITION_DEFAULT), localVideoUiType, this.f66876u);
        }
        a.f66886a.a(cls.getSimpleName() + " --> onLocalUiChanged() --> 页面切换刷新字幕位置信息");
    }

    public final void R() {
        for (Map.Entry value : this.f66875t.entrySet()) {
            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView) value.getValue();
            if (simpleSubtitleView != null) {
                simpleSubtitleView.pause();
            }
        }
    }

    public final void S(long j11) {
        this.E = j11;
    }

    public final void T() {
        for (Map.Entry value : this.f66875t.entrySet()) {
            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView) value.getValue();
            if (simpleSubtitleView != null) {
                simpleSubtitleView.resume();
            }
        }
    }

    public final void Z() {
        this.H = "";
        this.f66867l.clear();
        for (Map.Entry entry : this.f66875t.entrySet()) {
            SimpleSubtitleView simpleSubtitleView = (SimpleSubtitleView) entry.getValue();
            if (simpleSubtitleView != null) {
                simpleSubtitleView.reset();
            }
            SimpleSubtitleView simpleSubtitleView2 = (SimpleSubtitleView) entry.getValue();
            if (simpleSubtitleView2 != null) {
                jg.c.g(simpleSubtitleView2);
            }
        }
        a aVar = a.f66886a;
        String simpleName = VideoSubtitleControl.class.getSimpleName();
        aVar.a(simpleName + " --> reset() --> 重置资源");
        h.f2110a.b().reset();
    }

    public final void b0(LocalVideoUiType localVideoUiType, TextView textView, SimpleSubtitleView simpleSubtitleView, SimpleSubtitleView simpleSubtitleView2, ViewGroup viewGroup, boolean z10) {
        Intrinsics.h(localVideoUiType, "uiType");
        this.f66868m = z10;
        this.f66876u = viewGroup;
        this.f66875t.put(IntegrationConstants.TAB_BAR_POSITION_TOP, simpleSubtitleView);
        this.f66875t.put(IntegrationConstants.TAB_BAR_POSITION_DEFAULT, simpleSubtitleView2);
        if (z10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(IntegrationConstants.TAB_BAR_POSITION_TOP, simpleSubtitleView);
            linkedHashMap.put(IntegrationConstants.TAB_BAR_POSITION_DEFAULT, simpleSubtitleView2);
            this.f66877v.put(localVideoUiType, linkedHashMap);
            this.f66878w.put(localVideoUiType, this.f66876u);
        }
        h.f2110a.b().reset();
        if (textView != null) {
            textView.setOnClickListener(new c(this));
        }
        if (simpleSubtitleView != null) {
            K(simpleSubtitleView);
        }
        if (simpleSubtitleView2 != null) {
            K(simpleSubtitleView2);
        }
        f fVar = this.f66872q;
        if (fVar != null) {
            fVar.i(simpleSubtitleView, simpleSubtitleView2, localVideoUiType, viewGroup);
        }
        a aVar = a.f66886a;
        String simpleName = VideoSubtitleControl.class.getSimpleName();
        aVar.a(simpleName + " --> setData() --> uiType = " + localVideoUiType + " --> END");
    }

    public final void d0(boolean z10) {
        this.f66870o = z10;
    }

    public final void e0(Function1 function1) {
        this.f66879x = function1;
    }

    public final void h0(List list) {
        String str;
        Z();
        Collection collection = list;
        Class<VideoSubtitleControl> cls = VideoSubtitleControl.class;
        if (collection != null && !collection.isEmpty()) {
            a aVar = a.f66886a;
            String simpleName = cls.getSimpleName();
            int size = list.size();
            aVar.a(simpleName + " --> setSubtitleDataList() --> 当前可用字幕数量 -- size = " + size);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ListIterator listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                eu.a aVar2 = (eu.a) listIterator.next();
                aVar2.l(false);
                if (!linkedHashMap.containsKey(aVar2.b().getId()) || !linkedHashMap.containsValue(aVar2.b().getName())) {
                    linkedHashMap.put(aVar2.b().getId(), aVar2.b().getName());
                } else {
                    a aVar3 = a.f66886a;
                    String simpleName2 = cls.getSimpleName();
                    String name = aVar2.b().getName();
                    aVar3.a(simpleName2 + " --> setSubtitleDataList() --> Repeated，remove~  name = " + name);
                    listIterator.remove();
                }
            }
            if (list.size() > 1) {
                CollectionsKt.A(list, new VideoSubtitleControl$setSubtitleDataList$$inlined$sortBy$1());
            }
            this.f66867l.clear();
            this.f66867l.addAll(list);
            this.f66864i.invoke(this.f66867l);
            J();
        } else if (this.f66867l.isEmpty()) {
            a aVar4 = a.f66886a;
            String simpleName3 = cls.getSimpleName();
            DownloadBean downloadBean = this.f66871p;
            if (downloadBean != null) {
                str = downloadBean.getSubtitleResId();
            } else {
                str = null;
            }
            aVar4.a(simpleName3 + " --> setSubtitleDataList() --> 无字幕 --> subtitleResId:" + str);
        }
    }

    public final void i0(hu.a aVar) {
        Intrinsics.h(aVar, "callback");
    }

    public final void j0(DownloadBean downloadBean) {
        this.f66871p = downloadBean;
    }

    public final void k0(Function1 function1) {
        Intrinsics.h(function1, "callback");
    }

    public final void l0(boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        String value;
        Boolean m12;
        ConfigBean c11 = sm.f.f2508c.a().c("sa_show_no_subtitle_tips", true);
        if (c11 == null || (value = c11.getValue()) == null || (m12 = StringsKt.m1(value)) == null) {
            z12 = false;
        } else {
            z12 = m12.booleanValue();
        }
        if ((z12 || z11) && !this.f66856a.isDestroyed() && !this.f66856a.isFinishing()) {
            FragmentActivity fragmentActivity = this.f66856a;
            SubtitleMainDialog2.a aVar = SubtitleMainDialog2.f66892x;
            if (this.f66873r == LocalVideoUiType.LAND) {
                z13 = true;
            } else {
                z13 = false;
            }
            SubtitleMainDialog2 a11 = aVar.a(z13, z10, this.f66859d, this.f66871p, this.f66857b);
            a11.k0(fragmentActivity, "fragment_subtitle_main_dialog");
            a11.F0(this.I);
        }
    }

    public final void r0(List list) {
        Intrinsics.h(list, "dubs");
        this.f66859d = list;
    }

    public final void s0(long j11) {
        this.f66869n = j11;
    }

    public final void t0(float f11) {
        this.f66858c = f11;
    }

    public final void U() {
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ VideoSubtitleControl(androidx.fragment.app.FragmentActivity r15, java.lang.String r16, float r17, java.util.List r18, kotlin.jvm.functions.Function1 r19, kotlin.jvm.functions.Function2 r20, kotlin.jvm.functions.Function3 r21, kotlin.jvm.functions.Function1 r22, kotlin.jvm.functions.Function1 r23, kotlin.jvm.functions.Function1 r24, kotlin.jvm.functions.Function2 r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
        /*
            r14 = this;
            r0 = r26
            r1 = r0 & 8
            if (r1 == 0) goto L_0x000c
            java.util.List r1 = kotlin.collections.CollectionsKt.l()
            r6 = r1
            goto L_0x000e
        L_0x000c:
            r6 = r18
        L_0x000e:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L_0x0015
            r0 = 0
            r12 = r0
            goto L_0x0017
        L_0x0015:
            r12 = r24
        L_0x0017:
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            r13 = r25
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.subtitle.VideoSubtitleControl.<init>(androidx.fragment.app.FragmentActivity, java.lang.String, float, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
