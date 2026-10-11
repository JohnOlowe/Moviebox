/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownload;
import com.transsion.ugcvideodetail.api.bean.UGCVideoDownloadResource;
import com.transsnet.downloader.R$id;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.ugc.adapter.a$a;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oh.b;

public final class a
extends BaseQuickAdapter {
    public static final a$a I;
    private static final String J = "payload_select";
    private static final String K = "payload_disabled";
    private Set F;
    private Set G;
    private Function1 H;

    static {
        a$a a$a;
        I = a$a = new a$a(null);
    }

    public a() {
        Set set;
        int n8 = R$layout.ugc_item_download;
        super(n8, null, 2, null);
        this.F = set = SetsKt.f();
        this.G = set = SetsKt.f();
    }

    protected void B1(BaseViewHolder object, UGCVideoDownload object2) {
        boolean bl;
        Object object3;
        Object object4;
        int n8;
        int n9;
        int n10;
        Object object5;
        block15: {
            Object object6;
            block14: {
                Intrinsics.h(object, "holder");
                Intrinsics.h(object2, "item");
                object5 = this.H;
                if (object5 == null || (object5 = (String)object5.invoke(object2)) == null) {
                    object5 = ((UGCVideo)object2).getUgcVideoId();
                }
                n10 = 0;
                n9 = 1;
                if (object5 != null && (n8 = (object4 = this.F).contains(object5)) != 0) {
                    n8 = n9;
                } else {
                    n8 = 0;
                    object5 = null;
                }
                int n11 = this.E1((UGCVideoDownload)object2);
                int n12 = R$id.ivCheck;
                object6 = (ImageView)((BaseViewHolder)object).getView(n12);
                ((ImageView)object6).setSelected(n8 != 0);
                n8 = n11 ^ 1;
                ((View)object6).setEnabled(n8 != 0);
                n8 = R$id.tvTitle;
                object5 = (TextView)((BaseViewHolder)object).getView(n8);
                object4 = ((UGCVideo)object2).getEpTitle();
                n12 = 0;
                object6 = null;
                object3 = "";
                if (object4 == null) break block14;
                boolean bl2 = StringsKt.q0((CharSequence)object4);
                if (bl2) {
                    boolean bl3 = false;
                    object4 = null;
                }
                if (object4 != null) break block15;
            }
            if ((object4 = ((UGCVideo)object2).getTitle()) == null) {
                object4 = ((UGCVideoDownload)object2).getResource();
                if (object4 != null) {
                    object6 = ((UGCVideoDownloadResource)object4).getId();
                }
                object4 = object6 != null ? object6 : object3;
            }
        }
        ((TextView)object5).setText((CharSequence)object4);
        n8 = R$id.tvSize;
        object5 = (TextView)((BaseViewHolder)object).getView(n8);
        object4 = ((UGCVideoDownload)object2).getResource();
        long l8 = 0L;
        long l9 = object4 != null && (object4 = ((UGCVideoDownloadResource)object4).getSize()) != null ? (Long)object4 : l8;
        Object object7 = b.a(l9, n9);
        ((TextView)object5).setText((CharSequence)object7);
        n8 = R$id.tvDurationTag;
        object5 = (TextView)((BaseViewHolder)object).getView(n8);
        object7 = ((UGCVideoDownload)object2).getResource();
        if (object7 != null) {
            l8 = ((UGCVideoDownloadResource)object7).getDuration();
        }
        object7 = TimeUtilKt.q(l8);
        ((TextView)object5).setText((CharSequence)object7);
        object5 = f.a;
        object7 = this.getContext();
        object5 = ((f$a)object5).m((Context)object7);
        object7 = ((UGCVideo)object2).getCover();
        if (object7 == null || (object7 = ((Cover)object7).getUrl()) == null) {
            object7 = object3;
        }
        object5 = ((f$b)object5).g((String)object7);
        object7 = ((UGCVideo)object2).getCover();
        if (object7 == null || (object7 = ((Cover)object7).getThumbnail()) == null) {
            object7 = object3;
        }
        object5 = ((f$b)object5).l((String)object7);
        n9 = R$id.ivCover;
        object7 = (ImageView)((BaseViewHolder)object).getView(n9);
        ((f$b)object5).d((ImageView)object7);
        object2 = ((UGCVideo)object2).getCorner();
        n8 = R$id.tvLanguageTag;
        object = (TextView)((BaseViewHolder)object).getView(n8);
        if (object2 != null) {
            object3 = object2;
        }
        ((TextView)object).setText((CharSequence)object3);
        if (object2 == null || (bl = StringsKt.q0((CharSequence)object2))) {
            n10 = 8;
        }
        ((View)object).setVisibility(n10);
    }

    protected void C1(BaseViewHolder baseViewHolder, UGCVideoDownload uGCVideoDownload, List list2) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(uGCVideoDownload, "item");
        Intrinsics.h(list2, "payloads");
        int n8 = R$id.ivCheck;
        ImageView imageView = (ImageView)baseViewHolder.getView(n8);
        Object object = list2;
        object = list2;
        boolean bl = object.isEmpty();
        if (!bl) {
            boolean bl2;
            Object object2;
            object = J;
            boolean bl3 = list2.contains(object);
            boolean bl4 = true;
            if (bl3) {
                Set set;
                object2 = this.H;
                if (object2 == null || (object2 = (String)object2.invoke(uGCVideoDownload)) == null) {
                    object2 = uGCVideoDownload.getUgcVideoId();
                }
                if (object2 != null && (bl3 = (set = this.F).contains(object2))) {
                    bl3 = bl4;
                } else {
                    bl3 = false;
                    object2 = null;
                }
                imageView.setSelected(bl3);
            }
            if (bl2 = list2.contains(object2 = K)) {
                bl2 = this.E1(uGCVideoDownload);
                imageView.setEnabled(bl4 ^= bl2);
            }
            if ((n8 = (int)(list2.contains(object) ? 1 : 0)) != 0 || (n8 = (int)(list2.contains(object2) ? 1 : 0)) != 0) {
                return;
            }
        }
        super.G(baseViewHolder, uGCVideoDownload, list2);
    }

    public final Function1 D1() {
        return this.H;
    }

    public final boolean E1(UGCVideoDownload object) {
        boolean bl;
        Intrinsics.h(object, "item");
        Object object2 = this.H;
        if (object2 == null || (object2 = (String)object2.invoke(object)) == null) {
            object2 = ((UGCVideo)object).getUgcVideoId();
        }
        if (object2 != null && (bl = (object = this.G).contains(object2))) {
            bl = true;
        } else {
            bl = false;
            object = null;
        }
        return bl;
    }

    public final void F1(Function1 function1) {
        this.H = function1;
    }

    public final void G1(Set object) {
        boolean bl;
        Intrinsics.h(object, "newDisabledIds");
        Object object2 = this.G;
        if (object2 == object) {
            return;
        }
        object2 = (Iterable)object2;
        Object object3 = object;
        object3 = (Iterable)object;
        Iterable iterable = CollectionsKt.X0((Iterable)object2, (Iterable)object3);
        object2 = CollectionsKt.o0((Iterable)object2, (Iterable)object3);
        object2 = CollectionsKt.J0(iterable, (Iterable)object2);
        this.G = object;
        boolean bl2 = object2.isEmpty();
        if (bl2) {
            return;
        }
        object = object2.iterator();
        while (bl = object.hasNext()) {
            int n8;
            block6: {
                boolean bl3;
                object2 = (String)object.next();
                object3 = this.getData().iterator();
                n8 = 0;
                iterable = null;
                while (bl3 = object3.hasNext()) {
                    UGCVideoDownload uGCVideoDownload = (UGCVideoDownload)object3.next();
                    Object object4 = this.H;
                    if (object4 == null || (object4 = (String)object4.invoke(uGCVideoDownload)) == null) {
                        object4 = uGCVideoDownload.getUgcVideoId();
                    }
                    if (!(bl3 = Intrinsics.c(object4, object2))) {
                        ++n8;
                        continue;
                    }
                    break block6;
                }
                n8 = -1;
            }
            if (n8 < 0) continue;
            object2 = K;
            this.notifyItemChanged(n8, object2);
        }
    }

    public final void H1(Set object) {
        boolean bl;
        Intrinsics.h(object, "newSelectedIds");
        Object object2 = this.F;
        if (object2 == object) {
            return;
        }
        object2 = (Iterable)object2;
        Object object3 = object;
        object3 = (Iterable)object;
        Iterable iterable = CollectionsKt.X0((Iterable)object2, (Iterable)object3);
        object2 = CollectionsKt.o0((Iterable)object2, (Iterable)object3);
        object2 = CollectionsKt.J0(iterable, (Iterable)object2);
        this.F = object;
        boolean bl2 = object2.isEmpty();
        if (bl2) {
            return;
        }
        object = object2.iterator();
        while (bl = object.hasNext()) {
            int n8;
            block6: {
                boolean bl3;
                object2 = (String)object.next();
                object3 = this.getData().iterator();
                n8 = 0;
                iterable = null;
                while (bl3 = object3.hasNext()) {
                    UGCVideoDownload uGCVideoDownload = (UGCVideoDownload)object3.next();
                    Object object4 = this.H;
                    if (object4 == null || (object4 = (String)object4.invoke(uGCVideoDownload)) == null) {
                        object4 = uGCVideoDownload.getUgcVideoId();
                    }
                    if (!(bl3 = Intrinsics.c(object4, object2))) {
                        ++n8;
                        continue;
                    }
                    break block6;
                }
                n8 = -1;
            }
            if (n8 < 0) continue;
            object2 = J;
            this.notifyItemChanged(n8, object2);
        }
    }
}

