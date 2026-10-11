/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import androidx.appcompat.widget.AppCompatImageView;
import com.tn.lib.widget.R$drawable;
import com.transsion.postdetail.ui.fragment.PostDetailCommonFragment;
import com.transsion.postdetail.ui.fragment.PostImageTextDetailFragment$a;
import so.p;

public final class PostImageTextDetailFragment
extends PostDetailCommonFragment {
    public static final PostImageTextDetailFragment$a k;

    static {
        PostImageTextDetailFragment$a postImageTextDetailFragment$a;
        k = postImageTextDetailFragment$a = new PostImageTextDetailFragment$a(null);
    }

    public void F0() {
    }

    public void G0() {
        Object object = (p)this.getMViewBinding();
        if (object != null && (object = ((p)object).o) != null) {
            int n8 = R$drawable.libui_ic_base_left;
            ((AppCompatImageView)object).setImageResource(n8);
        }
    }

    public String getPageName() {
        return "postdetail_image_text";
    }

    public void initAudioListener() {
    }
}

