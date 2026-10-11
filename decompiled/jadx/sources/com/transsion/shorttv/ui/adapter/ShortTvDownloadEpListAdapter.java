package com.transsion.shorttv.ui.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.widget.ShortTvDownloadEpItemView;
import java.util.ArrayList;
import java.util.List;
import js.d;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zr.b;

/* compiled from: source */
public final class ShortTvDownloadEpListAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f65319a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Subject f65320b;

    /* renamed from: c  reason: collision with root package name */
    private Function1 f65321c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsion/shorttv/ui/adapter/ShortTvDownloadEpListAdapter$EpisodeViewHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsion/shorttv/ui/widget/ShortTvDownloadEpItemView;", "view", "<init>", "(Lcom/transsion/shorttv/ui/widget/ShortTvDownloadEpItemView;)V", "a", "Lcom/transsion/shorttv/ui/widget/ShortTvDownloadEpItemView;", "f", "()Lcom/transsion/shorttv/ui/widget/ShortTvDownloadEpItemView;", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class EpisodeViewHolder extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final ShortTvDownloadEpItemView f65322a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public EpisodeViewHolder(ShortTvDownloadEpItemView shortTvDownloadEpItemView) {
            super(shortTvDownloadEpItemView);
            Intrinsics.h(shortTvDownloadEpItemView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            this.f65322a = shortTvDownloadEpItemView;
        }

        public final ShortTvDownloadEpItemView f() {
            return this.f65322a;
        }
    }

    /* access modifiers changed from: private */
    public static final void j(ShortTvDownloadEpListAdapter shortTvDownloadEpListAdapter, d dVar, View view) {
        Function1 function1 = shortTvDownloadEpListAdapter.f65321c;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(dVar.b()));
        }
    }

    public final List getData() {
        return this.f65319a;
    }

    public int getItemCount() {
        return this.f65319a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(EpisodeViewHolder episodeViewHolder, int i11) {
        Intrinsics.h(episodeViewHolder, "holder");
        d dVar = (d) this.f65319a.get(i11);
        episodeViewHolder.f().showIndex(dVar.b() + 1);
        episodeViewHolder.f().showLockedImg(b.f77580a.c(this.f65320b, dVar.a()));
        episodeViewHolder.f().setSelect(dVar.d());
        episodeViewHolder.f().showDownloadedImg(dVar.c());
        episodeViewHolder.f().setOnClickListener(new i(this, dVar));
    }

    /* renamed from: i */
    public void onBindViewHolder(EpisodeViewHolder episodeViewHolder, int i11, List list) {
        Intrinsics.h(episodeViewHolder, "holder");
        Intrinsics.h(list, "payloads");
        super.onBindViewHolder(episodeViewHolder, i11, list);
        if (!list.isEmpty()) {
            Object obj = list.get(0);
            if (obj instanceof d) {
                d dVar = (d) obj;
                episodeViewHolder.f().showLockedImg(b.f77580a.c(this.f65320b, dVar.a()));
                episodeViewHolder.f().setSelect(dVar.d());
                episodeViewHolder.f().showDownloadedImg(dVar.c());
            }
        }
    }

    /* renamed from: k */
    public EpisodeViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        Intrinsics.h(viewGroup, "parent");
        Context context = viewGroup.getContext();
        Intrinsics.g(context, "getContext(...)");
        ShortTvDownloadEpItemView shortTvDownloadEpItemView = new ShortTvDownloadEpItemView(context);
        shortTvDownloadEpItemView.useForDownloadList();
        shortTvDownloadEpItemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new EpisodeViewHolder(shortTvDownloadEpItemView);
    }

    public final void l(Function1 function1) {
        this.f65321c = function1;
    }

    public final void m(Subject subject) {
        this.f65320b = subject;
        notifyDataSetChanged();
    }
}
