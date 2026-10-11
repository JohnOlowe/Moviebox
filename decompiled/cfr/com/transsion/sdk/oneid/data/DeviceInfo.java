/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import java.io.Serializable;

public class DeviceInfo
extends OneBaseInfo
implements Serializable {
    public String battery;
    public String brand;
    public String model;
    public String plat;
    public String ram;
    public String rom;
    public String screen_dpi;
    public String screen_h;
    public String screen_w;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public DeviceInfo(Context object) {
        String string2;
        this.brand = string2 = "";
        this.model = string2;
        this.plat = string2;
        this.rom = string2;
        this.ram = string2;
        this.battery = string2;
        this.screen_h = string2;
        this.screen_w = string2;
        this.screen_dpi = string2;
        Object object2 = Build.BRAND;
        this.brand = object2;
        object2 = Build.MODEL;
        this.model = object2;
        object2 = "ro.board.platform";
        object2 = b.e((Context)object, (String)object2);
        try {
            this.plat = object2;
        }
        catch (Exception exception) {
            object2 = Build.HARDWARE;
            this.plat = object2;
        }
        object2 = b.j();
        this.rom = object2;
        object2 = b.n((Context)object);
        this.ram = object2;
        object2 = b.c((Context)object);
        this.battery = object2;
        object2 = "window";
        try {
            object = ((Context)object).getSystemService((String)object2);
        }
        catch (Exception exception) {
            return;
        }
        object = (WindowManager)object;
        object2 = new DisplayMetrics();
        object = object.getDefaultDisplay();
        ((Display)object).getRealMetrics((DisplayMetrics)object2);
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        int n8 = ((DisplayMetrics)object2).widthPixels;
        int n9 = ((DisplayMetrics)object2).heightPixels;
        n8 = Math.min(n8, n9);
        ((StringBuilder)object).append(n8);
        object = ((StringBuilder)object).toString();
        this.screen_w = object;
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        n8 = ((DisplayMetrics)object2).widthPixels;
        n9 = ((DisplayMetrics)object2).heightPixels;
        n8 = Math.max(n8, n9);
        ((StringBuilder)object).append(n8);
        object = ((StringBuilder)object).toString();
        this.screen_h = object;
        object = new StringBuilder();
        ((StringBuilder)object).append(string2);
        int n10 = ((DisplayMetrics)object2).densityDpi;
        ((StringBuilder)object).append(n10);
        object = ((StringBuilder)object).toString();
        this.screen_dpi = object;
    }
}

