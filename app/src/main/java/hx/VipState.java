package hx;

/**
 * Whether the account signed in on this device is a VIP right now.
 *
 * The reference app's own log says why this matters: its session is
 * `MemberInfo(isActive=true, memberType=2, expiryDate=12/12/2026)`, and every list call it makes
 * carries `isVip=true`. That is what returns the sponsored rows - the 1,760,119,334-byte Land
 * Shark, the 1,153,198,496-byte Secret Circle episode - while a free account gets the
 * user-uploaded rows instead: same endpoint, `requireMemberType:0`, 824,720-byte notice clip,
 * two qualities at most.
 *
 * This build hardcoded `isVip=true` into every list call while never asking what the account
 * actually is. If the membership is not active, that flag is a lie, and a server is entitled to
 * answer it with an empty list - which is indistinguishable, in a log that prints only row counts,
 * from "this title has no source".
 *
 * So: read the membership off the app's own profile answer, print it once, and send the truth.
 */
final class VipState {

    /** null until the app tells us; treated as "send true", the reference app's own value. */
    private static volatile Boolean vip;
    private static volatile String detail = "unknown";
    private static volatile String logged = "";

    /** profile/v2, any vip/* path: the two places the app learns its own membership. */
    static boolean isMembershipPath(String path) {
        if (path == null) return false;
        return path.contains("/user-api/profile") || path.contains("/vip/")
                || path.contains("/member") || path.contains("/subscription");
    }

    /**
     * Read `memberType` / `isActive` / `expiryDate` out of an answer and log it once.
     *
     * Only those three numbers are ever printed - the body of a profile call also carries the
     * session, and a session does not belong in a log.
     */
    static void observeBody(String path, String body) {
        if (body == null || body.isEmpty()) return;
        Integer memberType = null;
        Boolean active = null;
        String expiry = null;
        int at = body.indexOf("\"memberType\"");
        if (at < 0) at = body.indexOf("\"MemberType\"");
        if (at >= 0) memberType = integerAfter(body, at);
        int atActive = body.indexOf("\"isActive\"");
        if (atActive >= 0) active = booleanAfter(body, atActive);
        int atExpiry = body.indexOf("\"expiryDate\"");
        if (atExpiry >= 0) expiry = stringAfter(body, atExpiry);
        if (memberType == null && active == null) return;
        observe(memberType, active, expiry, path);
    }

    static void observe(Integer memberType, Boolean active, String expiry, String path) {
        boolean isVip;
        if (active != null) isVip = active.booleanValue();
        else isVip = memberType != null && memberType.intValue() > 0;
        vip = Boolean.valueOf(isVip);
        detail = "memberType=" + (memberType == null ? "?" : memberType.toString())
                + " isActive=" + (active == null ? "?" : active.toString())
                + (expiry == null || expiry.isEmpty() ? "" : " expiry=" + expiry)
                + (path == null || path.isEmpty() ? "" : " (" + path + ")");
        if (!detail.equals(logged)) {
            logged = detail;
            try {
                DashServer.logI("DashServer membership: " + detail
                        + " -> list calls will send isVip=" + claimVip()
                        + (isVip ? "" : " (free account: expect only user-uploaded rows)"));
            } catch (Throwable ignored) {
            }
        }
    }

    /** What the account really is, for the log. Not what gets sent - see `claimVip`. */
    static boolean isVip() {
        Boolean known = vip;
        return known == null || known.booleanValue();
    }

    /**
     * What to put in `isVip=`: the account's real state, or `true` while it is unknown.
     *
     * This was briefly forced to `true` on the theory that the flag was the paywall. The mod's own
     * log (2026-12-13, the one that gets the 1080p rows) says otherwise: its account is
     * `MemberInfo(isActive=false, memberType=0)` - free - and all 24 of its list calls carry
     * `isVip=false`, and the server answers them. So the flag is not the wall, and sending anything
     * but the truth would only hide which wall we actually hit.
     */
    static boolean claimVip() {
        return isVip();
    }

    /** The log line for an answer that came back thin: what we believe the account is. */
    static String describe() {
        return detail + " -> isVip=" + isVip();
    }

    static void resetForTest() {
        vip = null;
        detail = "unknown";
        logged = "";
    }

    private static Integer integerAfter(String body, int keyAt) {
        int colon = body.indexOf(':', keyAt);
        if (colon < 0) return null;
        int i = colon + 1;
        while (i < body.length() && Character.isWhitespace(body.charAt(i))) i++;
        if (i < body.length() && body.charAt(i) == '"') i++;
        int start = i;
        while (i < body.length() && (Character.isDigit(body.charAt(i)) || body.charAt(i) == '-')) i++;
        if (i == start) return null;
        try {
            return Integer.valueOf(body.substring(start, i));
        } catch (Throwable t) {
            return null;
        }
    }

    private static Boolean booleanAfter(String body, int keyAt) {
        int colon = body.indexOf(':', keyAt);
        if (colon < 0) return null;
        int i = colon + 1;
        while (i < body.length() && Character.isWhitespace(body.charAt(i))) i++;
        if (body.startsWith("true", i)) return Boolean.TRUE;
        if (body.startsWith("false", i)) return Boolean.FALSE;
        Integer number = integerAfter(body, keyAt);
        return number == null ? null : Boolean.valueOf(number.intValue() > 0);
    }

    private static String stringAfter(String body, int keyAt) {
        int colon = body.indexOf(':', keyAt);
        if (colon < 0) return null;
        int q = body.indexOf('"', colon);
        if (q < 0) return null;
        int end = body.indexOf('"', q + 1);
        if (end < 0) return null;
        return body.substring(q + 1, end);
    }

    private VipState() {}
}
