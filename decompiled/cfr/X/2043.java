/*
 * Decompiled with CFR 0.152.
 */
package X;

import android.content.SharedPreferences;
import android.widget.CompoundButton;
import com.GETMODPC;

public final class 2043
implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ SharedPreferences f$0;

    static {
        GETMODPC.classesInit0(34);
    }

    public /* synthetic */ 2043(SharedPreferences sharedPreferences) {
        this.f$0 = sharedPreferences;
    }

    public static native void cssc(Object var0, Object var1, boolean var2);

    public final native void onCheckedChanged(CompoundButton var1, boolean var2);
}

