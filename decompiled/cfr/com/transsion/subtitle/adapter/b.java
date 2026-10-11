/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.adapter;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.tn.lib.widget.R$color;
import com.transsion.subtitle.R$drawable;
import com.transsion.subtitle.R$id;
import com.transsion.subtitle.R$layout;
import com.transsion.subtitle.R$mipmap;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import eu.a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r6.i;
import y0.h;

public final class b
extends BaseQuickAdapter
implements i {
    private boolean F;
    private boolean G;

    public b(List list2) {
        Intrinsics.h(list2, "dataList");
        int n8 = R$layout.dialog_subtitle_lan_list_item;
        super(n8, list2);
        this.G = true;
    }

    /*
     * WARNING - void declaration
     */
    private final int D1(boolean bl) {
        void var1_4;
        if (bl) {
            Application application = Utils.a();
            int n8 = R$color.white;
            int n9 = androidx.core.content.b.getColor(application, n8);
        } else {
            Application application = Utils.a();
            int n10 = R$color.white_40;
            int n11 = androidx.core.content.b.getColor(application, n10);
        }
        return (int)var1_4;
    }

    private final Drawable E1(Context object, int n8) {
        Resources resources = ((Context)object).getResources();
        object = ((Context)object).getTheme();
        return h.e(resources, n8, (Resources.Theme)object);
    }

    private final void H1(BaseViewHolder object, a object2) {
        int n8;
        int n9 = R$id.ivBilingual;
        object = (TextView)((BaseViewHolder)object).getView(n9);
        String string2 = ((a)object2).a();
        n9 = TextUtils.isEmpty(string2) ? 1 : 0;
        if (n9 != 0) {
            n8 = 8;
        } else {
            object2 = ((a)object2).a();
            ((TextView)object).setText((CharSequence)object2);
            n8 = 0;
            object2 = null;
        }
        ((View)object).setVisibility(n8);
        n8 = this.G ? 1 : 0;
        n8 = this.D1(n8 != 0);
        ((TextView)object).setTextColor(n8);
    }

    private final void I1(ImageView imageView, boolean bl) {
        if (imageView != null) {
            if (bl) {
                int n8 = R$mipmap.subtitle_ic_download_group_selected;
                imageView.setImageResource(n8);
            } else {
                int n9 = R$mipmap.subtitle_ic_download_group_selected_2;
                imageView.setImageResource(n9);
            }
        }
    }

    private final void J1(ImageView imageView, boolean bl) {
        if (imageView != null) {
            if (bl) {
                int n8 = R$drawable.subtitle_ic_download_group_unselected;
                imageView.setImageResource(n8);
            } else {
                int n9 = R$drawable.subtitle_ic_download_group_unselected_2;
                imageView.setImageResource(n9);
            }
        }
    }

    private final void K1(ImageView imageView, boolean bl) {
        if (imageView != null) {
            if (bl) {
                int n8 = R$drawable.subtitle_download_no;
                imageView.setImageResource(n8);
            } else {
                int n9 = R$drawable.subtitle_download_no_2;
                imageView.setImageResource(n9);
            }
        }
    }

    private final void L1(ImageView imageView, boolean bl) {
        if (imageView != null) {
            if (bl) {
                int n8 = R$drawable.subtitle_checked;
                imageView.setImageResource(n8);
            } else {
                int n9 = R$drawable.subtitle_checked_2;
                imageView.setImageResource(n9);
            }
        }
    }

    private final void M1(BaseViewHolder baseViewHolder, a a9) {
        this.H1(baseViewHolder, a9);
        int n8 = R$id.tvSubtitle;
        TextView textView = (TextView)baseViewHolder.getView(n8);
        String string2 = a9.b().getName();
        textView.setText(string2);
        int n9 = this.G;
        n9 = this.D1(n9 != 0);
        textView.setTextColor(n9);
        this.N1(baseViewHolder, a9);
    }

    private final void N1(BaseViewHolder object, a a9) {
        int n8 = R$id.progress;
        ProgressBar progressBar = (ProgressBar)((BaseViewHolder)object).getView(n8);
        int n9 = R$id.ivState;
        object = (ImageView)((BaseViewHolder)object).getView(n9);
        n9 = 8;
        progressBar.setVisibility(n9);
        ((ImageView)object).setVisibility(0);
        int n10 = this.F;
        int n11 = 2;
        if (n10 != 0) {
            n10 = a9.f();
            if (n10 != 0) {
                boolean bl = this.G;
                this.I1((ImageView)object, bl);
            } else {
                SubtitleDownloadTable subtitleDownloadTable = a9.b();
                n10 = subtitleDownloadTable.getStatus();
                if (n10 == n11) {
                    progressBar.setVisibility(0);
                    ((ImageView)object).setVisibility(n9);
                } else {
                    boolean bl = a9.d();
                    if (bl) {
                        bl = this.G;
                        this.J1((ImageView)object, bl);
                    } else {
                        bl = this.G;
                        this.K1((ImageView)object, bl);
                    }
                }
            }
        } else {
            n10 = a9.f();
            if (n10 != 0) {
                boolean bl = this.G;
                this.L1((ImageView)object, bl);
            } else {
                SubtitleDownloadTable subtitleDownloadTable = a9.b();
                n10 = subtitleDownloadTable.getStatus();
                if (n10 == n11) {
                    progressBar.setVisibility(0);
                    ((ImageView)object).setVisibility(n9);
                } else {
                    boolean bl = a9.d();
                    if (!bl) {
                        boolean bl2 = this.G;
                        this.K1((ImageView)object, bl2);
                    } else {
                        int n12 = 4;
                        ((ImageView)object).setVisibility(n12);
                    }
                }
            }
        }
    }

    protected void B1(BaseViewHolder baseViewHolder, a a9) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(a9, "item");
        this.M1(baseViewHolder, a9);
    }

    protected void C1(BaseViewHolder baseViewHolder, a a9, List object) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(a9, "item");
        Intrinsics.h(object, "payloads");
        super.G(baseViewHolder, a9, (List)object);
        Object object2 = object;
        object2 = (Collection)object;
        boolean bl = object2.isEmpty();
        if (!bl) {
            object2 = null;
            bl = (object = object.get(0)) instanceof a;
            if (bl) {
                object2 = a9.b();
                object = ((a)object).b();
                int n8 = ((SubtitleDownloadTable)object).getStatus();
                ((SubtitleDownloadTable)object2).setStatus(n8);
                this.N1(baseViewHolder, a9);
                this.H1(baseViewHolder, a9);
            }
        }
    }

    public final void F1(boolean bl) {
        this.F = bl;
        this.notifyDataSetChanged();
    }

    public final void G1(boolean bl) {
        this.G = bl;
        this.notifyDataSetChanged();
    }
}

