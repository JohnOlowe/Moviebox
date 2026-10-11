package com.transsion.home.adapter.trending.provider;

import android.net.Uri;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import bg.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.google.android.flexbox.d;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$drawable;
import com.transsion.home.R$id;
import com.transsion.home.adapter.trending.adapter.a;
import com.transsion.moviedetailapi.bean.ExplainBean;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.web.api.WebConstants;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: source */
public abstract class b extends BaseItemProvider {
    /* access modifiers changed from: private */
    public static final void B(b bVar, a aVar, Subject subject, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        bVar.C(view, (ExplainBean) CollectionsKt.l0(aVar.getData(), i11), subject);
    }

    private final void C(View view, ExplainBean explainBean, Subject subject) {
        String deeplink;
        Uri g11;
        if (explainBean != null && (deeplink = explainBean.getDeeplink()) != null && (g11 = com.transsion.baselib.helper.b.f52516a.g(Uri.parse(deeplink))) != null) {
            String queryParameter = g11.getQueryParameter(NativeComponentConstants.KEY_COMPONENT_TYPE);
            if (queryParameter == null) {
                queryParameter = g11.getPath();
            }
            Navigator c11 = TheRouter.c(queryParameter);
            Set<String> keySet = c11.m().keySet();
            Intrinsics.g(keySet, "keySet(...)");
            for (String str : keySet) {
                Intrinsics.e(str);
                if (StringsKt.c0(str, "/movie/detail", false, 2, (Object) null) || StringsKt.c0(str, "/playvideo/detail", false, 2, (Object) null)) {
                    c11.K("ops", z("EXP", explainBean.getType(), subject));
                }
                c11.K(str, c11.m().getString(str));
            }
            Navigator.x(c11, view.getContext(), (c) null, 2, (Object) null);
        }
    }

    private final String z(String str, String str2, Subject subject) {
        String str3;
        JSONObject jSONObject;
        String ops;
        String str4 = null;
        if (subject != null) {
            try {
                str3 = subject.getOps();
            } catch (Exception e11) {
                e11.printStackTrace();
                if (subject != null) {
                    str4 = subject.getOps();
                }
                return str4;
            }
        } else {
            str3 = null;
        }
        if (str3 != null) {
            if (str3.length() != 0) {
                if (subject == null || (ops = subject.getOps()) == null) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(ops);
                }
                jSONObject.put("rec_type", str);
                jSONObject.put("label", str2);
                return jSONObject.toString();
            }
        }
        jSONObject = new JSONObject();
        jSONObject.put("rec_type", str);
        jSONObject.put("label", str2);
        return jSONObject.toString();
    }

    public final void A(BaseViewHolder baseViewHolder, Subject subject) {
        String postTitle;
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(subject, WebConstants.FIELD_ITEM);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) baseViewHolder.getViewOrNull(R$id.post_title_container);
        if (linearLayoutCompat != null) {
            String postTitle2 = subject.getPostTitle();
            if (postTitle2 == null || postTitle2.length() == 0 || ((postTitle = subject.getPostTitle()) != null && StringsKt.W(postTitle, "Trailer-", false, 2, (Object) null))) {
                jg.c.g(linearLayoutCompat);
                View viewOrNull = baseViewHolder.getViewOrNull(R$id.tag_divider);
                if (viewOrNull != null) {
                    jg.c.g(viewOrNull);
                }
            } else {
                jg.c.k(linearLayoutCompat);
                View viewOrNull2 = baseViewHolder.getViewOrNull(R$id.tag_divider);
                if (viewOrNull2 != null) {
                    jg.c.k(viewOrNull2);
                }
            }
        }
        AppCompatTextView appCompatTextView = (AppCompatTextView) baseViewHolder.getViewOrNull(R$id.postTitle);
        if (appCompatTextView != null) {
            appCompatTextView.setText(subject.getPostTitle());
        }
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getViewOrNull(R$id.tag_list);
        if (recyclerView != null) {
            Collection explains = subject.getExplains();
            if (explains == null || explains.isEmpty()) {
                jg.c.g(recyclerView);
                View viewOrNull3 = baseViewHolder.getViewOrNull(R$id.tag_divider);
                if (viewOrNull3 != null) {
                    jg.c.g(viewOrNull3);
                    return;
                }
                return;
            }
            jg.c.k(recyclerView);
            List<ExplainBean> explains2 = subject.getExplains();
            if (explains2 != null) {
                FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(recyclerView.getContext());
                if (recyclerView.getItemDecorationCount() == 0) {
                    d dVar = new d(recyclerView.getContext());
                    dVar.i(androidx.core.content.b.getDrawable(recyclerView.getContext(), R$drawable.divider_flexbox));
                    recyclerView.addItemDecoration(dVar);
                }
                flexboxLayoutManager.b0(0);
                flexboxLayoutManager.d0(1);
                flexboxLayoutManager.c0(0);
                recyclerView.setLayoutManager(flexboxLayoutManager);
                a aVar = new a(explains2);
                aVar.w1(new a(this, aVar, subject));
                recyclerView.setAdapter(aVar);
            }
        }
    }
}
