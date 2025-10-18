package tw.idv.hunterflag.utility;

import org.junit.Assert;
import org.junit.Test;
import tw.idv.hunterflag.utiiity.StringUtil;

public class StringUtilTest {
    @Test
    public void padding_ut(){
        /* TODO:
            1.輸入改用測試檔
            2.輸出改到檔案報告
         */
        String originalString = "0123456789";
        int afterLength = 30;
        String fillingString = "ab";
        Assert.assertEquals("0123456789", StringUtil.padding(originalString, 9, fillingString, false));
        Assert.assertEquals("0123456789", StringUtil.padding(originalString, 10, fillingString, false));
        Assert.assertEquals("0123456789a", StringUtil.padding(originalString, 11, fillingString, false));
        Assert.assertEquals("0123456789ab", StringUtil.padding(originalString, 12, fillingString, false));
        Assert.assertEquals("0123456789aba", StringUtil.padding(originalString, 13, fillingString, false));
        Assert.assertEquals("0123456789abab", StringUtil.padding(originalString, 14, fillingString, false));
        Assert.assertEquals("0123456789ababa", StringUtil.padding(originalString, 15, fillingString, false));
        Assert.assertEquals("0123456789ababab", StringUtil.padding(originalString, 16, fillingString, false));

        originalString = "12345";
        fillingString = "0";
        Assert.assertEquals("12345", StringUtil.padding(originalString, 1, fillingString, true));
        Assert.assertEquals("12345", StringUtil.padding(originalString, 2, fillingString, true));
        Assert.assertEquals("12345", StringUtil.padding(originalString, 3, fillingString, true));
        Assert.assertEquals("12345", StringUtil.padding(originalString, 4, fillingString, true));
        Assert.assertEquals("12345", StringUtil.padding(originalString, 5, fillingString, true));
        Assert.assertEquals("012345", StringUtil.padding(originalString, 6, fillingString, true));
        Assert.assertEquals("0012345", StringUtil.padding(originalString, 7, fillingString, true));
        Assert.assertEquals("00012345", StringUtil.padding(originalString, 8, fillingString, true));
        Assert.assertEquals("000012345", StringUtil.padding(originalString, 9, fillingString, true));
        Assert.assertEquals("0000012345", StringUtil.padding(originalString, 10, fillingString, true));
        Assert.assertEquals("00000012345", StringUtil.padding(originalString, 11, fillingString, true));
        Assert.assertEquals("000000012345", StringUtil.padding(originalString, 12, fillingString, true));
        Assert.assertEquals("0000000012345", StringUtil.padding(originalString, 13, fillingString, true));

    }
}
