package com.transsion.search_pugc.fragment.hot;

import android.os.Bundle;
import android.view.LayoutInflater;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.search_pugc.bean.HotRank;
import com.transsion.search_pugc.g;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rq.f;

@SourceDebugExtension
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0004R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/transsion/search_pugc/fragment/hot/SearchRankPagerFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lrq/f;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "a0", "(Landroid/view/LayoutInflater;)Lrq/f;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "b0", "lazyLoadData", "", "a", "Z", "hasReported", "", "b", "I", "rankIndex", "c", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class SearchRankPagerFragment extends BaseFragment<f> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f64578c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private boolean f64579a;

    /* renamed from: b  reason: collision with root package name */
    private int f64580b;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final SearchRankPagerFragment a(HotRank hotRank, int i11) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("hotRank", hotRank);
            bundle.putInt("index", i11);
            SearchRankPagerFragment searchRankPagerFragment = new SearchRankPagerFragment();
            searchRankPagerFragment.setArguments(bundle);
            return searchRankPagerFragment;
        }

        private a() {
        }
    }

    /* renamed from: a0 */
    public f getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        f c11 = f.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public final void b0() {
        HotRank hotRank;
        if (!this.f64579a) {
            Bundle arguments = getArguments();
            HotRank hotRank2 = null;
            if (arguments != null) {
                hotRank = (HotRank) arguments.getParcelable("hotRank");
            } else {
                hotRank = null;
            }
            if (hotRank instanceof HotRank) {
                hotRank2 = hotRank;
            }
            if (hotRank2 != null) {
                int i11 = 0;
                for (Object next : hotRank2.getVideos()) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.u();
                    }
                    g.f61110h.a(getContext()).s((UGCVideo) next, i11, hotRank2.getName(), this.f64580b);
                    i11 = i12;
                }
                this.f64579a = true;
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void initView(android.view.View r6, android.os.Bundle r7) {
        /*
            r5 = this;
            java.lang.String r7 = "view"
            kotlin.jvm.internal.Intrinsics.h(r6, r7)
            android.os.Bundle r6 = r5.getArguments()
            r7 = 0
            if (r6 == 0) goto L_0x0015
            java.lang.String r0 = "hotRank"
            android.os.Parcelable r6 = r6.getParcelable(r0)
            com.transsion.search_pugc.bean.HotRank r6 = (com.transsion.search_pugc.bean.HotRank) r6
            goto L_0x0016
        L_0x0015:
            r6 = r7
        L_0x0016:
            boolean r0 = r6 instanceof com.transsion.search_pugc.bean.HotRank
            if (r0 == 0) goto L_0x001b
            r7 = r6
        L_0x001b:
            if (r7 != 0) goto L_0x001e
            return
        L_0x001e:
            android.os.Bundle r6 = r5.getArguments()
            if (r6 == 0) goto L_0x002b
            java.lang.String r0 = "index"
            int r6 = r6.getInt(r0)
            goto L_0x002c
        L_0x002b:
            r6 = 0
        L_0x002c:
            r5.f64580b = r6
            java.util.List r6 = r7.getVideos()
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0039
            return
        L_0x0039:
            g4.a r6 = r5.getMViewBinding()
            rq.f r6 = (rq.f) r6
            java.lang.String r0 = "For you"
            if (r6 == 0) goto L_0x0085
            android.widget.ImageView r6 = r6.f63132c
            if (r6 == 0) goto L_0x0085
            java.lang.String r1 = r7.getCategory()
            int r2 = r1.hashCode()
            switch(r2) {
                case 74710533: goto L_0x0075;
                case 82650203: goto L_0x0069;
                case 984938536: goto L_0x005f;
                case 1215329543: goto L_0x0053;
                default: goto L_0x0052;
            }
        L_0x0052:
            goto L_0x007d
        L_0x0053:
            java.lang.String r2 = "Binge-watch"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x005c
            goto L_0x007d
        L_0x005c:
            int r1 = com.transsion.search.R$drawable.rank_type_tv
            goto L_0x0082
        L_0x005f:
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x0066
            goto L_0x007d
        L_0x0066:
            int r1 = com.transsion.search.R$drawable.rank_type_foryou
            goto L_0x0082
        L_0x0069:
            java.lang.String r2 = "Video"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0072
            goto L_0x007d
        L_0x0072:
            int r1 = com.transsion.search.R$drawable.rank_type_movie
            goto L_0x0082
        L_0x0075:
            java.lang.String r2 = "Music"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0080
        L_0x007d:
            int r1 = com.transsion.search.R$drawable.rank_type_movie
            goto L_0x0082
        L_0x0080:
            int r1 = com.transsion.search.R$drawable.rank_type_music
        L_0x0082:
            r6.setImageResource(r1)
        L_0x0085:
            g4.a r6 = r5.getMViewBinding()
            rq.f r6 = (rq.f) r6
            if (r6 == 0) goto L_0x00bc
            androidx.recyclerview.widget.RecyclerView r6 = r6.f63131b
            if (r6 == 0) goto L_0x00bc
            androidx.recyclerview.widget.LinearLayoutManager r1 = new androidx.recyclerview.widget.LinearLayoutManager
            android.content.Context r2 = r6.getContext()
            r1.<init>(r2)
            r6.setLayoutManager(r1)
            com.transsion.search_pugc.fragment.hot.adapter.g r1 = new com.transsion.search_pugc.fragment.hot.adapter.g
            java.lang.String r2 = r7.getName()
            int r3 = r5.f64580b
            java.lang.String r4 = r7.getCategory()
            boolean r0 = kotlin.jvm.internal.Intrinsics.c(r4, r0)
            r1.<init>(r2, r3, r0)
            java.util.List r7 = r7.getVideos()
            java.util.Collection r7 = (java.util.Collection) r7
            r1.n1(r7)
            r6.setAdapter(r1)
        L_0x00bc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.fragment.hot.SearchRankPagerFragment.initView(android.view.View, android.os.Bundle):void");
    }

    public void lazyLoadData() {
    }
}
