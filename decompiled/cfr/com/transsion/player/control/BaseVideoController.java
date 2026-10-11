/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.control;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.transsion.player.control.a;
import com.transsion.player.control.b;
import com.transsion.player.control.c;
import com.transsion.player.enum.PipStatus;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public abstract class BaseVideoController
extends FrameLayout
implements c {
    private a a;
    private LinkedHashMap b;
    private final List c;
    private Object d;

    public BaseVideoController(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public BaseVideoController(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public BaseVideoController(Context cloneable, AttributeSet attributeSet, int n8) {
        Intrinsics.h(cloneable, "context");
        super((Context)((Object)cloneable), attributeSet, n8);
        this.b = cloneable = new Cloneable();
        super();
        this.c = cloneable;
    }

    public final void addControlComponent(b object, boolean bl) {
        Intrinsics.h(object, "component");
        Object object2 = bl;
        LinkedHashMap linkedHashMap = this.b;
        linkedHashMap.put(object, object2);
        object2 = this.a;
        if (object2 != null) {
            Intrinsics.e(object2);
            object.a((a)object2);
        }
        if ((object = object.getView()) != null && !bl) {
            int n8 = -1;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(n8, n8);
            this.addView((View)object, layoutParams);
        }
    }

    public final void addControlComponent(b ... bArray) {
        String string2 = "component";
        Intrinsics.h(bArray, string2);
        int n8 = bArray.length;
        for (int i8 = 0; i8 < n8; ++i8) {
            b cfr_ignored_0 = bArray[i8];
            this.addControlComponent(null, false);
        }
    }

    public LinkedHashMap getControlComponentMap() {
        return this.b;
    }

    protected final LinkedHashMap getControlComponents() {
        return this.b;
    }

    protected final List getPipStatusVisibilityComponents() {
        return this.c;
    }

    protected final Object getVideoContentData() {
        return this.d;
    }

    public final void onPipStatusChange(PipStatus object) {
        block7: {
            block6: {
                block5: {
                    Intrinsics.h(object, "pipStatus");
                    PipStatus pipStatus = PipStatus.DEFAULT;
                    if (object != pipStatus) break block5;
                    object = ((Iterable)this.c).iterator();
                    boolean bl = object.hasNext();
                    if (bl) {
                        android.support.v4.media.session.c.a(object.next());
                        throw null;
                    }
                    break block6;
                }
                this.c.clear();
                object = this.b.entrySet().iterator();
                boolean bl = object.hasNext();
                if (bl) break block7;
            }
            return;
        }
        object = object.next();
        Intrinsics.g(object, "next(...)");
        object = ((Map.Entry)object).getKey();
        Intrinsics.g(object, "component1(...)");
        android.support.v4.media.session.c.a(object);
        throw null;
    }

    public final void removeAllControlComponent() {
        Iterator iterator = this.b.entrySet().iterator();
        boolean bl = iterator.hasNext();
        if (!bl) {
            this.b.clear();
            return;
        }
        iterator = iterator.next();
        Intrinsics.g(iterator, "next(...)");
        iterator = ((Map.Entry)((Object)iterator)).getKey();
        Intrinsics.g(iterator, "component1(...)");
        android.support.v4.media.session.c.a(iterator);
        throw null;
    }

    public final void removeAllDissociateComponents() {
        boolean bl;
        Iterator iterator = this.b.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            Boolean bl2 = (Boolean)iterator.next().getValue();
            bl = bl2;
            if (!bl) continue;
            iterator.remove();
        }
    }

    public final void removeControlComponent(b b9) {
        Intrinsics.h(b9, "component");
        View view = b9.getView();
        this.removeView(view);
        ((AbstractMap)this.b).remove(b9);
    }

    protected final void setControlComponents(LinkedHashMap linkedHashMap) {
        Intrinsics.h(linkedHashMap, "<set-?>");
        this.b = linkedHashMap;
    }

    public final void setPayerView(com.transsion.player.ui.a object) {
        a a9;
        Intrinsics.h(object, "playerView");
        this.a = a9 = new a((com.transsion.player.ui.a)object, this);
        object = this.b.entrySet().iterator();
        boolean bl = object.hasNext();
        if (!bl) {
            return;
        }
        object = object.next();
        Intrinsics.g(object, "next(...)");
        object = ((Map.Entry)object).getKey();
        Intrinsics.g(object, "component1(...)");
        android.support.v4.media.session.c.a(object);
        Intrinsics.e(this.a);
        throw null;
    }

    protected final void setVideoContentData(Object object) {
        this.d = object;
    }

    public final void setVideoData(Object iterator) {
        this.d = iterator;
        iterator = this.b.entrySet().iterator();
        boolean bl = iterator.hasNext();
        if (!bl) {
            return;
        }
        iterator = iterator.next();
        Intrinsics.g(iterator, "next(...)");
        iterator = ((Map.Entry)((Object)iterator)).getKey();
        Intrinsics.g(iterator, "component1(...)");
        android.support.v4.media.session.c.a(iterator);
        throw null;
    }
}

