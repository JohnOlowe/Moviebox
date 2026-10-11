package com.transsion.subtitle.fragment;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.os.d;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.v;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.layoutmanager.NpaLinearLayoutManager;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.subtitle.R$drawable;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.R$layout;
import com.transsion.subtitle.R$string;
import com.transsion.subtitle.h;
import com.transsion.subtitle.helper.SubtitleSearchHelper;
import com.transsion.subtitle.viewmodel.SubtitleDownloadViewModel;
import com.transsion.subtitle_download.a;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import fu.g;
import hu.b;
import hu.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import nh.m;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 w2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001xB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0013J\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b$\u0010#J\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b%\u0010#J#\u0010'\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\b2\b\u0010&\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b'\u0010(J\u0019\u0010)\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b)\u0010\u0013J-\u0010,\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010\b2\b\u0010+\u001a\u0004\u0018\u00010\b2\b\u0010&\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\nH\u0003¢\u0006\u0004\b4\u0010\u0016J\u0017\u00105\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\nH\u0002¢\u0006\u0004\b5\u00106J!\u00109\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b9\u0010:J!\u0010=\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u000eH\u0016¢\u0006\u0004\b?\u0010\u0006J\u000f\u0010@\u001a\u00020\u000eH\u0016¢\u0006\u0004\b@\u0010\u0006J\u0017\u0010C\u001a\u00020\u00022\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ!\u0010I\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020E2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020\u000eH\u0016¢\u0006\u0004\bK\u0010\u0006J!\u0010L\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020E2\b\u0010H\u001a\u0004\u0018\u00010GH\u0016¢\u0006\u0004\bL\u0010JJ\u000f\u0010M\u001a\u00020\u000eH\u0016¢\u0006\u0004\bM\u0010\u0006J\u0017\u0010O\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\nH\u0016¢\u0006\u0004\bO\u0010\u0016J\u0017\u0010P\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\bP\u0010\u0013J\u001f\u0010T\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bV\u0010WJ#\u0010\\\u001a\u00020\u000e2\n\u0010Z\u001a\u00060Xj\u0002`Y2\u0006\u0010[\u001a\u00020RH\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010`\u001a\u00020\u000e2\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b`\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bP\u0010bR\u0018\u0010f\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001c\u0010j\u001a\b\u0012\u0004\u0012\u00020\b0g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010p\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010s\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u00103\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bt\u0010rR\u0016\u0010v\u001a\u00020\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bu\u0010r¨\u0006y"}, d2 = {"Lcom/transsion/subtitle/fragment/SubtitleSelectListFragment;", "Lcom/transsion/subtitle/fragment/SubtitleBaseFragment;", "Lfu/g;", "Lcom/transsion/subtitle_download/a;", "Lhu/c;", "<init>", "()V", "", "Leu/a;", "list", "", "isLand", "Lcom/transsion/baselib/db/download/DownloadBean;", "downloadBean", "", "K0", "(Ljava/util/List;ZLcom/transsion/baselib/db/download/DownloadBean;)V", "bean", "P0", "(Leu/a;)V", "isChecked", "A0", "(Z)V", "O0", "o0", "q0", "()Leu/a;", "have1StBean", "n0", "", "position", "G0", "(I)V", "videoSubtitleBean", "M0", "(Leu/a;I)V", "F0", "C0", "selected", "E0", "(Leu/a;Leu/a;)V", "B0", "top", "bottom", "H0", "(Leu/a;Leu/a;Leu/a;)V", "item", "p0", "(ILeu/a;)V", "t0", "()Z", "isOpenSubtitle", "I0", "r0", "(Z)I", "Landroidx/appcompat/widget/AppCompatTextView;", "textView", "N0", "(ZLandroidx/appcompat/widget/AppCompatTextView;)V", "Landroidx/appcompat/widget/AppCompatImageView;", "imageView", "L0", "(ZLandroidx/appcompat/widget/AppCompatImageView;)V", "onResume", "onPause", "Landroid/view/LayoutInflater;", "inflater", "s0", "(Landroid/view/LayoutInflater;)Lfu/g;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "initView", "initListener", "hidden", "onHiddenChanged", "g", "progress", "Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;", "stDownloadTable", "onDownloading", "(ILcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "onComplete", "(Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "dbBean", "onFail", "(Ljava/lang/Exception;Lcom/transsion/subtitle_download/db/SubtitleDownloadTable;)V", "Lhu/b;", "callback", "J0", "(Lhu/b;)V", "Landroid/view/View;", "footerView", "h", "Lhu/b;", "mCallback", "", "i", "Ljava/util/List;", "dataList", "j", "Lcom/transsion/baselib/db/download/DownloadBean;", "Lcom/transsion/subtitle/adapter/b;", "k", "Lcom/transsion/subtitle/adapter/b;", "listAdapter", "l", "Z", "hasSubDownloading", "m", "n", "isOpenBilingual", "o", "a", "VideoSubtitle_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SubtitleSelectListFragment extends SubtitleBaseFragment<g> implements com.transsion.subtitle_download.a, c {

    /* renamed from: o  reason: collision with root package name */
    public static final a f66986o = new a((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private View f66987g;

    /* renamed from: h  reason: collision with root package name */
    private b f66988h;

    /* renamed from: i  reason: collision with root package name */
    private List f66989i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private DownloadBean f66990j;

    /* renamed from: k  reason: collision with root package name */
    private com.transsion.subtitle.adapter.b f66991k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f66992l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f66993m = true;

    /* renamed from: n  reason: collision with root package name */
    private boolean f66994n;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SubtitleSelectListFragment a(List list, boolean z10, DownloadBean downloadBean, String str) {
            Intrinsics.h(list, "subtitleList");
            SubtitleSelectListFragment subtitleSelectListFragment = new SubtitleSelectListFragment();
            subtitleSelectListFragment.K0(list, z10, downloadBean);
            subtitleSelectListFragment.setArguments(d.b(TuplesKt.a("KEY_PAGE_NAME", str)));
            return subtitleSelectListFragment;
        }

        private a() {
        }
    }

    private final void A0(boolean z10) {
        if (z10) {
            O0();
        } else {
            o0();
        }
    }

    private final void B0(eu.a aVar) {
        eu.a aVar2;
        List<Object> data;
        com.transsion.subtitle.adapter.b bVar = this.f66991k;
        eu.a aVar3 = null;
        if (bVar == null || (data = bVar.getData()) == null) {
            aVar2 = null;
        } else {
            Iterator it = data.iterator();
            aVar2 = null;
            while (it.hasNext()) {
                eu.a aVar4 = (eu.a) it.next();
                if (aVar4.f() && TextUtils.equals("1st", aVar4.a())) {
                    aVar3 = aVar4;
                } else if (aVar4.f() && TextUtils.equals("2nd", aVar4.a())) {
                    aVar2 = aVar4;
                }
            }
        }
        H0(aVar3, aVar2, aVar);
    }

    private final void C0(eu.a aVar, int i11) {
        int i12;
        List<Object> data;
        com.transsion.subtitle.adapter.b bVar;
        List<Object> data2;
        List<Object> data3;
        List<Object> data4;
        int i13 = 0;
        if (aVar.f()) {
            aVar.l(false);
            aVar.g("");
            com.transsion.subtitle.adapter.b bVar2 = this.f66991k;
            if (bVar2 != null) {
                bVar2.notifyItemChanged(i11, aVar);
            }
            com.transsion.subtitle.adapter.b bVar3 = this.f66991k;
            if (!(bVar3 == null || (data4 = bVar3.getData()) == null)) {
                for (Object next : data4) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        CollectionsKt.u();
                    }
                    eu.a aVar2 = (eu.a) next;
                    if (TextUtils.equals(aVar2.a(), "2nd")) {
                        aVar2.g("1st");
                        com.transsion.subtitle.adapter.b bVar4 = this.f66991k;
                        if (bVar4 != null) {
                            bVar4.notifyItemChanged(i13, aVar2);
                        }
                    }
                    i13 = i14;
                }
            }
            B0((eu.a) null);
            return;
        }
        com.transsion.subtitle.adapter.b bVar5 = this.f66991k;
        if (bVar5 == null || (data3 = bVar5.getData()) == null) {
            i12 = 0;
        } else {
            Iterator it = data3.iterator();
            i12 = 0;
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(((eu.a) it.next()).a())) {
                    i12++;
                }
            }
        }
        if (!(i12 < 2 || (bVar = this.f66991k) == null || (data2 = bVar.getData()) == null)) {
            int i15 = 0;
            for (Object next2 : data2) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    CollectionsKt.u();
                }
                eu.a aVar3 = (eu.a) next2;
                if (TextUtils.equals(aVar3.a(), "2nd")) {
                    aVar3.l(false);
                    aVar3.g("");
                    com.transsion.subtitle.adapter.b bVar6 = this.f66991k;
                    if (bVar6 != null) {
                        bVar6.notifyItemChanged(i15, aVar3);
                    }
                }
                i15 = i16;
            }
        }
        aVar.l(true);
        com.transsion.subtitle.adapter.b bVar7 = this.f66991k;
        if (!(bVar7 == null || (data = bVar7.getData()) == null)) {
            Iterator it2 = data.iterator();
            while (it2.hasNext()) {
                if (TextUtils.equals(((eu.a) it2.next()).a(), "1st")) {
                    i13 = 1;
                }
            }
        }
        if (i13 != 0) {
            aVar.g("2nd");
        } else {
            aVar.g("1st");
        }
        com.transsion.subtitle.adapter.b bVar8 = this.f66991k;
        if (bVar8 != null) {
            bVar8.notifyItemChanged(i11, aVar);
        }
        B0(aVar);
    }

    /* access modifiers changed from: private */
    public static final void D0(SubtitleSelectListFragment subtitleSelectListFragment, SubtitleDownloadTable subtitleDownloadTable) {
        List<Object> data;
        String str;
        Object obj;
        String str2;
        com.transsion.subtitle.adapter.b bVar = subtitleSelectListFragment.f66991k;
        if (bVar != null && (data = bVar.getData()) != null) {
            Iterator it = data.iterator();
            while (true) {
                str = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.c(((eu.a) obj).b().getId(), subtitleDownloadTable.getId())) {
                    break;
                }
            }
            eu.a aVar = (eu.a) obj;
            if (aVar != null) {
                aVar.h(subtitleDownloadTable);
                com.transsion.subtitle.a aVar2 = com.transsion.subtitle.a.f66886a;
                String simpleName = SubtitleSelectListFragment.class.getSimpleName();
                DownloadBean downloadBean = subtitleSelectListFragment.f66990j;
                if (downloadBean != null) {
                    str2 = downloadBean.getTotalTitleName();
                } else {
                    str2 = null;
                }
                DownloadBean downloadBean2 = subtitleSelectListFragment.f66990j;
                if (downloadBean2 != null) {
                    str = downloadBean2.getResourceId();
                }
                aVar2.a(simpleName + " --> onFail() --> 内置字幕点击下载失败TnT，name = " + str2 + ", videoResourceId = " + str + ",\" + \" download subtitleName = " + aVar.b().getName() + ", lan = " + aVar.b().getLan() + "， status:" + subtitleDownloadTable.getStatus() + "~");
                subtitleSelectListFragment.P0(aVar);
            }
        }
    }

    private final void E0(eu.a aVar, eu.a aVar2) {
        List<Object> data;
        String str;
        SubtitleDownloadTable b11;
        com.transsion.subtitle.adapter.b bVar = this.f66991k;
        if (!(bVar == null || (data = bVar.getData()) == null)) {
            int i11 = 0;
            for (Object next : data) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                eu.a aVar3 = (eu.a) next;
                String id2 = aVar3.b().getId();
                if (aVar == null || (b11 = aVar.b()) == null) {
                    str = null;
                } else {
                    str = b11.getId();
                }
                if (Intrinsics.c(id2, str)) {
                    aVar3.l(true);
                    com.transsion.subtitle.adapter.b bVar2 = this.f66991k;
                    if (bVar2 != null) {
                        bVar2.notifyItemChanged(i11, aVar3);
                    }
                } else {
                    aVar3.l(false);
                    com.transsion.subtitle.adapter.b bVar3 = this.f66991k;
                    if (bVar3 != null) {
                        bVar3.notifyItemChanged(i11, aVar3);
                    }
                }
                i11 = i12;
            }
        }
        H0(aVar, (eu.a) null, aVar2);
    }

    private final void F0(eu.a aVar, int i11) {
        if (aVar.f()) {
            com.transsion.subtitle.a aVar2 = com.transsion.subtitle.a.f66886a;
            String simpleName = SubtitleSelectListFragment.class.getSimpleName();
            aVar2.a(simpleName + " --> setSubtitle() --> 单字幕 --> 已经选中的就不在重复设置了");
            return;
        }
        E0(aVar, aVar);
    }

    private final void G0(int i11) {
        if (this.f66993m) {
            eu.a aVar = (eu.a) this.f66989i.get(i11);
            if (aVar.d()) {
                M0(aVar, i11);
                return;
            }
            aVar.b().setSetImmediately(true);
            p0(i11, aVar);
        }
    }

    private final void H0(eu.a aVar, eu.a aVar2, eu.a aVar3) {
        b bVar;
        String str;
        if (!((aVar == null && aVar2 == null) || (bVar = this.f66988h) == null)) {
            Context context = getContext();
            if (context == null || (str = context.getString(R$string.subtitle_switch_toast)) == null) {
                str = "";
            }
            bVar.c(str);
        }
        b bVar2 = this.f66988h;
        if (bVar2 != null) {
            bVar2.k(aVar, aVar2, this.f66994n, aVar3);
        }
    }

    private final void I0(boolean z10) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        AppCompatTextView appCompatTextView3;
        AppCompatImageView appCompatImageView;
        ImageView imageView;
        TextView textView;
        ImageView imageView2;
        TextView textView2;
        SwitchButton switchButton;
        SwitchButton switchButton2;
        g gVar = (g) getMViewBinding();
        AppCompatImageView appCompatImageView2 = null;
        if (gVar != null) {
            appCompatTextView = gVar.f73131k;
        } else {
            appCompatTextView = null;
        }
        N0(z10, appCompatTextView);
        g gVar2 = (g) getMViewBinding();
        if (gVar2 != null) {
            appCompatTextView2 = gVar2.f73130j;
        } else {
            appCompatTextView2 = null;
        }
        N0(z10, appCompatTextView2);
        g gVar3 = (g) getMViewBinding();
        if (gVar3 != null) {
            appCompatTextView3 = gVar3.f73129i;
        } else {
            appCompatTextView3 = null;
        }
        N0(z10, appCompatTextView3);
        g gVar4 = (g) getMViewBinding();
        if (gVar4 != null) {
            appCompatImageView = gVar4.f73122b;
        } else {
            appCompatImageView = null;
        }
        L0(z10, appCompatImageView);
        g gVar5 = (g) getMViewBinding();
        if (gVar5 != null) {
            appCompatImageView2 = gVar5.f73123c;
        }
        L0(z10, appCompatImageView2);
        int color = androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_start);
        int color2 = androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_end);
        int color3 = androidx.core.content.b.getColor(Utils.a(), R$color.common_white);
        if (!z10) {
            g gVar6 = (g) getMViewBinding();
            if (gVar6 == null || (switchButton2 = gVar6.f73127g) == null || !switchButton2.isChecked()) {
                color = androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_start);
                color2 = androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_end);
                color3 = androidx.core.content.b.getColor(Utils.a(), R$color.white_50);
            } else {
                color = androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_start_50);
                color2 = androidx.core.content.b.getColor(Utils.a(), R$color.brand_new_gradient_end_50);
                color3 = androidx.core.content.b.getColor(Utils.a(), R$color.white_50);
            }
        }
        g gVar7 = (g) getMViewBinding();
        if (!(gVar7 == null || (switchButton = gVar7.f73127g) == null)) {
            switchButton.setGradientColors(color, color2, Integer.valueOf(color3));
            switchButton.setEnable(z10);
        }
        com.transsion.subtitle.adapter.b bVar = this.f66991k;
        if (bVar != null) {
            bVar.G1(z10);
        }
        if (z10) {
            View view = this.f66987g;
            if (!(view == null || (textView2 = (TextView) view.findViewById(R$id.tvText)) == null)) {
                textView2.setTextColor(androidx.core.content.b.getColor(Utils.a(), R$color.white));
            }
            View view2 = this.f66987g;
            if (view2 != null && (imageView2 = (ImageView) view2.findViewById(R$id.ivImage)) != null) {
                imageView2.setImageResource(R$drawable.subtitle_arrow_left_white);
                return;
            }
            return;
        }
        View view3 = this.f66987g;
        if (!(view3 == null || (textView = (TextView) view3.findViewById(R$id.tvText)) == null)) {
            textView.setTextColor(androidx.core.content.b.getColor(Utils.a(), R$color.white_40));
        }
        View view4 = this.f66987g;
        if (view4 != null && (imageView = (ImageView) view4.findViewById(R$id.ivImage)) != null) {
            imageView.setImageResource(R$drawable.subtitle_arrow_left_white_2);
        }
    }

    /* access modifiers changed from: private */
    public final void K0(List list, boolean z10, DownloadBean downloadBean) {
        this.f66990j = downloadBean;
        this.f66989i.clear();
        this.f66989i.addAll(list);
        int size = this.f66989i.size();
        String str = "";
        for (int i11 = 0; i11 < size; i11++) {
            eu.a aVar = (eu.a) this.f66989i.get(i11);
            if (aVar.f()) {
                str = "获取选中的那个 -- index = " + i11 + " -- name = " + aVar.b().getName();
            }
        }
        com.transsion.subtitle.a.f66886a.a(SubtitleSelectListFragment.class.getSimpleName() + " --> setData() --> isLand = " + z10 + " --> list = " + list.size() + " --> tag = " + str);
    }

    private final void L0(boolean z10, AppCompatImageView appCompatImageView) {
        Drawable drawable;
        if (appCompatImageView != null && (drawable = appCompatImageView.getDrawable()) != null) {
            a1.a.n(drawable, r0(z10));
            appCompatImageView.setImageDrawable(drawable);
        }
    }

    private final void M0(eu.a aVar, int i11) {
        if (this.f66994n) {
            C0(aVar, i11);
        } else {
            F0(aVar, i11);
        }
    }

    private final void N0(boolean z10, AppCompatTextView appCompatTextView) {
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(r0(z10));
        }
    }

    private final void O0() {
        eu.a aVar;
        boolean z10;
        com.transsion.subtitle.adapter.b bVar;
        List<Object> data;
        List<Object> data2;
        com.transsion.subtitle.adapter.b bVar2 = this.f66991k;
        int i11 = 0;
        if (bVar2 == null || (data2 = bVar2.getData()) == null) {
            z10 = false;
            aVar = null;
        } else {
            z10 = false;
            int i12 = 0;
            aVar = null;
            for (Object next : data2) {
                int i13 = i12 + 1;
                if (i12 < 0) {
                    CollectionsKt.u();
                }
                eu.a aVar2 = (eu.a) next;
                if (aVar2.f()) {
                    aVar2.g("1st");
                    z10 = true;
                    aVar = aVar2;
                }
                i12 = i13;
            }
        }
        if (!(z10 || (bVar = this.f66991k) == null || (data = bVar.getData()) == null)) {
            for (Object next2 : data) {
                int i14 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                eu.a aVar3 = (eu.a) next2;
                if (aVar3.d() && !z10) {
                    aVar3.l(true);
                    aVar3.g("1st");
                    z10 = true;
                    aVar = aVar3;
                }
                i11 = i14;
            }
        }
        n0(aVar);
        B0((eu.a) null);
    }

    private final void P0(eu.a aVar) {
        int indexOf;
        com.transsion.subtitle.adapter.b bVar = this.f66991k;
        if (bVar != null && (indexOf = bVar.getData().indexOf(aVar)) >= 0 && isAdded()) {
            com.transsion.subtitle.a aVar2 = com.transsion.subtitle.a.f66886a;
            String simpleName = SubtitleSelectListFragment.class.getSimpleName();
            int status = aVar.b().getStatus();
            String name = aVar.b().getName();
            boolean f11 = aVar.f();
            aVar2.a(simpleName + " --> updateDownloadStatus() --> updateDownloadStatus index:" + indexOf + ", status:" + status + ",name:" + name + ",isSelect:" + f11);
            com.transsion.subtitle.adapter.b bVar2 = this.f66991k;
            if (bVar2 != null) {
                bVar2.notifyItemChanged(indexOf, aVar);
            }
        }
    }

    private final void n0(eu.a aVar) {
        String str;
        String str2;
        List<Object> data;
        String str3;
        SubtitleDownloadTable b11;
        List<Object> data2;
        SubtitleDownloadTable b12;
        SubtitleDownloadTable b13;
        eu.a q02 = q0();
        if (aVar == null || (b13 = aVar.b()) == null) {
            str = null;
        } else {
            str = b13.getId();
        }
        if (q02 == null || (b12 = q02.b()) == null) {
            str2 = null;
        } else {
            str2 = b12.getId();
        }
        boolean equals = TextUtils.equals(str, str2);
        int i11 = 0;
        Class<SubtitleSelectListFragment> cls = SubtitleSelectListFragment.class;
        if (equals || q02 == null) {
            com.transsion.subtitle.adapter.b bVar = this.f66991k;
            if (bVar != null && (data = bVar.getData()) != null) {
                for (Object next : data) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    eu.a aVar2 = (eu.a) next;
                    String id2 = aVar2.b().getId();
                    if (q02 == null || (b11 = q02.b()) == null) {
                        str3 = null;
                    } else {
                        str3 = b11.getId();
                    }
                    if (TextUtils.equals(id2, str3) || aVar2.f()) {
                        i11 = i12;
                    } else {
                        p0(i11, aVar2);
                        com.transsion.subtitle.a.f66886a.a(cls.getSimpleName() + " --> autoShowNdSubtitle() --> 如果按照规则获取到的2nd和1st是同一个，那就默认下载一个作为2nd");
                        return;
                    }
                }
            }
        } else if (!q02.d()) {
            com.transsion.subtitle.adapter.b bVar2 = this.f66991k;
            if (bVar2 != null && (data2 = bVar2.getData()) != null) {
                for (Object next2 : data2) {
                    int i13 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    if (Intrinsics.c(q02, (eu.a) next2)) {
                        com.transsion.subtitle.a.f66886a.a(cls.getSimpleName() + " --> autoShowNdSubtitle() --> 没有下载，自动下载 --> index = " + i11 + " --> name = " + q02.b().getName());
                        p0(i11, q02);
                        return;
                    }
                    i11 = i13;
                }
            }
        } else if (!q02.f()) {
            q02.g("2nd");
            q02.l(true);
            com.transsion.subtitle.a.f66886a.a(cls.getSimpleName() + " --> autoShowNdSubtitle() --> 2nd 已下载，自动设置 --> name = " + q02.b().getName());
        }
    }

    private final void o0() {
        eu.a aVar;
        List<Object> data;
        com.transsion.subtitle.adapter.b bVar = this.f66991k;
        if (bVar == null || (data = bVar.getData()) == null) {
            aVar = null;
        } else {
            Iterator it = data.iterator();
            aVar = null;
            while (it.hasNext()) {
                eu.a aVar2 = (eu.a) it.next();
                if (aVar2.f()) {
                    if (TextUtils.equals("2nd", aVar2.a())) {
                        aVar2.l(false);
                        aVar2.g("");
                        if (aVar != null) {
                        }
                    } else if (TextUtils.equals("1st", aVar2.a())) {
                        aVar2.l(true);
                        aVar2.g("");
                    }
                    aVar = aVar2;
                }
            }
        }
        E0(aVar, (eu.a) null);
    }

    private final void p0(int i11, eu.a aVar) {
        String str;
        if (this.f66992l) {
            h.f33286a.k(R$string.subtitle_is_downloading);
        } else if (!m.f34545a.e()) {
            h.f33286a.k(com.transsion.baseui.R$string.base_network_fail);
        } else {
            aVar.b().setStatus(2);
            this.f66992l = true;
            com.transsion.subtitle.adapter.b bVar = this.f66991k;
            if (bVar != null) {
                bVar.notifyItemChanged(i11, aVar);
            }
            com.transsion.subtitle.a aVar2 = com.transsion.subtitle.a.f66886a;
            String simpleName = SubtitleSelectListFragment.class.getSimpleName();
            DownloadBean downloadBean = this.f66990j;
            if (downloadBean != null) {
                str = downloadBean.getTotalTitleName();
            } else {
                str = null;
            }
            int type = aVar.b().getType();
            String subtitleName = aVar.b().getSubtitleName();
            String resourceId = aVar.b().getResourceId();
            aVar2.a(simpleName + " --> downloadSubtitle() --> 内置字幕列表，下载字幕，name = " + str + ", subtype = " + type + ",\" + \" download subtitleName = " + subtitleName + ", subResourceId = " + resourceId + "~");
            com.transsion.subtitle.h.f2110a.b().h(aVar);
        }
    }

    private final eu.a q0() {
        eu.a aVar;
        eu.a aVar2;
        eu.a aVar3;
        eu.a aVar4;
        List<Object> data;
        Locale locale;
        com.transsion.subtitle.adapter.b bVar = this.f66991k;
        if (bVar == null || (data = bVar.getData()) == null) {
            aVar4 = null;
            aVar3 = null;
            aVar2 = null;
            aVar = null;
        } else {
            aVar4 = null;
            aVar3 = null;
            aVar2 = null;
            aVar = null;
            int i11 = 0;
            for (Object next : data) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    CollectionsKt.u();
                }
                eu.a aVar5 = (eu.a) next;
                if (!aVar5.f()) {
                    if (TextUtils.equals(aVar5.b().getLan(), "en")) {
                        aVar4 = aVar5;
                    }
                    if (TextUtils.equals(com.transsion.baselib.report.launch.b.f1681a.b().getString("k_language_short_name", (String) null), aVar5.b().getLan())) {
                        aVar3 = aVar5;
                    }
                    if (Build.VERSION.SDK_INT >= 24) {
                        locale = Utils.a().getResources().getConfiguration().getLocales().get(0);
                    } else {
                        locale = Utils.a().getResources().getConfiguration().locale;
                    }
                    if (TextUtils.equals(locale.getLanguage(), aVar5.b().getLan())) {
                        aVar2 = aVar5;
                    }
                    if (i11 == 0) {
                        aVar = aVar5;
                    }
                }
                i11 = i12;
            }
        }
        if (aVar4 != null) {
            return aVar4;
        }
        if (aVar3 != null) {
            return aVar3;
        }
        if (aVar2 != null) {
            return aVar2;
        }
        if (aVar != null) {
            return aVar;
        }
        return null;
    }

    private final int r0(boolean z10) {
        if (z10) {
            return androidx.core.content.b.getColor(Utils.a(), R$color.white);
        }
        return androidx.core.content.b.getColor(Utils.a(), R$color.white_40);
    }

    private final boolean t0() {
        b bVar;
        String str;
        List<Object> data;
        com.transsion.subtitle.adapter.b bVar2 = this.f66991k;
        boolean z10 = false;
        if (!(bVar2 == null || (data = bVar2.getData()) == null)) {
            Iterator it = data.iterator();
            while (it.hasNext()) {
                if (((eu.a) it.next()).f()) {
                    z10 = true;
                }
            }
        }
        if (!z10 && (bVar = this.f66988h) != null) {
            Context context = getContext();
            if (context == null || (str = context.getString(R$string.subtitle_please_select_subtitles)) == null) {
                str = "";
            }
            bVar.c(str);
        }
        return z10;
    }

    /* access modifiers changed from: private */
    public static final void u0(SubtitleSelectListFragment subtitleSelectListFragment, SwitchButton switchButton, boolean z10) {
        subtitleSelectListFragment.f66994n = z10;
        b bVar = subtitleSelectListFragment.f66988h;
        if (bVar != null) {
            bVar.f(z10);
        }
        subtitleSelectListFragment.A0(z10);
        com.transsion.subtitle.adapter.b bVar2 = subtitleSelectListFragment.f66991k;
        if (bVar2 != null) {
            bVar2.F1(z10);
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(SubtitleSelectListFragment subtitleSelectListFragment, View view) {
        SubtitleDownloadViewModel b02;
        b0 h11;
        if (subtitleSelectListFragment.f66993m && subtitleSelectListFragment.t0() && (b02 = subtitleSelectListFragment.b0()) != null && (h11 = b02.h()) != null) {
            h11.q("SUBTITLE_OPTIONS");
        }
    }

    /* access modifiers changed from: private */
    public static final void w0(SubtitleSelectListFragment subtitleSelectListFragment, View view) {
        SubtitleDownloadViewModel b02;
        b0 h11;
        if (subtitleSelectListFragment.f66993m && subtitleSelectListFragment.t0() && (b02 = subtitleSelectListFragment.b0()) != null && (h11 = b02.h()) != null) {
            h11.q("SUBTITLE_SYNC_ADJUST");
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(SubtitleSelectListFragment subtitleSelectListFragment, SwitchButton switchButton, boolean z10) {
        subtitleSelectListFragment.f66993m = z10;
        b bVar = subtitleSelectListFragment.f66988h;
        if (bVar != null) {
            bVar.b(z10);
        }
        subtitleSelectListFragment.I0(z10);
    }

    /* access modifiers changed from: private */
    public static final void y0(SubtitleSelectListFragment subtitleSelectListFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        subtitleSelectListFragment.G0(i11);
    }

    /* access modifiers changed from: private */
    public static final void z0(SubtitleSelectListFragment subtitleSelectListFragment, View view) {
        b0 h11;
        b0 n11;
        if (subtitleSelectListFragment.f66993m) {
            SubtitleDownloadViewModel b02 = subtitleSelectListFragment.b0();
            if (!(b02 == null || (n11 = b02.n()) == null)) {
                n11.q(SubtitleSearchHelper.f2113c.a().e(subtitleSelectListFragment.f66990j));
            }
            SubtitleDownloadViewModel b03 = subtitleSelectListFragment.b0();
            if (b03 != null && (h11 = b03.h()) != null) {
                h11.q("DOWNLOAD_SUBTITLE");
            }
        }
    }

    public void J(boolean z10, DownloadBean downloadBean) {
        c.a.a(this, z10, downloadBean);
    }

    public final void J0(b bVar) {
        boolean z10;
        boolean z11;
        this.f66988h = bVar;
        if (bVar != null) {
            z10 = bVar.l();
        } else {
            z10 = true;
        }
        this.f66993m = z10;
        if (bVar != null) {
            z11 = bVar.g();
        } else {
            z11 = false;
        }
        this.f66994n = z11;
    }

    public void g(eu.a aVar) {
        Intrinsics.h(aVar, "bean");
    }

    public void initListener() {
        SwitchButton switchButton;
        SwitchButton switchButton2;
        LinearLayoutCompat linearLayoutCompat;
        LinearLayoutCompat linearLayoutCompat2;
        super.initListener();
        g gVar = (g) getMViewBinding();
        if (!(gVar == null || (linearLayoutCompat2 = gVar.f73124d) == null)) {
            linearLayoutCompat2.setOnClickListener(new t(this));
        }
        g gVar2 = (g) getMViewBinding();
        if (!(gVar2 == null || (linearLayoutCompat = gVar2.f73125e) == null)) {
            linearLayoutCompat.setOnClickListener(new u(this));
        }
        g gVar3 = (g) getMViewBinding();
        if (!(gVar3 == null || (switchButton2 = gVar3.f73128h) == null)) {
            switchButton2.setChecked(this.f66993m);
            I0(this.f66993m);
            switchButton2.setOnCheckedChangeListener(new v(this));
        }
        g gVar4 = (g) getMViewBinding();
        if (gVar4 != null && (switchButton = gVar4.f73127g) != null) {
            switchButton.setChecked(this.f66994n);
            switchButton.setOnCheckedChangeListener(new w(this));
        }
    }

    public void initView(View view, Bundle bundle) {
        RecyclerView recyclerView;
        com.transsion.subtitle.adapter.b bVar;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        com.transsion.subtitle.adapter.b bVar2 = new com.transsion.subtitle.adapter.b(this.f66989i);
        bVar2.w1(new x(this));
        bVar2.G1(this.f66993m);
        bVar2.F1(this.f66994n);
        this.f66991k = bVar2;
        View inflate = LayoutInflater.from(getContext()).inflate(R$layout.footer_download_other_subtitle_layout, (ViewGroup) null);
        this.f66987g = inflate;
        if (inflate != null) {
            inflate.setOnClickListener(new y(this));
        }
        View view2 = this.f66987g;
        if (!(view2 == null || (bVar = this.f66991k) == null)) {
            BaseQuickAdapter.u(bVar, view2, 0, 0, 6, (Object) null);
        }
        g gVar = (g) getMViewBinding();
        if (gVar != null && (recyclerView = gVar.f73126f) != null) {
            recyclerView.setLayoutManager(new NpaLinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.f66991k);
        }
    }

    public void onComplete(SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
        this.f66992l = false;
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new SubtitleSelectListFragment$onComplete$1(this, (Continuation<? super SubtitleSelectListFragment$onComplete$1>) null), 3, (Object) null);
    }

    public void onDownloading(int i11, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(subtitleDownloadTable, "stDownloadTable");
    }

    public void onFail(Exception exc, SubtitleDownloadTable subtitleDownloadTable) {
        Intrinsics.h(exc, "e");
        Intrinsics.h(subtitleDownloadTable, "dbBean");
        this.f66992l = false;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new z(this, subtitleDownloadTable));
        }
    }

    public void onHiddenChanged(boolean z10) {
        b bVar;
        List j11;
        Integer num;
        List<Object> data;
        super.onHiddenChanged(z10);
        if (!z10 && (bVar = this.f66988h) != null && (j11 = bVar.j()) != null) {
            com.transsion.subtitle.a aVar = com.transsion.subtitle.a.f66886a;
            String simpleName = SubtitleSelectListFragment.class.getSimpleName();
            int size = j11.size();
            com.transsion.subtitle.adapter.b bVar2 = this.f66991k;
            if (bVar2 == null || (data = bVar2.getData()) == null) {
                num = null;
            } else {
                num = Integer.valueOf(data.size());
            }
            aVar.a(simpleName + " --> onHiddenChanged(hidden = false) --> 刷新界面 --> newSize = " + size + " --> oldSize = " + num);
            this.f66989i.clear();
            this.f66989i.addAll(j11);
            com.transsion.subtitle.adapter.b bVar3 = this.f66991k;
            if (bVar3 != null) {
                bVar3.n1(this.f66989i);
            }
        }
    }

    public void onPause() {
        super.onPause();
        h.a aVar = com.transsion.subtitle.h.f2110a;
        aVar.b().c(this);
        aVar.b().f(this);
    }

    public void onResume() {
        super.onResume();
        h.a aVar = com.transsion.subtitle.h.f2110a;
        aVar.b().b(this);
        aVar.b().d(this);
    }

    public void onSaveDownload(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.a(this, subtitleDownloadTable);
    }

    public void onUnGzZip(SubtitleDownloadTable subtitleDownloadTable) {
        a.C0758a.b(this, subtitleDownloadTable);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        e0("dialog_subtitle_select");
    }

    /* renamed from: s0 */
    public g getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        g c11 = g.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void lazyLoadData() {
    }
}
