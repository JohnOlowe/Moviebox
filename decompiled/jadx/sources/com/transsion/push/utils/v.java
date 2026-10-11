package com.transsion.push.utils;

import com.google.android.gms.location.DeviceOrientationRequest;
import com.transsion.push.PushConstants;
import com.transsion.push.bean.ConfigInfo;
import com.transsion.push.config.PushRepository;

/* compiled from: source */
public final class v {
    public static int a() {
        int i11;
        ConfigInfo.Config config = PushRepository.getInstance().getConfig();
        if (config == null || (i11 = config.version) <= 0) {
            return 0;
        }
        return i11;
    }

    public static long b() {
        int intValue;
        if (n.c()) {
            ConfigInfo.Config config = PushRepository.getInstance().getConfig();
            if ((config == null || (intValue = config.uploadInterval) <= 0) && (intValue = ((Integer) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_APP_UPLOAD_INTERVAL, -1)).intValue()) <= 0) {
                return 14400000;
            }
        } else {
            ConfigInfo.Config config2 = PushRepository.getInstance().getConfig();
            if ((config2 == null || (intValue = config2.mobileUploadInterval) <= 0) && (intValue = ((Integer) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_APP_MOBILE_UPLOAD_INTERVAL, -1)).intValue()) <= 0) {
                return 14400000;
            }
        }
        return (long) (intValue * 1000);
    }

    public static int c() {
        int i11;
        ConfigInfo.Config config = PushRepository.getInstance().getConfig();
        if (config == null || (i11 = config.retryCount) <= 0) {
            return 2;
        }
        return i11;
    }

    public static long d() {
        int i11;
        ConfigInfo.Config config = PushRepository.getInstance().getConfig();
        if (config == null || (i11 = config.retryInterval) <= 0) {
            return DeviceOrientationRequest.OUTPUT_PERIOD_DEFAULT;
        }
        return (long) (i11 * 1000);
    }

    public static long e() {
        return (long) (((Integer) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_SELF_DESTROYING_INTERVAL, 86400)).intValue() * 1000);
    }

    public static long f() {
        return Math.min(86400000, Math.max(900000, ((Long) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_TRACKER_REPORT_INTERVAL, -1L)).longValue()));
    }

    public static boolean g() {
        return ((Boolean) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_IMMEDIATELY_TRACK, Boolean.FALSE)).booleanValue();
    }

    public static boolean h() {
        if (2 == ((Integer) PushRepository.getInstance().getSpValue(PushConstants.SP_KEY_SELF_DESTROYING, 1)).intValue()) {
            return true;
        }
        return false;
    }
}
