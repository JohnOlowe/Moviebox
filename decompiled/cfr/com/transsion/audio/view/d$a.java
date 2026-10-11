/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.view;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.transsion.audio.fragment.AudioBottomSheetFragment;
import com.transsion.audio.fragment.AudioBottomSheetFragment$a;
import com.transsion.audio.view.EnFloatingView$f;
import com.transsion.audio.view.d;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.room.api.IFloatingApi$a;

class d$a
implements EnFloatingView$f {
    final /* synthetic */ FrameLayout a;
    final /* synthetic */ d b;

    d$a(d d9, FrameLayout frameLayout) {
        this.b = d9;
        this.a = frameLayout;
    }

    public void a(ViewGroup iterator) {
        boolean bl;
        iterator = this.b;
        Object object = (ViewGroup)d.b((d)((Object)iterator)).get();
        ((d)((Object)iterator)).i((ViewGroup)object);
        iterator = d.c(this.b).iterator();
        while (bl = iterator.hasNext()) {
            object = (IFloatingApi$a)iterator.next();
            if (object == null) continue;
            object.onRemove();
        }
        this.b.w(8);
    }

    public void b(ViewGroup object) {
        object = (FragmentActivity)this.a.getContext();
        Object object2 = AudioBottomSheetFragment.n;
        AudioBean audioBean = d.a(this.b);
        object2 = ((AudioBottomSheetFragment$a)object2).a(audioBean);
        object = ((FragmentActivity)object).getSupportFragmentManager();
        ((BaseDialog)object2).show((FragmentManager)object, "dialog");
    }
}

