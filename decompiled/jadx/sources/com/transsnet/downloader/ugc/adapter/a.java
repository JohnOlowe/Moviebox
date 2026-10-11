package com.transsnet.downloader.ugc.adapter;

import android.widget.ImageView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.web.api.WebConstants;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 '2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\r\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR2\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/transsnet/downloader/ugc/adapter/a;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownload;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "", "", "newSelectedIds", "", "H1", "(Ljava/util/Set;)V", "newDisabledIds", "G1", "item", "", "E1", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownload;)Z", "holder", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownload;)V", "", "", "payloads", "C1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoDownload;Ljava/util/List;)V", "F", "Ljava/util/Set;", "selected", "G", "disabledIds", "Lkotlin/Function1;", "H", "Lkotlin/jvm/functions/Function1;", "D1", "()Lkotlin/jvm/functions/Function1;", "F1", "(Lkotlin/jvm/functions/Function1;)V", "getItemUniqueId", "I", "a", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class a extends BaseQuickAdapter {
    public static final C0771a I = new C0771a((DefaultConstructorMarker) null);
    private static final String J = "payload_select";
    private static final String K = "payload_disabled";
    private Set<String> F = SetsKt.f();
    private Set<String> G = SetsKt.f();
    private Function1<? super UGCVideoDownload, String> H;

    /* renamed from: com.transsnet.downloader.ugc.adapter.a$a  reason: collision with other inner class name */
    /* compiled from: source */
    public static final class C0771a {
        public /* synthetic */ C0771a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0771a() {
        }
    }

    public a() {
        super(R$layout.ugc_item_download, (List) null, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0056, code lost:
        if (r3 != null) goto L_0x006f;
     */
    /* renamed from: B1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void F(com.chad.library.adapter.base.viewholder.BaseViewHolder r9, com.transsion.ugcvideodetail.api.bean.UGCVideoDownload r10) {
        /*
            r8 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.h(r9, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.Intrinsics.h(r10, r0)
            kotlin.jvm.functions.Function1<? super com.transsion.ugcvideodetail.api.bean.UGCVideoDownload, java.lang.String> r0 = r8.H
            if (r0 == 0) goto L_0x0016
            java.lang.Object r0 = r0.invoke(r10)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x001a
        L_0x0016:
            java.lang.String r0 = r10.getUgcVideoId()
        L_0x001a:
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0028
            java.util.Set<java.lang.String> r3 = r8.F
            boolean r0 = r3.contains(r0)
            if (r0 == 0) goto L_0x0028
            r0 = r2
            goto L_0x0029
        L_0x0028:
            r0 = r1
        L_0x0029:
            boolean r3 = r8.E1(r10)
            int r4 = com.transsnet.downloader.R$id.ivCheck
            android.view.View r4 = r9.getView(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r4.setSelected(r0)
            r0 = r3 ^ 1
            r4.setEnabled(r0)
            int r0 = com.transsnet.downloader.R$id.tvTitle
            android.view.View r0 = r9.getView(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            java.lang.String r3 = r10.getEpTitle()
            r4 = 0
            java.lang.String r5 = ""
            if (r3 == 0) goto L_0x0059
            boolean r6 = kotlin.text.StringsKt.q0(r3)
            if (r6 != 0) goto L_0x0055
            goto L_0x0056
        L_0x0055:
            r3 = r4
        L_0x0056:
            if (r3 == 0) goto L_0x0059
            goto L_0x006f
        L_0x0059:
            java.lang.String r3 = r10.getTitle()
            if (r3 == 0) goto L_0x0060
            goto L_0x006f
        L_0x0060:
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource r3 = r10.getResource()
            if (r3 == 0) goto L_0x006a
            java.lang.String r4 = r3.getId()
        L_0x006a:
            if (r4 == 0) goto L_0x006e
            r3 = r4
            goto L_0x006f
        L_0x006e:
            r3 = r5
        L_0x006f:
            r0.setText(r3)
            int r0 = com.transsnet.downloader.R$id.tvSize
            android.view.View r0 = r9.getView(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource r3 = r10.getResource()
            r6 = 0
            if (r3 == 0) goto L_0x008d
            java.lang.Long r3 = r3.getSize()
            if (r3 == 0) goto L_0x008d
            long r3 = r3.longValue()
            goto L_0x008e
        L_0x008d:
            r3 = r6
        L_0x008e:
            java.lang.String r2 = oh.b.a(r3, r2)
            r0.setText(r2)
            int r0 = com.transsnet.downloader.R$id.tvDurationTag
            android.view.View r0 = r9.getView(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource r2 = r10.getResource()
            if (r2 == 0) goto L_0x00a7
            long r6 = r2.getDuration()
        L_0x00a7:
            java.lang.String r2 = com.transsion.baseui.util.TimeUtilKt.q(r6)
            r0.setText(r2)
            ej.f$a r0 = ej.f.f61182a
            android.content.Context r2 = r8.getContext()
            ej.f$b r0 = r0.m(r2)
            com.transsion.moviedetailapi.bean.Cover r2 = r10.getCover()
            if (r2 == 0) goto L_0x00c4
            java.lang.String r2 = r2.getUrl()
            if (r2 != 0) goto L_0x00c5
        L_0x00c4:
            r2 = r5
        L_0x00c5:
            ej.f$b r0 = r0.g(r2)
            com.transsion.moviedetailapi.bean.Cover r2 = r10.getCover()
            if (r2 == 0) goto L_0x00d5
            java.lang.String r2 = r2.getThumbnail()
            if (r2 != 0) goto L_0x00d6
        L_0x00d5:
            r2 = r5
        L_0x00d6:
            ej.f$b r0 = r0.l(r2)
            int r2 = com.transsnet.downloader.R$id.ivCover
            android.view.View r2 = r9.getView(r2)
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            r0.d(r2)
            java.lang.String r10 = r10.getCorner()
            int r0 = com.transsnet.downloader.R$id.tvLanguageTag
            android.view.View r9 = r9.getView(r0)
            android.widget.TextView r9 = (android.widget.TextView) r9
            if (r10 == 0) goto L_0x00f4
            r5 = r10
        L_0x00f4:
            r9.setText(r5)
            if (r10 == 0) goto L_0x00ff
            boolean r10 = kotlin.text.StringsKt.q0(r10)
            if (r10 == 0) goto L_0x0101
        L_0x00ff:
            r1 = 8
        L_0x0101:
            r9.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsnet.downloader.ugc.adapter.a.F(com.chad.library.adapter.base.viewholder.BaseViewHolder, com.transsion.ugcvideodetail.api.bean.UGCVideoDownload):void");
    }

    /* access modifiers changed from: protected */
    /* renamed from: C1 */
    public void G(BaseViewHolder baseViewHolder, UGCVideoDownload uGCVideoDownload, List<? extends Object> list) {
        String str;
        boolean z10;
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCVideoDownload, WebConstants.FIELD_ITEM);
        Intrinsics.h(list, "payloads");
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.ivCheck);
        if (!list.isEmpty()) {
            if (list.contains(J)) {
                Function1<? super UGCVideoDownload, String> function1 = this.H;
                if (function1 == null || (str = (String) function1.invoke(uGCVideoDownload)) == null) {
                    str = uGCVideoDownload.getUgcVideoId();
                }
                if (str == null || !this.F.contains(str)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                imageView.setSelected(z10);
            }
            if (list.contains(K)) {
                imageView.setEnabled(true ^ E1(uGCVideoDownload));
            }
            if (list.contains(J) || list.contains(K)) {
                return;
            }
        }
        super.G(baseViewHolder, uGCVideoDownload, list);
    }

    public final Function1<UGCVideoDownload, String> D1() {
        return this.H;
    }

    public final boolean E1(UGCVideoDownload uGCVideoDownload) {
        String str;
        Intrinsics.h(uGCVideoDownload, WebConstants.FIELD_ITEM);
        Function1<? super UGCVideoDownload, String> function1 = this.H;
        if (function1 == null || (str = (String) function1.invoke(uGCVideoDownload)) == null) {
            str = uGCVideoDownload.getUgcVideoId();
        }
        if (str == null || !this.G.contains(str)) {
            return false;
        }
        return true;
    }

    public final void F1(Function1<? super UGCVideoDownload, String> function1) {
        this.H = function1;
    }

    public final void G1(Set<String> set) {
        String str;
        Intrinsics.h(set, "newDisabledIds");
        Set<String> set2 = this.G;
        if (set2 != set) {
            Iterable iterable = set2;
            Iterable iterable2 = set;
            Set<String> J0 = CollectionsKt.J0(CollectionsKt.X0(iterable, iterable2), CollectionsKt.o0(iterable, iterable2));
            this.G = set;
            if (!J0.isEmpty()) {
                for (String str2 : J0) {
                    Iterator<Object> it = getData().iterator();
                    int i11 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i11 = -1;
                            break;
                        }
                        UGCVideoDownload uGCVideoDownload = (UGCVideoDownload) it.next();
                        Function1<? super UGCVideoDownload, String> function1 = this.H;
                        if (function1 == null || (str = (String) function1.invoke(uGCVideoDownload)) == null) {
                            str = uGCVideoDownload.getUgcVideoId();
                        }
                        if (Intrinsics.c(str, str2)) {
                            break;
                        }
                        i11++;
                    }
                    if (i11 >= 0) {
                        notifyItemChanged(i11, K);
                    }
                }
            }
        }
    }

    public final void H1(Set<String> set) {
        String str;
        Intrinsics.h(set, "newSelectedIds");
        Set<String> set2 = this.F;
        if (set2 != set) {
            Iterable iterable = set2;
            Iterable iterable2 = set;
            Set<String> J0 = CollectionsKt.J0(CollectionsKt.X0(iterable, iterable2), CollectionsKt.o0(iterable, iterable2));
            this.F = set;
            if (!J0.isEmpty()) {
                for (String str2 : J0) {
                    Iterator<Object> it = getData().iterator();
                    int i11 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i11 = -1;
                            break;
                        }
                        UGCVideoDownload uGCVideoDownload = (UGCVideoDownload) it.next();
                        Function1<? super UGCVideoDownload, String> function1 = this.H;
                        if (function1 == null || (str = (String) function1.invoke(uGCVideoDownload)) == null) {
                            str = uGCVideoDownload.getUgcVideoId();
                        }
                        if (Intrinsics.c(str, str2)) {
                            break;
                        }
                        i11++;
                    }
                    if (i11 >= 0) {
                        notifyItemChanged(i11, J);
                    }
                }
            }
        }
    }
}
