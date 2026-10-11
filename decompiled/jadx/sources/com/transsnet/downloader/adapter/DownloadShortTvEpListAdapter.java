package com.transsnet.downloader.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.mbridge.msdk.MBridgeConstans;
import com.transsnet.downloader.widget.DownloadShortTvEpItemView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import my.c;

/* compiled from: source */
public final class DownloadShortTvEpListAdapter extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    private final List f70525a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private Function1 f70526b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/transsnet/downloader/adapter/DownloadShortTvEpListAdapter$EpisodeViewHolder;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "Lcom/transsnet/downloader/widget/DownloadShortTvEpItemView;", "view", "<init>", "(Lcom/transsnet/downloader/widget/DownloadShortTvEpItemView;)V", "a", "Lcom/transsnet/downloader/widget/DownloadShortTvEpItemView;", "f", "()Lcom/transsnet/downloader/widget/DownloadShortTvEpItemView;", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class EpisodeViewHolder extends BaseViewHolder {

        /* renamed from: a  reason: collision with root package name */
        private final DownloadShortTvEpItemView f70527a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public EpisodeViewHolder(DownloadShortTvEpItemView downloadShortTvEpItemView) {
            super(downloadShortTvEpItemView);
            Intrinsics.h(downloadShortTvEpItemView, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            this.f70527a = downloadShortTvEpItemView;
        }

        public final DownloadShortTvEpItemView f() {
            return this.f70527a;
        }
    }

    /* access modifiers changed from: private */
    public static final void j(DownloadShortTvEpListAdapter downloadShortTvEpListAdapter, c cVar, View view) {
        Function1 function1 = downloadShortTvEpListAdapter.f70526b;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(cVar.a()));
        }
    }

    public final List getData() {
        return this.f70525a;
    }

    public int getItemCount() {
        return this.f70525a.size();
    }

    /* renamed from: h */
    public void onBindViewHolder(EpisodeViewHolder episodeViewHolder, int i11) {
        Intrinsics.h(episodeViewHolder, "holder");
        c cVar = (c) this.f70525a.get(i11);
        episodeViewHolder.f().showIndex(cVar.a() + 1);
        episodeViewHolder.f().showLockImg(!cVar.c());
        if (cVar.c()) {
            episodeViewHolder.f().setSelect(cVar.d());
            episodeViewHolder.f().showDownloadImg(cVar.b());
        }
        episodeViewHolder.f().setOnClickListener(new u(this, cVar));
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
                episodeViewHolder.f().showLockImg(!cVar.c());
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
        DownloadShortTvEpItemView downloadShortTvEpItemView = new DownloadShortTvEpItemView(context);
        downloadShortTvEpItemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return new EpisodeViewHolder(downloadShortTvEpItemView);
    }

    public final void l(Function1 function1) {
        this.f70526b = function1;
    }
}
