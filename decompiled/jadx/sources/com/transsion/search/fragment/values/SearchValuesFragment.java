package com.transsion.search.fragment.values;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import bk.h;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.gson.JsonObject;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.DrawableCenterTextView;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.publish.model.PostEntity;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.fragment.SearchSubjectFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg.a;
import nh.m;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import rq.k;
import tp.e;
import xq.d;
import yq.g;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u001eJ\u0017\u0010%\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u0005¢\u0006\u0004\b'\u0010\u001eJ\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u001e\u0010/\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00104\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020:098\u0002X\u0004¢\u0006\u0006\n\u0004\b;\u0010.R\u0018\u0010?\u001a\u0004\u0018\u0001058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001b\u0010I\u001a\u00020D8BX\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001f\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0J8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O¨\u0006R"}, d2 = {"Lcom/transsion/search/fragment/values/SearchValuesFragment;", "Lcom/transsion/baseui/fragment/PageStatusFragment;", "Lrq/k;", "<init>", "()V", "", "keyword", "", "before", "", "w0", "(Ljava/lang/String;Z)V", "Landroid/view/View;", "t0", "()Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "isShowPageStateLayoutTitle", "()Z", "isAudioShowNoNetworkLayout", "isMonitorNetworkState", "Landroid/view/LayoutInflater;", "inflater", "r0", "(Landroid/view/LayoutInflater;)Lrq/k;", "getPageStateLayoutTitle", "()Ljava/lang/String;", "initViewData", "initViewModel", "initListener", "retryLoadData", "getEmptyDescText", "isShowTitleLayout", "getEmptyView", "(Z)Landroid/view/View;", "o0", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "Lcom/transsion/search/bean/VerticalRank;", "a", "Ljava/util/List;", "mVerticalRanks", "b", "Ljava/lang/String;", "mKeyWord", "c", "mCopyKeyWord", "", "d", "I", "mType", "", "Lcom/transsion/search/bean/SearchValuesRelatedCollectionEntity;", "e", "collectionList", "f", "Ljava/lang/Integer;", "count", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "g", "Lcom/transsion/baseui/widget/ResourcesRequestView;", "requestView", "Lyq/g;", "h", "Lkotlin/Lazy;", "q0", "()Lyq/g;", "service", "Landroidx/lifecycle/b0;", "Lcom/transsion/publish/model/PostEntity;", "i", "Landroidx/lifecycle/b0;", "p0", "()Landroidx/lifecycle/b0;", "postRequestResult", "j", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchValuesFragment extends PageStatusFragment<k> {

    /* renamed from: j  reason: collision with root package name */
    public static final a f60957j = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static String f60958k = "";

    /* renamed from: a  reason: collision with root package name */
    private List f60959a;

    /* renamed from: b  reason: collision with root package name */
    private String f60960b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f60961c = "";

    /* renamed from: d  reason: collision with root package name */
    private int f60962d = 1;

    /* renamed from: e  reason: collision with root package name */
    private final List f60963e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private Integer f60964f;

    /* renamed from: g  reason: collision with root package name */
    private ResourcesRequestView f60965g;

    /* renamed from: h  reason: collision with root package name */
    private final Lazy f60966h = LazyKt.b(new xq.c());

    /* renamed from: i  reason: collision with root package name */
    private final b0 f60967i = new b0();

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void c(a aVar, String str, String str2, String str3, String str4, int i11, int i12, String str5, String str6, int i13, Object obj) {
            String str7;
            if ((i13 & 128) != 0) {
                str7 = null;
            } else {
                str7 = str6;
            }
            aVar.b(str, str2, str3, str4, i11, i12, str5, str7);
        }

        public final String a() {
            return SearchValuesFragment.f60958k;
        }

        public final void b(String str, String str2, String str3, String str4, int i11, int i12, String str5, String str6) {
            HashMap hashMap = new HashMap();
            if (str2 == null) {
                str2 = "";
            }
            hashMap.put("subject_id", str2);
            if (str == null) {
                str = "";
            }
            hashMap.put("group_id", str);
            hashMap.put("sequence", String.valueOf(i11));
            if (str4 == null) {
                str4 = "";
            }
            hashMap.put("ops", str4);
            if (str3 == null) {
                str3 = "";
            }
            hashMap.put("staff_id", str3);
            hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(i12));
            if (str5 != null && str5.length() > 0) {
                hashMap.put("trid", str5);
            }
            if (str6 != null && str6.length() > 0) {
                hashMap.put("season", str6.toString());
            }
            com.transsion.baselib.helper.a.f52514a.f("searchresult", hashMap);
        }

        public final void d(String str, String str2, String str3, String str4, int i11, int i12) {
            HashMap hashMap = new HashMap();
            if (str2 == null) {
                str2 = "";
            }
            hashMap.put("subject_id", str2);
            if (str == null) {
                str = "";
            }
            hashMap.put("group_id", str);
            hashMap.put("sequence", String.valueOf(i11));
            if (str4 == null) {
                str4 = "";
            }
            hashMap.put("ops", str4);
            if (str3 == null) {
                str3 = "";
            }
            hashMap.put("staff_id", str3);
            hashMap.put(NativeComponentConstants.KEY_COMPONENT_TYPE, String.valueOf(i12));
            if (a().length() > 0) {
                hashMap.put("trid", a());
            }
            com.transsion.baselib.helper.a.f52514a.a("searchresult", hashMap);
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b extends sg.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ SearchValuesFragment f60968d;

        b(SearchValuesFragment searchValuesFragment) {
            this.f60968d = searchValuesFragment;
        }

        public void a(String str, String str2) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.l(aVar, "search", "SearchValuesFragment --> postRequestResource --> failed to post request resources " + str2, false, 4, (Object) null);
            this.f60968d.p0().n((Object) null);
        }

        /* renamed from: e */
        public void c(PostEntity postEntity) {
            if (postEntity != null) {
                this.f60968d.p0().n(postEntity);
            }
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60969a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60969a = function1;
        }

        public final Function a() {
            return this.f60969a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f60969a.invoke(obj);
        }
    }

    private final g q0() {
        return (g) this.f60966h.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit s0(SearchValuesFragment searchValuesFragment, PostEntity postEntity) {
        Integer num;
        int i11;
        a.C0299a aVar = lg.a.f27369a;
        if (postEntity != null) {
            num = postEntity.getCount();
        } else {
            num = null;
        }
        a.C0299a.g(aVar, "Post request succeed " + postEntity + ", " + num, false, 2, (Object) null);
        if (postEntity != null && searchValuesFragment.f60964f == null) {
            a.C0299a.g(aVar, "count changed " + postEntity.getCount(), false, 2, (Object) null);
            int count = postEntity.getCount();
            if (count == null) {
                count = 0;
            }
            searchValuesFragment.f60964f = count;
            ResourcesRequestView resourcesRequestView = searchValuesFragment.f60965g;
            if (resourcesRequestView != null) {
                Integer count2 = postEntity.getCount();
                if (count2 != null) {
                    i11 = count2.intValue();
                } else {
                    i11 = 0;
                }
                resourcesRequestView.setCount(i11, false);
            }
        }
        return Unit.f74408a;
    }

    private final View t0() {
        String str;
        DrawableCenterTextView drawableCenterTextView;
        if (m.f34545a.e()) {
            View inflate = getLayoutInflater().inflate(R$layout.view_search_empty, (ViewGroup) null);
            ResourcesRequestView resourcesRequestView = (ResourcesRequestView) inflate.findViewById(R$id.resources_request);
            this.f60965g = resourcesRequestView;
            if (this.f60960b.length() > 10) {
                String substring = this.f60960b.substring(0, 10);
                Intrinsics.g(substring, "substring(...)");
                str = substring + "...";
            } else {
                str = this.f60960b;
            }
            String string = getString(R$string.search_value_no_result, str);
            Intrinsics.g(string, "getString(...)");
            resourcesRequestView.set(string);
            resourcesRequestView.setGray(true);
            w0(this.f60960b, true);
            h mViewBinding = resourcesRequestView.getMViewBinding();
            if (!(mViewBinding == null || (drawableCenterTextView = mViewBinding.f50352e) == null)) {
                drawableCenterTextView.setOnClickListener(new xq.a(this, resourcesRequestView));
            }
            Intrinsics.e(inflate);
            return inflate;
        }
        View inflate2 = getLayoutInflater().inflate(R$layout.view_search_no_network, (ViewGroup) null);
        AppCompatTextView appCompatTextView = (AppCompatTextView) inflate2.findViewById(R$id.tv_retry);
        ((TextView) inflate2.findViewById(R$id.tv_empty_tips)).setText(com.transsion.baseui.R$string.base_net_err);
        ((ImageView) inflate2.findViewById(R$id.iv_tips)).setImageResource(R$mipmap.ic_no_network);
        appCompatTextView.setVisibility(0);
        appCompatTextView.setOnClickListener(new xq.b(this));
        Intrinsics.e(inflate2);
        return inflate2;
    }

    /* access modifiers changed from: private */
    public static final void u0(SearchValuesFragment searchValuesFragment, ResourcesRequestView resourcesRequestView, View view) {
        e.f63736a.e(searchValuesFragment, NoticePermissionFrom.DETAIL_NO_RES);
        x0(searchValuesFragment, searchValuesFragment.f60960b, false, 2, (Object) null);
        Integer num = searchValuesFragment.f60964f;
        if (num != null) {
            Intrinsics.e(num);
            Integer valueOf = Integer.valueOf(num.intValue() + 1);
            searchValuesFragment.f60964f = valueOf;
            Intrinsics.e(valueOf);
            ResourcesRequestView.setCount$default(resourcesRequestView, valueOf.intValue(), false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void v0(SearchValuesFragment searchValuesFragment, View view) {
        searchValuesFragment.retryLoadData();
    }

    private final void w0(String str, boolean z10) {
        Integer num;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(CampaignEx.JSON_KEY_AD_Q, str);
        jsonObject.addProperty("before", Boolean.valueOf(z10));
        if (z10) {
            num = null;
        } else {
            num = this.f60964f;
        }
        this.f60964f = num;
        RequestBody.Companion companion = RequestBody.Companion;
        String jsonElement = jsonObject.toString();
        Intrinsics.g(jsonElement, "toString(...)");
        q0().f(vg.a.f27554a.a(), companion.create(jsonElement, MediaType.Companion.parse("application/json"))).E(qz.a.c()).subscribe(new b(this));
    }

    static /* synthetic */ void x0(SearchValuesFragment searchValuesFragment, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        searchValuesFragment.w0(str, z10);
    }

    /* access modifiers changed from: private */
    public static final g y0() {
        return (g) zg.c.f2522e.a().h(g.class);
    }

    public String getEmptyDescText() {
        String str;
        Context context = getContext();
        if (context != null) {
            str = context.getString(R$string.user_works_empty);
        } else {
            str = null;
        }
        String str2 = this.f60960b;
        return str + " \"" + str2 + "\"";
    }

    public View getEmptyView(boolean z10) {
        return t0();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        this.f60967i.j(this, new c(new d(this)));
    }

    public boolean isAudioShowNoNetworkLayout() {
        return false;
    }

    public boolean isMonitorNetworkState() {
        return true;
    }

    public boolean isShowPageStateLayoutTitle() {
        return false;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("searchresult", false, 2, (DefaultConstructorMarker) null);
    }

    public final String o0() {
        String string = qq.c.f63025a.b().getString("mCopyKeyWord", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f60961c = bundle.getString("mCopyKeyWord");
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        if (this.f60960b.length() < 30) {
            bundle.putString("mCopyKeyWord", this.f60960b);
        }
    }

    public final b0 p0() {
        return this.f60967i;
    }

    /* renamed from: r0 */
    public k getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        k c11 = k.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void retryLoadData() {
        SearchSubjectFragment searchSubjectFragment;
        if (this.f60959a == null) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof SearchSubjectFragment) {
                searchSubjectFragment = (SearchSubjectFragment) parentFragment;
            } else {
                searchSubjectFragment = null;
            }
            if (searchSubjectFragment != null) {
                searchSubjectFragment.E0("");
            }
        }
    }

    public void initViewData() {
    }

    public void initViewModel() {
    }
}
