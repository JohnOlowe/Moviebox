package hx;

import org.junit.After;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * The account decides the `isVip` flag, and the flag decides whether the catalogue answers with
 * the sponsored rows or with the user-uploaded ones.
 *
 * Reference app, 2026-12-09 log: `MemberInfo(isActive=true, memberType=2, expiryDate=12/12/2026)`,
 * every list call carrying `isVip=true`, 1,760,119,334 bytes of Land Shark.
 */
public class VipStateTest {

    @After
    public void reset() {
        VipState.resetForTest();
    }

    @Test
    public void anActiveMembershipReadsAsVip() {
        VipState.observeBody("/wefeed-mobile-bff/user-api/profile/v2",
                "{\"code\":0,\"data\":{\"memberType\":2,\"isActive\":true,\"expiryDate\":\"12/12/2026\"}}");
        assertTrue(VipState.isVip());
        assertTrue(VipState.describe(), VipState.describe().contains("memberType=2"));
        assertTrue(VipState.describe(), VipState.describe().contains("expiry=12/12/2026"));
    }

    /**
     * A membership that has run out is written down, and still claimed.
     *
     * The 14 December log is why: the account lapsed on 12/12/2026, this build sent the truth
     * (`isVip=false`), and the BFF answered the list for Land Shark with
     * `code:406 "find no content"` - 0 rows, "No Content" on screen. The reference app and the mod
     * both send `isVip=true` regardless, so the truth stays in the log and out of the query.
     */
    @Test
    public void aLapsedMembershipIsWrittenDownAndStillClaimed() {
        VipState.observeBody("/wefeed-mobile-bff/user-api/profile/v2",
                "{\"code\":0,\"data\":{\"memberType\":0,\"isActive\":false}}");
        assertFalse(VipState.isVip());                       // the truth, for the log
        assertTrue(VipState.claimVip());                     // what goes on the wire
        assertTrue(VipState.describe(), VipState.describe().contains("isVip=false"));
        assertTrue(DownloadResourceDoor.resourceQuery("8897005422016611368", 0, 0, 0, 0, 20)
                .endsWith("&isVip=true"));                   // never the expired flag
    }

    /** The claim does not depend on the account at all. */
    @Test
    public void theClaimIsAlwaysTrue() {
        VipState.resetForTest();
        assertTrue(VipState.claimVip());
        VipState.observeBody("/vip/check-access", "{\"code\":0,\"data\":{\"memberType\":0}}");
        assertTrue(VipState.claimVip());
        assertFalse(VipState.isVip());
    }

    /** Until the app has told us, keep sending what the reference app sends. */
    @Test
    public void unknownMembershipKeepsTheReferenceValue() {
        VipState.resetForTest();
        assertTrue(VipState.isVip());
        assertTrue(DownloadResourceDoor.resourceQuery("8897005422016611368", 0, 0, 0, 0, 20)
                .endsWith("&isVip=true"));
    }

    /** memberType alone is enough when isActive is absent. */
    @Test
    public void memberTypeAloneIsEnough() {
        VipState.observeBody("/vip/check-access", "{\"code\":0,\"data\":{\"memberType\":1}}");
        assertTrue(VipState.isVip());
        VipState.resetForTest();
        VipState.observeBody("/vip/check-access", "{\"code\":0,\"data\":{\"memberType\":0}}");
        assertFalse(VipState.isVip());
    }

    @Test
    public void theFlagCanBeFlippedForTheSecondOpinion() {
        assertEquals("subjectId=1&x=2&isVip=false",
                DownloadResourceDoor.withVip("subjectId=1&x=2&isVip=true", false));
        assertEquals("subjectId=1&x=2&isVip=true",
                DownloadResourceDoor.withVip("subjectId=1&x=2&isVip=false", true));
    }

    @Test
    public void onlyMembershipPathsAreRead() {
        assertTrue(VipState.isMembershipPath("/wefeed-mobile-bff/user-api/profile/v2"));
        assertTrue(VipState.isMembershipPath("/wefeed-mobile-bff/vip/check-access"));
        assertFalse(VipState.isMembershipPath("/wefeed-mobile-bff/subject-api/resource/v2"));
    }
}
