/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.sdk.oneid.data;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import com.transsion.sdk.oneid.a;
import com.transsion.sdk.oneid.b;
import com.transsion.sdk.oneid.data.DeviceInfo;
import com.transsion.sdk.oneid.data.EnvironInfo;
import com.transsion.sdk.oneid.data.FingerprintInfo;
import com.transsion.sdk.oneid.data.IdChangeInfo;
import com.transsion.sdk.oneid.data.OneBaseInfo;
import com.transsion.sdk.oneid.data.PackageInfo;
import com.transsion.sdk.oneid.data.RomInfo;
import com.transsion.sdk.oneid.data.UniqueIdInfo;
import com.transsion.sdk.oneid.data.UserIdInfo;
import com.transsion.sdk.oneid.e;
import java.io.File;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import org.json.JSONObject;

public class GroupFpInfo
extends OneBaseInfo
implements Serializable {
    public DeviceInfo device;
    public UniqueIdInfo dids;
    public EnvironInfo env;
    public FingerprintInfo fp;
    public PackageInfo pkg;
    public RomInfo rom;
    public UserIdInfo user;
    public String vaid;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public GroupFpInfo(Context context, Handler.Callback object) {
        Object object2;
        block15: {
            Exception exception5;
            block17: {
                boolean bl;
                Object object3;
                String string2;
                Object object4;
                Object object5;
                block16: {
                    int n8;
                    block13: {
                        int n9;
                        block14: {
                            object2 = "vaid";
                            object5 = context.getPackageName();
                            try {
                                object4 = n00.b.b(context);
                                this.vaid = object4 = ((n00.b)object4).f((String)object2);
                            }
                            catch (Exception exception2) {}
                            try {
                                object4 = this.vaid;
                                n9 = TextUtils.isEmpty((CharSequence)object4);
                                string2 = "";
                                if (n9 == 0) break block13;
                                n9 = Build.VERSION.SDK_INT;
                                n8 = 26;
                                if (n9 < n8) break block14;
                            }
                            catch (Exception exception3) {}
                            try {
                                object4 = context.getContentResolver();
                                object3 = "android_id";
                                object4 = Settings.Secure.getString((ContentResolver)object4, (String)object3);
                                n8 = TextUtils.isEmpty((CharSequence)object4) ? 1 : 0;
                                if (n8 == 0 && (n8 = (int)(TextUtils.isEmpty((CharSequence)object5) ? 1 : 0)) == 0) {
                                    ((StringBuilder)object3).append((String)object5);
                                    ((StringBuilder)object3).append((String)object4);
                                    object4 = ((StringBuilder)object3).toString();
                                    object3 = "[^a-zA-Z0-9._-]";
                                    object4 = ((String)object4).replaceAll((String)object3, string2);
                                    object3 = StandardCharsets.UTF_8;
                                    object4 = ((String)object4).getBytes((Charset)object3);
                                    object4 = UUID.nameUUIDFromBytes((byte[])object4);
                                    this.vaid = object4 = ((UUID)object4).toString();
                                }
                            }
                            catch (Exception exception4) {}
                        }
                        object4 = this.vaid;
                        n9 = TextUtils.isEmpty((CharSequence)object4) ? 1 : 0;
                        if (n9 != 0) {
                            object4 = UUID.randomUUID();
                            this.vaid = object4 = ((UUID)object4).toString();
                        }
                        object4 = n00.b.b(context);
                        object3 = this.vaid;
                        ((n00.b)object4).d((String)object2, (String)object3);
                    }
                    try {
                        object3 = a.a();
                        object4 = new File((String)object3);
                        object3 = "android.permission.READ_EXTERNAL_STORAGE";
                        n8 = context.checkCallingOrSelfPermission((String)object3);
                        if (n8 != 0 || (n8 = context.checkCallingOrSelfPermission((String)(object3 = "android.permission.WRITE_EXTERNAL_STORAGE"))) != 0) break block15;
                        n8 = ((File)object4).exists() ? 1 : 0;
                        if (n8 == 0 || (object4 = b.f((File)object4)) == null || (n8 = ((String)object4).length()) <= 0) break block16;
                        object3 = "read vaid success";
                        b.i(object3);
                        object3 = new JSONObject((String)object4);
                        string2 = ((JSONObject)object3).optString((String)object5, string2);
                    }
                    catch (Exception exception5) {
                        break block17;
                    }
                }
                if (!(bl = TextUtils.equals(string2, (CharSequence)(object5 = this.vaid)))) {
                    object5 = e.a(context);
                    object3 = this.vaid;
                    object4 = new IdChangeInfo((String)object2, string2, (String)object3);
                    ((e)object5).e((IdChangeInfo)object4);
                }
                break block15;
            }
            object2 = exception5.getMessage();
            b.m(object2);
        }
        this.dids = object2 = new UniqueIdInfo(context, (Handler.Callback)object);
        this.user = object = new UserIdInfo(context);
        this.pkg = object = new PackageInfo(context);
        this.env = object = new EnvironInfo(context);
        this.device = object = new DeviceInfo(context);
        this.fp = object = new FingerprintInfo(context);
        this.rom = object = new RomInfo(context);
    }
}

