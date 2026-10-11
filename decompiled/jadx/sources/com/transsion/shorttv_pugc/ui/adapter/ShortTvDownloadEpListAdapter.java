package com.transsion.shorttv_pugc.ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.shorttv_pugc.ui.widget.ShortTvDownloadEpItemView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ot.c;

/* compiled from: source */
public final class ShortTvDownloadEpListAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f66215a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Function1 f66216b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/shorttv_pugc/ui/adapter/ShortTvDownloadEpListAdapter$EpisodeViewHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/shorttv_pugc/ui/widget/ShortTvDownloadEpItemView;", "view", "<init>", "(Lcom/transsion/shorttv_pugc/ui/widget/ShortTvDownloadEpItemView;)V", "a", "Lcom/transsion/shorttv_pugc/ui/widget/ShortTvDownloadEpItemView;", "f", "()Lcom/transsion/shorttv_pugc/ui/widget/ShortTvDownloadEpItemView;", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class EpisodeViewHolder extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final ShortTvDownloadEpItemView f66217a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public EpisodeViewHolder(ShortTvDownloadEpItemView shortTvDownloadEpItemView) {
            super(shortTvDownloadEpItemView);
            Intrinsics.h(shortTvDownloadEpItemView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            this.f66217a = shortTvDownloadEpItemView;
        }

        public final ShortTvDownloadEpItemView f() {
            return this.f66217a;
        }
    }

    /* access modifiers changed from: private */
    public static final void j(ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter, c cVar, View view) {
        Function1 function1 = shortTvDownloadEpListAdapter.f66216b;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(cVar.a()));
        }
    }

    public final List getData() {
        return this.f66215a;
    }

    public int getItemCount() {
        return this.f66215a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(EpisodeViewHolder episodeViewHolder, int i11) {
        Intrinsics.h(episodeViewHolder, "holder");
        c cVar = (c) this.f66215a.get(i11);
        episodeViewHolder.f().showIndex(cVar.a() + 1);
        episodeViewHolder.f().showDownloadLockImg(!cVar.c());
        if (cVar.c()) {
            episodeViewHolder.f().setSelect(cVar.d());
            episodeViewHolder.f().showDownloadImg(cVar.b());
        }
        episodeViewHolder.f().setOnClickListener(new f(this, cVar));
    }

    /* renamed from: i */
    public void onBindViewHolder(EpisodeViewHolder episodeViewHolder, int i11, List list) {
        Intrinsics.h(episodeViewHolder, "holder");
        Intrinsics.h(list, "payloads");
        super.onBindViewHolder(episodeViewHolder, i11, list);
        if (!list.isEmpty()) {
            Object obj = list.get(0);
            if (obj instanceof c) {
                c cVar = (c) obj;
                episodeViewHolder.f().showDownloadLockImg(!cVar.c());
                if (cVar.c()) {
                    episodeViewHolder.f().setSelect(cVar.d());
                    episodeViewHolder.f().showDownloadImg(cVar.b());
                }
            }
        }
    }

    /* renamed from: k */
    public EpisodeViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        Context context = viewGroup.getContext();
        Intrinsics.g(context, "getContext(...)");
        ShortTvDownloadEpItemView shortTvDownloadEpItemView = new ShortTvDownloadEpItemView(context);
        shortTvDownloadEpItemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new EpisodeViewHolder(shortTvDownloadEpItemView);
    }

    public final void l(Function1 function1) {
        this.f66216b = function1;
    }
}
