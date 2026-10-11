/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.fragment.values;

import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.b0;
import bk.h;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$mipmap;
import com.transsion.baseui.fragment.PageStatusFragment;
import com.transsion.baseui.widget.ResourcesRequestView;
import com.transsion.publish.model.PostEntity;
import com.transsion.pushapi.NoticePermissionFrom;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$string;
import com.transsion.search.fragment.SearchSubjectFragment;
import com.transsion.search.fragment.values.SearchValuesFragment$a;
import com.transsion.search.fragment.values.SearchValuesFragment$b;
import com.transsion.search.fragment.values.SearchValuesFragment$c;
import hj.b;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import nh.m;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion;
import qq.c;
import rq.k;
import tp.e;
import vg.a;
import xq.d;
import yq.g;

public final class SearchValuesFragment
extends PageStatusFragment {
    public static final SearchValuesFragment$a j;
    private static String k;
    private List a;
    private String b;
    private String c;
    private int d;
    private final List e;
    private Integer f;
    private ResourcesRequestView g;
    private final Lazy h;
    private final b0 i;

    static {
        SearchValuesFragment$a searchValuesFragment$a;
        j = searchValuesFragment$a = new SearchValuesFragment$a(null);
        k = "";
    }

    public SearchValuesFragment() {
        Object object = "";
        this.b = object;
        this.c = object;
        this.d = 1;
        object = new ArrayList();
        this.e = object;
        object = new xq.c();
        this.h = object = LazyKt.b((Function0)object);
        this.i = object = new b0();
    }

    public static /* synthetic */ void j0(SearchValuesFragment searchValuesFragment, ResourcesRequestView resourcesRequestView, View view) {
        SearchValuesFragment.u0(searchValuesFragment, resourcesRequestView, view);
    }

    public static /* synthetic */ g k0() {
        return SearchValuesFragment.y0();
    }

    public static /* synthetic */ void l0(SearchValuesFragment searchValuesFragment, View view) {
        SearchValuesFragment.v0(searchValuesFragment, view);
    }

    public static /* synthetic */ Unit m0(SearchValuesFragment searchValuesFragment, PostEntity postEntity) {
        return SearchValuesFragment.s0(searchValuesFragment, postEntity);
    }

    public static final /* synthetic */ String n0() {
        return k;
    }

    private final g q0() {
        return (g)this.h.getValue();
    }

    private static final Unit s0(SearchValuesFragment object, PostEntity object2) {
        Object object3 = lg.a.a;
        Object object4 = object2 != null ? ((PostEntity)object2).getCount() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Post request succeed ");
        stringBuilder.append(object2);
        String string2 = ", ";
        stringBuilder.append(string2);
        stringBuilder.append(object4);
        object4 = stringBuilder.toString();
        stringBuilder = null;
        int n8 = 2;
        a$a.g((a$a)object3, (String)object4, false, n8, null);
        if (object2 != null && (object4 = ((SearchValuesFragment)object).f) == null) {
            object4 = ((PostEntity)object2).getCount();
            StringBuilder stringBuilder2 = new StringBuilder();
            String string3 = "count changed ";
            stringBuilder2.append(string3);
            stringBuilder2.append(object4);
            object4 = stringBuilder2.toString();
            a$a.g((a$a)object3, (String)object4, false, n8, null);
            object3 = ((PostEntity)object2).getCount();
            if (object3 == null) {
                object3 = 0;
            }
            ((SearchValuesFragment)object).f = object3;
            object = ((SearchValuesFragment)object).g;
            if (object != null) {
                int n9;
                if ((object2 = ((PostEntity)object2).getCount()) != null) {
                    n9 = (Integer)object2;
                } else {
                    n9 = 0;
                    object2 = null;
                }
                ((ResourcesRequestView)object).setCount(n9, false);
            }
        }
        return Unit.a;
    }

    private final View t0() {
        boolean bl = true;
        Object object = m.a;
        boolean n8 = ((m)object).e();
        Object object2 = null;
        int n9 = 0;
        View view = null;
        if (n8) {
            int n10;
            object = this.getLayoutInflater();
            int n11 = R$layout.view_search_empty;
            object = ((LayoutInflater)object).inflate(n11, null);
            n9 = R$id.resources_request;
            view = (ResourcesRequestView)((View)object).findViewById(n9);
            this.g = view;
            String string2 = this.b;
            n11 = string2.length();
            if (n11 > (n10 = 10)) {
                string2 = this.b.substring(0, n10);
                Intrinsics.g(string2, "substring(...)");
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append("...");
                string2 = stringBuilder.toString();
            } else {
                string2 = this.b;
            }
            n10 = R$string.search_value_no_result;
            Object[] objectArray = new Object[bl];
            objectArray[0] = string2;
            object2 = this.getString(n10, objectArray);
            string2 = "getString(...)";
            Intrinsics.g(object2, string2);
            ((ResourcesRequestView)view).set((String)object2);
            ((ResourcesRequestView)view).setGray(bl);
            object2 = this.b;
            this.w0((String)object2, bl);
            Object object3 = ((ResourcesRequestView)view).getMViewBinding();
            if (object3 != null && (object3 = ((h)object3).e) != null) {
                object2 = new xq.a(this, (ResourcesRequestView)view);
                ((View)object3).setOnClickListener((View.OnClickListener)object2);
            }
            Intrinsics.e(object);
            return object;
        }
        Object object4 = this.getLayoutInflater();
        int n12 = R$layout.view_search_no_network;
        object4 = ((LayoutInflater)object4).inflate(n12, null);
        int n13 = R$id.tv_empty_tips;
        object = (TextView)((View)object4).findViewById(n13);
        n9 = R$id.iv_tips;
        view = (ImageView)((View)object4).findViewById(n9);
        int n14 = R$id.tv_retry;
        AppCompatTextView appCompatTextView = (AppCompatTextView)((View)object4).findViewById(n14);
        int n15 = com.transsion.baseui.R$string.base_net_err;
        ((TextView)object).setText(n15);
        int n16 = R$mipmap.ic_no_network;
        ((ImageView)view).setImageResource(n16);
        appCompatTextView.setVisibility(0);
        object = new xq.b(this);
        appCompatTextView.setOnClickListener((View.OnClickListener)object);
        Intrinsics.e(object4);
        return object4;
    }

    private static final void u0(SearchValuesFragment searchValuesFragment, ResourcesRequestView resourcesRequestView, View object) {
        object = tp.e.a;
        NoticePermissionFrom noticePermissionFrom = NoticePermissionFrom.DETAIL_NO_RES;
        ((e)object).e(searchValuesFragment, noticePermissionFrom);
        object = searchValuesFragment.b;
        noticePermissionFrom = null;
        int n8 = 2;
        SearchValuesFragment.x0(searchValuesFragment, (String)object, false, n8, null);
        object = searchValuesFragment.f;
        if (object != null) {
            Intrinsics.e(object);
            int n9 = (Integer)object + 1;
            searchValuesFragment.f = object = Integer.valueOf(n9);
            Intrinsics.e(object);
            int n10 = (Integer)object;
            ResourcesRequestView.setCount$default(resourcesRequestView, n10, false, n8, null);
        }
    }

    private static final void v0(SearchValuesFragment searchValuesFragment, View view) {
        searchValuesFragment.retryLoadData();
    }

    private final void w0(String object, boolean bl) {
        Object object2 = new JsonObject();
        ((JsonObject)object2).addProperty("q", (String)object);
        object = bl;
        String string2 = "before";
        ((JsonObject)object2).addProperty(string2, (Boolean)object);
        object = bl ? null : this.f;
        this.f = object;
        object = RequestBody.Companion;
        Object object3 = ((JsonElement)object2).toString();
        Intrinsics.g(object3, "toString(...)");
        object2 = MediaType.Companion.parse("application/json");
        object = ((RequestBody$Companion)object).create((String)object3, (MediaType)object2);
        object3 = this.q0();
        object2 = vg.a.a.a();
        object = object3.f((String)object2, (RequestBody)object);
        object3 = qz.a.c();
        object = ((j)object).E((Scheduler)object3);
        object3 = new SearchValuesFragment$b(this);
        ((j)object).subscribe((o)object3);
    }

    static /* synthetic */ void x0(SearchValuesFragment searchValuesFragment, String string2, boolean bl, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            bl = false;
        }
        searchValuesFragment.w0(string2, bl);
    }

    private static final g y0() {
        return (g)zg.c.e.a().h(g.class);
    }

    public String getEmptyDescText() {
        Object object = this.getContext();
        if (object != null) {
            int n8 = R$string.user_works_empty;
            object = ((Context)object).getString(n8);
        } else {
            object = null;
        }
        String string2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" \"");
        stringBuilder.append(string2);
        stringBuilder.append("\"");
        return stringBuilder.toString();
    }

    public View getEmptyView(boolean bl) {
        return this.t0();
    }

    public String getPageStateLayoutTitle() {
        return "";
    }

    public void initListener() {
        b0 b02 = this.i;
        d d9 = new d(this);
        SearchValuesFragment$c searchValuesFragment$c = new SearchValuesFragment$c(d9);
        b02.j(this, searchValuesFragment$c);
    }

    public void initViewData() {
    }

    public void initViewModel() {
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

    public b newLogViewConfig() {
        b b9 = new b("searchresult", false, 2, null);
        return b9;
    }

    public final String o0() {
        Object object = qq.c.a.b();
        String string2 = "mCopyKeyWord";
        Object object2 = "";
        if ((object = ((MMKV)object).getString(string2, (String)object2)) != null) {
            object2 = object;
        }
        return object2;
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        if (object != null) {
            String string2 = "mCopyKeyWord";
            this.c = object = ((BaseBundle)object).getString(string2);
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        String string2 = this.b;
        int n8 = string2.length();
        int n9 = 30;
        if (n8 < n9) {
            string2 = "mCopyKeyWord";
            String string3 = this.b;
            bundle.putString(string2, string3);
        }
    }

    public final b0 p0() {
        return this.i;
    }

    public k r0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = rq.k.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void retryLoadData() {
        boolean bl;
        Object object = this.a;
        if (object == null && (object = (bl = (object = this.getParentFragment()) instanceof SearchSubjectFragment) ? (SearchSubjectFragment)object : null) != null) {
            String string2 = "";
            ((SearchSubjectFragment)object).E0(string2);
        }
    }
}

