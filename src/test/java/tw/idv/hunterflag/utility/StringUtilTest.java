package tw.idv.hunterflag.utility;

import org.junit.Assert;
import org.junit.Test;
import tw.idv.hunterflag.utiiity.StringUtil;

public class StringUtilTest {
    @Test
    public void padding_ut(){
        String originalString = "0123456789";
        int afterLength = 30;
        String fillingString = "ab";
        Assert.assertEquals("01234567890", StringUtil.padding(originalString, 9, fillingString, true));
        Assert.assertEquals("01234567890", StringUtil.padding(originalString, 10, fillingString, true));
        Assert.assertEquals("01234567890a", StringUtil.padding(originalString, 11, fillingString, true));
        Assert.assertEquals("01234567890ab", StringUtil.padding(originalString, 12, fillingString, true));
        Assert.assertEquals("01234567890aba", StringUtil.padding(originalString, 13, fillingString, true));
        Assert.assertEquals("01234567890abab", StringUtil.padding(originalString, 14, fillingString, true));
        Assert.assertEquals("01234567890ababa", StringUtil.padding(originalString, 15, fillingString, true));
        Assert.assertEquals("01234567890ababab", StringUtil.padding(originalString, 16, fillingString, true));
        Assert.assertEquals("01234567890abababa", StringUtil.padding(originalString, 17, fillingString, true));
    }
}
